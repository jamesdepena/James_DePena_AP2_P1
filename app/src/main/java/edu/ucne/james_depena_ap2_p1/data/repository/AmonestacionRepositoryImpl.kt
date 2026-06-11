package edu.ucne.james_depena_ap2_p1.data.repository

import edu.ucne.james_depena_ap2_p1.data.local.dao.AmonestacionDao
import edu.ucne.james_depena_ap2_p1.data.mapper.toDomain
import edu.ucne.james_depena_ap2_p1.data.mapper.toEntity
import edu.ucne.james_depena_ap2_p1.domain.model.Amonestacion
import edu.ucne.james_depena_ap2_p1.domain.repository.AmonestacionRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AmonestacionRepositoryImpl @Inject constructor(
    private val amonestacionDao: AmonestacionDao
) : AmonestacionRepository {

    override fun observeAmonestaciones(): Flow<List<Amonestacion>> {
        return amonestacionDao.observeAll().map { entities -> entities.map { it.toDomain() } }
    }

    override suspend fun getById(id: Int): Amonestacion? {
        return amonestacionDao.getById(id)?.toDomain()
    }

    override suspend fun upsert(amonestacion: Amonestacion) {
        val entity = amonestacion.toEntity()
        amonestacionDao.upsert(entity)
    }

    override suspend fun delete(id: Int) {
        amonestacionDao.delete(id)
    }
}