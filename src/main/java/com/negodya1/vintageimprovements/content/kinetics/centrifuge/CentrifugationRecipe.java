package com.negodya1.vintageimprovements.content.kinetics.centrifuge;

import com.mojang.serialization.MapCodec;
import com.negodya1.vintageimprovements.compat.jei.category.assemblies.AssemblyCentrifugation;
import com.negodya1.vintageimprovements.VintageBlocks;
import com.negodya1.vintageimprovements.VintageLang;
import com.negodya1.vintageimprovements.VintageRecipes;
import com.simibubi.create.compat.jei.category.sequencedAssembly.SequencedAssemblySubCategory;
import com.simibubi.create.content.processing.recipe.ProcessingRecipe;
import com.simibubi.create.content.processing.sequenced.IAssemblyRecipe;
import com.simibubi.create.foundation.blockEntity.behaviour.fluid.SmartFluidTankBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.fluid.SmartFluidTankBehaviour.TankSegment;
import com.simibubi.create.foundation.item.ItemHelper;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;
import net.neoforged.neoforge.items.IItemHandlerModifiable;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

public class CentrifugationRecipe extends ProcessingRecipe<RecipeInput, CentrifugationRecipeParams> implements IAssemblyRecipe {

	private static final int MAX_BATCH_SIZE = 64 * 9;

	private final int minimalRPM;

	public static boolean match(CentrifugeBlockEntity centrifuge, Recipe<?> recipe) {
		return apply(centrifuge, recipe, true);
	}

	public static boolean apply(CentrifugeBlockEntity centrifuge, Recipe<?> recipe) {
		return apply(centrifuge, recipe, false);
	}

	private static boolean apply(CentrifugeBlockEntity centrifuge, Recipe<?> recipe, boolean test) {
		IItemHandlerModifiable availableItems = centrifuge.inputInv;
		IFluidHandler availableFluids = centrifuge.inputTank != null ? centrifuge.inputTank.getCapability() : null;

		if (availableItems == null || availableFluids == null)
			return false;
		if (!(recipe instanceof CentrifugationRecipe centrifugeRecipe))
			return false;

		List<Ingredient> ingredients = new LinkedList<>(centrifugeRecipe.getIngredients());
		List<SizedFluidIngredient> fluidIngredients = centrifugeRecipe.getFluidIngredients();

		int maxBatches = countMaxBatches(availableItems, availableFluids, ingredients, fluidIngredients);
		if (maxBatches <= 0)
			return false;

		RandomSource random = centrifuge.getLevel() != null ? centrifuge.getLevel().random : RandomSource.create();

		int batches = maxBatches;
		List<ItemStack> recipeOutputItems = List.of();
		List<FluidStack> recipeOutputFluids = List.of();

		while (batches > 0) {
			recipeOutputItems = collectItemOutputs(centrifugeRecipe, random, batches);
			recipeOutputFluids = collectFluidOutputs(centrifugeRecipe, batches);
			if (centrifuge.acceptOutputs(recipeOutputItems, recipeOutputFluids, true))
				break;
			batches--;
		}

		if (batches <= 0)
			return false;
		if (test)
			return true;

		if (!extractIngredients(availableItems, availableFluids, ingredients, fluidIngredients, batches))
			return false;

		boolean fluidsAffected = !fluidIngredients.isEmpty();
		if (fluidsAffected) {
			centrifuge.getBehaviour(SmartFluidTankBehaviour.INPUT).forEach(TankSegment::onFluidStackChanged);
			centrifuge.getBehaviour(SmartFluidTankBehaviour.OUTPUT).forEach(TankSegment::onFluidStackChanged);
		}

		return centrifuge.acceptOutputs(recipeOutputItems, recipeOutputFluids, false);
	}

	private static int countMaxBatches(IItemHandlerModifiable items, IFluidHandler fluids,
			List<Ingredient> ingredients, List<SizedFluidIngredient> fluidIngredients) {
		if (ingredients.isEmpty() && fluidIngredients.isEmpty())
			return 1;

		int[] itemCounts = new int[items.getSlots()];
		for (int i = 0; i < items.getSlots(); i++)
			itemCounts[i] = items.getStackInSlot(i).getCount();

		int[] fluidAmounts = new int[fluids.getTanks()];
		for (int i = 0; i < fluids.getTanks(); i++)
			fluidAmounts[i] = fluids.getFluidInTank(i).getAmount();

		int batches = 0;
		while (batches < MAX_BATCH_SIZE) {
			boolean ok = true;

			for (Ingredient ingredient : ingredients) {
				boolean found = false;
				for (int slot = 0; slot < itemCounts.length; slot++) {
					if (itemCounts[slot] <= 0)
						continue;
					if (!ingredient.test(items.getStackInSlot(slot)))
						continue;
					itemCounts[slot]--;
					found = true;
					break;
				}
				if (!found) {
					ok = false;
					break;
				}
			}

			if (ok) {
				for (SizedFluidIngredient fluidIngredient : fluidIngredients) {
					int need = fluidIngredient.amount();
					for (int tank = 0; tank < fluidAmounts.length && need > 0; tank++) {
						if (!fluidIngredient.test(fluids.getFluidInTank(tank)))
							continue;
						int drain = Math.min(need, fluidAmounts[tank]);
						fluidAmounts[tank] -= drain;
						need -= drain;
					}
					if (need > 0) {
						ok = false;
						break;
					}
				}
			}

			if (!ok)
				break;
			batches++;
		}

		return batches;
	}

	private static boolean extractIngredients(IItemHandlerModifiable items, IFluidHandler fluids,
			List<Ingredient> ingredients, List<SizedFluidIngredient> fluidIngredients, int batches) {
		for (Ingredient ingredient : ingredients) {
			int remaining = batches;
			for (int slot = 0; slot < items.getSlots() && remaining > 0; slot++) {
				ItemStack stack = items.getStackInSlot(slot);
				if (stack.isEmpty() || !ingredient.test(stack))
					continue;
				int extracted = Math.min(remaining, stack.getCount());
				stack.shrink(extracted);
				remaining -= extracted;
			}
			if (remaining > 0)
				return false;
		}

		for (SizedFluidIngredient fluidIngredient : fluidIngredients) {
			int need = fluidIngredient.amount() * batches;
			for (int tank = 0; tank < fluids.getTanks() && need > 0; tank++) {
				FluidStack fluidStack = fluids.getFluidInTank(tank);
				if (!fluidIngredient.test(fluidStack))
					continue;
				int drained = Math.min(need, fluidStack.getAmount());
				fluidStack.shrink(drained);
				need -= drained;
			}
			if (need > 0)
				return false;
		}

		return true;
	}

	private static List<ItemStack> collectItemOutputs(CentrifugationRecipe recipe, RandomSource random, int batches) {
		List<ItemStack> outputs = new ArrayList<>();
		for (int i = 0; i < batches; i++) {
			for (ItemStack stack : recipe.rollResults(random))
				ItemHelper.addToList(stack, outputs);
		}
		return outputs;
	}

	private static List<FluidStack> collectFluidOutputs(CentrifugationRecipe recipe, int batches) {
		List<FluidStack> outputs = new ArrayList<>();
		for (FluidStack fluid : recipe.getFluidResults()) {
			if (fluid.isEmpty())
				continue;
			outputs.add(fluid.copyWithAmount(fluid.getAmount() * batches));
		}
		return outputs;
	}

	public CentrifugationRecipe(CentrifugationRecipeParams params) {
		super(VintageRecipes.CENTRIFUGATION, params);
		minimalRPM = params.minimalRPM();
	}

	@Override
	protected int getMaxInputCount() {
		return 9;
	}

	@Override
	protected int getMaxOutputCount() {
		return 4;
	}

	@Override
	protected int getMaxFluidInputCount() {
		return 2;
	}

	@Override
	protected int getMaxFluidOutputCount() {
		return 2;
	}

	@Override
	protected boolean canSpecifyDuration() {
		return true;
	}

	@Override
	public void addAssemblyIngredients(List<Ingredient> list) {}

	@Override
	@OnlyIn(Dist.CLIENT)
	public Component getDescriptionForAssembly() {
		MutableComponent result = VintageLang.translateDirect("recipe.assembly.centrifugation");
		if (ingredients.size() > 1 || !fluidIngredients.isEmpty())
			result.append(" ").append(VintageLang.translateDirect("recipe.assembly.with")).append(" ");
		else
			return result;
		if (ingredients.size() > 1) {
			if (ingredients.get(1).getItems().length > 0)
				result.append(ingredients.get(1).getItems()[0].getItem().getDescription());
		} else if (!fluidIngredients.isEmpty()) {
			if (fluidIngredients.get(0).getFluids().length != 0)
				result.append(fluidIngredients.get(0).getFluids()[0].getDisplayName());
		}

		if (ingredients.size() > 2) {
			for (int i = 2; i < ingredients.size() - 1; i++)
				if (ingredients.get(i).getItems().length > 0)
					result.append(", ").append(ingredients.get(i).getItems()[0].getItem().getDescription());
			if (ingredients.get(ingredients.size() - 1).getItems().length > 0) {
				if (fluidIngredients.isEmpty())
					result.append(" ").append(VintageLang.translateDirect("recipe.assembly.and").append(" ")
							.append(ingredients.get(ingredients.size() - 1).getItems()[0].getItem().getDescription()));
				else
					result.append(", ").append(ingredients.get(ingredients.size() - 1).getItems()[0].getItem().getDescription());
			}
		}

		int startNum = ingredients.size() > 1 ? 0 : 1;

		if (fluidIngredients.size() > startNum) {
			for (int i = startNum; i < fluidIngredients.size() - 1; i++)
				if (fluidIngredients.get(i).getFluids().length != 0)
					result.append(", ").append(fluidIngredients.get(i).getFluids()[0].getDisplayName());
			if (fluidIngredients.get(fluidIngredients.size() - 1).getFluids().length != 0)
				result.append(" ").append(VintageLang.translateDirect("recipe.assembly.and").append(" ")
						.append(fluidIngredients.get(fluidIngredients.size() - 1).getFluids()[0].getDisplayName()));

		}

		return result;
	}

	@Override
	public void addRequiredMachines(Set<ItemLike> list) {
		list.add(VintageBlocks.CENTRIFUGE.get());
	}

	@Override
	public Supplier<Supplier<SequencedAssemblySubCategory>> getJEISubCategory() {
		return () -> AssemblyCentrifugation::new;
	}

	public int getMinimalRPM() {
		return minimalRPM;
	}

	@Override
	public boolean matches(RecipeInput container, Level level) {
		return false;
	}

	@FunctionalInterface
	public interface Factory<R extends CentrifugationRecipe> extends ProcessingRecipe.Factory<CentrifugationRecipeParams, R> {
		R create(CentrifugationRecipeParams params);
	}

	public static class Serializer<R extends CentrifugationRecipe> implements RecipeSerializer<R> {
		private final MapCodec<R> codec;
		private final StreamCodec<RegistryFriendlyByteBuf, R> streamCodec;

		public Serializer(Factory<R> factory) {
			this.codec = ProcessingRecipe.codec(factory, CentrifugationRecipeParams.CODEC);
			this.streamCodec = ProcessingRecipe.streamCodec(factory, CentrifugationRecipeParams.STREAM_CODEC);
		}

		@Override
		public MapCodec<R> codec() {
			return codec;
		}

		@Override
		public StreamCodec<RegistryFriendlyByteBuf, R> streamCodec() {
			return streamCodec;
		}
	}
}
