package edu.ucne.james_depena_ap2_p1.domain.usecase

import edu.ucne.james_depena_ap2_p1.domain.model.Amonestacion
import edu.ucne.james_depena_ap2_p1.domain.repository.AmonestacionRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class ObserveAmonestacionUseCase @Inject constructor(
    private val repository: AmonestacionRepository
) {
    operator fun invoke(): Flow<List<Amonestacion>> {
        return repository.observeAmonestaciones()
    }
}