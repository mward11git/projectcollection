package net.sfy.projectcollection.blockentity;


import moze_intel.projecte.api.capabilities.block_entity.IEmcStorage;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.sfy.projectcollection.block.EnergyCollectorBlock;

public class EnergyCollectorBlockEntity extends BlockEntity implements IEmcStorage {

    private int tickCounter = 0;
    private long storedEmc;

    public EnergyCollectorBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntities.ENERGY_COLLECTOR.get(), blockPos, blockState);
    }

    @Override
    public long getStoredEmc() {
        return storedEmc;
    }

    @Override
    public long getMaximumEmc() {
        return getBlockState().getBlock() instanceof EnergyCollectorBlock collector
                ? collector.getMaxEmc()
                : 0L;
    }

    @Override
    public long extractEmc(long amount, EmcAction action) {
        long extracted = Math.min(amount, storedEmc);
        if (extracted <= 0) return 0L;
        if (action.execute()) {
            storedEmc -= extracted;
            setChanged();
        }
        return extracted;
    }

    @Override
    public long insertEmc(long amount, EmcAction action) {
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
            EnergyCollectorBlockEntity collectorBlockEntity
    ) {
        collectorBlockEntity.tickCounter++;

        if (collectorBlockEntity.tickCounter >= 20) {
            collectorBlockEntity.tickCounter = 0;

            if (blockState.getBlock() instanceof EnergyCollectorBlock collector) {
                collectorBlockEntity.insertEmc(collector.getEmcCycle(), EmcAction.EXECUTE);
            }
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putLong("storedEmc", storedEmc);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        storedEmc = tag.getLong("storedEmc");
    }
}
