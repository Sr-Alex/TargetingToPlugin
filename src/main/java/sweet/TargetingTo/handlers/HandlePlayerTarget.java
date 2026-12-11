package sweet.TargetingTo.handlers;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.asset.type.blocktype.config.BlockType;
import com.hypixel.hytale.server.core.asset.type.item.config.Item;
import com.hypixel.hytale.server.core.asset.type.model.config.ModelAsset;
import com.hypixel.hytale.server.core.modules.entity.component.ModelComponent;
import com.hypixel.hytale.server.core.modules.entity.item.ItemComponent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.npc.components.NPCComponent;

import sweet.TargetingTo.components.PlayerTargetComponent;
import sweet.TargetingTo.hud.TargetHud;

public class HandlePlayerTarget{
	public static void handleEntityTarget(Ref<EntityStore> entity, PlayerTargetComponent playerTarget, TargetHud playerTargetHud){
		String entityName = getEntityName(entity, entity.getStore(), playerTarget);
		ModelComponent entityModel = entity.getStore().getComponent(entity, ModelComponent.getComponentType());
		String entityModelId = entityModel == null ? null : entityModel.getModel().getModelAssetId();
		String entityPackName = ModelAsset.getAssetMap().getAssetPack(entityModelId);

		var modelAsset = ModelAsset.getAssetMap().getAsset(entityModelId);
		String entityIconPath = modelAsset == null ? null : modelAsset.getIcon();

		if(entityName == null || entityName.equals(playerTarget.getTarget())) return;

		playerTarget.updateTarget(entityName, entityPackName);
		playerTargetHud.updateHud(entityName, entityPackName, entityIconPath);
	}

	public static void handleBlockTarget(BlockType block, PlayerTargetComponent playerTarget, TargetHud playerTargetHud){
		String blockId = block.getId();
		Item blockItem = block.getItem();
		String blockIconPath = blockItem == null ? null : blockItem.getIcon();
		String blockPackName = BlockType.getAssetMap().getAssetPack(blockId);

		if(blockId == null || blockId.equals(playerTarget.getTarget())) return;

		playerTarget.updateTarget(blockId, blockPackName);
		playerTargetHud.updateHud(blockId, blockPackName, blockIconPath);
	}

	private static String getEntityName(Ref<EntityStore> targetEntity, Store<EntityStore> store, PlayerTargetComponent targetComponent) {
		NPCComponent targetNpc = store.getComponent(targetEntity, NPCComponent.getComponentType());
		PlayerRef targetPlayer = store.getComponent(targetEntity, PlayerRef.getComponentType());
		ItemComponent targetItem = store.getComponent(targetEntity, ItemComponent.getComponentType());

		if(targetNpc != null) return targetNpc.getRoleName();

		if(targetPlayer != null) return targetPlayer.getUsername();

		if(targetItem != null) return targetItem.getItemStack().getItemId();

		return null;
	}
}
