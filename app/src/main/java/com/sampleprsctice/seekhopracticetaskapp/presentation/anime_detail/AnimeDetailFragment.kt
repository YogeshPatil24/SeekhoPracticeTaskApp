package com.sampleprsctice.seekhopracticetaskapp.presentation.anime_detail

import android.annotation.SuppressLint
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.emotionsbasedai.seekhopracticetaskapp.databinding.FragmentAnimeDetailBinding
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem
import com.google.android.exoplayer2.Player
import com.sampleprsctice.seekhopracticetaskapp.domain.model.AnimeDetail
import com.sampleprsctice.seekhopracticetaskapp.presentation.common.utils.Resource
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class AnimeDetailFragment : Fragment() {

    private var _binding: FragmentAnimeDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AnimeDetailViewModel by viewModels()
    private val args: AnimeDetailFragmentArgs by navArgs()

    private var player: ExoPlayer? = null
    private var playWhenReady = true
    private var currentWindow = 0
    private var playbackPosition = 0L

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAnimeDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val malId = args.malId
        setupObservers(malId)
        setupListeners(malId)
        viewModel.loadAnimeDetail(malId)
    }

    private fun setupObservers(malId: Int) {
        Log.d("DetailDebug", "setupObservers:$malId ")
        viewLifecycleOwner.lifecycleScope.launch {
            Log.d("DetailDebug", "setupObservers:$malId ")
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.animeDetailState.collect { state ->
                    when (state) {
                        is Resource.Loading -> {
                            showLoading()
                        }

                        is Resource.Success -> {
                            hideLoading()
                            state.data?.let { animeDetail ->
                                Log.d("DetailDebug", "setupObservers:$animeDetail ")
                                displayAnimeDetails(animeDetail)
                            }

                            if (state.isFromCache) {
                                showMessage("Showing cached data")
                            }
                        }

                        is Resource.Error -> {
                            hideLoading()
                            showError(state.message ?: "An error occurred")
                        }
                    }
                }
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun displayAnimeDetails(animeDetail: AnimeDetail) {
        binding.apply {
            textTitle.text = animeDetail.title
            textEnglishTitle.text = animeDetail.titleEnglish ?: "No English title"
            textJapaneseTitle.text = animeDetail.titleJapanese ?: "No Japanese title"

            textEpisodes.text = "Episodes: ${animeDetail.episodes ?: "Unknown"}"
            textRating.text = "Rating: ${animeDetail.score ?: "N/A"}"
            textStatus.text = "Status: ${animeDetail.status ?: "Unknown"}"
            textDuration.text = "Duration: ${animeDetail.duration ?: "Unknown"}"
            val genres = animeDetail.genres?.joinToString(", ") { it.name }
            textGenres.text = "Genres: $genres"

            val studios = animeDetail.studios?.joinToString(", ") { it.name }
            textStudios.text = "Studios: $studios"

            val producers = animeDetail.producers?.joinToString(", ") { it.name }
            textProducers.text = "Producers: $producers"

            textBroadcast.text = "Broadcast: ${animeDetail.broadcast ?: "Unknown"}"

            textSynopsis.text = animeDetail.synopsis ?: "No synopsis available"

            val imageUrl = animeDetail.imageUrl
            if (!imageUrl.isNullOrEmpty()) {
                Glide.with(requireContext())
                    .load(imageUrl)
                    .into(imagePoster)
            }

            val trailerUrl = animeDetail.trailerUrl
            if (!trailerUrl.isNullOrEmpty()) {
                initializePlayer(trailerUrl)
                playerView.visibility = View.VISIBLE
                imagePoster.visibility = View.GONE
            } else {
                playerView.visibility = View.GONE
                imagePoster.visibility = View.VISIBLE
            }
        }
    }

    private fun initializePlayer(trailerUrl: String) {
        try {
            player = ExoPlayer.Builder(requireContext()).build()
            binding.playerView.player = player

            val mediaItem = MediaItem.fromUri(Uri.parse(trailerUrl))
            player?.setMediaItem(mediaItem)
            player?.playWhenReady = playWhenReady
            player?.seekTo(currentWindow, playbackPosition)
            player?.prepare()

            player?.addListener(object : Player.Listener {
                override fun onPlaybackStateChanged(playbackState: Int) {
                    when (playbackState) {
                        Player.STATE_READY -> {
                            binding.playerView.visibility = View.VISIBLE
                            binding.imagePoster.visibility = View.GONE
                        }
                    }
                }

            })

        } catch (e: Exception) {
            binding.playerView.visibility = View.GONE
            binding.imagePoster.visibility = View.VISIBLE
        }
    }

    private fun releasePlayer() {
        player?.let { exoPlayer ->
            playbackPosition = exoPlayer.currentPosition
            currentWindow = exoPlayer.currentMediaItemIndex
            playWhenReady = exoPlayer.playWhenReady
            exoPlayer.release()
        }
        player = null
    }

    private fun setupListeners(malId: Int) {
        binding.swipeRefreshLayout.setOnRefreshListener {
            viewModel.refresh(malId)
            binding.swipeRefreshLayout.isRefreshing = false
        }

        binding.buttonRetry.setOnClickListener {
            viewModel.loadAnimeDetail(malId)
        }
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.scrollView.visibility = View.GONE
        binding.layoutError.visibility = View.GONE
    }

    private fun hideLoading() {
        binding.progressBar.visibility = View.GONE
        binding.scrollView.visibility = View.VISIBLE
    }

    private fun showError(message: String) {
        binding.scrollView.visibility = View.GONE
        binding.layoutError.visibility = View.VISIBLE
        binding.textError.text = message
    }

    private fun showMessage(message: String) {
    }

    override fun onStart() {
        super.onStart()
        player?.playWhenReady = playWhenReady
    }

    override fun onStop() {
        super.onStop()
        releasePlayer()
    }

    override fun onPause() {
        super.onPause()
        player?.playWhenReady = false
    }

    override fun onDestroyView() {
        super.onDestroyView()
        releasePlayer()
        _binding = null
    }
}