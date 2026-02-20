package com.macuguita.fabric.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class SnowBricksDatagen implements DataGeneratorEntrypoint {

	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(SBBlockLootTableProvider::new);
		pack.addProvider(SBLanguageProvider::new);
		pack.addProvider(SBModelProvider::new);
		pack.addProvider(SBRecipeProvider::new);
	}
}
