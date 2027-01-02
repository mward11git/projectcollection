package net.sfy.projectcollection.block;

import com.mojang.serialization.MapCodec;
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
import net.minecraft.world.level.block.state.BlockState;
import net.sfy.projectcollection.blockentity.EmcLinkBlockEntity;
import net.sfy.projectcollection.blockentity.ModBlockEntities;
import org.jetbrains.annotations.Nullable;

public class EmcLinkBlock extends BaseEntityBlock {

    public long getMaxEmc() {
        return 1000000L;
    }

    public static final MapCodec<EmcLinkBlock> CODEC = simpleCodec(EmcLinkBlock::new);

    public EmcLinkBlock(Properties properties) {
        super(properties);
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
                EmcLinkBlockEntity emcLinkBlockEntity) {
            emcLinkBlockEntity.setOwner(player.getUUID());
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
                ModBlockEntities.EMC_LINK.get(),
                (world, blockPos, blockState, emcLinkBlockEntity) ->
                        EmcLinkBlockEntity.tick(
                                (ServerLevel) world,
                                blockPos,
                                blockState,
                                emcLinkBlockEntity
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
        return new EmcLinkBlockEntity(blockPos, blockState);
    }
}