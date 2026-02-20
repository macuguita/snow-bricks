package com.macuguita;

import java.util.function.Supplier;

import com.macuguita.lib.reg.GuitaRegistries;
import com.macuguita.lib.reg.GuitaRegistry;
import com.macuguita.lib.reg.GuitaRegistryEntry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class SnowBricks {
	public static final String MOD_ID = "snow_bricks";

	private static final GuitaRegistry<Block> BLOCKS = GuitaRegistries.create(BuiltInRegistries.BLOCK, MOD_ID);
	private static final GuitaRegistry<Item> ITEMS = GuitaRegistries.create(BuiltInRegistries.ITEM, MOD_ID);

	private static final GuitaRegistry<CreativeModeTab> CREATIVE_TABS = GuitaRegistries.create(BuiltInRegistries.CREATIVE_MODE_TAB, MOD_ID);

	public static final GuitaRegistryEntry<Block> SNOW_BRICKS = registerWithItem("snow_bricks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SNOW_BLOCK)));

	public static final GuitaRegistryEntry<CreativeModeTab> SB_TAB = CREATIVE_TABS.register(MOD_ID, () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
			.title(Component.translatable("itemGroup." + MOD_ID + "." + MOD_ID))
			.icon(() -> new ItemStack(SNOW_BRICKS.get().asItem()))
			.displayItems((itemDisplayParameters, output) ->
					ITEMS.stream().map(item -> item.get().getDefaultInstance()).forEach(output::accept)
			).build());

	public static void init() {
		// Write common init code here.
		BLOCKS.init();
		ITEMS.init();
		CREATIVE_TABS.init();
	}

	private static <T extends Block> GuitaRegistryEntry<T> registerWithItem(String name, Supplier<T> block) {
		GuitaRegistryEntry<T> toReturn = BLOCKS.register(name, block);
		ITEMS.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()));
		return toReturn;
	}
}
