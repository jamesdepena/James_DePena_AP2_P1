package edu.ucne.james_depena_ap2_p1.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.ucne.james_depena_ap2_p1.domain.model.Amonestacion
import edu.ucne.james_depena_ap2_p1.domain.usecase.ObserveAmonestacionUseCase
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class ListAmonestacionViewModel @Inject constructor(
    private val observeAmonestacionUseCase: ObserveAmonestacionUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(ListAmonestacionUiState())
    val state: StateFlow<ListAmonestacionUiState> = _state.asStateFlow()

    init {
        onEvent(ListAmonestacionUiEvent.Load)
    }

    fun onEvent(event: ListAmonestacionUiEvent) {
        when (event) {
            is ListAmonestacionUiEvent.Load -> observeAmonestaciones()
            is ListAmonestacionUiEvent.Edit -> {
                _state.update { it.copy(navigateToEdit = event.id) }
            }
            is ListAmonestacionUiEvent.FiltroRazonChanged -> {
                _state.update { it.copy(filtroRazon = event.value) }
            }
            is ListAmonestacionUiEvent.FiltroNombreChanged -> {
                _state.update { it.copy(filtroNombre = event.value) }
            }
            is ListAmonestacionUiEvent.CreateNew -> {
                _state.update { it.copy(navigateToCreate = true) }
            }
        }
    }

    private fun observeAmonestaciones() {
        viewModelScope.launch {
            observeAmonestacionUseCase().collect { amonestaciones ->
                _state.update { it.copy(
                    amonestaciones = amonestaciones
                ) }
            }
        }
    }
}