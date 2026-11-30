package com.example.coordhud;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;

public class CoordHudMod implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        // Vẽ khi không mở màn hình nào (HUD thường)
        HudRenderCallback.EVENT.register((ctx, tick) -> draw(ctx));

        // Vẽ lên MỌI màn hình, gồm cả hộp thoại login của AuthMe
        ScreenEvents.AFTER_INIT.register((client, screen, w, h) ->
            ScreenEvents.afterRender(screen).register((s, ctx, mouseX, mouseY, delta) -> draw(ctx))
        );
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
