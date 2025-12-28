package com.sampleprsctice.seekhopracticetaskapp.presentation.anime_list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.emotionsbasedai.seekhopracticetaskapp.databinding.FragmentAnimeListBinding
import com.sampleprsctice.seekhopracticetaskapp.presentation.common.utils.Resource
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class AnimeListFragment : Fragment() {

    private var _binding: FragmentAnimeListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AnimeListViewModel by viewModels()
    private lateinit var adapter: AnimeAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAnimeListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupObservers()
        setupListeners()
    }

    private fun setupRecyclerView() {
        adapter = AnimeAdapter(
            onItemClick = { anime ->
                val action =
                    AnimeListFragmentDirections.actionAnimeListFragmentToAnimeDetailFragment(
                        malId = anime.malId
                    )
                findNavController().navigate(action)
            },
            onFavoriteClick = { anime ->
                viewModel.toggleFavorite(anime)
            }
        )

        binding.recyclerViewAnime.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = this@AnimeListFragment.adapter
            setHasFixedSize(true)
        }
    }

    private fun setupObservers() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.animeState.collect { state ->
                    when (state) {
                        is Resource.Loading -> {
                            showLoading()
                        }

                        is Resource.Success -> {
                            hideLoading()
                            state.data?.let { adapter.submitList(it) }

                            // Show cache message if needed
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

    private fun setupListeners() {
        binding.swipeRefreshLayout.setOnRefreshListener {
            viewModel.refresh()
            binding.swipeRefreshLayout.isRefreshing = false
        }

        binding.buttonRetry.setOnClickListener {
            viewModel.refresh()
        }
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.recyclerViewAnime.visibility = View.GONE
        binding.layoutError.visibility = View.GONE
    }

    private fun hideLoading() {
        binding.progressBar.visibility = View.GONE
        binding.recyclerViewAnime.visibility = View.VISIBLE
        binding.layoutError.visibility = View.GONE
    }

    private fun showError(message: String) {
        binding.recyclerViewAnime.visibility = View.GONE
        binding.layoutError.visibility = View.VISIBLE
        binding.textError.text = message
    }

    private fun showMessage(message: String) {
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}