package com.mrbysco.holosigns.datagen.server;

import com.mrbysco.holosigns.registry.SignReg;
import com.mrbysco.holosigns.registry.SignRegistry;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import org.jspecify.annotations.NonNull;

import java.util.Set;

public class SignLootProvider {

	public static class StatueBlocks extends BlockLootSubProvider {

		public StatueBlocks(Context context) {
			super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context);
		}

		@Override
		protected void generate() {
			for (SignReg reg : SignRegistry.SIGNS) {
				dropSelf(reg.getSign().get());
				dropSelf(reg.getHangingSign().get());
			}
		}

		@Override
		protected @NonNull Iterable<Block> getKnownBlocks() {
			return SignRegistry.BLOCKS.getEntries().stream().map(holder -> (Block) holder.get())::iterator;
		}
	}

}
