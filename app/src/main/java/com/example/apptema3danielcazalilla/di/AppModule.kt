package com.example.apptema3danielcazalilla.di

import com.example.apptema3danielcazalilla.data.repository.InMemoryAuthRepository
import com.example.apptema3danielcazalilla.data.repository.InMemoryCocheRepository
import com.example.apptema3danielcazalilla.domain.repository.AuthRepository
import com.example.apptema3danielcazalilla.domain.repository.CocheRepository
import com.example.apptema3danielcazalilla.domain.usecase.AddCocheUseCase
import com.example.apptema3danielcazalilla.domain.usecase.GetCochesUseCase
import com.example.apptema3danielcazalilla.domain.usecase.LoginUseCase
import com.example.apptema3danielcazalilla.domain.usecase.LogoutUseCase
import com.example.apptema3danielcazalilla.domain.usecase.ObserveLoggedUserUseCase
import com.example.apptema3danielcazalilla.domain.usecase.RemoveCocheUseCase
import com.example.apptema3danielcazalilla.domain.usecase.UpdateCocheUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAuthRepository(): AuthRepository = InMemoryAuthRepository()

    @Provides
    @Singleton
    fun provideCocheRepository(): CocheRepository = InMemoryCocheRepository()

    @Provides
    fun provideGetCochesUseCase(repository: CocheRepository): GetCochesUseCase {
        return GetCochesUseCase(repository)
    }

    @Provides
    fun provideAddCocheUseCase(repository: CocheRepository): AddCocheUseCase {
        return AddCocheUseCase(repository)
    }

    @Provides
    fun provideUpdateCocheUseCase(repository: CocheRepository): UpdateCocheUseCase {
        return UpdateCocheUseCase(repository)
    }

    @Provides
    fun provideRemoveCocheUseCase(repository: CocheRepository): RemoveCocheUseCase {
        return RemoveCocheUseCase(repository)
    }

    @Provides
    fun provideLoginUseCase(repository: AuthRepository): LoginUseCase {
        return LoginUseCase(repository)
    }

    @Provides
    fun provideLogoutUseCase(repository: AuthRepository): LogoutUseCase {
        return LogoutUseCase(repository)
    }

    @Provides
    fun provideObserveLoggedUserUseCase(repository: AuthRepository): ObserveLoggedUserUseCase {
        return ObserveLoggedUserUseCase(repository)
    }
}
