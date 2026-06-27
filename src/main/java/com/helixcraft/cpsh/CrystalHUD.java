package com.helixcraft.cpsh;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public class CrystalHUD {
    public static final float MIN_SCALE = 0.5f;
    public static final float MAX_SCALE = 3.0f;

    private float x = 0.95f;
    private float y = 0.5f;
    private float scale = 1.0f;

    private final CrystalCounter counter;

    public CrystalHUD(CrystalCounter counter) {
        this.counter = counter;
    }

    public void render(DrawContext drawContext, RenderTickCounter tickCounter) {
        if (CrystalPerSecondHUD.getConfig() == null) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.getWindow() == null) return;

        renderHud(drawContext, client, counter.getCurrentCount(), false, CrystalPerSecondHUD.getConfig(), false);
    }

    public void renderHud(DrawContext drawContext, MinecraftClient client, int cps, boolean editorMode, HUDConfig config, boolean transforming) {
        int screenWidth = client.getWindow().getScaledWidth();
        int screenHeight = client.getWindow().getScaledHeight();

        int posX = (int) (x * screenWidth);
        int posY = (int) (y * screenHeight);

        String displayText = config.showCpsLabel() ? cps + " CPS" : String.valueOf(cps);

        int textWidth = client.textRenderer.getWidth(displayText);
        int textHeight = client.textRenderer.fontHeight;

        int boxWidth = (int) ((textWidth + 16) * scale);
        int boxHeight = (int) ((textHeight + 8) * scale);

        int renderX = posX - boxWidth / 2;
        int renderY = posY - boxHeight / 2;

        if (config.hasBackground()) {
            drawContext.fill(renderX, renderY, renderX + boxWidth, renderY + boxHeight, 0x80000000);
        }

        if (config.hasBorders()) {
            drawContext.fill(renderX - 1, renderY - 1, renderX + boxWidth + 1, renderY, 0xFFFFFFFF);
            drawContext.fill(renderX - 1, renderY + boxHeight, renderX + boxWidth + 1, renderY + boxHeight + 1, 0xFFFFFFFF);
            drawContext.fill(renderX - 1, renderY, renderX, renderY + boxHeight, 0xFFFFFFFF);
            drawContext.fill(renderX + boxWidth, renderY, renderX + boxWidth + 1, renderY + boxHeight, 0xFFFFFFFF);
        }

        var matrices = drawContext.getMatrices();
        matrices.push();
        matrices.translate(renderX, renderY, 0);
        matrices.scale(scale, scale, 1.0f);
        int textColor = config.greenWhenActive() && cps > 0 ? 0x00FF00 : 0xFFFFFFFF;
        drawContext.drawText(client.textRenderer, displayText, 4, 4, textColor, config.hasTextShadow());
        matrices.pop();

        if (editorMode) {
            if (transforming) {
                drawContext.fill(renderX - 2, renderY - 2, renderX + boxWidth + 2, renderY - 1, 0xFF888888);
                drawContext.fill(renderX - 2, renderY + boxHeight + 1, renderX + boxWidth + 2, renderY + boxHeight + 2, 0xFF888888);
                drawContext.fill(renderX - 2, renderY - 1, renderX - 1, renderY + boxHeight + 1, 0xFF888888);
                drawContext.fill(renderX + boxWidth + 1, renderY - 1, renderX + boxWidth + 2, renderY + boxHeight + 1, 0xFF888888);
            }

            int handleSize = Math.max(4, (int) (3 * scale));
            drawContext.fill(
                renderX + boxWidth - handleSize,
                renderY + boxHeight - handleSize,
                renderX + boxWidth,
                renderY + boxHeight,
                0xFFFFFFFF
            );
        }
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public float getScale() { return scale; }

    public void setX(float x) { this.x = x; }
    public void setY(float y) { this.y = y; }
    public void setScale(float scale) { this.scale = Math.max(MIN_SCALE, Math.min(MAX_SCALE, scale)); }
}