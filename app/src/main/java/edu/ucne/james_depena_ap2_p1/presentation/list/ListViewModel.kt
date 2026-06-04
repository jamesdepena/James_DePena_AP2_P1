package edu.ucne.james_depena_ap2_p1.presentation.list

import androidx.lifecycle.ViewModel
import edu.ucne.james_depena_ap2_p1.domain.model.Borrame
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ListEntityViewModel @Inject constructor(

) : ViewModel() {
    private val _state = MutableStateFlow(ListEntityUiState(isLoading = true))
    val state: StateFlow<ListEntityUiState> = _state.asStateFlow()
}

data class ListEntityUiState(
    val isLoading: Boolean = false,
    val entities: List<Borrame> = emptyList(),
    val navigateToCrear: Boolean = false
)