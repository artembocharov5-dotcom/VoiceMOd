package ru.muffetcraft.voiceinfo;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

public final class VoiceInfo extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Плагин VoiceInfo успешно включен!");
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (command.getName().equalsIgnoreCase("voice")) {
            var message = MiniMessage.miniMessage().deserialize(
                "<#b565f2>На сервере есть войс чат, установите мод <bold>Plasmo Voice</bold>"
            );
            sender.sendMessage(message);
            return true;
        }
        return false;
    }
}
