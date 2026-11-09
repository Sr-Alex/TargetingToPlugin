package sweet.TargetingTo.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import sweet.TargetingTo.components.PlayerTargetComponent;

public class TargetUiCommand extends AbstractPlayerCommand{

	public TargetUiCommand() {
		super("target", "Opens the target ui page.");
	}

	@Override
	protected void execute(CommandContext context, Store<EntityStore> store,
		Ref<EntityStore> ref, PlayerRef playerRef, World world) {
		PlayerTargetComponent target = store.getComponent(ref, PlayerTargetComponent.getComponentType());

		playerRef.sendMessage(Message.raw(target.getTarget()));
	}
}
