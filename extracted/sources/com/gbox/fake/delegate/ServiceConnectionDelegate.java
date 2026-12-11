package com.gbox.fake.delegate;

import android.app.IServiceConnection;
import android.content.ComponentName;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import black.android.app.BRIServiceConnectionO;
import com.gbox.utils.compat.BuildCompat;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.jar:com/gbox/fake/delegate/ServiceConnectionDelegate.class */
public class ServiceConnectionDelegate extends IServiceConnection.Stub {
    private static final Map<IBinder, ServiceConnectionDelegate> sServiceConnectDelegate = new HashMap();
    private final ComponentName mComponentName;
    private final IServiceConnection mConn;

    private ServiceConnectionDelegate(IServiceConnection iServiceConnection, ComponentName componentName) {
        this.mConn = iServiceConnection;
        this.mComponentName = componentName;
    }

    public static IServiceConnection createProxy(IServiceConnection iServiceConnection, Intent intent) {
        IBinder asBinder = iServiceConnection.asBinder();
        ServiceConnectionDelegate serviceConnectionDelegate = sServiceConnectDelegate.get(asBinder);
        ServiceConnectionDelegate serviceConnectionDelegate2 = serviceConnectionDelegate;
        if (serviceConnectionDelegate == null) {
            try {
                asBinder.linkToDeath(new IBinder.DeathRecipient(asBinder) { // from class: com.gbox.fake.delegate.ServiceConnectionDelegate.1
                    final IBinder val$iBinder;

                    {
                        this.val$iBinder = asBinder;
                    }

                    @Override // android.os.IBinder.DeathRecipient
                    public void binderDied() {
                        ServiceConnectionDelegate.sServiceConnectDelegate.remove(this.val$iBinder);
                        this.val$iBinder.unlinkToDeath(this, 0);
                    }
                }, 0);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            serviceConnectionDelegate2 = new ServiceConnectionDelegate(iServiceConnection, intent.getComponent());
            sServiceConnectDelegate.put(asBinder, serviceConnectionDelegate2);
        }
        return serviceConnectionDelegate2;
    }

    public static ServiceConnectionDelegate getDelegate(IBinder iBinder) {
        return sServiceConnectDelegate.get(iBinder);
    }

    @Override // android.app.IServiceConnection
    public void connected(ComponentName componentName, IBinder iBinder) throws RemoteException {
        connected(componentName, iBinder, false);
    }

    public void connected(ComponentName componentName, IBinder iBinder, boolean z) throws RemoteException {
        if (BuildCompat.isOreo()) {
            BRIServiceConnectionO.get(this.mConn).connected(this.mComponentName, iBinder, z);
        } else {
            this.mConn.connected(componentName, iBinder);
        }
    }
}
