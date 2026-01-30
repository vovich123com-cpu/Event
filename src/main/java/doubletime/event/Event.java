package doubletime.event;


import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.Random;
import static doubletime.event.activateEvent.fauna;

public class Event extends JavaPlugin {
    Random random = new Random();
    private Economy economy;
    public static int beacon;
    public static int airdrop;
    public static int deats;
    public static int omegaair;
    public static boolean active;

    @Override
    public void onEnable() {
        if (!setupEconomy()) {
            getLogger().warning("Vault Не найден");
            getServer().getPluginManager().disablePlugin(this);
        }


        getLogger().info("Event enabled!");
        new BukkitRunnable(){
            @Override
            public void run(){
                count();
            }
        }.runTaskTimer(this, 20L, 24000L);
    }

    @Override
    public void onDisable() {
        getLogger().info("Event disable");
    }

    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) return false;
        RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) return false;
        economy = rsp.getProvider();
        return economy != null;
    }
    private void count(){
        int event = randim();
        fauna(event);
    }
    private int randim(){
        return random.nextInt(5);

    }

}