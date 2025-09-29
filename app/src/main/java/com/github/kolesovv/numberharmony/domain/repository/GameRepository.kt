package com.github.kolesovv.numberharmony.domain.repository

import com.github.kolesovv.numberharmony.domain.entity.GameSettings
import com.github.kolesovv.numberharmony.domain.entity.Level
import com.github.kolesovv.numberharmony.domain.entity.Question

interface GameRepository {

    fun generateQuestion(maxSumValue: Int, countOfOptions: Int): Question

    fun getGameSettings(level: Level): GameSettings
}