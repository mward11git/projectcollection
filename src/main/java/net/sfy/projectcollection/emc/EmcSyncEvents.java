package net.sfy.projectcollection.emc;

import net.neoforged.neoforge.event.tick.ServerTickEvent;

public class EmcSyncEvents {

    private static int tickCounter = 0;

    public static void onServerTick(ServerTickEvent.Post event) {

        tickCounter++;

        if (tickCounter >= 20) {
            tickCounter = 0;
            EmcSyncManager.syncPlayers(event.getServer());
        }
    }
}
