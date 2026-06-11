package edu.ucne.james_depena_ap2_p1.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import edu.ucne.james_depena_ap2_p1.data.db.AmonestacionDatabase
import edu.ucne.james_depena_ap2_p1.data.local.dao.AmonestacionDao
import edu.ucne.james_depena_ap2_p1.data.repository.AmonestacionRepositoryImpl
import edu.ucne.james_depena_ap2_p1.domain.repository.AmonestacionRepository
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAmonestacionDatabase(@ApplicationContext appContext: Context) =
        Room.databaseBuilder(
            appContext,
            AmonestacionDatabase::class.java,
            "amonestacion_database"
        ).fallbackToDestructiveMigration()
            .build()

    @Provides
    @Singleton
    fun provideAmonestacionDao(amonestacionDatabase: AmonestacionDatabase): AmonestacionDao {
        return amonestacionDatabase.amonestacionDao()
    }

    @Provides
    @Singleton
    fun provideAmonestacionRepositoryImpl(amonestacionDao: AmonestacionDao): AmonestacionRepositoryImpl {
        return AmonestacionRepositoryImpl(amonestacionDao)
    }

    @Provides
    @Singleton
    fun provideAmonestacionRepository(impl: AmonestacionRepositoryImpl): AmonestacionRepository {
        return impl
    }
}