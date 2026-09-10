package com.negodya1.vintageimprovements;

import com.negodya1.vintageimprovements.content.kinetics.centrifuge.CentrifugeBlockEntity;
import com.negodya1.vintageimprovements.content.kinetics.centrifuge.CentrifugeVisual;
import com.negodya1.vintageimprovements.content.kinetics.centrifuge.CentrifugeRenderer;
import com.negodya1.vintageimprovements.content.kinetics.centrifuge.CentrifugeStructuralBlockEntity;
import com.negodya1.vintageimprovements.content.kinetics.grinder.GrinderBlockEntity;
import com.negodya1.vintageimprovements.content.kinetics.grinder.GrinderRenderer;
import com.negodya1.vintageimprovements.content.kinetics.grinder.GrinderVisual;
import com.negodya1.vintageimprovements.content.kinetics.vacuum_chamber.VacuumChamberBlockEntity;
import com.negodya1.vintageimprovements.content.kinetics.vacuum_chamber.VacuumChamberVisual;
import com.negodya1.vintageimprovements.content.kinetics.vacuum_chamber.VacuumChamberRenderer;
import com.negodya1.vintageimprovements.content.kinetics.vibration.VibratingTableBlockEntity;
import com.negodya1.vintageimprovements.content.kinetics.vibration.VibratingTableRenderer;
import com.simibubi.create.content.kinetics.base.SingleAxisRotatingVisual;
import com.tterrag.registrate.util.entry.BlockEntityEntry;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

import static com.negodya1.vintageimprovements.VintageImprovements.MY_REGISTRATE;

public class VintageBlockEntity {
    public static final BlockEntityEntry<GrinderBlockEntity> GRINDER = MY_REGISTRATE
            .blockEntity("grinder", GrinderBlockEntity::new)
            .visual(() -> GrinderVisual::new)
            .validBlocks(VintageBlocks.BELT_GRINDER)
            .renderer(() -> GrinderRenderer::new)
            .register();
    public static final BlockEntityEntry<VacuumChamberBlockEntity> VACUUM = MY_REGISTRATE
            .blockEntity("vacuum_chamber", VacuumChamberBlockEntity::new)
            .visual(() -> VacuumChamberVisual::new)
            .validBlocks(VintageBlocks.VACUUM_CHAMBER)
            .renderer(() -> VacuumChamberRenderer::new)
            .register();
    public static final BlockEntityEntry<VibratingTableBlockEntity> VIBRATION = MY_REGISTRATE
            .blockEntity("vibration", VibratingTableBlockEntity::new)
            .visual(() -> SingleAxisRotatingVisual::shaft)
            .validBlocks(VintageBlocks.VIBRATING_TABLE)
            .renderer(() -> VibratingTableRenderer::new)
            .register();

    public static final BlockEntityEntry<CentrifugeBlockEntity> CENTRIFUGE = MY_REGISTRATE
            .blockEntity("centrifuge", CentrifugeBlockEntity::new)
            .visual(() -> CentrifugeVisual::new)
            .validBlocks(VintageBlocks.CENTRIFUGE)
            .renderer(() -> CentrifugeRenderer::new)
            .register();

    public static final BlockEntityEntry<CentrifugeStructuralBlockEntity> CENTRIFUGE_STRUCTURAL = MY_REGISTRATE
            .blockEntity("centrifuge_structural", CentrifugeStructuralBlockEntity::new)
            .validBlocks(VintageBlocks.CENTRIFUGE_STRUCTURAL)
            .register();

    public static void register() {}

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, GRINDER.get(), (be, side) -> be.inventory);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, VIBRATION.get(), (be, side) -> be.capability);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, CENTRIFUGE.get(), (be, side) -> be.capability);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, CENTRIFUGE_STRUCTURAL.get(), (be, side) -> {
            CentrifugeBlockEntity master = be.getMaster();
            return master != null ? master.capability : null;
        });

        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, VACUUM.get(), (be, side) -> be.getFluidCapability(side));
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, CENTRIFUGE.get(), (be, side) -> be.fluidCapability);
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, CENTRIFUGE_STRUCTURAL.get(), (be, side) -> {
            CentrifugeBlockEntity master = be.getMaster();
            return master != null ? master.fluidCapability : null;
        });
    }
}
