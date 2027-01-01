package net.sfy.projectcollection.client;

import moze_intel.projecte.api.capabilities.IKnowledgeProvider;
import moze_intel.projecte.api.capabilities.PECapabilities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.sfy.projectcollection.ProjectCollection;

import java.math.BigInteger;

@EventBusSubscriber(
        modid = ProjectCollection.MODID,
        bus = EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public class EmcHudOverlay {

    private static BigInteger previousEmc = null;
    private static ClientLevel previousLevel = null;
    private static BigInteger emcSecond = BigInteger.ZERO;
    private static long lastUpdateTick = -1;

    @SubscribeEvent
    public static void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(
                ResourceLocation.fromNamespaceAndPath(
                        ProjectCollection.MODID,
                        "emc_overlay"
                ),
                (guiGraphics, deltaTracker) -> render(guiGraphics)
        );
    }

    private static void render(GuiGraphics guiGraphics) {
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player == null || minecraft.options.hideGui) {
            return;
        }
        if (minecraft.level == null) {
            return;
        }

        IKnowledgeProvider knowledge =
                minecraft.player.getCapability(
                        PECapabilities.KNOWLEDGE_CAPABILITY
                );

        if (knowledge == null) {
            return;
        }

        BigInteger emc = knowledge.getEmc();

        long currentTick = minecraft.level.getGameTime();

        if (minecraft.level != previousLevel) {
            previousLevel = minecraft.level;

            previousEmc = emc;
            emcSecond = BigInteger.ZERO;
            lastUpdateTick = currentTick;
        }

        if (lastUpdateTick < 0) {
            lastUpdateTick = currentTick;
            previousEmc = emc;
        }

        if (currentTick - lastUpdateTick >= 20) {
            emcSecond = emc.subtract(previousEmc);

            previousEmc = emc;
            lastUpdateTick = currentTick;
        }


        String text = "EMC: " + String.format("%,d", emc);

        if (emcSecond.signum() > 0) {
            text += " (+" + String.format("%,d", emcSecond) + "/s)";
        } else if (emcSecond.signum() < 0) {
            text += " (" + String.format("%,d", emcSecond) + "/s)";
        }

        if  (emc.signum() == 0) {
            return;
        }

        int x = 2;
        int y = 2;
        int padding = 3;
        int textWidth = minecraft.font.width(text);
        int textHeight = minecraft.font.lineHeight;

        guiGraphics.fill(
                x - padding,
                y - padding,
                x + textWidth + padding,
                y + textHeight + padding,
                0x88000000
        );

        guiGraphics.drawString(
                minecraft.font,
                Component.literal(text),
                x,
                y,
                0xFFFFFF,
                true
        );
    }
}