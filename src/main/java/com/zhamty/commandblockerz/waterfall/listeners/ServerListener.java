package com.zhamty.commandblockerz.waterfall.listeners;

import com.zhamty.commandblockerz.core.model.GlobalVariables;
import com.zhamty.commandblockerz.waterfall.CommandBlockerZ;
import net.md_5.bungee.api.event.PluginMessageEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

public class ServerListener implements Listener {

    private CommandBlockerZ plugin;
    public ServerListener(CommandBlockerZ plugin){
        this.plugin = plugin;
    }

    @EventHandler
    public void onPluginMessage(PluginMessageEvent event){
        // Check if the identifier matches first, no matter the source.
        if (!event.getTag().equals(GlobalVariables.bungeeMainChannel)) {
            return;
        }

        event.setCancelled(true);
    }
}
