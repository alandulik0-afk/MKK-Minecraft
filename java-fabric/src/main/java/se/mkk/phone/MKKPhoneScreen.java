package se.mkk.phone;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;\nimport java.time.LocalDate;\nimport java.time.format.DateTimeFormatter;\nimport java.util.Locale;

public class MKKPhoneScreen extends Screen {
    public MKKPhoneScreen() {
        super(Text.literal("MKK Phone"));
    }

    @Override
    protected void init() {
        int buttonWidth = Math.min(250, this.width - 40);
        int left = (this.width - buttonWidth) / 2;
        int top = Math.max(92, this.height / 2 - 95);
        int gap = 28;

        addAppButton("MKK Chat", "Chatt kräver att en MKK-server ansluts.", left, top, buttonWidth);
        addAppButton("MKK Calls", "Röstsamtal kräver en säker samtalstjänst.", left, top + gap, buttonWidth);
        addAppButton("MKK Video", "Videosamtal kräver kamera- och mikrofontillstånd.", left, top + gap * 2, buttonWidth);
        addAppButton("Mitt MKK", "Öppnar MKK-kortet i spelets telefonvy när tjänsten finns.", left, top + gap * 3, buttonWidth);
        addAppButton("MKK Store", "Mobilbutikens sortiment byggs vidare.", left, top + gap * 4, buttonWidth);

        addDrawableChild(ButtonWidget.builder(Text.literal("Stäng"), button -> close())
            .dimensions(left, top + gap * 5 + 8, buttonWidth, 20)
            .build());
    }

    private void addAppButton(String label, String message, int x, int y, int width) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label), button -> showMessage(message))
            .dimensions(x, y, width, 20)
            .build());
    }

    private void showMessage(String message) {
        if (client != null && client.inGameHud != null) {
            client.inGameHud.setOverlayMessage(Text.literal(message), false);
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int panelWidth = Math.min(310, this.width - 20);
        int panelLeft = (this.width - panelWidth) / 2;
        context.fill(panelLeft, 18, panelLeft + panelWidth, this.height - 14, 0xEE0B1C35);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("MKK PHONE"), this.width / 2, 34, 0xFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Din telefon i Minecraft"), this.width / 2, 53, 0x9CCBFF);\n        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE d MMMM yyyy", Locale.forLanguageTag("sv-SE")));\n        context.drawCenteredTextWithShadow(textRenderer, Text.literal(date), this.width / 2, 69, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
