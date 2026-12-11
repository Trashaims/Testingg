package com.gbox.fake.delegate;

import android.content.IIntentReceiver;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import black.android.content.BRIIntentReceiver;
import com.gbox.app.GActivityThread;
import com.gbox.proxy.record.ProxyBroadcastRecord;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.jar:com/gbox/fake/delegate/InnerReceiverDelegate.class */
public class InnerReceiverDelegate extends IIntentReceiver.Stub {
    public static final String TAG = "InnerReceiverDelegate";
    private static final Map<IBinder, InnerReceiverDelegate> sInnerReceiverDelegate = new HashMap();
    private final WeakReference<IIntentReceiver> mIntentReceiver;

    private InnerReceiverDelegate(IIntentReceiver iIntentReceiver) {
        this.mIntentReceiver = new WeakReference<>(iIntentReceiver);
    }

    public static IIntentReceiver createProxy(IIntentReceiver iIntentReceiver) {
        if (iIntentReceiver instanceof InnerReceiverDelegate) {
            return iIntentReceiver;
        }
        IBinder asBinder = iIntentReceiver.asBinder();
        InnerReceiverDelegate innerReceiverDelegate = sInnerReceiverDelegate.get(asBinder);
        InnerReceiverDelegate innerReceiverDelegate2 = innerReceiverDelegate;
        if (innerReceiverDelegate == null) {
            try {
                asBinder.linkToDeath(new IBinder.DeathRecipient(asBinder) { // from class: com.gbox.fake.delegate.InnerReceiverDelegate.1
                    final IBinder val$iBinder;

                    {
                        this.val$iBinder = asBinder;
                    }

                    @Override // android.os.IBinder.DeathRecipient
                    public void binderDied() {
                        InnerReceiverDelegate.sInnerReceiverDelegate.remove(this.val$iBinder);
                        this.val$iBinder.unlinkToDeath(this, 0);
                    }
                }, 0);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            innerReceiverDelegate2 = new InnerReceiverDelegate(iIntentReceiver);
            sInnerReceiverDelegate.put(asBinder, innerReceiverDelegate2);
        }
        return innerReceiverDelegate2;
    }

    public static InnerReceiverDelegate getDelegate(IBinder iBinder) {
        return sInnerReceiverDelegate.get(iBinder);
    }

    @Override // android.content.IIntentReceiver
    public void performReceive(Intent intent, int i, String str, Bundle bundle, boolean z, boolean z2, int i2) {
        intent.setExtrasClassLoader(GActivityThread.getApplication().getClassLoader());
        ProxyBroadcastRecord create = ProxyBroadcastRecord.create(intent);
        if (create.mIntent != null) {
            create.mIntent.setExtrasClassLoader(GActivityThread.getApplication().getClassLoader());
            intent = create.mIntent;
        }
        IIntentReceiver iIntentReceiver = this.mIntentReceiver.get();
        if (iIntentReceiver != null) {
            BRIIntentReceiver.get(iIntentReceiver).performReceive(intent, i, str, bundle, z, z2, i2);
        }
    }
}
