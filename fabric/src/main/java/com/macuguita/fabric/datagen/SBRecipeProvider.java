package com.macuguita.fabric.datagen;

import java.util.concurrent.CompletableFuture;

import com.macuguita.SnowBricks;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;

public class SBRecipeProvider extends FabricRecipeProvider {

	public SBRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	public void buildRecipes(RecipeOutput recipeOutput) {
		ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, SnowBricks.SNOW_BRICKS.get(), 4)
				.pattern("##")
				.pattern("##")
				.define('#', Items.SNOW_BLOCK)
				.unlockedBy(getHasName(Items.SNOW_BLOCK), has(Items.SNOW_BLOCK))
				.save(recipeOutput);
	}
}
