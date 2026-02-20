package com.macuguita.fabric.datagen;

import java.util.concurrent.CompletableFuture;

import com.macuguita.SnowBricks;

import net.minecraft.core.HolderLookup;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;

public class SBBlockLootTableProvider extends FabricBlockLootTableProvider {

	protected SBBlockLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
		super(dataOutput, registryLookup);
	}

	@Override
	public void generate() {
		dropSelf(SnowBricks.SNOW_BRICKS.get());
	}
}
