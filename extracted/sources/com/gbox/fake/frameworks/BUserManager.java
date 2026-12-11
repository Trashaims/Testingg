package com.gbox.fake.frameworks;

import android.os.RemoteException;
import com.gbox.core.system.ServiceManager;
import com.gbox.core.system.user.BUserInfo;
import com.gbox.core.system.user.IBUserManagerService;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.jar:com/gbox/fake/frameworks/BUserManager.class */
public class BUserManager extends BlackManager<IBUserManagerService> {
    private static final BUserManager sUserManager = new BUserManager();

    public static BUserManager get() {
        return sUserManager;
    }

    public BUserInfo createUser(int i) {
        try {
            return getService().createUser(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void deleteUser(int i) {
        try {
            getService().deleteUser(i);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.gbox.fake.frameworks.BlackManager
    protected String getServiceName() {
        return ServiceManager.USER_MANAGER;
    }

    public List<BUserInfo> getUsers() {
        try {
            return getService().getUsers();
        } catch (RemoteException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}
