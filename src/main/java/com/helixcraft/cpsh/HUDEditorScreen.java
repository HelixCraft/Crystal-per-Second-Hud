package com.helixcraft.cpsh;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class HUDEditorScreen extends Screen {
    private static final int BUTTON_SIZE = 14;
    private static final int POPUP_WIDTH = 150;
    private static final int POPUP_HEIGHT = 108;

    private final CrystalHUD hud;
    private CrystalCounter counter;

    private boolean dragging = false;
    private boolean resizing = false;
    private double dragOffsetX;
    private double dragOffsetY;

    private boolean popupOpen = false;

    private double resizeStartDist;
    private float resizeStartScale;

    protected HUDEditorScreen(CrystalHUD hud, CrystalCounter counter) {
        super(Text.literal("Crystal per Second HUD Editor"));
        this.hud = hud;
        this.counter = counter;
    }

    @Override
    public void render(DrawContext drawContext, int mouseX, int mouseY, float partialTick) {
        super.render(drawContext, mouseX, mouseY, partialTick);

        renderHudElement(drawContext, mouseX, mouseY);

        renderGearIcon(drawContext);

        if (popupOpen) {
            renderPopup(drawContext);
        }
    }

    private void renderHudElement(DrawContext drawContext, int mouseX, int mouseY) {
        HUDConfig config = CrystalPerSecondHUD.getConfig();
        if (config == null) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getWindow() == null) return;

        int cps = counter != null ? counter.getCurrentCount() : 0;
        hud.renderHud(drawContext, client, cps, true, config, dragging || resizing);
    }

    private void renderGearIcon(DrawContext drawContext) {
        int x = 4;
        int y = this.height - BUTTON_SIZE - 4;
        int size = BUTTON_SIZE;

        drawContext.fill(x, y, x + size, y + size, 0xFF555555);
        drawContext.fill(x - 1, y - 1, x + size + 1, y, 0xFFFFFFFF);
        drawContext.fill(x - 1, y + size, x + size + 1, y + size + 1, 0xFFFFFFFF);
        drawContext.fill(x - 1, y, x, y + size, 0xFFFFFFFF);
        drawContext.fill(x + size, y, x + size + 1, y + size + 1, 0xFFFFFFFF);

        String sym = "\u269B";
        int symWidth = this.textRenderer.getWidth(sym);
        int symX = x + (size - symWidth) / 2 + 1;
        int symY = y + (size - this.textRenderer.fontHeight) / 2 + 1;
        drawContext.drawText(this.textRenderer, Text.literal(sym), symX, symY, 0xFFFFFFFF, false);
    }

    private void renderPopup(DrawContext drawContext) {
        int popupX = 4;
                int popupY = this.height - BUTTON_SIZE - 4 - POPUP_HEIGHT - 2;
        drawContext.fill(popupX, popupY, popupX + POPUP_WIDTH, popupY + POPUP_HEIGHT, 0xFF333333);
        drawContext.fill(popupX - 1, popupY - 1, popupX + POPUP_WIDTH + 1, popupY, 0xFFFFFFFF);
        drawContext.fill(popupX - 1, popupY + POPUP_HEIGHT, popupX + POPUP_WIDTH + 1, popupY + POPUP_HEIGHT + 1, 0xFFFFFFFF);
        drawContext.fill(popupX - 1, popupY, popupX, popupY + POPUP_HEIGHT, 0xFFFFFFFF);
        drawContext.fill(popupX + POPUP_WIDTH, popupY, popupX + POPUP_WIDTH + 1, popupY + POPUP_HEIGHT, 0xFFFFFFFF);

        HUDConfig config = CrystalPerSecondHUD.getConfig();

        int labelY = popupY + 6;
        int checkX = popupX + 8;

        String[] labels = {"Background", "Borders", "Text Shadow", "Show \"CPS\"", "Green when active"};
        boolean[] values = {
            config != null && config.hasBackground(),
            config != null && config.hasBorders(),
            config != null && config.hasTextShadow(),
            config != null && config.showCpsLabel(),
            config != null && config.greenWhenActive()
        };

        for (int i = 0; i < 5; i++) {
            drawContext.drawText(this.textRenderer, Text.literal(labels[i]), checkX + 10, labelY, 0xFFFFFFFF, false);
            drawContext.fill(checkX, labelY + 2, checkX + 8, labelY + 10, 0xFFFFFFFF);
            if (values[i]) {
                drawContext.fill(checkX + 1, labelY + 3, checkX + 7, labelY + 9, 0xFF00FF00);
            }
            labelY += 14;
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);

        int gearX = 4;
        int gearY = this.height - BUTTON_SIZE - 4;

        if (mouseX >= gearX && mouseX <= gearX + BUTTON_SIZE && mouseY >= gearY && mouseY <= gearY + BUTTON_SIZE) {
            popupOpen = !popupOpen;
            return true;
        }

        if (popupOpen) {
            int popupX = 4;
        int popupY = this.height - BUTTON_SIZE - 4 - POPUP_HEIGHT - 2;
            if (mouseX >= popupX && mouseX <= popupX + POPUP_WIDTH && mouseY >= popupY && mouseY <= popupY + POPUP_HEIGHT) {
                int checkX = popupX + 8;
                int index = (int) ((mouseY - popupY - 6) / 14);
                if (index >= 0 && index < 5) {
                    HUDConfig config = CrystalPerSecondHUD.getConfig();
                    if (config != null) {
                        switch (index) {
                            case 0 -> config.setBackground(!config.hasBackground());
                            case 1 -> config.setBorders(!config.hasBorders());
                            case 2 -> config.setTextShadow(!config.hasTextShadow());
                            case 3 -> config.setShowCpsLabel(!config.showCpsLabel());
                            case 4 -> config.setGreenWhenActive(!config.greenWhenActive());
                        }
                        config.save();
                    }
                }
                return true;
            }
            popupOpen = false;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        int[] bounds = computeBounds(client);
        int minX = bounds[0], minY = bounds[1];
        int boxWidth = bounds[2], boxHeight = bounds[3];

        float s = hud.getScale();
        int handleSize = Math.max(4, (int) (3 * s));

        if (mouseX >= minX + boxWidth - handleSize && mouseY >= minY + boxHeight - handleSize
            && mouseX <= minX + boxWidth && mouseY <= minY + boxHeight) {
            int centerX = (int) (hud.getX() * client.getWindow().getScaledWidth());
            int centerY = (int) (hud.getY() * client.getWindow().getScaledHeight());
            resizeStartDist = Math.sqrt(Math.pow(mouseX - centerX, 2) + Math.pow(mouseY - centerY, 2));
            resizeStartScale = hud.getScale();
            resizing = true;
            dragging = false;
            return true;
        }

        if (mouseX >= minX && mouseX <= minX + boxWidth && mouseY >= minY && mouseY <= minY + boxHeight) {
            dragging = true;
            resizing = false;
            dragOffsetX = mouseX - minX;
            dragOffsetY = mouseY - minY;
            return true;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        if (button != 0) return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);

        MinecraftClient client = MinecraftClient.getInstance();
        int screenWidth = client.getWindow().getScaledWidth();
        int screenHeight = client.getWindow().getScaledHeight();

        if (dragging) {
            int[] bounds = computeBounds(client);
            int boxW = bounds[2];
            int boxH = bounds[3];
            float newX = applySnap((float) (mouseX - dragOffsetX + boxW / 2.0) / screenWidth);
            float newY = applySnap((float) (mouseY - dragOffsetY + boxH / 2.0) / screenHeight);
            float minRelX = boxW / 2f / screenWidth;
            float maxRelX = 1f - boxW / 2f / screenWidth;
            float minRelY = boxH / 2f / screenHeight;
            float maxRelY = 1f - boxH / 2f / screenHeight;
            hud.setX(Math.max(minRelX, Math.min(maxRelX, newX)));
            hud.setY(Math.max(minRelY, Math.min(maxRelY, newY)));
            CrystalPerSecondHUD.saveConfig();
            return true;
        }

        if (resizing) {
            int centerX = (int) (hud.getX() * screenWidth);
            int centerY = (int) (hud.getY() * screenHeight);
            double currentDist = Math.sqrt(Math.pow(mouseX - centerX, 2) + Math.pow(mouseY - centerY, 2));
            if (resizeStartDist > 0) {
                hud.setScale(resizeStartScale * (float) (currentDist / resizeStartDist));
            }
            CrystalPerSecondHUD.saveConfig();
            return true;
        }

        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0) {
            dragging = false;
            resizing = false;
            CrystalPerSecondHUD.saveConfig();
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    private int[] computeBounds(MinecraftClient client) {
        int screenWidth = client.getWindow().getScaledWidth();
        int screenHeight = client.getWindow().getScaledHeight();

        int posX = (int) (hud.getX() * screenWidth);
        int posY = (int) (hud.getY() * screenHeight);

        int cps = counter != null ? counter.getCurrentCount() : 0;
        HUDConfig config = CrystalPerSecondHUD.getConfig();
        String displayText = config != null && !config.showCpsLabel() ? String.valueOf(cps) : cps + " CPS";
        int textWidth = client.textRenderer.getWidth(displayText);

        float s = hud.getScale();
        int boxWidth = (int) ((textWidth + 16) * s);
        int boxHeight = (int) ((client.textRenderer.fontHeight + 8) * s);

        return new int[]{posX - boxWidth / 2, posY - boxHeight / 2, boxWidth, boxHeight};
    }

    private float applySnap(float value) {
        float SNAP_DISTANCE = 0.02f;
        float[] SNAP_POINTS = {0.0f, 0.5f, 1.0f};
        for (float snap : SNAP_POINTS) {
            if (Math.abs(value - snap) < SNAP_DISTANCE) {
                return snap;
            }
        }
        return value;
    }

    @Override
    public void renderBackground(DrawContext drawContext, int mouseX, int mouseY, float partialTick) {
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}