package dev.muriplz;

import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import dev.muriplz.config.ConfigReader;
import dev.muriplz.listener.PlayerReadyListener;

import java.io.IOException;
import java.nio.file.Path;


public class Main extends JavaPlugin {

    public static final String MODID = "hola";

    public Main(JavaPluginInit init) {
        super(init);

        try {
            ConfigReader.readFile(Path.of("mods/" + MODID));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void setup() {

        // ######## Events ######## //
        this.getEventRegistry().registerGlobal(PlayerReadyEvent.class, PlayerReadyListener::onPlayerReady);
    }


}
