package com.macuguita.fabric.datagen;

import com.macuguita.SnowBricks;

import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;

public class SBModelProvider extends FabricModelProvider {

	public SBModelProvider(FabricDataOutput output) {
		super(output);
	}

	@Override
	public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
		blockModelGenerators.createTrivialCube(SnowBricks.SNOW_BRICKS.get());
	}

	@Override
	public void generateItemModels(ItemModelGenerators itemModelGenerators) {

	}
}
