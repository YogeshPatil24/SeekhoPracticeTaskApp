package com.sampleprsctice.seekhopracticetaskapp.data.remote.dto

import com.sampleprsctice.seekhopracticetaskapp.data.local.entity.AnimeEntity
import com.sampleprsctice.seekhopracticetaskapp.domain.model.Aired
import com.sampleprsctice.seekhopracticetaskapp.domain.model.Anime
import com.sampleprsctice.seekhopracticetaskapp.domain.model.AnimeDetail
import com.sampleprsctice.seekhopracticetaskapp.domain.model.Broadcast
import com.sampleprsctice.seekhopracticetaskapp.domain.model.Genre
import com.sampleprsctice.seekhopracticetaskapp.domain.model.ImageJpg
import com.sampleprsctice.seekhopracticetaskapp.domain.model.Images
import com.sampleprsctice.seekhopracticetaskapp.domain.model.Producer
import com.sampleprsctice.seekhopracticetaskapp.domain.model.Studio
import com.sampleprsctice.seekhopracticetaskapp.domain.model.Trailer

//fun AnimeDto.toAnime(): Anime {
//    return Anime(
//        malId = this.malId,
//        title = this.title,
//        titleEnglish = this.titleEnglish,
//        titleJapanese = this.titleJapanese,
//        episodes = this.episodes,
//        score = this.score,
//        scoredBy = this.scoredBy,
//        rank = this.rank,
//        popularity = this.popularity,
//        synopsis = this.synopsis,
//        rating = this.rating,
//        images = Images(
//            jpg = ImageJpg(
//                imageUrl = this.images?.jpg?.imageUrl
//            )
//        )
//        // isFavorite and lastUpdated have default values
//    )
//}


fun AnimeDto.toAnimeDetail(): AnimeDetail {
    return AnimeDetail(
        malId = this.malId,
        title = this.title,
        titleEnglish = this.titleEnglish,
        titleJapanese = this.titleJapanese,
        episodes = this.episodes,
        score = this.score,
        scoredBy = this.scoredBy,
        synopsis = this.synopsis,
        background = this.background,
        rating = this.rating,  // This should now have value
        duration = this.duration,
        status = this.status,
        aired = Aired(
            from = this.aired?.from,
            to = this.aired?.to,
            string = this.aired?.string
        ),
        images = Images(
            jpg = ImageJpg(
                imageUrl = this.images?.jpg?.imageUrl
            )
        ),
        trailer = Trailer(
            embedUrl = this.trailer?.embedUrl
        ),
        genres = this.genres?.map { it.toGenre() } ?: emptyList(),
        studios = this.studios?.map { it.toStudio() } ?: emptyList(),
        producers = this.producers?.map { it.toProducer() } ?: emptyList(),
        broadcast = this.broadcast?.toBroadcast()
    )
}

fun AnimeDto.toAnimeEntity(): AnimeEntity {
    return AnimeEntity(
        malId = this.malId,
        title = this.title,
        titleEnglish = this.titleEnglish,
        titleJapanese = this.titleJapanese,
        imageUrl = this.images?.jpg?.imageUrl,
        episodes = this.episodes,
        score = this.score,
        scoredBy = this.scoredBy,
        rank = this.rank,
        popularity = this.popularity,
        synopsis = this.synopsis,
        rating = this.rating,
        lastUpdated = System.currentTimeMillis()
    )
}

fun GenreDto.toGenre(): Genre {
    return Genre(
        malId = this.malId,
        name = this.name
    )
}

fun StudioDto.toStudio(): Studio {
    return Studio(
        malId = this.malId,
        name = this.name
    )
}

fun ProducerDto.toProducer(): Producer {
    return Producer(
        malId = this.malId,
        name = this.name
    )
}

fun BroadcastDto.toBroadcast(): Broadcast {
    return Broadcast(
        day = this.day,
        time = this.time,
        timezone = this.timezone,
        string = this.string
    )
}

fun AnimeEntity.toAnime(): Anime {
    return Anime(
        malId = this.malId,
        title = this.title,
        titleEnglish = this.titleEnglish,
        titleJapanese = this.titleJapanese,
        episodes = this.episodes,
        score = this.score,
        scoredBy = this.scoredBy,
        rank = this.rank,
        popularity = this.popularity,
        synopsis = this.synopsis,
        rating = this.rating,
        images = Images(
            jpg = ImageJpg(
                imageUrl = this.imageUrl
            )
        )
        // isFavorite and lastUpdated have default values
    )
}

fun AnimeDetail.toBasicAnime(): Anime {
    return Anime(
        malId = this.malId,
        title = this.title.toString()   ,
        titleEnglish = this.titleEnglish,
        titleJapanese = this.titleJapanese,
        episodes = this.episodes,
        score = this.score,
        scoredBy = this.scoredBy, // Added
        rank = null, // Not in AnimeDetail
        popularity = null, // Not in AnimeDetail
        synopsis = this.synopsis,
        rating = this.rating, // Added
        images = this.images, // Added
    )
}

fun Anime.toAnimeEntity(): AnimeEntity {
    return AnimeEntity(
        malId = this.malId,
        title = this.title,
        titleEnglish = this.titleEnglish,
        titleJapanese = this.titleJapanese,
        imageUrl = this.imageUrl,
        episodes = this.episodes,
        score = this.score,
        scoredBy = this.scoredBy,
        rank = this.rank,
        popularity = this.popularity,
        synopsis = this.synopsis,
        rating = this.rating,
        lastUpdated = this.lastUpdated
    )
}