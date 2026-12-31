package se.mkk.phone;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class MKKBuildScreen extends Screen {
    private static final String[][] BUILDINGS = {
        {"polisstation", "Polisstation"},
        {"vardcentral", "Vårdcentral"},
        {"skola", "Skola"},
        {"mobilbutik", "MKK-mobilbutik"},
        {"postkontor", "Postkontor"},
        {"brandstation", "Brandstation"},
        {"hus", "Hus"},
        {"lagenhetshus", "Lägenhetshus"},
        {"kontor", "Kontor"},
        {"matbutik", "Matbutik"},
        {"mack", "Bensinstation"},
        {"fabrik", "MKK-fabrik"},
        {"paketterminal", "Paketterminal"},
        {"tagstation", "Tågstation"}
    };

    public MKKBuildScreen() {
        super(Text.literal("MKK Byggkatalog"));
    }

    @Override
    protected void init() {
        int buttonWidth = Math.min(150, (this.width - 36) / 2);
        int gap = 8;
        int left = (this.width - (buttonWidth * 2 + gap)) / 2;
        int top = Math.max(62, (this.height - 7 * 25) / 2);

        for (int i = 0; i < BUILDINGS.length; i++) {
            final String id = BUILDINGS[i][0];
            String label = BUILDINGS[i][1];
            int column = i / 7;
            int row = i % 7;
            int x = left + column * (buttonWidth + gap);
            int y = top + row * 25;
            addDrawableChild(ButtonWidget.builder(Text.literal(label), button -> build(id))
                .dimensions(x, y, buttonWidth, 20)
                .build());
        }

        addDrawableChild(ButtonWidget.builder(Text.literal("Vägkatalog"), button -> {\n            if (client != null) client.setScreen(new MKKRoadScreen());\n        }).dimensions((this.width - 120) / 2, this.height - 54, 120, 20).build());\n\n        addDrawableChild(ButtonWidget.builder(Text.literal("Stäng"), button -> close())
            .dimensions((this.width - 100) / 2, this.height - 30, 100, 20)
            .build());
    }

    private void build(String id) {
        if (client != null && client.player != null) {
            client.player.networkHandler.sendChatCommand("mkkbuild " + id);
        }
        close();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int panelWidth = Math.min(340, this.width - 12);
        int panelLeft = (this.width - panelWidth) / 2;
        context.fill(panelLeft, 12, panelLeft + panelWidth, this.height - 8, 0xEE0B1C35);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("MKK BYGGKATALOG"), this.width / 2, 25, 0xFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Välj en byggnad – den byggs vid din position."), this.width / 2, 42, 0x9CCBFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
