package edu.ucne.james_depena_ap2_p1.presentation.list

sealed interface ListAmonestacionUiEvent {
    data class Edit(val id: Int): ListAmonestacionUiEvent
    data class FiltroNombreChanged(val value: String) : ListAmonestacionUiEvent
    data class FiltroRazonChanged(val value: String) : ListAmonestacionUiEvent
    data object Load : ListAmonestacionUiEvent
    data object CreateNew : ListAmonestacionUiEvent

}