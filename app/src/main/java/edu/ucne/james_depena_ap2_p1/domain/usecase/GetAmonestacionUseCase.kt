package edu.ucne.james_depena_ap2_p1.domain.usecase

import edu.ucne.james_depena_ap2_p1.domain.model.Amonestacion
import edu.ucne.james_depena_ap2_p1.domain.repository.AmonestacionRepository
import jakarta.inject.Inject

class GetAmonestacionUseCase @Inject constructor(
    private val repository: AmonestacionRepository
) {
    suspend operator fun invoke(id: Int): Amonestacion? {
        return repository.getById(id)
    }
}