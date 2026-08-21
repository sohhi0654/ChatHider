package com.example.chathider;

import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class ChatHider extends JavaPlugin implements Listener {
    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("ChatHider Enabled! Standard chats will be hidden from in-game view.");
    }

    @EventHandler
    public void onChat(AsyncChatEvent event) {
        // 通常のチャット表示をキャンセル（画面から消す）
        event.setCancelled(true);

        // Node.jsが検知できるようにログへ書き出す
        String rawMessage = PlainTextComponentSerializer.plainText().serialize(event.message());
        Bukkit.getLogger().info("<" + event.getPlayer().getName() + "> " + rawMessage);
    }
}
