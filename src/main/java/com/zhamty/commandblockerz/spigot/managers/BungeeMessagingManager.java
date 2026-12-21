package com.zhamty.commandblockerz.spigot.managers;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;
import com.zhamty.commandblockerz.core.model.GlobalVariables;
import com.zhamty.commandblockerz.spigot.CommandBlockerZ;
import com.zhamty.commandblockerz.spigot.utils.ActionsUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;

public class BungeeMessagingManager implements PluginMessageListener {

    private CommandBlockerZ plugin;
    public BungeeMessagingManager(CommandBlockerZ plugin){
        if(!plugin.getConfigManager().getConfig().getBoolean("is_network")){
            return;
        }

        Bukkit.getServer().getMessenger().registerIncomingPluginChannel(plugin, GlobalVariables.bungeeMainChannel, this);
    }

    @Override
    public void onPluginMessageReceived(String channel, Player player, byte[] bytes) {
        if(!channel.equalsIgnoreCase(GlobalVariables.bungeeMainChannel)) {
            return;
        }

        ByteArrayDataInput in = ByteStreams.newDataInput(bytes);
        String subChannel = in.readUTF();
        if(subChannel.equalsIgnoreCase( GlobalVariables.bungeeActionsSubChannel)) {
            String data = in.readUTF();

            ActionsUtils.executeAction(data,player);
        }
    }
}
