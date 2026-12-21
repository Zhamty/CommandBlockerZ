package com.zhamty.commandblockerz.spigot.listeners;

import com.zhamty.commandblockerz.core.managers.CommandsManager;
import com.zhamty.commandblockerz.core.model.internal.UseCommandResult;
import com.zhamty.commandblockerz.spigot.CommandBlockerZ;
import com.zhamty.commandblockerz.spigot.api.CommandBlockedEvent;
import com.zhamty.commandblockerz.spigot.utils.ActionsUtils;
import com.zhamty.commandblockerz.spigot.utils.MessagesUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerJoinEvent;

import java.util.List;

public class PlayerListener implements Listener {

    private CommandBlockerZ plugin;
    public PlayerListener(CommandBlockerZ plugin){
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void executeCommand(PlayerCommandPreprocessEvent event){
        Player player = event.getPlayer();
        String command = event.getMessage();
        if(player.isOp() || player.hasPermission("commandblockerz.bypass.commands") || player.hasPermission("easycommandblocker.bypass.commands")){
            return;
        }

        CommandsManager commandsManager = plugin.getCommandsManager();
        UseCommandResult result = commandsManager.useCommand(command);
        if(!result.isCanUseCommand()){
            CommandBlockedEvent commandBlockedEvent = new CommandBlockedEvent(player,result.getFoundCommand(),command);
            plugin.getServer().getPluginManager().callEvent(commandBlockedEvent);

            if(!commandBlockedEvent.isCancelled()){
                List<String> actions = commandsManager.getActionsForCustomCommand(result.getFoundCommand());
                if(actions == null){
                    actions = commandsManager.getBlockCommandDefaultActions();
                }
                ActionsUtils.executeActions(actions,player);
                event.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void updateNotification(PlayerJoinEvent event){
        Player player = event.getPlayer();
        String latestVersion = plugin.getUpdateCheckerManager().getLatestVersion();
        if(player.isOp() && plugin.getConfigManager().getConfig().getBoolean("update_notify") && latestVersion != null && !plugin.version.equals(latestVersion)){
            player.sendMessage(MessagesUtils.getColoredMessage(plugin.prefix+" &cThere is a new version available. &e(&7"+latestVersion+"&e)"));
            player.sendMessage(MessagesUtils.getColoredMessage("&cYou can download it at: &ahttps://github.com/zhamty/CommandBlockerZ/releases"));
        }
    }
}
