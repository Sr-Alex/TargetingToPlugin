package sweet.TargetingTo;

import com.hypixel.hytale.component.ComponentRegistryProxy;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import sweet.TargetingTo.commands.TargetUiCommand;
import sweet.TargetingTo.components.PlayerTargetComponent;
import sweet.TargetingTo.systems.PlayerJoinSystem;
import sweet.TargetingTo.systems.PlayerTargetSystem;

import java.util.logging.Level;

import javax.annotation.Nonnull;

public class TargetingToPlugin extends JavaPlugin {

    public TargetingToPlugin(@Nonnull JavaPluginInit init) {
        super(init);

        getLogger().at(Level.INFO).log("YourPlugin has been loaded!");
    }

    @Override
    protected void start(){
        HytaleLogger.init();
    }

    @Override
    protected void setup(){
        ComponentRegistryProxy<EntityStore> registry = getEntityStoreRegistry();

        var PlayerTargetType = registry.registerComponent(PlayerTargetComponent.class, PlayerTargetComponent::new);
        PlayerTargetComponent.setComponentType(PlayerTargetType);

        registry.registerSystem(new PlayerJoinSystem());
        registry.registerSystem(new PlayerTargetSystem());

        getCommandRegistry().registerCommand(new TargetUiCommand());
    }
}
