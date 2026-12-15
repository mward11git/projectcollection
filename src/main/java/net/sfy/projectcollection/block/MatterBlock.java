package net.sfy.projectcollection.block;

import moze_intel.projecte.gameObjs.blocks.IMatterBlock;
import moze_intel.projecte.gameObjs.IMatterType;

import net.minecraft.world.level.block.Block;

public class MatterBlock extends Block implements IMatterBlock {

    private final IMatterType matterType;

    public MatterBlock(Properties properties, IMatterType matterType) {
        super(properties);
        this.matterType = matterType;
    }

    @Override
    public IMatterType getMatterType() {
        return matterType;
    }
}