package com.zhamty.commandblockerz.spigot;

import com.zhamty.commandblockerz.core.managers.CommandsManager;
import com.zhamty.commandblockerz.core.managers.ConfigManager;
import com.zhamty.commandblockerz.core.managers.UpdateCheckerManager;
import com.zhamty.commandblockerz.core.model.internal.UpdateCheckerResult;
import com.zhamty.commandblockerz.spigot.listeners.PlayerListener;
import com.zhamty.commandblockerz.spigot.listeners.PlayerListenerNew;
import com.zhamty.commandblockerz.spigot.managers.BungeeMessagingManager;
import com.zhamty.commandblockerz.spigot.managers.ProtocolLibManager;
import com.zhamty.commandblockerz.spigot.managers.ViaVersionManager;
import com.zhamty.commandblockerz.spigot.utils.MessagesUtils;
import com.zhamty.commandblockerz.spigot.utils.OtherUtils;
import com.zhamty.commandblockerz.spigot.utils.ServerVersion;
import org.bukkit.Bukkit;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class CommandBlockerZ extends JavaPlugin {

    public static String prefix = "&8[&bCommand&9BlockerZ&8]";
    private PluginDescriptionFile pdfFile = getDescription();
    public String version = pdfFile.getVersion();
    public static ServerVersion serverVersion;
    private ProtocolLibManager protocolLibManager;
    private ViaVersionManager viaVersionManager;
    private BungeeMessagingManager bungeeMessagingManager;
    private CommandsManager commandsManager;
    private ConfigManager configManager;
    private UpdateCheckerManager updateCheckerManager;

    public void onEnable(){
        setVersion();
        this.configManager = new ConfigManager(this.getDataFolder().toPath(),"config.yml","config.yml",false);
        this.configManager.registerConfig();
        this.configManager.checkMessagesUpdate();
        commandsManager = new CommandsManager(configManager.getConfig());
        registerCommands();
        registerEvents();
        bungeeMessagingManager = new BungeeMessagingManager(this);
        if(this.configManager.getConfig().getBoolean("legacy_support")){
            protocolLibManager = new ProtocolLibManager(this);
        }
        viaVersionManager = new ViaVersionManager(this);

        Bukkit.getConsoleSender().sendMessage(MessagesUtils.getColoredMessage(prefix+" &eHas been enabled! &fVersion: "+version));
        Bukkit.getConsoleSender().sendMessage(MessagesUtils.getColoredMessage(prefix+" &eFork of EasyCommandBlocker by Ajneb97"));

        updateCheckerManager = new UpdateCheckerManager(version);
        updateMessage(updateCheckerManager.check());
    }

    public void onDisable(){
        Bukkit.getConsoleSender().sendMessage(MessagesUtils.getColoredMessage(prefix+" &eHas been disabled! &fVersion: "+version));
    }

    public void setVersion(){
        String packageName = Bukkit.getServer().getClass().getPackage().getName();
        String minecraftVersion = ServerVersion.getMinecraftVersion();
        switch(minecraftVersion){
            case "1.20.5":
            case "1.20.6":
                serverVersion = ServerVersion.v1_20_R4;
                break;
            case "1.21":
            case "1.21.1":
                serverVersion = ServerVersion.v1_21_R1;
                break;
            case "1.21.2":
            case "1.21.3":
                serverVersion = ServerVersion.v1_21_R2;
                break;
            case "1.21.4":
                serverVersion = ServerVersion.v1_21_R3;
                break;
            case "1.21.5":
                serverVersion = ServerVersion.v1_21_R4;
                break;
            case "1.21.6":
            case "1.21.7":
            case "1.21.8":
                serverVersion = ServerVersion.v1_21_R5;
                break;
            case "1.21.9":
            case "1.21.10":
                serverVersion = ServerVersion.v1_21_R6;
                break;
            case "1.21.11":
                serverVersion = ServerVersion.v1_21_R7;
                break;
            case "26.1":
            case "26.1.1":
            case "26.1.2":
                serverVersion = ServerVersion.v26_1;
                break;
            case "26.2":
                serverVersion = ServerVersion.v26_2;
                break;
            case "26.3":
                serverVersion = ServerVersion.v26_3;
                break;
            case "26.4":
                serverVersion = ServerVersion.v26_4;
                break;
            default:
                try{
                    serverVersion = ServerVersion.valueOf(packageName.replace("org.bukkit.craftbukkit.", ""));
                }catch(Exception e){
                    serverVersion = ServerVersion.v26_4;
                }
        }
    }

    public void customReload(){
        configManager.registerConfig();
        this.commandsManager.load(configManager.getConfig());
    }

    public void registerCommands(){
        this.getCommand("commandblockerz").setExecutor(new MainCommand(this));
    }

    public void registerEvents() {
        PluginManager pm = getServer().getPluginManager();
        pm.registerEvents(new PlayerListener(this), this);
        if(!OtherUtils.serverIsLegacy()){
            pm.registerEvents(new PlayerListenerNew(this), this);
        }
    }

    public ProtocolLibManager getProtocolLibManager() {
        return protocolLibManager;
    }

    public ViaVersionManager getViaVersionManager() {
        return viaVersionManager;
    }

    public BungeeMessagingManager getBungeeMessagingManager() {
        return bungeeMessagingManager;
    }

    public UpdateCheckerManager getUpdateCheckerManager() {
        return updateCheckerManager;
    }

    public CommandsManager getCommandsManager() {
        return commandsManager;
    }

    public void updateMessage(UpdateCheckerResult result){
        if(!result.isError()){
            String latestVersion = result.getLatestVersion();
            if(latestVersion != null){
                Bukkit.getConsoleSender().sendMessage(MessagesUtils.getColoredMessage("&cThere is a new version available. &e(&7"+latestVersion+"&e)"));
                Bukkit.getConsoleSender().sendMessage(MessagesUtils.getColoredMessage("&cYou can download it at: &fhttps://github.com/zhamty/CommandBlockerZ/releases"));
            }
        }else{
            Bukkit.getConsoleSender().sendMessage(MessagesUtils.getColoredMessage(prefix+" &cError while checking update."));
        }
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }
}
