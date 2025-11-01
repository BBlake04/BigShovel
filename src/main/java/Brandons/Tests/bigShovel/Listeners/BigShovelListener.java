package Brandons.Tests.bigShovel.Listeners;

import org.bukkit.ChatColor;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

public class BigShovelListener implements Listener {

    @EventHandler
    public void onShovelDig(BlockBreakEvent e) {
        Player player = e.getPlayer();
        ItemStack bigShovel = player.getInventory().getItemInMainHand();

        if (bigShovel != null && bigShovel.getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.DARK_RED + "BIG SHOVEL")) {
            Block middleBlock = e.getBlock();
            float yaw = player.getLocation().getYaw();

            if (yaw < 0) {
                yaw += 360;
            }

            if (yaw >= 45 && yaw < 135) {
                //Player facing west
                Block leftBlock = middleBlock.getRelative(BlockFace.SOUTH);
                Block rightBlock = middleBlock.getRelative(BlockFace.NORTH);
                Block[] blocks = {leftBlock, middleBlock, rightBlock};

                for (int i = 0; i < 3; i++) {
                    //Break entire bottom layer column
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.DOWN).getRelative(BlockFace.WEST).getRelative(BlockFace.WEST).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.DOWN).getRelative(BlockFace.WEST).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.DOWN).breakNaturally(bigShovel);
                    //Break entire middle layer column
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.WEST).getRelative(BlockFace.WEST).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.WEST).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.DOWN).breakNaturally(bigShovel);
                    //Break entire top layer column
                    blocks[i].getRelative(BlockFace.WEST).getRelative(BlockFace.WEST).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.WEST).breakNaturally(bigShovel);
                    blocks[i].breakNaturally(bigShovel);
                }

            } else if (yaw >= 135 && yaw < 225) {
                //Player facing north
                Block leftBlock = middleBlock.getRelative(BlockFace.WEST);
                Block rightBlock = middleBlock.getRelative(BlockFace.EAST);
                Block[] blocks = {leftBlock, middleBlock, rightBlock};

                for (int i = 0; i < 3; i++) {
                    //Break entire bottom layer column
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.DOWN).getRelative(BlockFace.NORTH).getRelative(BlockFace.NORTH).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.DOWN).getRelative(BlockFace.NORTH).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.DOWN).breakNaturally(bigShovel);
                    //Break entire middle layer column
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.NORTH).getRelative(BlockFace.NORTH).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.NORTH).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.DOWN).breakNaturally(bigShovel);
                    //Break entire top layer column
                    blocks[i].getRelative(BlockFace.NORTH).getRelative(BlockFace.NORTH).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.NORTH).breakNaturally(bigShovel);
                    blocks[i].breakNaturally(bigShovel);
                }
            } else if (yaw >= 225 && yaw < 315) {
                //Player facing east
                Block leftBlock = middleBlock.getRelative(BlockFace.NORTH);
                Block rightBlock = middleBlock.getRelative(BlockFace.SOUTH);
                Block[] blocks = {leftBlock, middleBlock, rightBlock};

                for (int i = 0; i < 3; i++) {
                    //Break entire bottom layer column
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.DOWN).getRelative(BlockFace.EAST).getRelative(BlockFace.EAST).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.DOWN).getRelative(BlockFace.EAST).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.DOWN).breakNaturally(bigShovel);
                    //Break entire middle layer column
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.EAST).getRelative(BlockFace.EAST).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.EAST).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.DOWN).breakNaturally(bigShovel);
                    //Break entire top layer column
                    blocks[i].getRelative(BlockFace.EAST).getRelative(BlockFace.EAST).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.EAST).breakNaturally(bigShovel);
                    blocks[i].breakNaturally(bigShovel);
                }
            } else { // Between 315 and 44 yaw
                //Player facing south
                Block leftBlock = middleBlock.getRelative(BlockFace.EAST);
                Block rightBlock = middleBlock.getRelative(BlockFace.WEST);
                Block[] blocks = {leftBlock, middleBlock, rightBlock};

                for (int i = 0; i < 3; i++) {
                    //Break entire bottom layer column
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.DOWN).getRelative(BlockFace.SOUTH).getRelative(BlockFace.SOUTH).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.DOWN).getRelative(BlockFace.SOUTH).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.DOWN).breakNaturally(bigShovel);
                    //Break entire middle layer column
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.SOUTH).getRelative(BlockFace.SOUTH).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.DOWN).getRelative(BlockFace.SOUTH).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.DOWN).breakNaturally(bigShovel);
                    //Break entire top layer column
                    blocks[i].getRelative(BlockFace.SOUTH).getRelative(BlockFace.SOUTH).breakNaturally(bigShovel);
                    blocks[i].getRelative(BlockFace.SOUTH).breakNaturally(bigShovel);
                    blocks[i].breakNaturally(bigShovel);
                }
            }
        }
    }
}
