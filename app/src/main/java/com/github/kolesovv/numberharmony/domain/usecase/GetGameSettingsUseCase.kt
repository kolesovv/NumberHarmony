package com.github.kolesovv.numberharmony.domain.usecase

import com.github.kolesovv.numberharmony.domain.entity.GameSettings
import com.github.kolesovv.numberharmony.domain.entity.Level
import com.github.kolesovv.numberharmony.domain.repository.GameRepository

class GetGameSettingsUseCase(private val repository: GameRepository) {

    operator fun invoke(level: Level): GameSettings {
        return repository.getGameSettings(level)
    }
}
