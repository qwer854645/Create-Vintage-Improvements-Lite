package com.negodya1.vintageimprovements.compat.jei;

import com.negodya1.vintageimprovements.VintageBlocks;
import com.negodya1.vintageimprovements.VintageImprovements;
import com.negodya1.vintageimprovements.VintageRecipes;
import com.negodya1.vintageimprovements.VintageRecipesList;
import com.negodya1.vintageimprovements.compat.jei.category.CentrifugationCategory;
import com.negodya1.vintageimprovements.compat.jei.category.GrinderPolishingCategory;
import com.negodya1.vintageimprovements.compat.jei.category.GrinderSandpaperPolishingCategory;
import com.negodya1.vintageimprovements.compat.jei.category.LeavesVibratingCategory;
import com.negodya1.vintageimprovements.compat.jei.category.PressurizingCategory;
import com.negodya1.vintageimprovements.compat.jei.category.UnpackingCategory;
import com.negodya1.vintageimprovements.compat.jei.category.VacuumizingCategory;
import com.negodya1.vintageimprovements.compat.jei.category.VibratingCategory;
import com.negodya1.vintageimprovements.content.kinetics.centrifuge.CentrifugationRecipe;
import com.negodya1.vintageimprovements.content.kinetics.grinder.PolishingRecipe;
import com.negodya1.vintageimprovements.content.kinetics.vibration.LeavesVibratingRecipe;
import com.negodya1.vintageimprovements.content.kinetics.vibration.VibratingRecipe;
import com.negodya1.vintageimprovements.infrastructure.config.VCRecipes;
import com.negodya1.vintageimprovements.infrastructure.config.VintageConfig;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.compat.jei.CreateJEI;
import com.simibubi.create.compat.jei.DoubleItemIcon;
import com.simibubi.create.compat.jei.EmptyBackground;
import com.simibubi.create.compat.jei.ItemIcon;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory.Factory;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory.Info;
import com.simibubi.create.content.equipment.sandPaper.SandPaperPolishingRecipe;
import com.simibubi.create.content.processing.basin.BasinRecipe;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import javax.annotation.Nonnull;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.runtime.IIngredientManager;
import net.createmod.catnip.config.ConfigBase.ConfigBool;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;

import static com.simibubi.create.compat.jei.CreateJEI.consumeAllRecipes;

@JeiPlugin
public class VintageJEI implements IModPlugin {
   private static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath("vintageimprovements", "jei_plugin");
   public IIngredientManager ingredientManager;
   final List<CreateRecipeCategory<?>> ALL = new ArrayList<>();

   @Nonnull
   public ResourceLocation getPluginUid() {
      return ID;
   }

   public void registerCategories(IRecipeCategoryRegistration registration) {
      this.ALL.clear();
      this.ALL
         .add(
            this.builder(PolishingRecipe.class)
               .addTypedRecipes(VintageRecipes.POLISHING::getType)
               .catalyst(VintageBlocks.BELT_GRINDER::get)
               .itemIcon((ItemLike)VintageBlocks.BELT_GRINDER.get())
               .emptyBackground(177, 85)
               .build("polishing", GrinderPolishingCategory::new)
         );
      this.ALL
         .add(
            this.builder(BasinRecipe.class)
               .addTypedRecipes(VintageRecipes.VACUUMIZING::getType)
               .catalyst(VintageBlocks.VACUUM_CHAMBER::get)
               .catalyst(AllBlocks.BASIN::get)
               .doubleItemIcon((ItemLike)VintageBlocks.VACUUM_CHAMBER.get(), (ItemLike)AllBlocks.BASIN.get())
               .emptyBackground(177, 103)
               .build("vacuumizing", VacuumizingCategory::new)
         );
      this.ALL
         .add(
            this.builder(BasinRecipe.class)
               .addTypedRecipes(VintageRecipes.PRESSURIZING::getType)
               .catalyst(VintageBlocks.VACUUM_CHAMBER::get)
               .catalyst(AllBlocks.BASIN::get)
               .doubleItemIcon((ItemLike)VintageBlocks.VACUUM_CHAMBER.get(), (ItemLike)AllBlocks.BASIN.get())
               .emptyBackground(177, 103)
               .build("pressurizing", PressurizingCategory::new)
         );
      this.ALL
         .add(
            this.builder(VibratingRecipe.class)
               .addTypedRecipes(VintageRecipes.VIBRATING::getType)
               .catalyst(VintageBlocks.VIBRATING_TABLE::get)
               .itemIcon(VintageBlocks.VIBRATING_TABLE)
               .emptyBackground(177, 70)
               .build("vibrating", VibratingCategory::new)
         );
      this.ALL
         .add(
            this.builder(CentrifugationRecipe.class)
               .addTypedRecipes(VintageRecipes.CENTRIFUGATION::getType)
               .catalyst(VintageBlocks.CENTRIFUGE::get)
               .catalyst(AllBlocks.BASIN::get)
               .itemIcon(VintageBlocks.CENTRIFUGE)
               .emptyBackground(177, 113)
               .build("centrifugation", CentrifugationCategory::new)
         );
      this.ALL
         .add(
            this.builder(SandPaperPolishingRecipe.class)
               .enableWhen(c -> c.allowSandpaperPolishingOnGrinder)
               .addAllRecipesIf(r -> r instanceof SandPaperPolishingRecipe && VintageRecipesList.isPolishing(r))
               .catalyst(VintageBlocks.BELT_GRINDER::get)
               .doubleItemIcon((ItemLike)VintageBlocks.BELT_GRINDER.get(), AllItems.SAND_PAPER)
               .emptyBackground(177, 85)
               .build("grinder_sandpaper_polishing", GrinderSandpaperPolishingCategory::new)
         );
      this.ALL
         .add(
            this.builder(CraftingRecipe.class)
               .enableWhen(c -> c.allowUnpackingOnVibratingTable)
               .addRecipeListConsumer(recipes -> {
                  List<RecipeHolder<?>> allRecipes = new ArrayList<>();
                  consumeAllRecipes(allRecipes::add);
                  recipes.addAll(VintageRecipesList.findUnpackingRecipes(allRecipes, RegistryAccess.EMPTY));
               })
               .catalyst(VintageBlocks.VIBRATING_TABLE::get)
               .doubleItemIcon((ItemLike)VintageBlocks.VIBRATING_TABLE.get(), Blocks.IRON_BLOCK)
               .emptyBackground(177, 70)
               .build("unpacking", UnpackingCategory::new)
         );
      this.ALL
         .add(
            this.builder(LeavesVibratingRecipe.class)
               .enableWhen(c -> c.allowVibratingLeaves)
               .addTypedRecipes(VintageRecipes.LEAVES_VIBRATING::getType)
               .catalyst(VintageBlocks.VIBRATING_TABLE::get)
               .doubleItemIcon((ItemLike)VintageBlocks.VIBRATING_TABLE.get(), Blocks.OAK_LEAVES)
               .emptyBackground(177, 70)
               .build("leaves_vibrating", LeavesVibratingCategory::new)
         );
      ALL.forEach(category -> registration.addRecipeCategories(category));
   }

   public void registerRecipes(IRecipeRegistration registration) {
      this.ingredientManager = registration.getIngredientManager();
      int polishingCount = CreateJEI.getTypedRecipes(VintageRecipes.POLISHING.getType()).size();
      int vibratingCount = CreateJEI.getTypedRecipes(VintageRecipes.VIBRATING.getType()).size();
      int leavesVibratingCount = CreateJEI.getTypedRecipes(VintageRecipes.LEAVES_VIBRATING.getType()).size();
      int pressurizingCount = CreateJEI.getTypedRecipes(VintageRecipes.PRESSURIZING.getType()).size();
      int centrifugationCount = CreateJEI.getTypedRecipes(VintageRecipes.CENTRIFUGATION.getType()).size();
      int vacuumizingCount = CreateJEI.getTypedRecipes(VintageRecipes.VACUUMIZING.getType()).size();
      VintageImprovements.logThis(
         "JEI typed recipe counts: polishing="
            + polishingCount
            + ", vibrating="
            + vibratingCount
            + ", leaves_vibrating="
            + leavesVibratingCount
            + ", pressurizing="
            + pressurizingCount
            + ", centrifugation="
            + centrifugationCount
            + ", vacuumizing="
            + vacuumizingCount
      );
      this.ALL.forEach(c -> c.registerRecipes(registration));
   }

   public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
      this.ALL.forEach(c -> c.registerCatalysts(registration));
   }

   private <T extends Recipe<?>> VintageJEI.CategoryBuilder<T> builder(Class<? extends T> recipeClass) {
      return new VintageJEI.CategoryBuilder<>(recipeClass);
   }

   private class CategoryBuilder<T extends Recipe<?>> {
      private final Class<? extends T> recipeClass;
      private Predicate<VCRecipes> predicate = cRecipes -> true;
      private IDrawable background;
      private IDrawable icon;
      private final List<Consumer<List<RecipeHolder<T>>>> recipeListConsumers = new ArrayList<>();
      private final List<Supplier<? extends ItemStack>> catalysts = new ArrayList<>();

      public CategoryBuilder(Class<? extends T> recipeClass) {
         this.recipeClass = recipeClass;
      }

      public VintageJEI.CategoryBuilder<T> addRecipeListConsumer(Consumer<List<RecipeHolder<T>>> consumer) {
         this.recipeListConsumers.add(consumer);
         return this;
      }

      public VintageJEI.CategoryBuilder<T> enableWhen(Function<VCRecipes, ConfigBool> configValue) {
         this.predicate = c -> (Boolean)configValue.apply(c).get();
         return this;
      }

      public VintageJEI.CategoryBuilder<T> addTypedRecipes(Supplier<RecipeType<? extends T>> recipeType) {
         return this.addRecipeListConsumer(recipes -> CreateJEI.consumeTypedRecipes(holder -> {
               if (this.recipeClass.isInstance(holder.value())) {
                  @SuppressWarnings("unchecked")
                  RecipeHolder<T> typed = (RecipeHolder<T>) holder;
                  recipes.add(typed);
               }
            }, recipeType.get()));
      }

      public VintageJEI.CategoryBuilder<T> catalystStack(Supplier<ItemStack> supplier) {
         this.catalysts.add(supplier);
         return this;
      }

      public VintageJEI.CategoryBuilder<T> catalyst(Supplier<ItemLike> supplier) {
         return this.catalystStack(() -> new ItemStack(supplier.get().asItem()));
      }

      public VintageJEI.CategoryBuilder<T> icon(IDrawable icon) {
         this.icon = icon;
         return this;
      }

      public VintageJEI.CategoryBuilder<T> itemIcon(ItemLike item) {
         this.icon(new ItemIcon(() -> new ItemStack(item)));
         return this;
      }

      public VintageJEI.CategoryBuilder<T> doubleItemIcon(ItemLike item1, ItemLike item2) {
         this.icon(new DoubleItemIcon(() -> new ItemStack(item1), () -> new ItemStack(item2)));
         return this;
      }

      public VintageJEI.CategoryBuilder<T> background(IDrawable background) {
         this.background = background;
         return this;
      }

      public VintageJEI.CategoryBuilder<T> emptyBackground(int width, int height) {
         this.background(new EmptyBackground(width, height));
         return this;
      }

      public VintageJEI.CategoryBuilder<T> addAllRecipesIf(Predicate<Recipe<?>> pred) {
         return this.addRecipeListConsumer(recipes -> CreateJEI.consumeAllRecipes(recipeHolder -> {
               Recipe<?> recipe = recipeHolder.value();
               if (pred.test(recipe) && this.recipeClass.isInstance(recipe)) {
                  @SuppressWarnings("unchecked")
                  RecipeHolder<T> typed = (RecipeHolder<T>) recipeHolder;
                  recipes.add(typed);
               }
            }));
      }

      public VintageJEI.CategoryBuilder<T> addAllRecipesIf(Predicate<Recipe<?>> pred, Function<RecipeHolder<?>, RecipeHolder<T>> converter) {
         return this.addRecipeListConsumer(recipes -> CreateJEI.consumeAllRecipes(recipeHolder -> {
               if (pred.test(recipeHolder.value())) {
                  recipes.add(converter.apply(recipeHolder));
               }
            }));
      }

      public CreateRecipeCategory<T> build(String name, Factory<T> factory) {
         Supplier<List<RecipeHolder<T>>> recipesSupplier;
         if (this.predicate.test(VintageConfig.server().recipes)) {
            recipesSupplier = () -> {
               List<RecipeHolder<T>> recipes = new ArrayList<>();

               for (Consumer<List<RecipeHolder<T>>> consumer : this.recipeListConsumers) {
                  consumer.accept(recipes);
               }

               return recipes;
            };
         } else {
            recipesSupplier = () -> Collections.emptyList();
         }

         Info<T> info = new Info(
            mezz.jei.api.recipe.RecipeType.createRecipeHolderType(VintageImprovements.asResource(name)),
            Component.translatable("vintageimprovements.recipe." + name),
            this.background,
            this.icon,
            recipesSupplier,
            this.catalysts
         );
         return factory.create(info);
      }
   }
}
