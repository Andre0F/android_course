package com.example.habits30days.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class HabitDay(
    val day: Int,
    @StringRes val titleRes: Int,
    @StringRes val descriptionRes: Int,
    @DrawableRes val imageRes: Int
)
