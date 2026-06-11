package edu.ucne.james_depena_ap2_p1.domain.usecase

import jakarta.inject.Inject

data class ValidationResult(
    val isValid: Boolean = false,
    val errorMsg: String? = null
)

class AmonestacionValidations @Inject constructor(

) {
    fun validateNombres(nombres: String): ValidationResult {
        if (nombres.isBlank()) {
            return ValidationResult(false, "El nombre no puede estar vacío.")
        }

        return ValidationResult(true)
    }

    fun validateRazon(razon: String): ValidationResult {
        if (razon.isBlank()) {
            return ValidationResult(false, "La razón no puede estar vacía.")
        }

        return ValidationResult(true)
    }

    fun validateMonto(monto: Double): ValidationResult {
        if (monto <= 0.0) {
            return ValidationResult(false, "El monto debe ser mayor que 0.0.")
        }

        return ValidationResult(true)
    }
}