package com.ranjan.myportfolio.di

import com.ranjan.myportfolio.data.repository.ArticlesRepository
import com.ranjan.myportfolio.data.repository.PortfolioRepositoryImpl
import com.ranjan.myportfolio.data.source.ArticlesRemoteDataSource
import com.ranjan.myportfolio.data.source.PortfolioLocalDataSource
import com.ranjan.myportfolio.domain.navigation.NavigationManager
import com.ranjan.myportfolio.domain.platform.PlatformActions
import com.ranjan.myportfolio.domain.repository.PortfolioRepository
import com.ranjan.myportfolio.domain.usecase.GetArticlesUseCase
import com.ranjan.myportfolio.domain.usecase.GetPortfolioOverviewUseCase
import com.ranjan.myportfolio.domain.usecase.GetResumeDocumentUseCase
import com.ranjan.myportfolio.navigation.BrowserNavigationManager
import com.ranjan.myportfolio.platform.BrowserPlatformActions
import com.ranjan.myportfolio.presentation.ui.PortfolioViewModel
import io.ktor.client.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val dataModule = module {
    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }
        }
    }
    singleOf(::PortfolioLocalDataSource)
    singleOf(::ArticlesRepository) bind ArticlesRemoteDataSource::class
    singleOf(::PortfolioRepositoryImpl) bind PortfolioRepository::class
}

val domainModule = module {
    factoryOf(::GetPortfolioOverviewUseCase)
    factoryOf(::GetArticlesUseCase)
    factoryOf(::GetResumeDocumentUseCase)
}

val presentationModule = module {
    singleOf(::BrowserNavigationManager) bind NavigationManager::class
    singleOf(::BrowserPlatformActions) bind PlatformActions::class
    viewModelOf(::PortfolioViewModel)
}

val appModule = listOf(
    dataModule,
    domainModule,
    presentationModule
)
