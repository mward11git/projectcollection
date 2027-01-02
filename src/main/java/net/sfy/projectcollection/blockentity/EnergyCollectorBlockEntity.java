package net.sfy.projectcollection.blockentity;


import moze_intel.projecte.api.capabilities.PECapabilities;
import moze_intel.projecte.api.capabilities.block_entity.IEmcStorage;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.sfy.projectcollection.block.AntimatterRelayBlock;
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


    private static IEmcStorage getNeighborStorage(ServerLevel level, BlockPos blockPos, Direction direction) {
        return level.getCapability(
                PECapabilities.EMC_STORAGE_CAPABILITY,
                blockPos.relative(direction),
                direction.getOpposite()
        );
    }

    private void transferToNeighbors(ServerLevel level, BlockPos blockPos) {
        if (storedEmc <= 0) {
            return;
        }

        // Dump into non-collector storages first
        for (Direction direction : Direction.values()) {
            if (storedEmc <= 0) return;
            IEmcStorage neighbor = getNeighborStorage(level, blockPos, direction);
            if (neighbor == null || neighbor instanceof EnergyCollectorBlockEntity) continue;

            long accepted = neighbor.insertEmc(storedEmc, IEmcStorage.EmcAction.SIMULATE);
            if (accepted <= 0) continue;

            long moved = extractEmc(accepted, IEmcStorage.EmcAction.EXECUTE);
            if (moved > 0) {
                neighbor.insertEmc(moved, IEmcStorage.EmcAction.EXECUTE);
            }
        }

        // Diffuse toward adjacent collectors: move half the difference so values equalize instead of bounce.
        for (Direction direction : Direction.values()) {
            if (storedEmc <= 0) return;
            IEmcStorage neighbor = getNeighborStorage(level, blockPos, direction);
            if (!(neighbor instanceof EnergyCollectorBlockEntity other)) continue;

            long diff = storedEmc - other.getStoredEmc();
            if (diff <= 1) continue;

            long amount = diff / 2;
            long accepted = neighbor.insertEmc(amount, IEmcStorage.EmcAction.SIMULATE);
            if (accepted <= 0) continue;

            long moved = extractEmc(accepted, IEmcStorage.EmcAction.EXECUTE);
            if (moved > 0) {
                neighbor.insertEmc(moved, IEmcStorage.EmcAction.EXECUTE);
            }
        }
    }

    private static long getRelayBonus(ServerLevel level, BlockPos pos) {
        long bonus = 0;
        for (Direction direction : Direction.values()) {
            if (level.getBlockState(pos.relative(direction)).getBlock() instanceof AntimatterRelayBlock relay) {
                bonus += relay.getEmcBonus();
            }
        }
        return bonus;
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

            // TODO: split output across multiple adjacent containers
            collectorBlockEntity.transferToNeighbors(level, blockPos);
            if (blockState.getBlock() instanceof EnergyCollectorBlock collector) {
                long generated = collector.getEmcCycle() + getRelayBonus(level, blockPos);
                collectorBlockEntity.insertEmc(generated, IEmcStorage.EmcAction.EXECUTE);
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
