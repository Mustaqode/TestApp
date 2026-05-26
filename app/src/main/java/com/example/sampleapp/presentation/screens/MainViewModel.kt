package com.example.sampleapp.presentation.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sampleapp.domain.models.UserInfo
import com.example.sampleapp.domain.usecases.GetUsersUseCase
import com.example.sampleapp.presentation.state.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MainViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<UserInfo>>>(UiState.Loading)

    val uiState : StateFlow<UiState<List<UserInfo>>> = _uiState

    init {
        getUsers()
    }

    fun getUsers() {
        viewModelScope.launch {
            try {
                val users = getUsersUseCase.get()
                _uiState.update {
                    UiState.Success(users)
                }
            } catch (e: Exception) {
                _uiState.update {
                    UiState.Error(
                        "Some error occurred : ${e.message}"
                    )
                }
            }
         }
    }


}