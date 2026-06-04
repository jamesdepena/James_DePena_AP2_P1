package edu.ucne.james_depena_ap2_p1.presentation.navigation

import kotlinx.serialization.Serializable

sealed class Screen {
    @Serializable
    data object BorrameList : Screen()
    @Serializable
    data class BorrameForm(val borrameId: Int) : Screen()
}