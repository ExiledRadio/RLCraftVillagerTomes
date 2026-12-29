package com.exiledradio.rlcraftvillagertomes.client;

import com.exiledradio.rlcraftvillagertomes.ledger.LedgerNetwork;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;

/**
 * A key for the bounty scroll, so it doesn't have to be a sneak-click with an empty hand.
 *
 * <p>Unbound by default, because every free key is already claimed by some mod in a big
 * pack. Players pick one under Controls. Sneak-clicking keeps working either way.
 */
public final class BountyKey {

    public static final KeyBinding KEY = new KeyBinding(
            "key.rlcraftvillagertomes.bounty", KeyConflictContext.IN_GAME, Keyboard.KEY_NONE,
            "key.categories.rlcraftvillagertomes");

    private BountyKey() {
    }

    public static void register() {
        ClientRegistry.registerKeyBinding(KEY);
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(BountyKey.class);
    }

    @SubscribeEvent
    public static void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft mc = Minecraft.getMinecraft();
        while (KEY.isPressed()) {
            if (mc.player == null || mc.currentScreen != null) {
                continue;
            }
            RayTraceResult hit = mc.objectMouseOver;
            if (hit != null && hit.typeOfHit == RayTraceResult.Type.ENTITY
                    && hit.entityHit instanceof EntityVillager) {
                LedgerNetwork.CHANNEL.sendToServer(
                        new LedgerNetwork.BountyKeyMessage(hit.entityHit.getEntityId()));
            }
        }
    }
}
