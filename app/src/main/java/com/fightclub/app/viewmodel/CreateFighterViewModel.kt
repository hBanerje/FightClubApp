package com.fightclub.app.viewmodel

import androidx.lifecycle.ViewModel
import com.fightclub.app.domain.model.Fighter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.UUID

data class CreateFighterState(
    val name: String = "",
    val height: String = "",
    val weight: String = "",
    val isValid: Boolean = false
)

class CreateFighterViewModel : ViewModel() {
    private val _state = MutableStateFlow(CreateFighterState())
    val state: StateFlow<CreateFighterState> = _state

    fun updateName(name: String){
        _state.value = _state.value.copy(
            name = name,
            isValid = validate(name, _state.value.height, _state.value.weight)
        )
    }

    fun updateHeight(height: String){
        _state.value = _state.value.copy(
            height = height,
            isValid = validate(_state.value.name, _state.value.height, _state.value.weight)
        )
    }

    fun updateWeight(weight: String){
        _state.value = _state.value.copy(
            weight = weight,
            isValid = validate(_state.value.name, _state.value.height, _state.value.weight)
        )
    }

    private fun validate(name: String, height: String, weight: String): Boolean {
        return name.isNotBlank() && height.toIntOrNull() != null && weight.toIntOrNull() != null
    }

    fun createFighter(): Fighter {
        val current = _state.value

        return Fighter(
            id = UUID.randomUUID().toString(),
            name = current.name,
            height = current.height.toInt(),
            weight = current.height.toInt()
        )
    }
}