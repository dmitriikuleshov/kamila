package com.example.pixeleaters.core

sealed interface Async<out T> {
    data object Pending : Async<Nothing>
    data class Ready<T>(val value: T) : Async<T>
    data class Failed(val reason: String) : Async<Nothing>
    data object Empty : Async<Nothing>
}


