package com.example.apptema3danielcazalilla.presentation.main

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.apptema3danielcazalilla.domain.usecase.LogoutUseCase
import com.example.apptema3danielcazalilla.domain.usecase.ObserveLoggedUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    observeLoggedUserUseCase: ObserveLoggedUserUseCase,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    val loggedUser: LiveData<String?> = observeLoggedUserUseCase()

    fun logout() {
        logoutUseCase()
    }
}
