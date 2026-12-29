package com.example.artspace.data

import com.example.artspace.R
import com.example.artspace.model.Artwork

object ArtworkSource {

    val artworks = listOf(
        Artwork(R.drawable.art_sunrise, R.string.artwork1_title, R.string.artwork1_artist, 2021),
        Artwork(R.drawable.art_city, R.string.artwork2_title, R.string.artwork2_artist, 2019),
        Artwork(R.drawable.art_field, R.string.artwork3_title, R.string.artwork3_artist, 2023),
        Artwork(R.drawable.art_waves, R.string.artwork4_title, R.string.artwork4_artist, 2018)
    )
}
