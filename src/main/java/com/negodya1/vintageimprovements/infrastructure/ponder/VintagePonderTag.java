package com.negodya1.vintageimprovements.infrastructure.ponder;

import com.negodya1.vintageimprovements.VintageBlocks;
import com.negodya1.vintageimprovements.VintageItems;
import com.simibubi.create.infrastructure.ponder.AllCreatePonderTags;
import com.tterrag.registrate.util.entry.RegistryEntry;
import net.createmod.ponder.api.registration.PonderTagRegistrationHelper;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.DeferredHolder;

public class VintagePonderTag {

	public static void register(PonderTagRegistrationHelper<ResourceLocation> helper) {
		PonderTagRegistrationHelper<RegistryEntry<?, ?>> registrateHelper = helper.withKeyFunction(DeferredHolder::getId);
		registrateHelper.addToTag(AllCreatePonderTags.KINETIC_APPLIANCES)
				.add(VintageBlocks.BELT_GRINDER)
				.add(VintageBlocks.VACUUM_CHAMBER)
				.add(VintageBlocks.VIBRATING_TABLE)
				.add(VintageBlocks.CENTRIFUGE);
		registrateHelper.addToTag(AllCreatePonderTags.REDSTONE)
				.add(VintageItems.REDSTONE_MODULE);
	}
}
