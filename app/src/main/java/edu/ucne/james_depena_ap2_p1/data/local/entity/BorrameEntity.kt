package edu.ucne.james_depena_ap2_p1.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class BorrameEntity(
    @PrimaryKey(autoGenerate = true)
    val borrameId: Int = 0
)