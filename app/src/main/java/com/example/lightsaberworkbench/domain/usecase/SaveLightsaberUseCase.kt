package com.example.lightsaberworkbench.domain.usecase

import com.example.lightsaberworkbench.domain.model.LightSaber
import com.example.lightsaberworkbench.domain.repo.SaberRepository

class SaveLightsaberUseCase (
    private val repo: SaberRepository
){
    suspend operator fun invoke(saber: LightSaber) {
        repo.saveLightsaber(saber)
    }
}