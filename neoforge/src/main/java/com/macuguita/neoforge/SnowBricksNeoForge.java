package com.macuguita.neoforge;

import com.macuguita.SnowBricks;

import net.neoforged.fml.common.Mod;

@Mod(SnowBricks.MOD_ID)
public final class SnowBricksNeoForge {
	public SnowBricksNeoForge() {
		// Run our common setup.
		SnowBricks.init();
	}
}
