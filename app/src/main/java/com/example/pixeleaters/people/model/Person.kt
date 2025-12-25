package com.example.pixeleaters.people.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Person(
    val uid: Int,
    val displayName: String,
    val labels: List<String>
) : Parcelable


