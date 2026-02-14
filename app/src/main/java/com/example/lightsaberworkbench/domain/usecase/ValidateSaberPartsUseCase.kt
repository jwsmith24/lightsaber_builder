package com.example.lightsaberworkbench.domain.usecase

import com.example.lightsaberworkbench.domain.model.CrystalColor
import com.example.lightsaberworkbench.domain.model.EmitterMod
import com.example.lightsaberworkbench.domain.model.HiltStyle
import com.example.lightsaberworkbench.domain.model.SaberParts

class ValidateSaberPartsUseCase {
    operator fun invoke(parts: SaberParts): String? {
        if (parts.crystalColor == CrystalColor.RED && parts.hiltStyle == HiltStyle.TRAINING) {
            return "Training hilt cannot safely channel a red crystal"
        }

        if (parts.emitterMod == EmitterMod.UNSTABLE && parts.crystalColor != CrystalColor.RED) {
            return "Unstable emitters are only compatible with red crystals"
        }

        return null
    }
}