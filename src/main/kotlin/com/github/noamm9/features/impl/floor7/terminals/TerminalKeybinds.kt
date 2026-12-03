package com.github.noamm9.features.impl.floor7.terminals

import com.github.noamm9.config.types.KeybindSetting
import com.github.noamm9.features.Feature

object TerminalKeybinds: Feature("Extra keys that act as the drop key inside terminals, Osu!, ONLY WORKS WITH TERMINAL SOLVER") {
    private val firstKey by KeybindSetting("First key")
    private val secondKey by KeybindSetting("Second key")

    // TerminalSolver calls this, which only runs while in terminal
    fun matches() = enabled && (firstKey.isDown() || secondKey.isDown())
}