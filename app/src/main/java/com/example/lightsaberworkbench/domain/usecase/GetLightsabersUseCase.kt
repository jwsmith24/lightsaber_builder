package com.example.lightsaberworkbench.domain.usecase

import com.example.lightsaberworkbench.domain.repo.SaberRepository

class GetLightsabersUseCase(
    private val repo: SaberRepository
) {
    operator fun invoke() = repo.getAllSabers()
}