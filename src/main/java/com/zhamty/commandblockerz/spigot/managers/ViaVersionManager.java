package com.zhamty.commandblockerz.spigot.managers;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.ViaAPI;
import com.zhamty.commandblockerz.spigot.CommandBlockerZ;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class ViaVersionManager {

    private CommandBlockerZ plugin;
    private boolean enabled;
    public ViaVersionManager(CommandBlockerZ plugin){
        this.plugin = plugin;
        this.enabled = false;
        if(Bukkit.getServer().getPluginManager().getPlugin("ViaVersion") != null) {
            this.enabled = true;
        }
    }

    public boolean playerIsLegacy(Player player){
        if(!enabled){
            return false;
        }

        ViaAPI api = Via.getAPI();
        int version = api.getPlayerVersion(player);
        if(version <= 340){
            return true;
        }
        return false;
    }
}
