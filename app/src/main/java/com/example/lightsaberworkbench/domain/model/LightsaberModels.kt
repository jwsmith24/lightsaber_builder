package com.example.lightsaberworkbench.domain.model

enum class CrystalColor { BLUE, GREEN, PURPLE, RED }
enum class HiltStyle { TRAINING, KNIGHT, GUARDIAN }
enum class EmitterMod { NONE, FOCUSED, WIDE, UNSTABLE }

data class SaberParts(
    val crystalColor: CrystalColor = CrystalColor.BLUE,
    val hiltStyle: HiltStyle = HiltStyle.TRAINING,
    val emitterMod: EmitterMod = EmitterMod.NONE
)

data class SaberStats(
    val power: Int,
    val stability: Int,
    val finesse: Int
)

data class LightSaber(
    val name: String,
    val parts: SaberParts,
    val stats: SaberStats
)