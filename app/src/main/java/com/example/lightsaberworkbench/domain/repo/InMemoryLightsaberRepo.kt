package com.example.lightsaberworkbench.domain.repo

import com.example.lightsaberworkbench.domain.model.LightSaber
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class InMemoryLightsaberRepo: SaberRepository {
    private val sabers = MutableStateFlow<List<LightSaber>>(emptyList())

    override fun getAllSabers(): Flow<List<LightSaber>> {
        return sabers.asStateFlow()
    }

    override suspend fun saveLightsaber(saber: LightSaber) {
        sabers.value += saber
    }

    override suspend fun clear() {
        sabers.value = emptyList()
    }
}