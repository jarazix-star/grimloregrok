package com.grimlore.app.engine

/** Core Cleric Channel Energy progression. */
object ClericEngine {
    fun channelUsesPerDay(level: Int, charismaModifier: Int, hasFeature: Boolean): Int =
        if (level > 0 && hasFeature) (3 + charismaModifier).coerceAtLeast(1) else 0

    fun channelDiceCount(level: Int, hasFeature: Boolean): Int =
        if (level > 0 && hasFeature) (level + 1) / 2 else 0

    fun channelSaveDc(level: Int, charismaModifier: Int, hasFeature: Boolean): Int =
        if (level > 0 && hasFeature) 10 + level / 2 + charismaModifier else 0
}
