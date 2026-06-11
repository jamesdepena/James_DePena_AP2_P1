package edu.ucne.james_depena_ap2_p1.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import edu.ucne.james_depena_ap2_p1.data.local.entity.AmonestacionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AmonestacionDao {
    @Query("SELECT * FROM amonestaciones ORDER BY amonestacionId DESC")
    fun observeAll(): Flow<List<AmonestacionEntity>>

    @Query("SELECT * FROM amonestaciones WHERE amonestacionId = :id")
    suspend fun getById(id: Int): AmonestacionEntity?

    @Upsert
    suspend fun upsert(amonestacionEntity: AmonestacionEntity)

    @Query("DELETE FROM amonestaciones WHERE amonestacionId = :id")
    suspend fun delete(id: Int)
}