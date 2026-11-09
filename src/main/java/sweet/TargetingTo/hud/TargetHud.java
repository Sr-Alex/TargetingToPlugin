package sweet.TargetingTo.hud;

import com.hypixel.hytale.server.core.entity.entities.player.hud.CustomUIHud;
import com.hypixel.hytale.server.core.ui.builder.UICommandBuilder;
import com.hypixel.hytale.server.core.universe.PlayerRef;

public class TargetHud extends CustomUIHud{
	private String targetName;
	private String packName;

	private final int LENGTH_LIMIT = 40;

	public TargetHud(PlayerRef playerRef, String target){
		super(playerRef, "TargetHud");
		targetName = target;
	}

	@Override
	protected void build(UICommandBuilder commandBuilder) {
		commandBuilder.append("Pages/PlayerTargetUi.ui");
		commandBuilder.set("#Target.Text", getTargetName());
		commandBuilder.set("#TargetIcon.Visible", false);
	}

	public void updateHud(String target) {
		updateHud(target, null, null);
	}

	public void updateHud(String target, String pack, String iconPath){
		var commandBuilder = new UICommandBuilder();
		boolean hasPack = pack != null && !pack.isBlank();
		boolean hasIcon = iconPath != null && !iconPath.isBlank();

		commandBuilder.set("#TargetIcon.Visible", hasIcon);

		setTargetName(target, commandBuilder);
		if(hasPack) setPackName(pack, commandBuilder);
		if (hasIcon) setTargetIconPath(iconPath, commandBuilder);

		update(false, commandBuilder);
	}

	private void setTargetName(String target, UICommandBuilder commandBuilder) {
		targetName = target;
		commandBuilder.set("#Target.Text", getTargetName());
		commandBuilder.set("#TargetContainer.Visible",
			target.isEmpty() ? false : true);
	}

	private void setPackName(String pack, UICommandBuilder commandBuilder) {
		packName = pack;
		commandBuilder.set("#PackName.Text", pack);
	}

	private void setTargetIconPath(String iconPath, UICommandBuilder commandBuilder){
		commandBuilder.set("#TargetIcon.AssetPath", iconPath);
	}

	public String getTargetName() {
		String formatted = targetName.replace("_", " ");

		if(targetName.length() > LENGTH_LIMIT) {
			formatted = formatted.substring(0, targetName.length() - (targetName.length() - LENGTH_LIMIT) - 1).concat("...");
		}

		return formatted;
	}

	public String getPackName() {
		return packName;
	}
}
