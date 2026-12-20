package com.mrbysco.holosigns.datagen.server;

import com.mrbysco.holosigns.HoloSignsMod;
import com.mrbysco.holosigns.registry.SignReg;
import com.mrbysco.holosigns.registry.SignRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockItemTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class SignBlockTagProvider extends BlockTagsProvider {
	public SignBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(output, lookupProvider, HoloSignsMod.MOD_ID);
	}

	@Override
	protected void addTags(HolderLookup.@NonNull Provider provider) {
		for (SignReg reg : SignRegistry.SIGNS) {
			this.tag(BlockItemTags.SIGNS.block()).add(reg.getSign().key());
			this.tag(BlockItemTags.HANGING_SIGNS.block()).add(reg.getHangingSign().key());
		}
	}
}
