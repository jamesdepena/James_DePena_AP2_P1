package edu.ucne.james_depena_ap2_p1.domain.usecase

import edu.ucne.james_depena_ap2_p1.domain.repository.AmonestacionRepository
import jakarta.inject.Inject

class DeleteAmonestacionUseCase @Inject constructor(
    private val repository: AmonestacionRepository
) {
    suspend operator fun invoke(id: Int) {
        repository.delete(id)
    }
}