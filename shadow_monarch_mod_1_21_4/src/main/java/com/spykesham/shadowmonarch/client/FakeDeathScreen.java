package com.spykesham.shadowmonarch.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class FakeDeathScreen extends Screen {
    public FakeDeathScreen() {
        super(Text.literal("System Rejected"));
    }

    @Override
    protected void init() {
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Return to Game"), button -> this.close())
            .dimensions(this.width / 2 - 100, this.height / 2 + 50, 200, 20)
            .build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("You Died"), this.width / 2, this.height / 2 - 45, 0xFF3333);
        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("System Rejected"), this.width / 2, this.height / 2 - 20, 0xAAAAAA);
        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Shadow Monarch disabled for this player."), this.width / 2, this.height / 2 + 5, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
