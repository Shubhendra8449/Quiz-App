package com.quiz.quizzy.di

import android.content.Context
import com.google.gson.Gson
import com.quiz.quizzy.data.remote.api.QuizApi
import com.quiz.quizzy.data.remote.utils.HandleResponse
import com.quiz.quizzy.data.repository.QuizLocalRepositoryImpl
import com.quiz.quizzy.data.repository.QuizRemoteRepositoryImpl
import com.quiz.quizzy.domain.repository.QuizLocalRepository
import com.quiz.quizzy.domain.repository.QuizRemoteRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.qualifiers.ApplicationContext

@Module
@InstallIn(ViewModelComponent::class)
object QuizModule {

    @Provides
    fun providesQuizRemoteRepository(
        backendApiService: QuizApi,
       handler: HandleResponse
    ): QuizRemoteRepository = QuizRemoteRepositoryImpl(backendApiService,handler)

    @Provides
    fun provideQuizLocalRepository(
        @ApplicationContext context: Context,
        gson: Gson
    ): QuizLocalRepository = QuizLocalRepositoryImpl(context, gson)

}