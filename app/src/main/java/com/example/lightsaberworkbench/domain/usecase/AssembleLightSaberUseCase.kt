package com.example.lightsaberworkbench.domain.usecase

import com.example.lightsaberworkbench.domain.model.CrystalColor
import com.example.lightsaberworkbench.domain.model.EmitterMod
import com.example.lightsaberworkbench.domain.model.HiltStyle
import com.example.lightsaberworkbench.domain.model.LightSaber
import com.example.lightsaberworkbench.domain.model.SaberParts
import com.example.lightsaberworkbench.domain.model.SaberStats

class AssembleLightSaberUseCase {

    private val validateSaberParts: ValidateSaberPartsUseCase = ValidateSaberPartsUseCase()

    operator fun invoke(parts: SaberParts): Result<LightSaber> {

        val error = validateSaberParts(parts)
        if (error != null) return Result.failure(IllegalArgumentException(error))

        val base = when (parts.hiltStyle) {
            HiltStyle.TRAINING -> SaberStats(power = 3, stability = 8, finesse = 6)
            HiltStyle.KNIGHT -> SaberStats(power = 6, stability = 6, finesse = 6)
            HiltStyle.GUARDIAN -> SaberStats(power = 7, stability = 7, finesse = 4)
        }

        val crystalBoost = when (parts.crystalColor) {
            CrystalColor.BLUE -> SaberStats(1, 1, 1)
            CrystalColor.GREEN -> SaberStats(1, 2, 0)
            CrystalColor.PURPLE -> SaberStats(2, 0, 1)
            CrystalColor.RED -> SaberStats(3, -1, 0)
        }

        val modBoost = when (parts.emitterMod) {
            EmitterMod.NONE -> SaberStats(0, 0, 0)
            EmitterMod.FOCUSED -> SaberStats(2, -1, 1)
            EmitterMod.WIDE -> SaberStats(1, -1, 0)
            EmitterMod.UNSTABLE -> SaberStats(3, -2, -1)
        }

        fun clamp(x: Int) = x.coerceIn(0, 10)

        val stats = SaberStats(
            power = clamp(base.power + crystalBoost.power + modBoost.power),
            stability = clamp(base.stability + crystalBoost.stability + modBoost.stability),
            finesse = clamp(base.finesse + crystalBoost.finesse + modBoost.finesse)
        )

        val emitterDesc = if (parts.emitterMod == EmitterMod.NONE) "" else parts.emitterMod.name.lowercase().replaceFirstChar { it.uppercase() }
        val name =
            "${emitterDesc + " " +
                parts.crystalColor.name.lowercase().replaceFirstChar { it.uppercase() }} " +
                parts.hiltStyle.name
                    .lowercase()
                    .replace('_', ' ')
                    .split(' ')
                    .joinToString(" ") { it.replaceFirstChar { c -> c.uppercase() } }

        return Result.success(
            LightSaber(
                name = name,
                parts = parts,
                stats = stats
            )
        )
    }
}