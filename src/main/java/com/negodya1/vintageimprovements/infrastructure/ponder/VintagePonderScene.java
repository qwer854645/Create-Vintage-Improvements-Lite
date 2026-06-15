package com.negodya1.vintageimprovements.infrastructure.ponder;

import com.negodya1.vintageimprovements.VintageBlocks;
import com.negodya1.vintageimprovements.VintageImprovements;
import com.negodya1.vintageimprovements.VintageItems;
import com.negodya1.vintageimprovements.infrastructure.ponder.scenes.*;
import com.simibubi.create.infrastructure.ponder.AllCreatePonderTags;
import com.tterrag.registrate.util.entry.ItemProviderEntry;
import com.tterrag.registrate.util.entry.RegistryEntry;
import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper;
import net.createmod.ponder.foundation.registration.PonderTagRegistry;
import net.minecraft.resources.ResourceLocation;

public class VintagePonderScene {

    public static void register(PonderSceneRegistrationHelper<ResourceLocation> helper) {
        PonderSceneRegistrationHelper<ItemProviderEntry<?, ?>> HELPER = helper.withKeyFunction(RegistryEntry::getId);
        HELPER.forComponents(VintageBlocks.BELT_GRINDER)
                .addStoryBoard("belt_grinder/processing", BeltGrinderScenes::processing, AllCreatePonderTags.KINETIC_APPLIANCES);

        HELPER.forComponents(VintageBlocks.VACUUM_CHAMBER)
                .addStoryBoard("vacuum_chamber/processing", VacuumChamberScenes::processing, AllCreatePonderTags.KINETIC_APPLIANCES);
        HELPER.forComponents(VintageBlocks.VACUUM_CHAMBER)
                .addStoryBoard("vacuum_chamber/secondary", VacuumChamberScenes::secondary, AllCreatePonderTags.KINETIC_APPLIANCES);

        HELPER.forComponents(VintageBlocks.VIBRATING_TABLE)
                .addStoryBoard("vibrating_table/processing", VibratingTableScenes::processing, AllCreatePonderTags.KINETIC_APPLIANCES);

        HELPER.forComponents(VintageBlocks.CENTRIFUGE)
                .addStoryBoard("centrifuge/processing", CentrifugeScenes::processing, AllCreatePonderTags.KINETIC_APPLIANCES);
        HELPER.forComponents(VintageBlocks.CENTRIFUGE)
                .addStoryBoard("centrifuge/redstone", CentrifugeScenes::redstone, AllCreatePonderTags.KINETIC_APPLIANCES);

        HELPER.addStoryBoard(VintageItems.REDSTONE_MODULE, "centrifuge/redstone", CentrifugeScenes::redstone, AllCreatePonderTags.REDSTONE);

    }
}
