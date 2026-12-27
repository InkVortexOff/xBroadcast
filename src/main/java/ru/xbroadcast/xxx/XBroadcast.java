package ru.xbroadcast.xxx;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class XBroadcast extends JavaPlugin {

    private String format;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        loadConfig();
        getLogger().info("xBroadcast включен.");
        getLogger().info("Разработчик: xDev.");
        getLogger().info("Специально для CoinsMC.");
    }

    private void loadConfig() {
        reloadConfig();
        format = getConfig().getString("format",
            "&8[&6Объявление&8] &7%player%&8: &f%message%");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!cmd.getName().equalsIgnoreCase("xbc")) return false;

        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            if (sender.hasPermission("xbroadcast.reload")) {
                loadConfig();
                sender.sendMessage(ColorUtil.colorize("&aКонфиг перезагружен."));
            } else {
                sender.sendMessage(ColorUtil.colorize("&cНет прав."));
            }
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage(ColorUtil.colorize("&cИспользуй: /xbc <текст>"));
            return true;
        }

        String message = String.join(" ", args);
        String playerName = (sender instanceof Player) ? sender.getName() : "CONSOLE";

        String formatted = format
                .replace("%player%", playerName)
                .replace("%message%", message);

        Bukkit.broadcastMessage(ColorUtil.colorize(formatted));
        return true;
    }
}
