package com.example.testclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class TestClient implements ClientModInitializer {
    private static boolean fly = false;
    private static KeyBinding flyKey;

    @Override
    public void onInitializeClient() {
        KeyBinding.Category category =
                KeyBinding.Category.create(Identifier.of("testclient", "main"));

        flyKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.testclient.fly", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_G, category));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (flyKey.wasPressed()) fly = !fly;
            if (client.player == null) return;
            client.player.getAbilities().allowFlying = fly;
            if (!fly) client.player.getAbilities().flying = false;
        });
    }
}
