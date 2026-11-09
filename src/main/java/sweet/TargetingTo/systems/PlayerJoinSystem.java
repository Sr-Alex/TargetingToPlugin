package sweet.TargetingTo.systems;

import com.hypixel.hytale.component.AddReason;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.RemoveReason;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.RefSystem;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import sweet.TargetingTo.components.PlayerTargetComponent;
import sweet.TargetingTo.handlers.HandlePlayerTargetHud;

public class PlayerJoinSystem extends RefSystem<EntityStore> {

	@Override
	public Query<EntityStore> getQuery() {
		return PlayerRef.getComponentType();
	}

	@Override
	public void onEntityAdded(Ref<EntityStore> ref, AddReason addReason, Store<EntityStore> store,
			CommandBuffer<EntityStore> cmd) {
		PlayerRef playerRef = store.getComponent(ref, PlayerRef.getComponentType());
		Player player = store.getComponent(ref, Player.getComponentType());

		HandlePlayerTargetHud.addHud(playerRef, player);

		if(addReason != AddReason.LOAD) return;

		var targetComponent = PlayerTargetComponent.getComponentType();
		PlayerTargetComponent playerTarget = store.getComponent(ref, targetComponent);

		if(playerTarget != null) return;

		cmd.addComponent(ref, targetComponent, new PlayerTargetComponent(""));
		playerRef.sendMessage(Message.raw(playerRef.getUsername() + "has the Target Component."));
	}

	@Override
	public void onEntityRemove(Ref<EntityStore> ref, RemoveReason removeReason, Store<EntityStore> store,
		CommandBuffer<EntityStore> cmd) {
			PlayerRef playerRef = store.getComponent(ref, PlayerRef.getComponentType());
			Player player = store.getComponent(ref, Player.getComponentType());

			HandlePlayerTargetHud.removeHud(playerRef, player);
	}

}
