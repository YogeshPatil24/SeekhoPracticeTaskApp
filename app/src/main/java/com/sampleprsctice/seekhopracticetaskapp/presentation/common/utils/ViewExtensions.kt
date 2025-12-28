package com.sampleprsctice.seekhopracticetaskapp.presentation.common.utils

import android.view.View
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions

fun Fragment.showToast(message: String, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(requireContext(), message, duration).show()
}

fun ImageView.loadImage(url: String?, placeholderRes: Int = android.R.drawable.ic_menu_gallery) {
    Glide.with(context)
        .load(url)
        .placeholder(placeholderRes)
        .error(placeholderRes)
        .transition(DrawableTransitionOptions.withCrossFade())
        .into(this)
}