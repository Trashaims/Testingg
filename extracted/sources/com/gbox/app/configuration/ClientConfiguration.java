package com.gbox.app.configuration;

import java.io.File;
/* loaded from: classes.jar:com/gbox/app/configuration/ClientConfiguration.class */
public abstract class ClientConfiguration {
    public abstract String getHostPackageName();

    public boolean isEnableDaemonService() {
        return true;
    }

    public boolean isEnableLauncherActivity() {
        return true;
    }

    public boolean isHideRoot() {
        return false;
    }

    public boolean isHideXposed() {
        return false;
    }

    public boolean requestInstallPackage(File file) {
        return false;
    }
}
