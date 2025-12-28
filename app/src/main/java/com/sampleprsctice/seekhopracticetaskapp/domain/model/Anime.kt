package com.sampleprsctice.seekhopracticetaskapp.domain.model

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class Anime(
    @SerializedName("mal_id") val malId: Int,
    @SerializedName("title") val title: String,
    @SerializedName("title_english") val titleEnglish: String?,
    @SerializedName("title_japanese") val titleJapanese: String?,
    @SerializedName("episodes") val episodes: Int?,
    @SerializedName("score") val score: Double?,
    @SerializedName("scored_by") val scoredBy: Int?,
    @SerializedName("rank") val rank: Int?,
    @SerializedName("popularity") val popularity: Int?,
    @SerializedName("synopsis") val synopsis: String?,
    @SerializedName("rating") val rating: String?,
    @SerializedName("images") val images: Images?,
    val isFavorite: Boolean = false,
    val lastUpdated: Long = System.currentTimeMillis()
) : Parcelable {
    val imageUrl: String? get() = images?.jpg?.imageUrl
}

@Parcelize
data class AnimeDetail(
    @SerializedName("mal_id") val malId: Int,
    @SerializedName("title") val title: String?,
    @SerializedName("title_english") val titleEnglish: String?,
    @SerializedName("title_japanese") val titleJapanese: String?,
    @SerializedName("episodes") val episodes: Int?,
    @SerializedName("score") val score: Double?,
    @SerializedName("scored_by") val scoredBy: Int?,
    @SerializedName("synopsis") val synopsis: String?,
    @SerializedName("background") val background: String?,
    @SerializedName("rating") val rating: String?,  // This should be "PG-13", "R+", etc.
    @SerializedName("duration") val duration: String?,
    @SerializedName("status") val status: String?,
    @SerializedName("aired") val aired: Aired?,
    @SerializedName("images") val images: Images?,
    @SerializedName("trailer") val trailer: Trailer?,
    @SerializedName("genres") val genres: List<Genre>?,
    @SerializedName("studios") val studios: List<Studio>?,
    @SerializedName("producers") val producers: List<Producer>?,
    @SerializedName("broadcast") val broadcast: Broadcast?
) : Parcelable{
    val imageUrl: String? get() = images?.jpg?.imageUrl
    val trailerUrl: String? get() = trailer?.embedUrl
    val airedFrom: String? get() = aired?.from
    val airedToString: String? get() = aired?.string  // Changed from to to string
}

@Parcelize
data class Genre(
    @SerializedName("mal_id") val malId: Int,
    @SerializedName("name") val name: String
) : Parcelable

@Parcelize
data class Studio(
    @SerializedName("mal_id") val malId: Int,
    @SerializedName("name") val name: String
) : Parcelable

@Parcelize
data class Producer(
    @SerializedName("mal_id") val malId: Int,
    @SerializedName("name") val name: String
) : Parcelable

@Parcelize
data class Broadcast(
    @SerializedName("day") val day: String?,
    @SerializedName("time") val time: String?,
    @SerializedName("timezone") val timezone: String?,
    @SerializedName("string") val string: String?
) : Parcelable

@Parcelize
data class Aired(
    @SerializedName("from") val from: String?,
    @SerializedName("to") val to: String?,
    @SerializedName("string") val string: String?
) : Parcelable

@Parcelize
data class Images(
    @SerializedName("jpg") val jpg: ImageJpg?
) : Parcelable

@Parcelize
data class ImageJpg(
    @SerializedName("image_url") val imageUrl: String?
) : Parcelable

@Parcelize
data class Trailer(
    @SerializedName("embed_url") val embedUrl: String?
) : Parcelable