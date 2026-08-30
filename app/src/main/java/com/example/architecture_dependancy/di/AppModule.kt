package com.example.architecture_dependancy.di

import android.content.Context
import androidx.room.Room
import com.example.architecture_dependancy.data.local.AppDatabase
import com.example.architecture_dependancy.data.local.UserDao
import com.example.architecture_dependancy.data.remote.ApiClient
import com.example.architecture_dependancy.data.remote.ApiService
import com.example.architecture_dependancy.data.repository.UserRepositoryImpl
import com.example.architecture_dependancy.domain.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideApiService(): ApiService {
        return ApiClient.create()
    }

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "app_database"
        ).build()
    }

    @Provides
    fun provideUserDao(database: AppDatabase): UserDao {
        return database.userDao()
    }

    @Provides
    @Singleton
    fun provideUserRepository(
        apiService: ApiService,
        userDao: UserDao
    ): UserRepository {
        return UserRepositoryImpl(apiService, userDao)
    }
}
