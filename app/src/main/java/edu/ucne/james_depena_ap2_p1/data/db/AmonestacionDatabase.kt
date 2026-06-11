package edu.ucne.james_depena_ap2_p1.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import edu.ucne.james_depena_ap2_p1.data.local.dao.AmonestacionDao
import edu.ucne.james_depena_ap2_p1.data.local.entity.AmonestacionEntity

@Database(entities = [AmonestacionEntity::class], version = 1, exportSchema = false)
abstract class AmonestacionDatabase : RoomDatabase() {
    abstract fun amonestacionDao(): AmonestacionDao

}