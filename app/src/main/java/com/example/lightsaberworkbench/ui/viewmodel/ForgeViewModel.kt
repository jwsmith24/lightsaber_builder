package com.example.lightsaberworkbench.ui.viewmodel

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import com.example.lightsaberworkbench.domain.model.CrystalColor
import com.example.lightsaberworkbench.domain.model.EmitterMod
import com.example.lightsaberworkbench.domain.model.HiltStyle
import com.example.lightsaberworkbench.domain.model.LightSaber
import com.example.lightsaberworkbench.domain.model.SaberParts
import com.example.lightsaberworkbench.domain.usecase.AssembleLightSaberUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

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

        _uiState.update {
            result.fold(
                onSuccess = { saber -> it.copy(assembledLightSaber = saber, errorMessage = null) },
                onFailure = { error ->
                    it.copy(
                        assembledLightSaber = null,
                        errorMessage = error.message ?: "An unknown error occurred"
                    )
                }
            )
        }
    }


}