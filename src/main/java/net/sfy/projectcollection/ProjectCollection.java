package net.sfy.projectcollection;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(ProjectCollection.MODID)
public class ProjectCollection {
    public static final String MODID = "projectcollection";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ProjectCollection(IEventBus modEventBus, ModContainer modContainer) {
    }
}
