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
    private static boolean loggedRender = false;

    @Override
    public void onInitializeClient() {
        // Vẽ khi không mở màn hình nào (HUD thường)
        HudRenderCallback.EVENT.register((ctx, tick) -> draw(ctx));

        // Vẽ lên mọi màn hình
        ScreenEvents.AFTER_INIT.register((client, screen, w, h) ->
            ScreenEvents.afterRender(screen).register((s, ctx, mouseX, mouseY, delta) -> {
                if (!loggedRender) {
                    loggedRender = true;
                    LOG.info("[CoordHud] afterRender chay tren {}", s.getClass().getName());
                }
                draw(ctx);
            })
        );

        // Dự phòng: hiện tọa độ trên thanh tiêu đề cửa sổ + ghi log tên màn hình
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            String name = mc.currentScreen == null ? "none" : mc.currentScreen.getClass().getName();
            if (!name.equals(lastScreen)) {
                lastScreen = name;
                LOG.info("[CoordHud] screen = {}", name);
            }
            ClientPlayerEntity p = mc.player;
            if (p == null) return;
            String title = String.format("Minecraft | XYZ: %.1f / %.1f / %.1f", p.getX(), p.getY(), p.getZ());
            if (!title.equals(lastTitle)) {
                lastTitle = title;
                mc.getWindow().setTitle(title);
            }
        });
    }

    private static void draw(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientPlayerEntity p = mc.player;
        if (p == null) return;

        String text = String.format("XYZ: %.1f / %.1f / %.1f", p.getX(), p.getY(), p.getZ());
        ctx.fill(4, 4, 8 + mc.textRenderer.getWidth(text), 16, 0x90000000);
        ctx.drawTextWithShadow(mc.textRenderer, text, 6, 6, 0xFFFFFFFF);
    }
}
