package com.sampleprsctice.seekhopracticetaskapp.presentation.anime_list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.emotionsbasedai.seekhopracticetaskapp.databinding.ItemAnimeBinding
import com.sampleprsctice.seekhopracticetaskapp.domain.model.Anime
import com.sampleprsctice.seekhopracticetaskapp.presentation.common.utils.loadImage

class AnimeAdapter(
    private val onItemClick: (Anime) -> Unit,
    private val onFavoriteClick: (Anime) -> Unit
) : ListAdapter<Anime, AnimeAdapter.AnimeViewHolder>(AnimeDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimeViewHolder {
        val binding = ItemAnimeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return AnimeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AnimeViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class AnimeViewHolder(
        private val binding: ItemAnimeBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(anime: Anime) {
            binding.apply {
                imageAnime.loadImage(anime.imageUrl)
                textTitle.text = anime.title
                textEpisodes.text = "${anime.episodes ?: 0} episodes"
                textRating.text = "${anime.score ?: "N/A"}"

                buttonFavorite.isChecked = anime.isFavorite
                buttonFavorite.setOnClickListener {
                    onFavoriteClick(anime)
                }

                root.setOnClickListener {
                    onItemClick(anime)
                }
            }
        }
    }

    class AnimeDiffCallback : DiffUtil.ItemCallback<Anime>() {
        override fun areItemsTheSame(oldItem: Anime, newItem: Anime): Boolean {
            return oldItem.malId == newItem.malId
        }

        override fun areContentsTheSame(oldItem: Anime, newItem: Anime): Boolean {
            return oldItem == newItem
        }
    }
}