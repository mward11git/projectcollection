package net.sfy.projectcollection.blockentity;

import moze_intel.projecte.api.capabilities.IKnowledgeProvider;
import moze_intel.projecte.api.capabilities.PECapabilities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.sfy.projectcollection.block.EnergyCollectorBlock;
import net.sfy.projectcollection.emc.EmcSyncManager;

import java.math.BigInteger;
import java.util.UUID;

public class EnergyCollectorBlockEntity extends BlockEntity {

    private UUID ownerUUID;
    private int tickCounter = 0;

    public EnergyCollectorBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntities.ENERGY_COLLECTOR.get(),  blockPos, blockState);
    }

    public void setOwner(UUID ownerUUID) {
        this.ownerUUID = ownerUUID;
        setChanged();
    }

    public static void tick(
            ServerLevel level,
            BlockPos blockPos,
            BlockState blockState,
            EnergyCollectorBlockEntity collectorBlockEntity
    ) {
        if (collectorBlockEntity.ownerUUID == null) {
            return;
        }

        ServerPlayer owner = level.getServer()
                .getPlayerList()
                .getPlayer(collectorBlockEntity.ownerUUID);

        if(owner == null) {
            return;
        }
        collectorBlockEntity.tickCounter++;

        if (collectorBlockEntity.tickCounter >= 20) {
            collectorBlockEntity.tickCounter = 0;

IKnowledgeProvider knowledge =
        owner.getCapability(PECapabilities.KNOWLEDGE_CAPABILITY);

            if (knowledge != null && blockState.getBlock() instanceof EnergyCollectorBlock energyCollectorBlock) {
                long emcCycle = energyCollectorBlock.getEmcCycle();
                knowledge.setEmc(
                        knowledge.getEmc().add(BigInteger.valueOf(emcCycle))
                );
                // knowledge.syncEmc(owner);
                EmcSyncManager.markDirty(owner);
            }
            collectorBlockEntity.setChanged();
        }
    }

    @Override
    protected void saveAdditional(
            CompoundTag tag,
            HolderLookup.Provider registries
    ) {
        super.saveAdditional(tag, registries);

        if (ownerUUID != null) {
            tag.putUUID("ownerUUID", ownerUUID);
        }

        tag.putInt("tickCounter", tickCounter);
    }

    @Override
    protected void loadAdditional(
            CompoundTag tag,
            HolderLookup.Provider registries
    ) {
        super.loadAdditional(tag, registries);

        ownerUUID = tag.hasUUID("ownerUUID")
                ? tag.getUUID("ownerUUID")
                : null;

        tickCounter = tag.getInt("tickCounter");
    }
}