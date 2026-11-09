package sweet.TargetingTo.handlers;

import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.entity.entities.player.hud.HudManager;
import com.hypixel.hytale.server.core.universe.PlayerRef;

import sweet.TargetingTo.hud.TargetHud;

public class HandlePlayerTargetHud {
	public static void addHud(PlayerRef playerRef, Player player){
		HudManager hudManager = player.getHudManager();
		TargetHud hud = new TargetHud(playerRef, "");

		hudManager.addCustomHud(playerRef, hud);
		hudManager.getCustomHud("TargetHud");
	}

	public static void removeHud(PlayerRef playerRef, Player player){
		HudManager hudManager = player.getHudManager();

		hudManager.removeCustomHud(playerRef, "TargetHud");
	}
}
