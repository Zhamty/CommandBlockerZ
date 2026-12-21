package com.zhamty.commandblockerz.waterfall.listeners;

import com.zhamty.commandblockerz.core.managers.CommandsManager;
import com.zhamty.commandblockerz.core.model.TabCommandList;
import com.zhamty.commandblockerz.core.model.internal.UseCommandResult;
import com.zhamty.commandblockerz.waterfall.CommandBlockerZ;
import com.zhamty.commandblockerz.waterfall.api.CommandBlockedEvent;
import com.zhamty.commandblockerz.waterfall.utils.ActionsUtils;
import io.github.waterfallmc.waterfall.event.ProxyDefineCommandsEvent;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.ChatEvent;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;
import net.md_5.bungee.event.EventPriority;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class PlayerListener implements Listener {

    private CommandBlockerZ plugin;
    public PlayerListener(CommandBlockerZ plugin){
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void executeCommand(ChatEvent event){
        if(event.getSender() instanceof ProxiedPlayer){
            ProxiedPlayer player = (ProxiedPlayer) event.getSender();
            String command = event.getMessage();

            if(!command.startsWith("/")){
                return;
            }
            if(player.hasPermission("commandblockerz.bypass.commands") || player.hasPermission("easycommandblocker.bypass.commands")){
                return;
            }

            CommandsManager commandsManager = plugin.getCommandsManager();
            UseCommandResult result = commandsManager.useCommand(command);
            if(!result.isCanUseCommand()){
                CommandBlockedEvent commandBlockedEvent = new CommandBlockedEvent(player,result.getFoundCommand(),command);
                plugin.getProxy().getPluginManager().callEvent(commandBlockedEvent);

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
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onTab(ProxyDefineCommandsEvent event){
        if(event.getReceiver() instanceof ProxiedPlayer) {
            ProxiedPlayer player = (ProxiedPlayer) event.getReceiver();

            if(player.hasPermission("commandblockerz.bypass.tab") || player.hasPermission("easycommandblocker.bypass.tab")){
                return;
            }

            CommandsManager commandsManager = plugin.getCommandsManager();
            List<String> permissions = new ArrayList<String>(player.getPermissions());
            for(TabCommandList tab : commandsManager.getConfigStructure().getTabCommandList()){
                if(player.hasPermission(tab.getLegacyPermission()) && !permissions.contains(tab.getPermission())){
                    permissions.add(tab.getPermission());
                }
            }
            List<String> commands = commandsManager.getTabCommands(permissions);

            Map<String, Command> serverCommands = event.getCommands();

            Iterator<Map.Entry<String,Command>> iter = serverCommands.entrySet().iterator();
            while (iter.hasNext()) {
                Map.Entry<String,Command> entry = iter.next();
                if(!commands.contains("/"+entry.getKey().toLowerCase())){
                    iter.remove();
                }
            }
        }
    }
}
