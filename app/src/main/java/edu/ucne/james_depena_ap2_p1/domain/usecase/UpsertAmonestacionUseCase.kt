package edu.ucne.james_depena_ap2_p1.domain.usecase

import edu.ucne.james_depena_ap2_p1.domain.model.Amonestacion
import edu.ucne.james_depena_ap2_p1.domain.repository.AmonestacionRepository
import jakarta.inject.Inject

class UpsertAmonestacionUseCase @Inject constructor(
    private val repository: AmonestacionRepository,
    private val amonestacionValidations: AmonestacionValidations
) {
    suspend operator fun invoke(amonestacion: Amonestacion): Result<Unit> {
        try {
            val nombresValidation = amonestacionValidations.validateNombres(amonestacion.nombres)
            val razonValidation = amonestacionValidations.validateRazon(amonestacion.razon)
            val montoValidation = amonestacionValidations.validateMonto(amonestacion.monto)

            if (!nombresValidation.isValid || !razonValidation.isValid || !montoValidation.isValid) {
                val errorMsg = nombresValidation.errorMsg ?: razonValidation.errorMsg ?: montoValidation.errorMsg ?: "Error de validación"
                return Result.failure(IllegalArgumentException(errorMsg))
            } else {
                repository.upsert(amonestacion)
                return Result.success(Unit)
            }
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }
}