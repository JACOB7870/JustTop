package me.Jacob7870.justTop;

import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class JustTop extends JavaPlugin implements CommandExecutor {

    @Override
    public void onEnable() {
        if (getCommand("top") != null) {
            getCommand("top").setExecutor(this);
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Nur Spieler können diesen Befehl nutzen.");
            return true;
        }

        Player player = (Player) sender;

        if (cmd.getName().equalsIgnoreCase("top")) {
            // Prüfung: Hat der Spieler das Recht? (Standardmäßig ja, außer Admin verbietet es)
            if (!player.hasPermission("justtop.top")) {
                player.sendMessage("§cYou don't have permission to do that!");
                player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1.0f, 1.0f);
                return true;
            }

            Location loc = player.getLocation();
            Block highestBlock = player.getWorld().getHighestBlockAt(loc);

            // Teleportation genau auf die Mitte des obersten Blocks
            Location topLoc = highestBlock.getLocation().add(0.5, 1.0, 0.5);
            topLoc.setYaw(player.getLocation().getYaw());
            topLoc.setPitch(player.getLocation().getPitch());

            player.teleport(topLoc);

            player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
            player.sendMessage("§aYou have teleported to the top!");
            return true;
        }

        return true;
    }
}