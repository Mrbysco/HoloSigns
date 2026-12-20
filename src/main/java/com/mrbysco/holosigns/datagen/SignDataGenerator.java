package com.mrbysco.holosigns.datagen;

import com.mrbysco.holosigns.datagen.client.SignLanguageProvider;
import com.mrbysco.holosigns.datagen.client.SignModelProvider;
import com.mrbysco.holosigns.datagen.server.SignBlockTagProvider;
import com.mrbysco.holosigns.datagen.server.SignItemTagProvider;
import com.mrbysco.holosigns.datagen.server.SignLootProvider;
import com.mrbysco.holosigns.datagen.server.SignRecipeProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber
public class SignDataGenerator {
	@SubscribeEvent
	static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
		event.recipe(SignRecipeProvider::new);
		event.lootTable(
				new LootTableProvider.SubProviderEntry(SignLootProvider.StatueBlocks::new, LootContextParamSets.BLOCK)
		);
	}

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.createProvider(SignBlockTagProvider::new);
		event.createProvider(SignItemTagProvider::new);

		event.createProvider(SignLanguageProvider::new);
		event.createProvider(SignModelProvider::new);
	}
}
