package com.negodya1.vintageimprovements;

import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.RecipeSchemaProvider;
import dev.latvian.mods.kubejs.recipe.component.BooleanComponent;
import dev.latvian.mods.kubejs.recipe.component.NumberComponent;
import dev.latvian.mods.kubejs.recipe.component.StringComponent;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class VintageDataGen {
    private static final ResourceLocation PROCESSING_WITH_TIME =
            ResourceLocation.fromNamespaceAndPath("create", "base/processing_with_time");

    public static void gatherData(GatherDataEvent event) {
        if (!event.includeServer()) {
            return;
        }

        event.addProvider(new RecipeSchemaProvider("Vintage Recipe Schemas", event) {
            @Override
            public void add(HolderLookup.Provider lookup) {
                addProcessingSchema("polishing",
                        NumberComponent.INT.otherKey("speed_limits").alt("speedLimits").optional(0),
                        BooleanComponent.BOOLEAN.otherKey("fragile").optional(false)
                );

                addProcessingSchema("vacuumizing",
                        NumberComponent.INT.otherKey("secondary_fluid_output").alt("secondaryFluidOutput").optional(-1),
                        NumberComponent.INT.otherKey("secondary_fluid_input").alt("secondaryFluidInput").optional(-1)
                );

                addProcessingSchema("vibrating");
                addProcessingSchema("leaves_vibrating");

                addProcessingSchema("centrifugation",
                        NumberComponent.INT.otherKey("minimal_rpm").alt("minimalRPM").optional(100)
                );

                addProcessingSchema("pressurizing",
                        NumberComponent.INT.otherKey("secondary_fluid_output").alt("secondaryFluidOutput").optional(-1),
                        NumberComponent.INT.otherKey("secondary_fluid_input").alt("secondaryFluidInput").optional(-1)
                );
            }

            private void addProcessingSchema(String recipeType, RecipeKey<?>... keys) {
                add(ResourceLocation.fromNamespaceAndPath(VintageImprovements.MODID, recipeType), builder -> {
                    builder.parent(PROCESSING_WITH_TIME);
                    if (keys.length > 0) {
                        builder.keys(keys);
                        builder.mergeData(true, false, false, false);
                    }
                });
            }
        });
    }
}
