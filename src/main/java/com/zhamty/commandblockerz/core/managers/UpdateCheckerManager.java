package com.zhamty.commandblockerz.core.managers;

import com.zhamty.commandblockerz.core.model.internal.UpdateCheckerResult;

public class UpdateCheckerManager {

    private String version;
    private String latestVersion;

    public UpdateCheckerManager(String version){
        this.version = version;
    }

    public UpdateCheckerResult check(){
        // Update checking is disabled until CommandBlockerZ is published on a platform.
        return UpdateCheckerResult.noErrors(null);
    }

    public String getLatestVersion() {
        return latestVersion;
    }
}
