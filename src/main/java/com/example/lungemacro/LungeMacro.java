package com.example.lungemacro;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import org.lwjgl.glfw.GLFW;

/**
 * Hold the keybind (default: R) to fire your attack click the moment your
 * weapon's attack cooldown is ready. With a spear that has Lunge, that means
 * a lunge at the fastest rate the game allows.
 *
 * Singleplayer / own-server use only. Most public servers ban this.
 */
public class LungeMacro implements ClientModInitializer {
	private static KeyMapping lungeKey;

	@Override
	public void onInitializeClient() {
		lungeKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
				"key.lungemacro.lunge",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_R,
				KeyMapping.Category.MISC
		));

		ClientTickEvents.END_CLIENT_TICK.register(LungeMacro::tick);
	}

	private static void tick(Minecraft mc) {
		Player player = mc.player;
		if (player == null || mc.screen != null || !lungeKey.isDown()) {
			return;
		}

		// Only click when the cooldown is fully recharged (this is the speed limit)
		if (player.getAttackStrengthScale(0.0F) >= 1.0F) {
			KeyMapping.click(KeyBindingHelper.getBoundKeyOf(mc.options.keyAttack));
		}
	}
}
