package net.sfy.projectcollection.block;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.sfy.projectcollection.blockentity.EnergyCollectorBlockEntity;
import net.sfy.projectcollection.blockentity.ModBlockEntities;
import org.jetbrains.annotations.Nullable;

public class EnergyCollectorBlock extends BaseEntityBlock {
    private final long emcCycle;

    public static final MapCodec<EnergyCollectorBlock> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    BlockBehaviour.propertiesCodec(),
                    Codec.LONG.fieldOf("emc_cycle").forGetter(EnergyCollectorBlock::getEmcCycle)
            ).apply(instance, EnergyCollectorBlock::new)
    );

    public EnergyCollectorBlock(Properties properties, long emcCycle) {
        super(properties);
        this.emcCycle = emcCycle;
    }

    public long getEmcCycle() {
        return emcCycle;
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public void setPlacedBy(
            Level level,
            BlockPos blockPos,
            BlockState blockState,
            LivingEntity placer,
            ItemStack itemStack
    ) {
        super.setPlacedBy(level, blockPos, blockState, placer, itemStack);

        if (!level.isClientSide()
                && placer instanceof Player player
                && level.getBlockEntity(blockPos) instanceof
                EnergyCollectorBlockEntity energyCollectorBlockEntity) {
            energyCollectorBlockEntity.setOwner(player.getUUID());
        }
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level,
            BlockState state,
            BlockEntityType<T> type
    ) {
        return level instanceof ServerLevel
                ? createTickerHelper(
                type,
                ModBlockEntities.ENERGY_COLLECTOR.get(),
                (world, blockPos, blockState, energyCollectorBlockEntity) ->
                        EnergyCollectorBlockEntity.tick(
                                (ServerLevel) world,
                                blockPos,
                                blockState,
                                energyCollectorBlockEntity
                        )
        )
                : null;
    }

    @Override
    protected RenderShape getRenderShape(BlockState blockState) {
        return RenderShape.MODEL;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new EnergyCollectorBlockEntity(blockPos, blockState);
    }
}
