package sweet.TargetingTo.components;

import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

public class PlayerTargetComponent implements Component<EntityStore> {
	private static ComponentType<EntityStore, PlayerTargetComponent> TYPE;

	public static void setComponentType(ComponentType<EntityStore, PlayerTargetComponent> type) {
		TYPE = type;
	}

	public static ComponentType<EntityStore, PlayerTargetComponent> getComponentType() {
        return TYPE;
    }

	private String currentTarget = "";
	private String currentTargetPack = "";

	public PlayerTargetComponent(){}

	public PlayerTargetComponent(String target) {
		this.currentTarget = target == null ? "" : target;
	}

	public String getTarget(){
		return !currentTargetPack.isBlank() 
		? currentTarget + " - " + currentTargetPack 
		: currentTarget;
	}

	public void updateTarget(String newTarget){
		updateTarget(newTarget, null);
	}

	public void updateTarget(String newTarget, String packName){
		boolean hasTarget = newTarget != null && !newTarget.isBlank();
		boolean hasPackName = packName != null && !packName.isBlank();

		if(hasPackName) currentTargetPack = packName;
		else currentTargetPack = "";

		if(hasTarget) currentTarget = newTarget;
		else currentTarget = "";
	}

	public void clearTarget() {
		currentTarget = "";
		currentTargetPack = "";
	}

	@NonNullDecl
	@Override
	public PlayerTargetComponent clone(){
		return new PlayerTargetComponent("");
	}
}
