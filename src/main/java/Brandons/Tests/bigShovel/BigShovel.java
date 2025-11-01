package Brandons.Tests.bigShovel;

import Brandons.Tests.bigShovel.Commands.GetShovelCommand;
import Brandons.Tests.bigShovel.Listeners.BigShovelListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class BigShovel extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic

        getServer().getPluginManager().registerEvents(new BigShovelListener(), this);

        getCommand("shovel").setExecutor(new GetShovelCommand());

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
