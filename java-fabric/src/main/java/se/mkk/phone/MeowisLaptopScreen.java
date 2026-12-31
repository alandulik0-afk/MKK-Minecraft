package se.mkk.phone;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class MeowisLaptopScreen extends Screen {
    private String selectedRole = "Välj roll";
    private String details = "Offline-demo – inga riktiga elevuppgifter används.";

    public MeowisLaptopScreen() {
        super(Text.literal("Meowis Skola"));
    }

    @Override
    protected void init() {
        int width = Math.min(280, this.width - 24);
        int left = (this.width - width) / 2;
        int top = Math.max(90, this.height / 2 - 75);
        int gap = 27;

        addRoleButton("Lärare", "Lärarvy: klassöversikt, schema, uppgifter och närvaroverktyg.", left, top, width);
        addRoleButton("Elev", "Elevvy: mitt schema, uppgifter, material och egen återkoppling.", left, top + gap, width);
        addRoleButton("Vårdnadshavare", "Vårdnadshavarvy: kopplat barns schema, skolinformation och närvaro.", left, top + gap * 2, width);

        addDrawableChild(ButtonWidget.builder(Text.literal("Logga ut"), button -> {
            selectedRole = "Välj roll";
            details = "Offline-demo – inga riktiga elevuppgifter används.";
            clearAndInit();
        }).dimensions(left, top + gap * 3 + 8, width, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Stäng"), button -> close())
            .dimensions(left, top + gap * 4 + 8, width, 20).build());
    }

    private void addRoleButton(String role, String message, int x, int y, int width) {
        addDrawableChild(ButtonWidget.builder(Text.literal(role), button -> {
            selectedRole = role;
            details = message;
        }).dimensions(x, y, width, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int panelWidth = Math.min(340, this.width - 16);
        int left = (this.width - panelWidth) / 2;
        context.fill(left, 18, left + panelWidth, this.height - 14, 0xEE101B32);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("MEOWIS SKOLA"), this.width / 2, 32, 0xFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Minecraft-laptop • offline-demo"), this.width / 2, 50, 0x9CCBFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Roll: " + selectedRole), this.width / 2, 68, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal(details), this.width / 2, this.height - 48, 0xDCEBFF);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
