package com.sampleprsctice.seekhopracticetaskapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class AnimeResponseDto(
    @SerializedName("data") val data: List<AnimeDto>
)

data class AnimeListResponse(
    @SerializedName("pagination")
    val pagination: Pagination,
    @SerializedName("data")
    val data: List<AnimeDto>
)

data class Pagination(
    @SerializedName("last_visible_page")
    val lastVisiblePage: Int,
    @SerializedName("has_next_page")
    val hasNextPage: Boolean,
    @SerializedName("current_page")
    val currentPage: Int,
    @SerializedName("items")
    val items: PaginationItems
)

data class PaginationItems(
    @SerializedName("count")
    val count: Int,
    @SerializedName("total")
    val total: Int,
    @SerializedName("per_page")
    val perPage: Int
)

data class AnimeDto(
    @SerializedName("mal_id") val malId: Int,
    @SerializedName("title") val title: String,
    @SerializedName("title_english") val titleEnglish: String?,
    @SerializedName("title_japanese") val titleJapanese: String?,
    @SerializedName("episodes") val episodes: Int?,
    @SerializedName("score") val score: Double?,
    @SerializedName("scored_by") val scoredBy: Int?,
    @SerializedName("rank") val rank: Int?,  // Add this
    @SerializedName("popularity") val popularity: Int?,  // Add this
    @SerializedName("synopsis") val synopsis: String?,
    @SerializedName("background") val background: String?,
    @SerializedName("rating") val rating: String?,  // "PG-13", "R+", etc.
    @SerializedName("duration") val duration: String?,
    @SerializedName("status") val status: String?,
    @SerializedName("aired") val aired: AiredDto?,
    @SerializedName("images") val images: ImagesDto?,
    @SerializedName("trailer") val trailer: TrailerDto?,
    @SerializedName("genres") val genres: List<GenreDto>?,
    @SerializedName("studios") val studios: List<StudioDto>?,
    @SerializedName("producers") val producers: List<ProducerDto>?,
    @SerializedName("broadcast") val broadcast: BroadcastDto?
)

data class ImagesDto(
    @SerializedName("jpg") val jpg: ImageJpgDto?
)

data class ImageJpgDto(
    @SerializedName("image_url") val imageUrl: String?
)

data class JpgDto(
    @SerializedName("image_url")
    val imageUrl: String?,
    @SerializedName("small_image_url")
    val smallImageUrl: String?,
    @SerializedName("large_image_url")
    val largeImageUrl: String?
)

data class TrailerDto(
    @SerializedName("youtube_id")
    val youtubeId: String?,
    @SerializedName("url")
    val url: String?,
    @SerializedName("embed_url")
    val embedUrl: String?
)

data class AiredDto(
    @SerializedName("from") val from: String?,
    @SerializedName("to") val to: String?,
    @SerializedName("string") val string: String?
)

data class GenreDto(
    @SerializedName("mal_id")
    val malId: Int,
    @SerializedName("name")
    val name: String
)

data class StudioDto(
    @SerializedName("mal_id")
    val malId: Int,
    @SerializedName("name")
    val name: String
)

data class ProducerDto(
    @SerializedName("mal_id")
    val malId: Int,
    @SerializedName("name")
    val name: String
)

data class BroadcastDto(
    @SerializedName("day") val day: String?,
    @SerializedName("time") val time: String?,
    @SerializedName("timezone") val timezone: String?,
    @SerializedName("string") val string: String?
)