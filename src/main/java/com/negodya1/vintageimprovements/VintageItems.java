package com.negodya1.vintageimprovements;

import static com.negodya1.vintageimprovements.VintageImprovements.MY_REGISTRATE;
import static com.negodya1.vintageimprovements.foundation.data.recipe.VintageCompatMetals.*;

import com.negodya1.vintageimprovements.content.equipment.*;
import com.negodya1.vintageimprovements.foundation.data.recipe.VintageCompatMetals;

import com.simibubi.create.AllTags;
import com.simibubi.create.AllTags.AllItemTags;
import com.simibubi.create.content.contraptions.glue.SuperGlueItem;
import com.simibubi.create.content.contraptions.minecart.MinecartCouplingItem;
import com.simibubi.create.content.contraptions.mounted.MinecartContraptionItem;
import com.simibubi.create.content.equipment.BuildersTeaItem;
import com.simibubi.create.content.equipment.TreeFertilizerItem;
import com.simibubi.create.content.equipment.armor.AllArmorMaterials;
import com.simibubi.create.content.equipment.armor.BacktankItem;
import com.simibubi.create.content.equipment.armor.BacktankItem.BacktankBlockItem;
import com.simibubi.create.content.equipment.armor.DivingBootsItem;
import com.simibubi.create.content.equipment.armor.DivingHelmetItem;
import com.simibubi.create.content.equipment.blueprint.BlueprintItem;
import com.simibubi.create.content.equipment.extendoGrip.ExtendoGripItem;
import com.simibubi.create.content.equipment.goggles.GogglesItem;
import com.simibubi.create.content.equipment.goggles.GogglesModel;
import com.simibubi.create.content.equipment.potatoCannon.PotatoCannonItem;
import com.simibubi.create.content.equipment.sandPaper.SandPaperItem;
import com.simibubi.create.content.equipment.symmetryWand.SymmetryWandItem;
import com.simibubi.create.content.equipment.wrench.WrenchItem;
import com.simibubi.create.content.equipment.zapper.terrainzapper.WorldshaperItem;
import com.simibubi.create.content.legacy.ChromaticCompoundColor;
import com.simibubi.create.content.legacy.ChromaticCompoundItem;
import com.simibubi.create.content.legacy.RefinedRadianceItem;
import com.simibubi.create.content.legacy.ShadowSteelItem;
import com.simibubi.create.content.logistics.filter.FilterItem;
import com.simibubi.create.content.materials.ExperienceNuggetItem;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlockItem;
import com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem;
import com.simibubi.create.content.redstone.link.controller.LinkedControllerItem;
import com.simibubi.create.content.schematics.SchematicAndQuillItem;
import com.simibubi.create.content.schematics.SchematicItem;
import com.simibubi.create.content.trains.schedule.ScheduleItem;
import com.simibubi.create.foundation.data.AssetLookup;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.TagDependentIngredientItem;
import com.tterrag.registrate.util.entry.ItemEntry;

import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.common.Tags;

public class VintageItems {

	public static final ItemEntry<TagDependentIngredientItem> ALUMINUM_SHEET = compatSheet(ALUMINUM);
	public static final ItemEntry<TagDependentIngredientItem> AMETHYST_BRONZE_SHEET = compatSheet(AMETHYST_BRONZE);
	public static final ItemEntry<TagDependentIngredientItem> BRONZE_SHEET = compatSheet(BRONZE);
	public static final ItemEntry<TagDependentIngredientItem> CAST_IRON_SHEET = compatSheet(CAST_IRON);
	public static final ItemEntry<TagDependentIngredientItem> COBALT_SHEET = compatSheet(COBALT);
	public static final ItemEntry<TagDependentIngredientItem> CONSTANTAN_SHEET = compatSheet(CONSTANTAN);
	public static final ItemEntry<TagDependentIngredientItem> ENDERIUM_SHEET = compatSheet(ENDERIUM, Rarity.UNCOMMON);
	public static final ItemEntry<TagDependentIngredientItem> HEPATIZON_SHEET = compatSheet(HEPATIZON);
	public static final ItemEntry<TagDependentIngredientItem> INVAR_SHEET = compatSheet(INVAR);
	public static final ItemEntry<TagDependentIngredientItem> LEAD_SHEET = compatSheet(LEAD);
	public static final ItemEntry<TagDependentIngredientItem> LUMIUM_SHEET = compatSheet(LUMIUM, Rarity.UNCOMMON);
	public static final ItemEntry<TagDependentIngredientItem> MANYULLYN_SHEET = compatSheet(MANYULLYN);
	public static final ItemEntry<TagDependentIngredientItem> NICKEL_SHEET = compatSheet(NICKEL);
	public static final ItemEntry<TagDependentIngredientItem> OSMIUM_SHEET = compatSheet(OSMIUM);
	public static final ItemEntry<TagDependentIngredientItem> PALLADIUM_SHEET = compatSheet(PALLADIUM);
	public static final ItemEntry<TagDependentIngredientItem> PIG_IRON_SHEET = compatSheet(PIG_IRON);
	public static final ItemEntry<TagDependentIngredientItem> PLATINUM_SHEET = compatSheet(PLATINUM);
	public static final ItemEntry<TagDependentIngredientItem> PURE_GOLD_SHEET = compatSheet(PURE_GOLD);
	public static final ItemEntry<TagDependentIngredientItem> REFINED_GLOWSTONE_SHEET = compatSheet(REFINED_GLOWSTONE);
	public static final ItemEntry<TagDependentIngredientItem> REFINED_OBSIDIAN_SHEET = compatSheet(REFINED_OBSIDIAN);
	public static final ItemEntry<TagDependentIngredientItem> RHODIUM_SHEET = compatSheet(RHODIUM);
	public static final ItemEntry<TagDependentIngredientItem> ROSE_GOLD_SHEET = compatSheet(ROSE_GOLD);
	public static final ItemEntry<TagDependentIngredientItem> SIGNALUM_SHEET = compatSheet(SIGNALUM, Rarity.UNCOMMON);
	public static final ItemEntry<TagDependentIngredientItem> SILVER_SHEET = compatSheet(SILVER);
	public static final ItemEntry<TagDependentIngredientItem> TIN_SHEET = compatSheet(TIN);
	public static final ItemEntry<TagDependentIngredientItem> URANIUM_SHEET = compatSheet(URANIUM);

	public static final ItemEntry<TagDependentIngredientItem> ALUMINUM_ROD = compatRod(ALUMINUM);
	public static final ItemEntry<TagDependentIngredientItem> AMETHYST_BRONZE_ROD = compatRod(AMETHYST_BRONZE);
	public static final ItemEntry<TagDependentIngredientItem> BRONZE_ROD = compatRod(BRONZE);
	public static final ItemEntry<TagDependentIngredientItem> CAST_IRON_ROD = compatRod(CAST_IRON);
	public static final ItemEntry<TagDependentIngredientItem> COBALT_ROD = compatRod(COBALT);
	public static final ItemEntry<TagDependentIngredientItem> CONSTANTAN_ROD = compatRod(CONSTANTAN);
	public static final ItemEntry<TagDependentIngredientItem> ENDERIUM_ROD = compatRod(ENDERIUM, Rarity.UNCOMMON);
	public static final ItemEntry<TagDependentIngredientItem> HEPATIZON_ROD = compatRod(HEPATIZON);
	public static final ItemEntry<TagDependentIngredientItem> INVAR_ROD = compatRod(INVAR);
	public static final ItemEntry<TagDependentIngredientItem> LEAD_ROD = compatRod(LEAD);
	public static final ItemEntry<TagDependentIngredientItem> LUMIUM_ROD = compatRod(LUMIUM, Rarity.UNCOMMON);
	public static final ItemEntry<TagDependentIngredientItem> MANYULLYN_ROD = compatRod(MANYULLYN);
	public static final ItemEntry<TagDependentIngredientItem> NICKEL_ROD = compatRod(NICKEL);
	public static final ItemEntry<TagDependentIngredientItem> OSMIUM_ROD = compatRod(OSMIUM);
	public static final ItemEntry<TagDependentIngredientItem> PALLADIUM_ROD = compatRod(PALLADIUM);
	public static final ItemEntry<TagDependentIngredientItem> PIG_IRON_ROD = compatRod(PIG_IRON);
	public static final ItemEntry<TagDependentIngredientItem> PLATINUM_ROD = compatRod(PLATINUM);
	public static final ItemEntry<TagDependentIngredientItem> PURE_GOLD_ROD = compatRod(PURE_GOLD);
	public static final ItemEntry<TagDependentIngredientItem> REFINED_GLOWSTONE_ROD = compatRod(REFINED_GLOWSTONE);
	public static final ItemEntry<TagDependentIngredientItem> REFINED_OBSIDIAN_ROD = compatRod(REFINED_OBSIDIAN);
	public static final ItemEntry<TagDependentIngredientItem> RHODIUM_ROD = compatRod(RHODIUM);
	public static final ItemEntry<TagDependentIngredientItem> ROSE_GOLD_ROD = compatRod(ROSE_GOLD);
	public static final ItemEntry<TagDependentIngredientItem> SIGNALUM_ROD = compatRod(SIGNALUM, Rarity.UNCOMMON);
	public static final ItemEntry<TagDependentIngredientItem> SILVER_ROD = compatRod(SILVER);
	public static final ItemEntry<TagDependentIngredientItem> STEEL_ROD = compatRod(STEEL);
	public static final ItemEntry<TagDependentIngredientItem> TIN_ROD = compatRod(TIN);
	public static final ItemEntry<TagDependentIngredientItem> URANIUM_ROD = compatRod(URANIUM);

	public static final ItemEntry<TagDependentIngredientItem> ALUMINUM_WIRE = compatWire(ALUMINUM);
	public static final ItemEntry<TagDependentIngredientItem> AMETHYST_BRONZE_WIRE = compatWire(AMETHYST_BRONZE);
	public static final ItemEntry<TagDependentIngredientItem> BRONZE_WIRE = compatWire(BRONZE);
	public static final ItemEntry<TagDependentIngredientItem> CAST_IRON_WIRE = compatWire(CAST_IRON);
	public static final ItemEntry<TagDependentIngredientItem> COBALT_WIRE = compatWire(COBALT);
	public static final ItemEntry<TagDependentIngredientItem> CONSTANTAN_WIRE = compatWire(CONSTANTAN);
	public static final ItemEntry<TagDependentIngredientItem> ENDERIUM_WIRE = compatWire(ENDERIUM, Rarity.UNCOMMON);
	public static final ItemEntry<TagDependentIngredientItem> HEPATIZON_WIRE = compatWire(HEPATIZON);
	public static final ItemEntry<TagDependentIngredientItem> INVAR_WIRE = compatWire(INVAR);
	public static final ItemEntry<TagDependentIngredientItem> LEAD_WIRE = compatWire(LEAD);
	public static final ItemEntry<TagDependentIngredientItem> LUMIUM_WIRE = compatWire(LUMIUM, Rarity.UNCOMMON);
	public static final ItemEntry<TagDependentIngredientItem> MANYULLYN_WIRE = compatWire(MANYULLYN);
	public static final ItemEntry<TagDependentIngredientItem> NICKEL_WIRE = compatWire(NICKEL);
	public static final ItemEntry<TagDependentIngredientItem> OSMIUM_WIRE = compatWire(OSMIUM);
	public static final ItemEntry<TagDependentIngredientItem> PALLADIUM_WIRE = compatWire(PALLADIUM);
	public static final ItemEntry<TagDependentIngredientItem> PIG_IRON_WIRE = compatWire(PIG_IRON);
	public static final ItemEntry<TagDependentIngredientItem> PLATINUM_WIRE = compatWire(PLATINUM);
	public static final ItemEntry<TagDependentIngredientItem> PURE_GOLD_WIRE = compatWire(PURE_GOLD);
	public static final ItemEntry<TagDependentIngredientItem> REFINED_GLOWSTONE_WIRE = compatWire(REFINED_GLOWSTONE);
	public static final ItemEntry<TagDependentIngredientItem> REFINED_OBSIDIAN_WIRE = compatWire(REFINED_OBSIDIAN);
	public static final ItemEntry<TagDependentIngredientItem> RHODIUM_WIRE = compatWire(RHODIUM);
	public static final ItemEntry<TagDependentIngredientItem> ROSE_GOLD_WIRE = compatWire(ROSE_GOLD);
	public static final ItemEntry<TagDependentIngredientItem> SIGNALUM_WIRE = compatWire(SIGNALUM, Rarity.UNCOMMON);
	public static final ItemEntry<TagDependentIngredientItem> SILVER_WIRE = compatWire(SILVER);
	public static final ItemEntry<TagDependentIngredientItem> STEEL_WIRE = compatWire(STEEL);
	public static final ItemEntry<TagDependentIngredientItem> TIN_WIRE = compatWire(TIN);
	public static final ItemEntry<TagDependentIngredientItem> URANIUM_WIRE = compatWire(URANIUM);
	public static final ItemEntry<Item> BRASS_WIRE = ingredient("brass_wire");

	public static final ItemEntry<Item> REDSTONE_MODULE = ingredient("redstone_module");
	public static final ItemEntry<SequencedAssemblyItem> INCOMPLETE_REDSTONE_MODULE = sequencedIngredient("incomplete_redstone_module");
	public static final ItemEntry<CopperSulfateItem> COPPER_SULFATE =
			MY_REGISTRATE.item("copper_sulfate", CopperSulfateItem::new).register();

	public static final ItemEntry<RefinedRadianceItem> REFINED_RADIANCE_SHEET =
			MY_REGISTRATE.item("refined_radiance_sheet", RefinedRadianceItem::new)
					.properties(p -> p.rarity(Rarity.UNCOMMON))
					.register();
	public static final ItemEntry<RefinedRadianceItem> REFINED_RADIANCE_ROD =
			MY_REGISTRATE.item("refined_radiance_rod", RefinedRadianceItem::new)
					.properties(p -> p.rarity(Rarity.UNCOMMON))
					.register();
	public static final ItemEntry<RefinedRadianceItem> REFINED_RADIANCE_WIRE =
			MY_REGISTRATE.item("refined_radiance_wire", RefinedRadianceItem::new)
					.properties(p -> p.rarity(Rarity.UNCOMMON))
					.register();

	// Additional items defined directly in VintageImprovements
	public static final ItemEntry<Item> ANDESITE_ROD = ingredient("andesite_rod");
	public static final ItemEntry<Item> ANDESITE_SHEET = ingredient("andesite_sheet");
	public static final ItemEntry<Item> ANDESITE_WIRE = ingredient("andesite_wire");
	public static final ItemEntry<Item> ZINC_ROD = ingredient("zinc_rod");
	public static final ItemEntry<Item> ZINC_SHEET = ingredient("zinc_sheet");
	public static final ItemEntry<Item> ZINC_WIRE = ingredient("zinc_wire");
	public static final ItemEntry<Item> SHADOW_STEEL_ROD = uncommonIngredient("shadow_steel_rod");
	public static final ItemEntry<Item> SHADOW_STEEL_SHEET = uncommonIngredient("shadow_steel_sheet");
	public static final ItemEntry<Item> SHADOW_STEEL_WIRE = uncommonIngredient("shadow_steel_wire");
	public static final ItemEntry<Item> CALORITE_ROD = ingredient("calorite_rod");
	public static final ItemEntry<Item> CALORITE_WIRE = ingredient("calorite_wire");
	public static final ItemEntry<Item> OSTRUM_ROD = ingredient("ostrum_rod");
	public static final ItemEntry<Item> OSTRUM_WIRE = ingredient("ostrum_wire");
	public static final ItemEntry<Item> DESH_ROD = ingredient("desh_rod");
	public static final ItemEntry<Item> DESH_WIRE = ingredient("desh_wire");
	public static final ItemEntry<Item> NETHERITE_ROD = fireproofIngredient("netherite_rod");
	public static final ItemEntry<Item> NETHERITE_SHEET = fireproofIngredient("netherite_sheet");
	public static final ItemEntry<Item> NETHERITE_WIRE = fireproofIngredient("netherite_wire");
	public static final ItemEntry<Item> NETHERSTEEL_ROD = ingredient("nethersteel_rod");
	public static final ItemEntry<Item> NETHERSTEEL_SHEET = ingredient("nethersteel_sheet");
	public static final ItemEntry<Item> NETHERSTEEL_WIRE = ingredient("nethersteel_wire");
	public static final ItemEntry<Item> IRONWOOD_ROD = ingredient("ironwood_rod");
	public static final ItemEntry<Item> IRONWOOD_SHEET = ingredient("ironwood_sheet");
	public static final ItemEntry<Item> IRONWOOD_WIRE = ingredient("ironwood_wire");
	public static final ItemEntry<Item> KNIGHTMETAL_ROD = ingredient("knightmetal_rod");
	public static final ItemEntry<Item> KNIGHTMETAL_SHEET = ingredient("knightmetal_sheet");
	public static final ItemEntry<Item> KNIGHTMETAL_WIRE = ingredient("knightmetal_wire");
	public static final ItemEntry<Item> QUEENS_SLIME_ROD = ingredient("queens_slime_rod");
	public static final ItemEntry<Item> QUEENS_SLIME_SHEET = ingredient("queens_slime_sheet");
	public static final ItemEntry<Item> QUEENS_SLIME_WIRE = ingredient("queens_slime_wire");
	public static final ItemEntry<Item> SLIMESTEEL_ROD = ingredient("slimesteel_rod");
	public static final ItemEntry<Item> SLIMESTEEL_SHEET = ingredient("slimesteel_sheet");
	public static final ItemEntry<Item> SLIMESTEEL_WIRE = ingredient("slimesteel_wire");
	public static final ItemEntry<Item> VANADIUM_ROD = ingredient("vanadium_rod");
	public static final ItemEntry<Item> VANADIUM_SHEET = ingredient("vanadium_sheet");
	public static final ItemEntry<Item> VANADIUM_WIRE = ingredient("vanadium_wire");
	public static final ItemEntry<Item> FIERY_SHEET = fieryIngredient("fiery_sheet");
	public static final ItemEntry<Item> FIERY_WIRE = fieryIngredient("fiery_wire");
	public static final ItemEntry<Item> GRINDER_BELT = ingredient("grinder_belt");
	public static final ItemEntry<Item> SULFUR_CHUNK = ingredient("sulfur_chunk");
	public static final ItemEntry<Item> SULFUR = ingredient("sulfur");
	public static final ItemEntry<Item> VANADIUM_INGOT = ingredient("vanadium_ingot");
	public static final ItemEntry<Item> VANADIUM_NUGGET = ingredient("vanadium_nugget");

	private static ItemEntry<Item> ingredient(String name) {
		return MY_REGISTRATE.item(name, Item::new)
			.register();
	}

	private static ItemEntry<Item> fireproofIngredient(String name) {
		return MY_REGISTRATE.item(name, Item::new)
			.properties(p -> p.fireResistant())
			.register();
	}

	private static ItemEntry<Item> uncommonIngredient(String name) {
		return MY_REGISTRATE.item(name, Item::new)
			.properties(p -> p.rarity(Rarity.UNCOMMON))
			.register();
	}

	private static ItemEntry<Item> fieryIngredient(String name) {
		return MY_REGISTRATE.item(name, Item::new)
			.properties(p -> p.rarity(Rarity.UNCOMMON).fireResistant())
			.register();
	}

	private static ItemEntry<SequencedAssemblyItem> sequencedIngredient(String name) {
		return MY_REGISTRATE.item(name, SequencedAssemblyItem::new)
			.register();
	}

	@SafeVarargs
	private static ItemEntry<Item> taggedIngredient(String name, TagKey<Item>... tags) {
		return MY_REGISTRATE.item(name, Item::new)
			.tag(tags)
			.register();
	}

	private static ItemEntry<TagDependentIngredientItem> compatRod(VintageCompatMetals metal) {
		String metalName = metal.getName();
		return MY_REGISTRATE
			.item(metalName + "_rod",
				props -> new TagDependentIngredientItem(props, AllTags.commonItemTag("ingots/" + metalName)))
			.register();
	}

	private static ItemEntry<TagDependentIngredientItem> compatSheet(VintageCompatMetals metal) {
		String metalName = metal.getName();
		return MY_REGISTRATE
				.item(metalName + "_sheet",
						props -> new TagDependentIngredientItem(props, AllTags.commonItemTag("ingots/" + metalName)))
				.register();
	}

	private static ItemEntry<TagDependentIngredientItem> compatWire(VintageCompatMetals metal) {
		String metalName = metal.getName();
		return MY_REGISTRATE
				.item(metalName + "_wire",
						props -> new TagDependentIngredientItem(props, AllTags.commonItemTag("ingots/" + metalName)))
				.register();
	}

	private static ItemEntry<TagDependentIngredientItem> compatRod(VintageCompatMetals metal, Rarity rarity) {
		String metalName = metal.getName();
		return MY_REGISTRATE
				.item(metalName + "_rod",
						props -> new TagDependentIngredientItem(props, AllTags.commonItemTag("ingots/" + metalName)))
				.properties(p -> p.rarity(rarity))
				.register();
	}

	private static ItemEntry<TagDependentIngredientItem> compatSheet(VintageCompatMetals metal, Rarity rarity) {
		String metalName = metal.getName();
		return MY_REGISTRATE
				.item(metalName + "_sheet",
						props -> new TagDependentIngredientItem(props, AllTags.commonItemTag("ingots/" + metalName)))
				.properties(p -> p.rarity(rarity))
				.register();
	}

	private static ItemEntry<TagDependentIngredientItem> compatWire(VintageCompatMetals metal, Rarity rarity) {
		String metalName = metal.getName();
		return MY_REGISTRATE
				.item(metalName + "_wire",
						props -> new TagDependentIngredientItem(props, AllTags.commonItemTag("ingots/" + metalName)))
				.properties(p -> p.rarity(rarity))
				.register();
	}

	// Load this class

	public static void register() {}

}
