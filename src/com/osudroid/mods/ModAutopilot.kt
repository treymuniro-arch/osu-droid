package com.osudroid.mods

/**
 * Represents the Autopilot mod.
 * This mod is ranked and scores are submitted to leaderboards.
 */
class ModAutopilot : Mod() {
    override val name = "Autopilot"
    override val acronym = "AP"
    override val description = "Automatic cursor movement - just follow the rhythm."
    override val type = ModType.Automation
    override val iconTextureNameSuffix = "relax2"
    override val scoreMultiplier = 1f
    override val isRanked = true
    override val incompatibleMods = super.incompatibleMods + arrayOf(
        ModRelax::class, ModAutoplay::class, ModNoFail::class
    )
}
