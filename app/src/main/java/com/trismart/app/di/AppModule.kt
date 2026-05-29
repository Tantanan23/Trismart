package com.trismart.app.di

import android.content.Context
import androidx.room.Room
import com.trismart.app.BuildConfig
import com.trismart.app.data.repository.*
import com.trismart.app.network.TrismartApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                // FIX: Only log body in debug builds; never expose tokens/messages in release
                level = if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY
                        else HttpLoggingInterceptor.Level.NONE
            })
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.trismart.app/v1/") // Replace with your backend URL
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): TrismartApiService {
        return retrofit.create(TrismartApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): TrismartDatabase {
        return Room.databaseBuilder(
            context,
            TrismartDatabase::class.java,
            "trismart_db"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    fun provideUserDao(database: TrismartDatabase): UserDao = database.userDao()

    @Provides
    fun provideMessageDao(database: TrismartDatabase): MessageDao = database.messageDao()

    @Provides
    fun provideChatDao(database: TrismartDatabase): ChatDao = database.chatDao()

    @Provides
    fun provideCommunityDao(database: TrismartDatabase): CommunityDao = database.communityDao()

    @Provides
    fun provideNotificationDao(database: TrismartDatabase): NotificationDao = database.notificationDao()
}
