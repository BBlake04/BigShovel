package Brandons.Tests.bigShovel.Commands;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class GetShovelCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {

        if (commandSender instanceof Player player) {
            ItemStack bigShovel = new ItemStack(Material.STONE_SHOVEL);
            ItemMeta bigShovelMeta = bigShovel.getItemMeta();
            bigShovelMeta.setDisplayName(ChatColor.DARK_RED + "BIG SHOVEL");
            bigShovel.setItemMeta(bigShovelMeta);

            player.getInventory().addItem(bigShovel);
        }

        return true;
    }
}
