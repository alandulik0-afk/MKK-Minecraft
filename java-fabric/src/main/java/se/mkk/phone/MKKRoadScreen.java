package se.mkk.phone;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class MKKRoadScreen extends Screen {
    private static final String[][] ROADS = {
        {"street", "Stadsgata"},
        {"motorway", "Motorväg"},
        {"countryroad", "Landsväg"},
        {"crosswalk", "Övergångsställe"},
        {"roundabout", "Cirkulationsplats"},
        {"trafficlights", "Trafikljus"},
        {"streetlights", "Gatubelysning"},
        {"postbox", "Postlåda"},
        {"signpost", "Vägskylt"},
        {"traintrack", "Tågräls"},
        {"trainstation", "Tågplattform"}
    };

    public MKKRoadScreen() {
        super(Text.literal("MKK Vägkatalog"));
    }

    @Override
    protected void init() {
        int buttonWidth = Math.min(120, (this.width - 36) / 3);
        int gap = 6;
        int left = (this.width - (buttonWidth * 3 + gap * 2)) / 2;
        int top = Math.max(70, (this.height - 3 * 28) / 2);

        for (int i = 0; i < ROADS.length; i++) {
            final String id = ROADS[i][0];
            int column = i % 3;
            int row = i / 3;
            int x = left + column * (buttonWidth + gap);
            int y = top + row * 28;
            addDrawableChild(ButtonWidget.builder(Text.literal(ROADS[i][1]), button -> build(id))
                .dimensions(x, y, buttonWidth, 20)
                .build());
        }

        addDrawableChild(ButtonWidget.builder(Text.literal("Till byggnader"), button -> {
            if (client != null) client.setScreen(new MKKBuildScreen());
        }).dimensions((this.width - 120) / 2, this.height - 54, 120, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Stäng"), button -> close())
            .dimensions((this.width - 100) / 2, this.height - 30, 100, 20)
            .build());
    }

    private void build(String id) {
        if (client != null && client.player != null) {
            client.player.networkHandler.sendChatCommand("mkkroad " + id);
        }
        close();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int panelWidth = Math.min(390, this.width - 12);
        int left = (this.width - panelWidth) / 2;
        context.fill(left, 12, left + panelWidth, this.height - 8, 0xEE0B1C35);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("MKK VÄGKATALOG"), this.width / 2, 27, 0xFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Välj väg eller utrustning att placera."), this.width / 2, 46, 0x9CCBFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
