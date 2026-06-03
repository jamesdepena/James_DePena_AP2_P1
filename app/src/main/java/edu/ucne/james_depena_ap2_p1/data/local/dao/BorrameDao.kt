package edu.ucne.james_depena_ap2_p1.data.local.dao

import androidx.room.Dao
import androidx.room.Upsert
import edu.ucne.james_depena_ap2_p1.data.local.entity.BorrameEntity

@Dao
interface BorrameDao {

    @Upsert
    suspend fun upsert(borrameEntity: BorrameEntity)
}