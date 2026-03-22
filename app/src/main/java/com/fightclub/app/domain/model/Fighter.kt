package com.fightclub.app.domain.model

data class Fighter(
    val id: String,
    val name: String,
    val height: Int,
    val weight: Int,
    val strength: Int = 5,
    val speed: Int = 5,
    val endurance: Int = 5,
    val technique: Int = 5,
    val wins: Int = 0,
    val losses: Int = 0
)