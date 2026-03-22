package com.fightclub.app.viewmodel

import androidx.lifecycle.ViewModel
import com.fightclub.app.domain.model.Fighter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.UUID

class SwipeViewModel: ViewModel() {
    private val _fighters = MutableStateFlow(sampleFighters())
    val fighters: StateFlow<List<Fighter>> = _fighters

    fun removeTopFighter() {
        val current = _fighters.value.toMutableList()
        if(current.isNotEmpty()) {
            current.removeAt(0)
        }
        _fighters.value = current
    }

    companion object {
        private fun sampleFighters(): List<Fighter> {
            return listOf(
                Fighter(UUID.randomUUID().toString(), "Alex", 180, 75),
                Fighter(UUID.randomUUID().toString(), "Marcus", 175, 70),
                Fighter(UUID.randomUUID().toString(), "Ivan", 190, 90),
                Fighter(UUID.randomUUID().toString(), "Lee", 168, 65),
            )
        }
    }
}