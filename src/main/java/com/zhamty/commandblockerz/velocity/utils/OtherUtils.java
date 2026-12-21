package com.zhamty.commandblockerz.velocity.utils;

import com.velocitypowered.api.proxy.Player;
import com.zhamty.commandblockerz.core.managers.CommandsManager;
import com.zhamty.commandblockerz.core.model.ConfigStructure;
import com.zhamty.commandblockerz.core.model.TabCommandList;

import java.util.ArrayList;
import java.util.List;

public class OtherUtils {

    public static List<String> getPermissions(Player player, CommandsManager commandsManager){
        List<String> permissions = new ArrayList<String>();
        ConfigStructure configStructure = commandsManager.getConfigStructure();
        for(TabCommandList t : configStructure.getTabCommandList()){
            String perm = t.getPermission();
            if(player.hasPermission(perm) || player.hasPermission(t.getLegacyPermission())){
                permissions.add(perm);
            }
        }
        return permissions;
    }
}
