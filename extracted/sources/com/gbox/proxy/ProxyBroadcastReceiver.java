package com.gbox.proxy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import com.gbox.GBoxCore;
import com.gbox.entity.am.PendingResultData;
import com.gbox.proxy.record.ProxyBroadcastRecord;
/* loaded from: classes.jar:com/gbox/proxy/ProxyBroadcastReceiver.class */
public class ProxyBroadcastReceiver extends BroadcastReceiver {
    public static final String TAG = "ProxyBroadcastReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        intent.setExtrasClassLoader(context.getClassLoader());
        ProxyBroadcastRecord create = ProxyBroadcastRecord.create(intent);
        if (create.mIntent == null) {
            return;
        }
        BroadcastReceiver.PendingResult goAsync = goAsync();
        try {
            GBoxCore.getBActivityManager().scheduleBroadcastReceiver(create.mIntent, new PendingResultData(goAsync), create.mUserId);
        } catch (RemoteException e) {
            goAsync.finish();
        }
    }
}
