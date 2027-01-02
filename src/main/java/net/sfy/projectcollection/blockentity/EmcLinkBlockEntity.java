package net.sfy.projectcollection.blockentity;

import moze_intel.projecte.api.capabilities.IKnowledgeProvider;
import moze_intel.projecte.api.capabilities.PECapabilities;
import moze_intel.projecte.api.capabilities.block_entity.IEmcStorage;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.sfy.projectcollection.block.AntimatterRelayBlock;
import net.sfy.projectcollection.block.EmcLinkBlock;
import net.sfy.projectcollection.emc.EmcSyncManager;
import java.util.UUID;
import java.math.BigInteger;

public class EmcLinkBlockEntity extends BlockEntity implements IEmcStorage {

    private UUID ownerUUID;
    private long storedEmc;
    private int tickCounter = 0;

    public EmcLinkBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntities.EMC_LINK.get(),  blockPos, blockState);
    }

    public void setOwner(UUID ownerUUID) {
        this.ownerUUID = ownerUUID;
        setChanged();
    }

    @Override
    public long getStoredEmc() {
        return storedEmc;
    }

    @Override
    public long getMaximumEmc() {
        return getBlockState().getBlock() instanceof EmcLinkBlock link
                ? link.getMaxEmc()
                : 1000000000L;
    }

    @Override
    public long extractEmc(long amount, IEmcStorage.EmcAction action) {
        long extracted = Math.min(amount, storedEmc);
        if (extracted <= 0) return 0L;
        if (action.execute()) {
            storedEmc -= extracted;
            setChanged();
        }
        return extracted;
    }

    @Override
    public long insertEmc(long amount, IEmcStorage.EmcAction action) {
        long space = getMaximumEmc() - storedEmc;
        long accepted = Math.clamp(space, 0L, amount);
        if (accepted <= 0) return 0L;
        if (action.execute()) {
            storedEmc += accepted;
            setChanged();
        }
        return accepted;
    }

    public static void tick(
            ServerLevel level,
            BlockPos blockPos,
            BlockState blockState,
            EmcLinkBlockEntity emcLinkBlockEntity
    ) {
        if (emcLinkBlockEntity.ownerUUID == null) {
            return;
        }

        ServerPlayer owner = level.getServer()
                .getPlayerList()
                .getPlayer(emcLinkBlockEntity.ownerUUID);

        if (owner == null) {
            return;
        }

        emcLinkBlockEntity.tickCounter++;
        if (emcLinkBlockEntity.tickCounter < 20) {
            return;
        }
        emcLinkBlockEntity.tickCounter = 0;

        // Pull EMC from adjacent storages
        for (Direction direction : Direction.values()) {
            BlockPos neighborPos = blockPos.relative(direction);
            IEmcStorage neighbor = level.getCapability(
                    PECapabilities.EMC_STORAGE_CAPABILITY,
                    neighborPos,
                    direction.getOpposite()
            );

            if (neighbor == null
                    || neighbor instanceof EmcLinkBlockEntity
                    || neighbor instanceof AntimatterRelayBlock) {
                continue;
            }

            long space = emcLinkBlockEntity.getNeededEmc();
            if (space <= 0) {
                break;
            }

            long moved = neighbor.extractEmc(space, IEmcStorage.EmcAction.EXECUTE);
            if (moved > 0) {
                emcLinkBlockEntity.insertEmc(moved, IEmcStorage.EmcAction.EXECUTE);
            }
        }

        // Export buffer into owner's knowledge.
        long stored = emcLinkBlockEntity.getStoredEmc();
        if (stored <= 0) {
            return;
        }

        IKnowledgeProvider knowledge = owner.getCapability(PECapabilities.KNOWLEDGE_CAPABILITY);
        if (knowledge == null) {
            return;
        }

        long extracted = emcLinkBlockEntity.extractEmc(stored, IEmcStorage.EmcAction.EXECUTE);
        if (extracted > 0) {
            knowledge.setEmc(knowledge.getEmc().add(BigInteger.valueOf(extracted)));
            EmcSyncManager.markDirty(owner);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putLong("storedEmc", storedEmc);
        if (ownerUUID != null) {
            tag.putUUID("owner", ownerUUID);
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        storedEmc = tag.getLong("storedEmc");
        ownerUUID = tag.hasUUID("owner") ? tag.getUUID("owner") : null;
    }
}
