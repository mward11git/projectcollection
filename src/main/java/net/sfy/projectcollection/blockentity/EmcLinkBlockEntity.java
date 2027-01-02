package net.sfy.projectcollection.blockentity;

import moze_intel.projecte.api.capabilities.block_entity.IEmcStorage;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.sfy.projectcollection.block.EmcLinkBlock;
import java.util.UUID;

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
    ) {}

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
