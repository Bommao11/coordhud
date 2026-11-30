package com.example.coordhud;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CoordHudMod implements ClientModInitializer {
    private static final Logger LOG = LoggerFactory.getLogger("coordhud");
    private static String lastScreen = "";
    private static String lastTitle = "";

    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((ctx, tick) -> draw(ctx));

        ScreenEvents.AFTER_INIT.register((client, screen, w, h) ->
            ScreenEvents.afterRender(screen).register((s, ctx, mouseX, mouseY, delta) -> draw(ctx))
        );

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            String name = mc.currentScreen == null ? "none" : mc.currentScreen.getClass().getName();
            ClientPlayerEntity p = mc.player;
            String key = name + "|" + (p != null);
            if (!key.equals(lastScreen)) {
                lastScreen = key;
                LOG.info("[CoordHud] screen = {} player = {}", name, p != null);
            }
            String title = (p == null)
                ? "Minecraft | CHUA CO NGUOI CHOI | " + name
                : String.format("Minecraft | XYZ: %.1f / %.1f / %.1f", p.getX(), p.getY(), p.getZ());
            if (!title.equals(lastTitle)) {
                lastTitle = title;
                mc.getWindow().setTitle(title);
            }
        });
    }

    private static void draw(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientPlayerEntity p = mc.player;
        String text = (p == null)
            ? "XYZ: chua co du lieu (chua vao the gioi)"
            : String.format("XYZ: %.1f / %.1f / %.1f", p.getX(), p.getY(), p.getZ());
        ctx.fill(4, 4, 8 + mc.textRenderer.getWidth(text), 16, 0x90000000);
        ctx.drawTextWithShadow(mc.textRenderer, text, 6, 6, 0xFFFFFFFF);
    }
}
