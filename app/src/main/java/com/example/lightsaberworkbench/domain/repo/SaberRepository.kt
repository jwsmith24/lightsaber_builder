package com.example.lightsaberworkbench.domain.repo

import com.example.lightsaberworkbench.domain.model.LightSaber
import kotlinx.coroutines.flow.Flow

interface SaberRepository {

    fun getAllSabers(): Flow<List<LightSaber>>

    suspend fun saveLightsaber(saber: LightSaber)

    suspend fun clear()
}