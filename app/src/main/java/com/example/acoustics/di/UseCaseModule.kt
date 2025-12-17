package com.example.acoustics.di

import com.example.acoustics.domain.repository.AuthRepository
import com.example.acoustics.domain.repository.LocalRepository
import com.example.acoustics.domain.repository.ProductRepository
import com.example.acoustics.domain.repository.RequestRepository
import com.example.acoustics.domain.repository.UserRepository
import com.example.acoustics.domain.usecase.auth.LoginUseCase
import com.example.acoustics.domain.usecase.auth.LogoutUseCase
import com.example.acoustics.domain.usecase.auth.RefreshTokenUseCase
import com.example.acoustics.domain.usecase.auth.RegisterUseCase
import com.example.acoustics.domain.usecase.local.AddToFavoritesUseCase
import com.example.acoustics.domain.usecase.local.GetFavoritesUseCase
import com.example.acoustics.domain.usecase.local.IsLoggedInUseCase
import com.example.acoustics.domain.usecase.local.RemoveFromFavoritesUseCase
import com.example.acoustics.domain.usecase.product.SearchProductsUseCase
import com.example.acoustics.domain.usecase.request.GetMyRequestsUseCase
import com.example.acoustics.domain.usecase.user.GetMyProfileUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides fun provideLoginUseCase(repo: AuthRepository) = LoginUseCase(repo)
    @Provides fun provideRegisterUseCase(repo: AuthRepository) = RegisterUseCase(repo)
    @Provides fun provideRefreshTokenUseCase(repo: AuthRepository) = RefreshTokenUseCase(repo)
    @Provides fun provideLogoutUseCase(repo: AuthRepository) = LogoutUseCase(repo)

    @Provides fun provideGetMyProfileUseCase(repo: UserRepository) =
        GetMyProfileUseCase(repo)

    @Provides fun provideIsLoggedInUseCase(repo: LocalRepository) =
        IsLoggedInUseCase(repo)

    @Provides
    fun provideGetMyRequestsUseCase(repo: RequestRepository) =
        GetMyRequestsUseCase(repo)

    @Provides fun provideAddToFavoritesUseCase(repo: LocalRepository) =
        AddToFavoritesUseCase(repo)

    @Provides fun provideRemoveFromFavoritesUseCase(repo: LocalRepository) =
        RemoveFromFavoritesUseCase(repo)

    @Provides fun provideGetFavoritesUseCase(repo: LocalRepository) =
        GetFavoritesUseCase(repo)


    @Provides
    fun provideSearchProductsUseCase(repo: ProductRepository) =
        SearchProductsUseCase(repo)

}
