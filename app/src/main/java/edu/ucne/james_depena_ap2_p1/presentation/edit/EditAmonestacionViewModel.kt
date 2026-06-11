package edu.ucne.james_depena_ap2_p1.presentation.edit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.ucne.james_depena_ap2_p1.domain.model.Amonestacion
import edu.ucne.james_depena_ap2_p1.domain.usecase.AmonestacionValidations
import edu.ucne.james_depena_ap2_p1.domain.usecase.DeleteAmonestacionUseCase
import edu.ucne.james_depena_ap2_p1.domain.usecase.GetAmonestacionUseCase
import edu.ucne.james_depena_ap2_p1.domain.usecase.UpsertAmonestacionUseCase
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class EditAmonestacionViewModel @Inject constructor(
    private val amonestacionValidations: AmonestacionValidations,
    private val getAmonestacionUseCase: GetAmonestacionUseCase,
    private val upsertAmonestacionUseCase: UpsertAmonestacionUseCase,
    private val deleteAmonestacionUseCase: DeleteAmonestacionUseCase


) : ViewModel() {
    private val _state = MutableStateFlow(EditAmonestacionUiState())
    val state: StateFlow<EditAmonestacionUiState> = _state.asStateFlow()

    private fun validateNombres(nombres: String) {
        viewModelScope.launch {
            _state.update { it.copy(nombresError = amonestacionValidations.validateNombres(nombres).errorMsg) }
        }
    }

    private fun validateRazon(razon: String) {
        viewModelScope.launch {
            _state.update { it.copy(razonError = amonestacionValidations.validateRazon(razon).errorMsg) }
        }
    }

    private fun validateMonto(monto: Double) {
        viewModelScope.launch {
            _state.update { it.copy(montoError = amonestacionValidations.validateMonto(monto).errorMsg) }
        }
    }

    fun onEvent(event: EditAmonestacionUiEvent) {
        when (event) {
            is EditAmonestacionUiEvent.Load -> onLoad(event.id)
            is EditAmonestacionUiEvent.NombresChanged -> {
                _state.update { it.copy(nombres = event.value, nombresError = null) }
                validateNombres(event.value)
            }
            is EditAmonestacionUiEvent.RazonChanged -> {
                _state.update { it.copy(razon = event.value, razonError = null) }
                validateRazon(event.value)
            }
            is EditAmonestacionUiEvent.MontoChanged -> {
                _state.update { it.copy(monto = event.value, montoError = null) }
                validateMonto(event.value.toDoubleOrNull() ?: 0.0)
            }
            is EditAmonestacionUiEvent.Save -> onSave()
            is EditAmonestacionUiEvent.Delete -> onDelete()
        }
    }

    private fun onLoad(id: Int?) {
        if (id == 0 || id == null) {
            _state.update { it.copy(isNew = true, amonestacionId = null) }
            return
        }

        viewModelScope.launch {
            val amonestacion = getAmonestacionUseCase(id)
            amonestacion?.let { item ->
                _state.update { it.copy(
                    isNew = false,
                    amonestacionId = item.amonestacionId,
                    nombres = item.nombres,
                    razon = item.razon,
                    monto = item.monto.toString()
                ) }
            }
        }
    }

    private fun onSave() {
        val nombresValidation = amonestacionValidations.validateNombres(_state.value.nombres)
        val razonValidation = amonestacionValidations.validateRazon(_state.value.razon)
        val montoValidation = amonestacionValidations.validateMonto(_state.value.monto.toDoubleOrNull() ?: 0.0)

        if (!nombresValidation.isValid || !razonValidation.isValid || !montoValidation.isValid) {
            _state.update { it.copy(
                nombresError = nombresValidation.errorMsg,
                razonError = razonValidation.errorMsg,
                montoError = montoValidation.errorMsg
            ) }
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isSaving = true) }
            try {
                val amonestacion = Amonestacion(
                    amonestacionId = _state.value.amonestacionId ?: 0,
                    nombres = _state.value.nombres,
                    razon = _state.value.razon,
                    monto = _state.value.monto.toDoubleOrNull() ?: 0.0
                )
                upsertAmonestacionUseCase(amonestacion)
                _state.update { it.copy(isSaving = false, saved = true) }
            } catch (e: Exception) {
                _state.update { it.copy(isSaving = false, nombresError = e.message) }
            }
        }
    }

    private fun onDelete() {
        val id = _state.value.amonestacionId ?: return
        viewModelScope.launch {
            _state.update { it.copy(isDeleting = true) }
            try {
                deleteAmonestacionUseCase(id)
                _state.update { it.copy(isDeleting = false, deleted = true) }
            } catch (e: Exception) {
                _state.update { it.copy(isDeleting = false, nombresError = e.message) }
            }
        }
    }
}