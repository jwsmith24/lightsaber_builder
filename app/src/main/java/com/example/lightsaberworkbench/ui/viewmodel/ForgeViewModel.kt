package com.example.lightsaberworkbench.ui.viewmodel

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lightsaberworkbench.domain.model.CrystalColor
import com.example.lightsaberworkbench.domain.model.EmitterMod
import com.example.lightsaberworkbench.domain.model.HiltStyle
import com.example.lightsaberworkbench.domain.model.LightSaber
import com.example.lightsaberworkbench.domain.model.SaberParts
import com.example.lightsaberworkbench.domain.repo.InMemoryLightsaberRepo
import com.example.lightsaberworkbench.domain.usecase.AssembleLightSaberUseCase
import com.example.lightsaberworkbench.domain.usecase.GetLightsabersUseCase
import com.example.lightsaberworkbench.domain.usecase.SaveLightsaberUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ForgeUiState(
    val parts: SaberParts = SaberParts(),
    val assembledLightSaber: LightSaber? = null,
    val errorMessage: String? = null
)

class ForgeViewModel(
    private val assembleLightSaber: AssembleLightSaberUseCase = AssembleLightSaberUseCase()
) : ViewModel() {
    private val _uiState = MutableStateFlow(ForgeUiState())
    val uiState: StateFlow<ForgeUiState> = _uiState
    private val repository = InMemoryLightsaberRepo()
    private val saveLightsaber = SaveLightsaberUseCase(repository)
    private val getLightsabers = GetLightsabersUseCase(repository)

    val savedLightsabers = getLightsabers()

    fun onCrystalSelected(color: CrystalColor) {
        _uiState.update {
            it.copy(parts = it.parts.copy(crystalColor = color), errorMessage = null)
        }
    }

    fun onHiltSelected(style: HiltStyle) {
        _uiState.update {
            it.copy(parts = it.parts.copy(hiltStyle = style), errorMessage = null)
        }
    }

    fun onEmitterSelected(mod: EmitterMod) {
        _uiState.update {
            it.copy(parts = it.parts.copy(emitterMod = mod), errorMessage = null)
        }
    }

    fun onAssembleClicked() {
        val parts = _uiState.value.parts
        val result = assembleLightSaber(parts)


            result.fold(
                onSuccess = { saber ->
                    viewModelScope.launch {
                        saveLightsaber(saber)
                    }
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(
                            errorMessage = error.message ?: "An unknown error occurred"
                        )
                    }

                }
            )
        }
    }
