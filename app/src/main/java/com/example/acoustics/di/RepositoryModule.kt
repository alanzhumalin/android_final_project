package com.example.acoustics.di

import com.example.acoustics.data.repository.AuthRepositoryImpl
import com.example.acoustics.data.repository.CityRepositoryImpl
import com.example.acoustics.data.repository.LocalRepositoryImpl
import com.example.acoustics.data.repository.ProductRepositoryImpl
import com.example.acoustics.data.repository.ProfileRepositoryImpl
import com.example.acoustics.data.repository.RequestRepositoryImpl
import com.example.acoustics.data.repository.UserRepositoryImpl
import com.example.acoustics.domain.repository.AuthRepository
import com.example.acoustics.domain.repository.CityRepository
import com.example.acoustics.domain.repository.LocalRepository
import com.example.acoustics.domain.repository.ProductRepository
import com.example.acoustics.domain.repository.ProfileRepository
import com.example.acoustics.domain.repository.RequestRepository
import com.example.acoustics.domain.repository.UserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindCityRepository(impl: CityRepositoryImpl): CityRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindUserRepository(
        impl: UserRepositoryImpl
    ): UserRepository

    @Binds
    @Singleton
    abstract fun bindLocalRepository(
        impl: LocalRepositoryImpl
    ): LocalRepository

    @Binds
    @Singleton
    abstract fun bindProductRepository(
        impl: ProductRepositoryImpl
    ): ProductRepository

    @Binds
    @Singleton
    abstract fun bindRequestRepository(
        impl: RequestRepositoryImpl
    ): RequestRepository

    @Binds
    @Singleton
    abstract fun bindProfileRepository(
        impl: ProfileRepositoryImpl
    ): ProfileRepository

}
