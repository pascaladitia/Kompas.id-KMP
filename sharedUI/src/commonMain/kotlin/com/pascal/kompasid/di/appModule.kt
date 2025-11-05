package com.pascal.kompasid.di

import androidx.room.RoomDatabase
import com.pascal.kompasid.data.local.database.AppDatabase
import com.pascal.kompasid.data.local.database.getRoomDatabase
import com.pascal.kompasid.data.local.repository.LocalRepository
import com.pascal.kompasid.data.local.repository.LocalRepositoryImpl
import com.pascal.kompasid.data.remote.api.KtorClientApi
import com.pascal.kompasid.data.repository.NewsRepository
import com.pascal.kompasid.data.repository.NewsRepositoryImpl
import com.pascal.kompasid.domain.usecase.local.LocalUseCase
import com.pascal.kompasid.domain.usecase.local.LocalUseCaseImpl
import com.pascal.kompasid.domain.usecase.news.NewsUseCase
import com.pascal.kompasid.domain.usecase.news.NewsUseCaseImpl
import com.pascal.kompasid.getDatabaseBuilder
import com.pascal.kompasid.ui.screen.bookmark.BookmarkViewModel
import com.pascal.kompasid.ui.screen.detail.DetailViewModel
import com.pascal.kompasid.ui.screen.favorite.FavoriteViewModel
import com.pascal.kompasid.ui.screen.home.HomeViewModel
import com.pascal.kompasid.ui.screen.profile.ProfileViewModel
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val appModule = module {
    // Database
    single<RoomDatabase.Builder<AppDatabase>> { getDatabaseBuilder() }
    single<AppDatabase> { getRoomDatabase(get()) }

    // Data source
    singleOf(::LocalRepositoryImpl) { bind<LocalRepository>() }

    // API client
    singleOf(::KtorClientApi)

    // Repository
    singleOf(::NewsRepositoryImpl) { bind<NewsRepository>() }

    // UseCases
    singleOf(::LocalUseCaseImpl) { bind<LocalUseCase>() }
    singleOf(::NewsUseCaseImpl) { bind<NewsUseCase>() }

    // ViewModels
    singleOf(::HomeViewModel)
    singleOf(::FavoriteViewModel)
    singleOf(::ProfileViewModel)
    singleOf(::DetailViewModel)
    singleOf(::BookmarkViewModel)
}