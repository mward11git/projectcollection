package net.sfy.projectcollection.emc;

import moze_intel.projecte.api.capabilities.IKnowledgeProvider;
import moze_intel.projecte.api.capabilities.PECapabilities;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class EmcSyncManager {
    private static final Set<UUID> DIRTY_PLAYERS = new HashSet<>();

    public static void markDirty(ServerPlayer player) {
        DIRTY_PLAYERS.add(player.getUUID());
    }

    public static void syncPlayers(MinecraftServer server) {
        for (UUID uuid : DIRTY_PLAYERS) {
            ServerPlayer player = server.getPlayerList().getPlayer(uuid);
            if (player == null) {
                continue;
            }
            IKnowledgeProvider knowledge =
                    player.getCapability(PECapabilities.KNOWLEDGE_CAPABILITY);
            if (knowledge != null) {
                knowledge.syncEmc(player);
            }
        }
        DIRTY_PLAYERS.clear();
    }

    @SubscribeEvent
    public static void onServerStopped(ServerStoppedEvent event) {
        DIRTY_PLAYERS.clear();
    }
}