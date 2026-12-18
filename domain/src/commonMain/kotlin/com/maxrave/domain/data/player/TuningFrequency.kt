package com.maxrave.domain.data.player

/** Pitch-only tuning ratios used by the optional reference-frequency selector. */
data class TuningFrequencyOption(
    val hz: Int,
    val title: String,
    val ratio: Float,
)

object TuningFrequency {
    const val ENABLED_KEY = "tuning_frequency_enabled"
    const val SELECTED_HZ_KEY = "tuning_frequency_hz"
    const val DEFAULT_HZ = 440

    val options = listOf(
        TuningFrequencyOption(440, "Estándar de referencia", 1.0f),
        TuningFrequencyOption(432, "Relajación (evidencia mixta)", 0.98182f),
        TuningFrequencyOption(174, "Alivio (tradición)", 0.99648f),
        TuningFrequencyOption(285, "Regeneración (tradición)", 1.02821f),
        TuningFrequencyOption(396, "Soltar miedos (tradición)", 1.01021f),
        TuningFrequencyOption(417, "Cambio (tradición)", 1.00408f),
        TuningFrequencyOption(528, "Amor (tradición)", 1.00908f),
        TuningFrequencyOption(639, "Relaciones (tradición)", 1.02691f),
        TuningFrequencyOption(741, "Expresión (tradición)", 1.00137f),
        TuningFrequencyOption(852, "Intuición (tradición)", 1.02575f),
        TuningFrequencyOption(963, "Conciencia (tradición)", 0.97493f),
    )

    fun ratioFor(hz: Int): Float = options.firstOrNull { it.hz == hz }?.ratio ?: 1f
}
