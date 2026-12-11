package com.gbox.fake.frameworks;

import android.os.RemoteException;
import com.gbox.core.system.ServiceManager;
import com.gbox.core.system.pm.IBXposedManagerService;
import com.gbox.entity.pm.InstalledModule;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.jar:com/gbox/fake/frameworks/BXposedManager.class */
public class BXposedManager extends BlackManager<IBXposedManagerService> {
    private static final BXposedManager sXposedManager = new BXposedManager();

    public static BXposedManager get() {
        return sXposedManager;
    }

    public List<InstalledModule> getInstalledModules() {
        try {
            return getService().getInstalledModules();
        } catch (RemoteException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Override // com.gbox.fake.frameworks.BlackManager
    protected String getServiceName() {
        return ServiceManager.XPOSED_MANAGER;
    }

    public boolean isModuleEnable(String str) {
        try {
            return getService().isModuleEnable(str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isXPEnable() {
        try {
            return getService().isXPEnable();
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void setModuleEnable(String str, boolean z) {
        try {
            getService().setModuleEnable(str, z);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void setXPEnable(boolean z) {
        try {
            getService().setXPEnable(z);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
