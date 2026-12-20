package com.mrbysco.holosigns.datagen.server;

import com.mrbysco.holosigns.registry.SignReg;
import com.mrbysco.holosigns.registry.SignRegistry;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class SignRecipeProvider extends RecipeProvider {
	public SignRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
		super(recipeOutput, advancementOutput);
	}

	@Override
	protected void buildRecipes() {
		generateSigns(output, Blocks.GLASS, SignRegistry.GLASS);
		generateSigns(output, Blocks.STAINED_GLASS.white(), SignRegistry.WHITE_STAINED_GLASS);
		generateSigns(output, Blocks.STAINED_GLASS.orange(), SignRegistry.ORANGE_STAINED_GLASS);
		generateSigns(output, Blocks.STAINED_GLASS.magenta(), SignRegistry.MAGENTA_STAINED_GLASS);
		generateSigns(output, Blocks.STAINED_GLASS.lightBlue(), SignRegistry.LIGHT_BLUE_STAINED_GLASS);
		generateSigns(output, Blocks.STAINED_GLASS.yellow(), SignRegistry.YELLOW_STAINED_GLASS);
		generateSigns(output, Blocks.STAINED_GLASS.lime(), SignRegistry.LIME_STAINED_GLASS);
		generateSigns(output, Blocks.STAINED_GLASS.pink(), SignRegistry.PINK_STAINED_GLASS);
		generateSigns(output, Blocks.STAINED_GLASS.gray(), SignRegistry.GRAY_STAINED_GLASS);
		generateSigns(output, Blocks.STAINED_GLASS.lightGray(), SignRegistry.LIGHT_GRAY_STAINED_GLASS);
		generateSigns(output, Blocks.STAINED_GLASS.cyan(), SignRegistry.CYAN_STAINED_GLASS);
		generateSigns(output, Blocks.STAINED_GLASS.purple(), SignRegistry.PURPLE_STAINED_GLASS);
		generateSigns(output, Blocks.STAINED_GLASS.blue(), SignRegistry.BLUE_STAINED_GLASS);
		generateSigns(output, Blocks.STAINED_GLASS.brown(), SignRegistry.BROWN_STAINED_GLASS);
		generateSigns(output, Blocks.STAINED_GLASS.green(), SignRegistry.GREEN_STAINED_GLASS);
		generateSigns(output, Blocks.STAINED_GLASS.red(), SignRegistry.RED_STAINED_GLASS);
		generateSigns(output, Blocks.STAINED_GLASS.black(), SignRegistry.BLACK_STAINED_GLASS);
	}

	private void generateSigns(RecipeOutput output, ItemLike material, SignReg sign) {
		generateSign(output, material, sign.getSignItem());
		generateHangingSign(output, material, sign.getHangingSignItem());
	}

	private void generateSign(RecipeOutput output, ItemLike material, ItemLike sign) {
		shaped(RecipeCategory.DECORATIONS, sign, 6)
				.pattern("###")
				.pattern("###")
				.pattern(" S ")
				.group("sign")
				.define('#', material)
				.define('S', Tags.Items.RODS_WOODEN)
				.unlockedBy("has_material", has(material))
				.save(output);
	}


	private void generateHangingSign(RecipeOutput output, ItemLike material, ItemLike sign) {
		shaped(RecipeCategory.DECORATIONS, sign, 6)
				.pattern("X X")
				.pattern("###")
				.pattern("###")
				.group("hanging_sign")
				.define('#', material)
				.define('X', Items.IRON_CHAIN)
				.unlockedBy("has_material", has(material))
				.save(output);
	}
}
