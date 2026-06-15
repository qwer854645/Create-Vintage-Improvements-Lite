package com.negodya1.vintageimprovements;

import com.negodya1.vintageimprovements.infrastructure.config.VintageConfig;
import com.simibubi.create.AllItems;
import com.simibubi.create.foundation.item.TagDependentIngredientItem;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.neoforged.fml.ModList;

/**
 * Builds the mod creative tab contents. Config is read from {@link VintageConfig#common()}
 * so dedicated servers can populate the tab without client-only config.
 */
public final class VintageCreativeTab {

	private VintageCreativeTab() {
	}

	public static void populate(CreativeModeTab.ItemDisplayParameters parameters, CreativeModeTab.Output output) {
		DisplayContext context = DisplayContext.create();
		addCoreEntries(output);
		addLegacyCreateMaterials(output, context.showLegacyMaterials());

		if (!context.hideSheets()) {
			addSheets(output, context);
		}
		if (!context.hideRods()) {
			addRods(output, context);
		}
		if (!context.hideWires()) {
			addWires(output, context);
		}
	}

	private static void addCoreEntries(CreativeModeTab.Output output) {
		output.accept(VintageBlocks.BELT_GRINDER.get());
		output.accept(VintageBlocks.VACUUM_CHAMBER.get());
		output.accept(VintageBlocks.VIBRATING_TABLE.get());
		output.accept(VintageBlocks.CENTRIFUGE.get());
		output.accept(VintageItems.GRINDER_BELT.get());
		output.accept(VintageItems.REDSTONE_MODULE.get());
		output.accept(VintageItems.SULFUR_CHUNK.get());
		output.accept(VintageItems.SULFUR.get());
		output.accept(VintageBlocks.SULFUR_BLOCK.get());
		output.accept(VintageItems.VANADIUM_NUGGET.get());
		output.accept(VintageItems.VANADIUM_INGOT.get());
		output.accept(VintageBlocks.VANADIUM_BLOCK.get());
		output.accept(VintageFluids.SULFURIC_ACID.getBucket().get());
		output.accept(VintageItems.COPPER_SULFATE);
	}

	private static void addLegacyCreateMaterials(CreativeModeTab.Output output, boolean enabled) {
		if (!enabled) {
			return;
		}
		output.accept(AllItems.REFINED_RADIANCE);
		output.accept(AllItems.SHADOW_STEEL);
	}

	private static void addSheets(CreativeModeTab.Output output, DisplayContext context) {
		acceptCompat(VintageItems.ALUMINUM_SHEET, output, context);
		acceptCompat(VintageItems.AMETHYST_BRONZE_SHEET, output, context);
		acceptPlain(VintageItems.ANDESITE_SHEET, output);
		acceptCompat(VintageItems.BRONZE_SHEET, output, context);
		acceptCompat(VintageItems.CAST_IRON_SHEET, output, context);
		acceptCompat(VintageItems.COBALT_SHEET, output, context);
		acceptCompat(VintageItems.CONSTANTAN_SHEET, output, context);
		acceptCompat(VintageItems.ENDERIUM_SHEET, output, context);
		acceptWhen(context.twilightForestLoaded(), VintageItems.FIERY_SHEET, output);
		acceptCompat(VintageItems.HEPATIZON_SHEET, output, context);
		acceptCompat(VintageItems.INVAR_SHEET, output, context);
		if (context.twilightForestLoaded()) {
			output.accept(VintageItems.IRONWOOD_SHEET.get());
			output.accept(VintageItems.KNIGHTMETAL_SHEET.get());
		} else if (context.forceCompatItems()) {
			output.accept(VintageItems.IRONWOOD_SHEET.get());
			output.accept(VintageItems.KNIGHTMETAL_SHEET.get());
		}
		acceptCompat(VintageItems.LEAD_SHEET, output, context);
		acceptCompat(VintageItems.LUMIUM_SHEET, output, context);
		acceptCompat(VintageItems.MANYULLYN_SHEET, output, context);
		acceptPlain(VintageItems.NETHERITE_SHEET, output);
		acceptWhen(context.bigCannonsLoaded(), VintageItems.NETHERSTEEL_SHEET, output);
		acceptCompat(VintageItems.NICKEL_SHEET, output, context);
		acceptCompat(VintageItems.OSMIUM_SHEET, output, context);
		acceptCompat(VintageItems.PALLADIUM_SHEET, output, context);
		acceptCompat(VintageItems.PIG_IRON_SHEET, output, context);
		acceptCompat(VintageItems.PLATINUM_SHEET, output, context);
		acceptCompat(VintageItems.PURE_GOLD_SHEET, output, context);
		acceptWhen(context.tConstructLoaded(), VintageItems.QUEENS_SLIME_SHEET, output);
		acceptCompat(VintageItems.REFINED_GLOWSTONE_SHEET, output, context);
		acceptCompat(VintageItems.REFINED_OBSIDIAN_SHEET, output, context);
		if (context.showLegacyMaterials()) {
			output.accept(VintageItems.REFINED_RADIANCE_SHEET.get());
		}
		acceptCompat(VintageItems.RHODIUM_SHEET, output, context);
		acceptCompat(VintageItems.ROSE_GOLD_SHEET, output, context);
		if (context.showLegacyMaterials()) {
			output.accept(VintageItems.SHADOW_STEEL_SHEET.get());
		}
		acceptCompat(VintageItems.SIGNALUM_SHEET, output, context);
		acceptCompat(VintageItems.SILVER_SHEET, output, context);
		acceptWhen(context.tConstructLoaded(), VintageItems.SLIMESTEEL_SHEET, output);
		acceptCompat(VintageItems.TIN_SHEET, output, context);
		acceptCompat(VintageItems.URANIUM_SHEET, output, context);
		acceptPlain(VintageItems.VANADIUM_SHEET, output);
		acceptPlain(VintageItems.ZINC_SHEET, output);
	}

	private static void addRods(CreativeModeTab.Output output, DisplayContext context) {
		acceptCompat(VintageItems.ALUMINUM_ROD, output, context);
		acceptCompat(VintageItems.AMETHYST_BRONZE_ROD, output, context);
		acceptPlain(VintageItems.ANDESITE_ROD, output);
		acceptCompat(VintageItems.BRONZE_ROD, output, context);
		acceptWhen(context.adAstraLoaded(), VintageItems.CALORITE_ROD, output);
		acceptCompat(VintageItems.CAST_IRON_ROD, output, context);
		acceptCompat(VintageItems.COBALT_ROD, output, context);
		acceptCompat(VintageItems.CONSTANTAN_ROD, output, context);
		acceptWhen(context.adAstraLoaded(), VintageItems.DESH_ROD, output);
		acceptCompat(VintageItems.ENDERIUM_ROD, output, context);
		acceptCompat(VintageItems.HEPATIZON_ROD, output, context);
		acceptCompat(VintageItems.INVAR_ROD, output, context);
		if (context.twilightForestLoaded()) {
			output.accept(VintageItems.IRONWOOD_ROD.get());
			output.accept(VintageItems.KNIGHTMETAL_ROD.get());
		} else if (context.forceCompatItems()) {
			output.accept(VintageItems.IRONWOOD_ROD.get());
			output.accept(VintageItems.KNIGHTMETAL_ROD.get());
		}
		acceptCompat(VintageItems.LEAD_ROD, output, context);
		acceptCompat(VintageItems.LUMIUM_ROD, output, context);
		acceptCompat(VintageItems.MANYULLYN_ROD, output, context);
		acceptPlain(VintageItems.NETHERITE_ROD, output);
		acceptWhen(context.bigCannonsLoaded(), VintageItems.NETHERSTEEL_ROD, output);
		acceptCompat(VintageItems.NICKEL_ROD, output, context);
		acceptCompat(VintageItems.OSMIUM_ROD, output, context);
		acceptWhen(context.adAstraLoaded(), VintageItems.OSTRUM_ROD, output);
		acceptCompat(VintageItems.PALLADIUM_ROD, output, context);
		acceptCompat(VintageItems.PIG_IRON_ROD, output, context);
		acceptCompat(VintageItems.PLATINUM_ROD, output, context);
		acceptCompat(VintageItems.PURE_GOLD_ROD, output, context);
		acceptWhen(context.tConstructLoaded(), VintageItems.QUEENS_SLIME_ROD, output);
		acceptCompat(VintageItems.REFINED_GLOWSTONE_ROD, output, context);
		acceptCompat(VintageItems.REFINED_OBSIDIAN_ROD, output, context);
		if (context.showLegacyMaterials()) {
			output.accept(VintageItems.REFINED_RADIANCE_ROD.get());
		}
		acceptCompat(VintageItems.RHODIUM_ROD, output, context);
		acceptCompat(VintageItems.ROSE_GOLD_ROD, output, context);
		if (context.showLegacyMaterials()) {
			output.accept(VintageItems.SHADOW_STEEL_ROD.get());
		}
		acceptCompat(VintageItems.SIGNALUM_ROD, output, context);
		acceptCompat(VintageItems.SILVER_ROD, output, context);
		acceptWhen(context.tConstructLoaded(), VintageItems.SLIMESTEEL_ROD, output);
		acceptCompat(VintageItems.STEEL_ROD, output, context);
		acceptCompat(VintageItems.TIN_ROD, output, context);
		acceptCompat(VintageItems.URANIUM_ROD, output, context);
		acceptPlain(VintageItems.VANADIUM_ROD, output);
		acceptPlain(VintageItems.ZINC_ROD, output);
	}

	private static void addWires(CreativeModeTab.Output output, DisplayContext context) {
		acceptCompat(VintageItems.ALUMINUM_WIRE, output, context);
		acceptCompat(VintageItems.AMETHYST_BRONZE_WIRE, output, context);
		acceptPlain(VintageItems.ANDESITE_WIRE, output);
		acceptPlain(VintageItems.BRASS_WIRE, output);
		acceptCompat(VintageItems.BRONZE_WIRE, output, context);
		acceptWhen(context.adAstraLoaded(), VintageItems.CALORITE_WIRE, output);
		acceptCompat(VintageItems.CAST_IRON_WIRE, output, context);
		acceptCompat(VintageItems.COBALT_WIRE, output, context);
		acceptCompat(VintageItems.CONSTANTAN_WIRE, output, context);
		acceptWhen(context.adAstraLoaded(), VintageItems.DESH_WIRE, output);
		acceptCompat(VintageItems.ENDERIUM_WIRE, output, context);
		acceptWhen(context.twilightForestLoaded(), VintageItems.FIERY_WIRE, output);
		acceptCompat(VintageItems.HEPATIZON_WIRE, output, context);
		acceptCompat(VintageItems.INVAR_WIRE, output, context);
		if (context.twilightForestLoaded()) {
			output.accept(VintageItems.IRONWOOD_WIRE.get());
			output.accept(VintageItems.KNIGHTMETAL_WIRE.get());
		} else if (context.forceCompatItems()) {
			output.accept(VintageItems.IRONWOOD_WIRE.get());
			output.accept(VintageItems.KNIGHTMETAL_WIRE.get());
		}
		acceptCompat(VintageItems.LEAD_WIRE, output, context);
		acceptCompat(VintageItems.LUMIUM_WIRE, output, context);
		acceptCompat(VintageItems.MANYULLYN_WIRE, output, context);
		acceptPlain(VintageItems.NETHERITE_WIRE, output);
		acceptWhen(context.bigCannonsLoaded(), VintageItems.NETHERSTEEL_WIRE, output);
		acceptCompat(VintageItems.NICKEL_WIRE, output, context);
		acceptCompat(VintageItems.OSMIUM_WIRE, output, context);
		acceptWhen(context.adAstraLoaded(), VintageItems.OSTRUM_WIRE, output);
		acceptCompat(VintageItems.PALLADIUM_WIRE, output, context);
		acceptCompat(VintageItems.PIG_IRON_WIRE, output, context);
		acceptCompat(VintageItems.PLATINUM_WIRE, output, context);
		acceptCompat(VintageItems.PURE_GOLD_WIRE, output, context);
		acceptWhen(context.tConstructLoaded(), VintageItems.QUEENS_SLIME_WIRE, output);
		acceptCompat(VintageItems.REFINED_GLOWSTONE_WIRE, output, context);
		acceptCompat(VintageItems.REFINED_OBSIDIAN_WIRE, output, context);
		if (context.showLegacyMaterials()) {
			output.accept(VintageItems.REFINED_RADIANCE_WIRE.get());
		}
		acceptCompat(VintageItems.RHODIUM_WIRE, output, context);
		acceptCompat(VintageItems.ROSE_GOLD_WIRE, output, context);
		if (context.showLegacyMaterials()) {
			output.accept(VintageItems.SHADOW_STEEL_WIRE.get());
		}
		acceptCompat(VintageItems.SIGNALUM_WIRE, output, context);
		acceptCompat(VintageItems.SILVER_WIRE, output, context);
		acceptWhen(context.tConstructLoaded(), VintageItems.SLIMESTEEL_WIRE, output);
		acceptCompat(VintageItems.STEEL_WIRE, output, context);
		acceptCompat(VintageItems.TIN_WIRE, output, context);
		acceptCompat(VintageItems.URANIUM_WIRE, output, context);
		acceptPlain(VintageItems.VANADIUM_WIRE, output);
		acceptPlain(VintageItems.ZINC_WIRE, output);
	}

	private static void acceptPlain(ItemEntry<? extends Item> entry, CreativeModeTab.Output output) {
		output.accept(entry.get());
	}

	private static void acceptCompat(ItemEntry<TagDependentIngredientItem> entry, CreativeModeTab.Output output,
			DisplayContext context) {
		if (!entry.get().shouldHide() || context.forceCompatItems()) {
			output.accept(entry);
		}
	}

	private static void acceptWhen(boolean condition, ItemEntry<? extends Item> entry, CreativeModeTab.Output output) {
		if (condition) {
			output.accept(entry.get());
		}
	}

	private record DisplayContext(
			boolean forceCompatItems,
			boolean showLegacyMaterials,
			boolean hideSheets,
			boolean hideRods,
			boolean hideWires,
			boolean adAstraLoaded,
			boolean twilightForestLoaded,
			boolean tConstructLoaded,
			boolean bigCannonsLoaded) {

		static DisplayContext create() {
			var common = VintageConfig.common();
			ModList mods = ModList.get();
			return new DisplayContext(
					common.forceCompatItemsIntoCreativeTab.get(),
					common.legacyMaterialsIntoCreativeTab.get(),
					common.hideSheets.get(),
					common.hideRods.get(),
					common.hideWires.get(),
					mods.isLoaded("ad_astra"),
					mods.isLoaded("twilightforest"),
					mods.isLoaded("tconstruct"),
					mods.isLoaded("createbigcannons"));
		}
	}
}
