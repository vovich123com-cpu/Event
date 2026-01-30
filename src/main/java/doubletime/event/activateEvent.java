package doubletime.event;

import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.hover.content.Text;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Color;
import org.bukkit.Location;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormat;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormats;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardReader;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.sk89q.worldedit.world.World;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Random;


public class activateEvent {

    private static final Random random = new Random();
    private static Plugin Plugin;

    public static int Regkost() {
        // Генерируем число от 0 до 99 (всего 100 вариантов)
        int chance = random.nextInt(100);

        // Распределяем "территорию" для каждого числа:

        // 0-49 (50% шанс) -> выпадет 1
        if (chance < 50) {
            return 1;
        }
        // 50-74 (25% шанс) -> выпадет 2
        else if (chance < 75) { // 50 + 25 = 75
            return 2;
        }
        // 75-89 (15% шанс) -> выпадет 3
        else if (chance < 90) { // 75 + 15 = 90
            return 3;
        }
        // 90-97 (8% шанс) -> выпадет 4
        else if (chance < 98) { // 90 + 8 = 98
            return 4;
        }
        // 98-99 (2% шанс) -> выпадет 5
        else {
            return 5;
        }
    }
    public static void fauna(int numevent){
        String event = "ERROR";
        switch (numevent){
            case 1: event = "beacon"; break;
            case 2: event = "airdrop"; break;
            case 3: event = "death"; break;
            case 4: event = "megaair"; break;
            case 5: event = "reznya"; break;
        }
        Rary(event);
    }

    public static void Rary(String event){
        int x = random.nextInt(10000) - 5000; // Пример: от -1000 до 1000
        int z = random.nextInt(10000) - 5000;

        String rary = "ERROR";
        String startsrary = "ERROR";
        int getWeightedRandom = Regkost();
        if (getWeightedRandom == 1){rary = "&aОбычный"; startsrary = "◈◇◇◇◇";}if (getWeightedRandom == 2){rary = "&9Необычный"; startsrary = "◈◈◇◇◇";}
        if (getWeightedRandom == 3){rary = "&bРедкий"; startsrary = "◈◈◈◇◇";}if (getWeightedRandom == 4){rary = "&eЛегендарный"; startsrary = "◈◈◈◈◇";}
        if (getWeightedRandom == 5){rary = "&1Эпический"; startsrary = "◈◈◈◈◈";}
        brodcast(event,1,startsrary, rary,x,z);

        String finalStartsrary = startsrary;
        String finalRary = rary;
        new BukkitRunnable() {
            @Override
            public void run() {
                start(event);
                brodcast(event,2, finalStartsrary, finalRary, x, z);
            }
        }.runTaskLater(Plugin, 3600L);

    }
    public static void brodcast(String event, int stadia, String startsrary, String rary,int x, int z){
        TextComponent message = new TextComponent(startsrary);

        // Добавляем hover событие
        message.setHoverEvent(new HoverEvent(
                HoverEvent.Action.SHOW_TEXT,
                new Text(rary)
        ));
        switch (stadia){
            case 1:
                Bukkit.broadcastMessage("§x§0§0§d§5§f§f╓§x§0§0§a§e§d§1─§x§0§0§8§8§a§2─§x§0§0§6§1§7§4─§x§0§0§3§a§4§6─§x§0§0§1§3§1§7─§x§1§7§0§0§0§0─§x§4§6§0§0§0§0─§x§7§4§0§0§0§0─§x§a§2§0§0§0§0─§x§d§1§0§0§0§0─§x§f§f§0§0§0§0╖");
                Bukkit.broadcastMessage("§x§5§4§d§a§f§4╟ §x§5§4§c§8§e§b◉§x§5§4§b§7§e§2И§x§5§4§a§5§d§9в§x§5§4§9§3§d§1е§x§5§4§8§1§c§8н§x§5§4§7§0§b§fт§x§5§4§5§e§b§6: " + ChatColor.RED + event);
                Bukkit.broadcastMessage("§x§5§4§d§a§f§4╟§x§5§4§d§4§f§1Г§x§5§4§c§e§e§eо§x§5§4§c§7§e§bт§x§5§4§c§1§e§8о§x§5§4§b§b§e§5в§x§5§4§b§5§e§1ь§x§5§4§a§f§d§eт§x§5§4§a§8§d§bе§x§5§4§a§2§d§8с§x§5§4§9§c§d§5ь §x§5§4§9§6§d§2и§x§5§4§9§0§c§fв§x§5§4§8§9§c§cе§x§5§4§8§3§c§9н§x§5§4§7§d§c§6т §x§5§4§7§7§c§2б§x§5§4§7§1§b§fу§x§5§4§6§a§b§cд§x§5§4§6§4§b§9е§x§5§4§5§e§b§6т");
                Bukkit.broadcastMessage("§x§5§4§d§a§f§4╟§x§5§4§d§0§e§fЧ§x§5§4§c§5§e§aе§x§5§4§b§b§e§5р§x§5§4§b§1§d§fе§x§5§4§a§6§d§aз §x§5§4§9§c§d§53 §x§5§4§9§2§d§0м§x§5§4§8§7§c§bи§x§5§4§7§d§c§6н§x§5§4§7§3§c§0у§x§5§4§6§8§b§bт§x§5§4§5§e§b§6ы");
                Bukkit.broadcastMessage("§x§0§0§d§5§f§f╙§x§0§0§a§e§d§1─§x§0§0§8§8§a§2─§x§0§0§6§1§7§4─§x§0§0§3§a§4§6─§x§0§0§1§3§1§7─§x§1§7§0§0§0§0─§x§4§6§0§0§0§0─§x§7§4§0§0§0§0─§x§a§2§0§0§0§0─§x§d§1§0§0§0§0─§x§f§f§0§0§0§0╜");
                break;
            case 2:
                if ("death".equals(event)){

                    break;
                }else {
                    Bukkit.broadcastMessage("§x§0§0§d§5§f§f╓§x§0§0§a§e§d§1─§x§0§0§8§8§a§2─§x§0§0§6§1§7§4─§x§0§0§3§a§4§6─§x§0§0§1§3§1§7─§x§1§7§0§0§0§0─§x§4§6§0§0§0§0─§x§7§4§0§0§0§0─§x§a§2§0§0§0§0─§x§d§1§0§0§0§0─§x§f§f§0§0§0§0╖");
                    Bukkit.broadcastMessage("§x§5§4§d§a§f§4╟ §x§5§4§c§8§e§b◉§x§5§4§b§7§e§2И§x§5§4§a§5§d§9в§x§5§4§9§3§d§1е§x§5§4§8§1§c§8н§x§5§4§7§0§b§fт§x§5§4§5§e§b§6: " + ChatColor.RED + event);
                    Bukkit.broadcastMessage("§x§5§4§d§a§f§4╟ §x§5§4§c§e§e§e◉§x§5§4§c§1§e§8Р§x§5§4§b§5§e§1е§x§5§4§a§8§d§bд§x§5§4§9§c§d§5к§x§5§4§9§0§c§fо§x§5§4§8§3§c§9с§x§5§4§7§7§c§2т§x§5§4§6§a§b§cь§x§5§4§5§e§b§6: " + startsrary);
                    Bukkit.broadcastMessage("§x§5§4§d§a§f§4╟ §x§5§4§d§2§f§0◉§x§5§4§c§9§e§cП§x§5§4§c§1§e§8о §x§5§4§b§9§e§3к§x§5§4§b§1§d§fо§x§5§4§a§8§d§bо§x§5§4§a§0§d§7р§x§5§4§9§8§d§3д§x§5§4§9§0§c§fи§x§5§4§8§7§c§bн§x§5§4§7§f§c§7а§x§5§4§7§7§c§2т§x§5§4§6§f§b§eа§x§5§4§6§6§b§aм§x§5§4§5§e§b§6: " + ChatColor.DARK_PURPLE + x + z);
                    Bukkit.broadcastMessage("§x§0§0§d§5§f§f╙§x§0§0§a§e§d§1─§x§0§0§8§8§a§2─§x§0§0§6§1§7§4─§x§0§0§3§a§4§6─§x§0§0§1§3§1§7─§x§1§7§0§0§0§0─§x§4§6§0§0§0§0─§x§7§4§0§0§0§0─§x§a§2§0§0§0§0─§x§d§1§0§0§0§0─§x§f§f§0§0§0§0╜");
                    break;
                }
        }
    }
    public static void start(String event){
        if (event.equals("death")){

        }
        // куда вставлять (замени world, x, y, z на свои)
        org.bukkit.World bukkitWorld = Bukkit.getWorld("world");
        if (bukkitWorld == null) {
            Bukkit.getLogger().warning("Мир 'world' не найден!");
            return;
        }

        // пример: вставляем в точку 100 64 100
        Location loc = new Location(bukkitWorld, 100, 64, 100);

        // имя файла схематики = название события + ".schem"
        // т.е. beacon.schem, air.schem и т.д.
        pasteSchematicFromWorldEditFolder(event + ".schem", loc);
    }

    private static void pasteSchematicFromWorldEditFolder(String schemFileName, Location loc) {
        // plugins/WorldEdit/schematics/<имя файла>
        File weSchemFolder = new File("plugins/WorldEdit/schematics");
        File schemFile = new File(weSchemFolder, schemFileName);

        if (!schemFile.exists()) {
            Bukkit.getLogger().warning("Схематика не найдена: " + schemFile.getAbsolutePath());
            return;
        }

        ClipboardFormat format = ClipboardFormats.findByFile(schemFile);
        if (format == null) {
            Bukkit.getLogger().warning("Неизвестный формат схематики: " + schemFile.getAbsolutePath());
            return;
        }

        try (FileInputStream fis = new FileInputStream(schemFile);
             ClipboardReader reader = format.getReader(fis)) {

            Clipboard clipboard = reader.read();

            World weWorld = BukkitAdapter.adapt(loc.getWorld());
            BlockVector3 to = BlockVector3.at(
                    loc.getBlockX(),
                    loc.getBlockY(),
                    loc.getBlockZ()
            );

            try (EditSession editSession = WorldEdit.getInstance()
                    .newEditSessionBuilder()
                    .world(weWorld)
                    .build()) {

                Operation operation = new ClipboardHolder(clipboard)
                        .createPaste(editSession)
                        .to(to)
                        .ignoreAirBlocks(false) // true — не вставлять воздух
                        .build();

                Operations.complete(operation);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
