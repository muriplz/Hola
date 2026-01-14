package dev.muriplz;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.modules.entity.component.DisplayNameComponent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.message.MessageFormat;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class Utils {

    public static List<Player> getOnlinePlayers() {
        List<Player> players = new ObjectArrayList<>();
        Map<String, World> worlds = Universe.get().getWorlds();

        for(Map.Entry<String, World> entry : worlds.entrySet()) {
            World world = (World) entry.getValue();
            Store<EntityStore> store = world.getEntityStore().getStore();
            Collection<PlayerRef> playerRefs = world.getPlayerRefs();

            for (PlayerRef playerRef : playerRefs) {
                Ref<EntityStore> ref = playerRef.getReference();
                if (ref != null && ref.isValid()) {
                    Player playerComponent = (Player) store.getComponent(ref, Player.getComponentType());

                    if (playerComponent != null) {
                        players.add(playerComponent);

                    }
                }
            }
        }
        return players;
    }


}
