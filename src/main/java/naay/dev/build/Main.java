package naay.dev.build;

import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
    public static Main instance;
    
    @Override
    public void onEnable() {
        instance = this;
        getLogger().info("NaayBuild ativado!");
    }
    
    @Override
    public void onDisable() {
        getLogger().info("NaayBuild desativado.");
    }
}