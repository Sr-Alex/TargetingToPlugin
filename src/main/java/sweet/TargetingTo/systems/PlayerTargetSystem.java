package sweet.TargetingTo.systems;

import org.joml.Vector3d;
import org.joml.Vector3i;

import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.tick.EntityTickingSystem;
import com.hypixel.hytale.server.core.asset.type.blocktype.config.BlockType;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.entity.entities.player.hud.HudManager;
import com.hypixel.hytale.server.core.modules.entity.component.HeadRotation;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.TargetUtil;

import sweet.TargetingTo.components.PlayerTargetComponent;
import sweet.TargetingTo.handlers.HandlePlayerTarget;
import sweet.TargetingTo.hud.TargetHud;

public class PlayerTargetSystem extends EntityTickingSystem<EntityStore> {
	private static final double MAX_TARGET_DISTANCE = 8.0;

	@Override
	public Query<EntityStore> getQuery() {
		return PlayerRef.getComponentType();
	}

	@Override
	public void tick(float dt, int index, ArchetypeChunk<EntityStore> chunk, Store<EntityStore> store, CommandBuffer<EntityStore> cmd) {
		Ref<EntityStore> playerEntityRef = chunk.getReferenceTo(index);
		Player player = chunk.getComponent(index, Player.getComponentType());
		PlayerRef playerRef = chunk.getComponent(index, PlayerRef.getComponentType());
		PlayerTargetComponent playerTarget = store.getComponent(playerEntityRef, PlayerTargetComponent.getComponentType());
		HeadRotation headRotation = chunk.getComponent(index, HeadRotation.getComponentType());

		if (player == null || !playerRef.isValid() || playerTarget == null) return;

		World world = player.getWorld();
		Vector3d lookDirection = headRotation.getDirection();
		Vector3d lookOrigin = TargetUtil.getLook(playerEntityRef, store).getPosition();

		HudManager playerHudManager = player.getHudManager();
		TargetHud playerTargetHud = (TargetHud) playerHudManager.getCustomHud("TargetHud");

		Ref<EntityStore> targetEntity = getTargetEntity(playerEntityRef, store);

		if(targetEntity != null){
			HandlePlayerTarget.handleEntityTarget(targetEntity, playerTarget, playerTargetHud);
			return;
		}

		BlockType targetBlock = getTargetBlock(world, lookOrigin, lookDirection);

   		if(targetBlock != null) {
  			HandlePlayerTarget.handleBlockTarget(targetBlock, playerTarget, playerTargetHud);
          	return;
     	}

      playerTarget.clearTarget();
      playerTargetHud.updateHud("");
	}

	private BlockType getTargetBlock(World world, Vector3d origin, Vector3d direction) {
		int[] targetBlockId = {-1};
		Vector3i targetBlock = TargetUtil.getTargetBlock(
			world.getChunkStore(),
			(blockId, fluidId) -> {
				if(blockId != 0){
					targetBlockId[0] = blockId;
					return true;
				}
				return false;
			},
			origin.x(), origin.y(), origin.z(),
			direction.x(), direction.y(), direction.z(),
			MAX_TARGET_DISTANCE);

		return targetBlock == null || targetBlockId[0] < 0
			? null
			: BlockType.getAssetMap().getAsset(targetBlockId[0]);
	}

	private Ref<EntityStore> getTargetEntity(Ref<EntityStore> player, Store<EntityStore> context){
		Ref<EntityStore> entity = TargetUtil.getTargetEntity(player, context);

		if(entity == null || !entity.isValid()) return null;

		return entity;
	}

}
