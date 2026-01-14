package dev.muriplz.listener;

import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.commands.debug.server.ServerCommand;
import com.hypixel.hytale.server.core.command.commands.server.WhoCommand;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import dev.muriplz.Utils;
import dev.muriplz.config.ConfigReader;

public class PlayerReadyListener {

    public static void onPlayerReady(PlayerReadyEvent event) {
        Player player = event.getPlayer();

        String message = ConfigReader.MESSAGE;

        if (!player.isFirstSpawn()) return;

        player.sendMessage(Message.raw(message));

        for (Player p : Utils.getOnlinePlayers()) {
            if (p.getDisplayName().equals(player.getDisplayName())) continue;

            p.sendMessage(Message.raw(ConfigReader.MESSAGE_OTHER.replace("{player}", player.getDisplayName())));
        }
    }

}