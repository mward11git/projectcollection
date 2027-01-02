package net.sfy.projectcollection.blockentity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.sfy.projectcollection.ProjectCollection;
import net.sfy.projectcollection.block.ModBlocks;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(
                    Registries.BLOCK_ENTITY_TYPE,
                    ProjectCollection.MODID
            );

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EnergyCollectorBlockEntity>>
            ENERGY_COLLECTOR = BLOCK_ENTITY_TYPES.register(
            "energy_collector",
            () -> BlockEntityType.Builder.of(
                    EnergyCollectorBlockEntity::new,
                    ModBlocks.ENERGY_COLLECTOR_MK1.get(),
                    ModBlocks.ENERGY_COLLECTOR_MK2.get(),
                    ModBlocks.ENERGY_COLLECTOR_MK3.get(),
                    ModBlocks.ENERGY_COLLECTOR_MK4.get(),
                    ModBlocks.ENERGY_COLLECTOR_MK5.get(),
                    ModBlocks.ENERGY_COLLECTOR_MK6.get(),
                    ModBlocks.ENERGY_COLLECTOR_MK7.get(),
                    ModBlocks.ENERGY_COLLECTOR_MK8.get(),
                    ModBlocks.ENERGY_COLLECTOR_MK9.get(),
                    ModBlocks.ENERGY_COLLECTOR_MK10.get(),
                    ModBlocks.ENERGY_COLLECTOR_MK11.get(),
                    ModBlocks.ENERGY_COLLECTOR_MK12.get(),
                    ModBlocks.ENERGY_COLLECTOR_MK13.get(),
                    ModBlocks.ENERGY_COLLECTOR_MK14.get(),
                    ModBlocks.ENERGY_COLLECTOR_MK15.get(),
                    ModBlocks.ENERGY_COLLECTOR_MK16.get()
            ).build(null)
    );

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AntimatterRelayBlockEntity>>
            ANTIMATTER_RELAY = BLOCK_ENTITY_TYPES.register("antimatter_relay",
            () -> BlockEntityType.Builder.of(
                    AntimatterRelayBlockEntity::new,
                    ModBlocks.ANTIMATTER_RELAY_MK1.get()
            ).build(null)
    );

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EmcLinkBlockEntity>>
    EMC_LINK = BLOCK_ENTITY_TYPES.register("emc_link",
            () -> BlockEntityType.Builder.of(
                    EmcLinkBlockEntity::new,
                    ModBlocks.ENERGY_EMC_LINK.get()
            ).build(null)
    );

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITY_TYPES.register(eventBus);
    }
}
