package com.devanand.newsapp.di.repo

import com.devanand.newsapp.BuildConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object ApiKeyModule {
    @Provides
    fun provideApiKey(): String = BuildConfig.NEWS_API_KEY // set in build.gradle
}
