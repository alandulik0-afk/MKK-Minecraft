package se.mkk.phone;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class MKKPhoneClient implements ClientModInitializer {
    private static KeyBinding openPhone;

    @Override
    public void onInitializeClient() {
        openPhone = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.mkk_phone.open",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_P,
            "category.mkk_phone"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openPhone.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new MKKPhoneScreen());
                }
            }
        });
    }
}
