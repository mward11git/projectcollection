package net.sfy.projectcollection.block;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.sfy.projectcollection.blockentity.AntimatterRelayBlockEntity;
import net.sfy.projectcollection.blockentity.EnergyCollectorBlockEntity;
import net.sfy.projectcollection.blockentity.ModBlockEntities;
import org.jetbrains.annotations.Nullable;

public class AntimatterRelayBlock extends BaseEntityBlock {
    private final long emcBonus;

    public static final MapCodec<AntimatterRelayBlock> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    BlockBehaviour.propertiesCodec(),
                    Codec.LONG.fieldOf("emc_bonus").forGetter(AntimatterRelayBlock::getEmcBonus)
            ).apply(instance, AntimatterRelayBlock::new)
    );

    public AntimatterRelayBlock(Properties properties, long emcBonus) {
        super(properties);
        this.emcBonus = emcBonus;
    }

    public long getEmcBonus() {
        return emcBonus;
    }
    public long getTransferLimit() {
        return emcBonus * 64L;
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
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
                ModBlockEntities.ANTIMATTER_RELAY.get(),
                (world, blockPos, blockState, antimatterRelayBlockEntity) ->
                        AntimatterRelayBlockEntity.tick(
                                (ServerLevel) world,
                                blockPos,
                                blockState,
                                antimatterRelayBlockEntity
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
        return new AntimatterRelayBlockEntity(blockPos, blockState);
    }
}
