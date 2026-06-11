package edu.ucne.james_depena_ap2_p1.domain.repository

import edu.ucne.james_depena_ap2_p1.domain.model.Amonestacion
import kotlinx.coroutines.flow.Flow

interface AmonestacionRepository {
    fun observeAmonestaciones(): Flow<List<Amonestacion>>
    suspend fun getById(id: Int): Amonestacion?
    suspend fun upsert(amonestacion: Amonestacion)
    suspend fun delete(id: Int)
}