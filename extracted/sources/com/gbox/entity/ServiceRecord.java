package com.gbox.entity;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.jar:com/gbox/entity/ServiceRecord.class */
public class ServiceRecord {
    private final Map<Intent.FilterComparison, BoundInfo> mBounds = new HashMap();
    private Service mService;
    private int mStartId;
    private boolean rebind;

    /* loaded from: classes.jar:com/gbox/entity/ServiceRecord$BoundInfo.class */
    public static class BoundInfo {
        private final AtomicInteger mBindCount = new AtomicInteger(0);
        private IBinder mIBinder;

        public int decrementAndGetBindCount() {
            return this.mBindCount.decrementAndGet();
        }

        public IBinder getIBinder() {
            return this.mIBinder;
        }

        public void incrementAndGetBindCount() {
            this.mBindCount.incrementAndGet();
        }

        public void setIBinder(IBinder iBinder) {
            this.mIBinder = iBinder;
        }
    }

    public void addBinder(Intent intent, IBinder iBinder) {
        Intent.FilterComparison filterComparison = new Intent.FilterComparison(intent);
        BoundInfo orCreateBoundInfo = getOrCreateBoundInfo(intent);
        BoundInfo boundInfo = orCreateBoundInfo;
        if (orCreateBoundInfo == null) {
            boundInfo = new BoundInfo();
            this.mBounds.put(filterComparison, boundInfo);
        }
        boundInfo.setIBinder(iBinder);
        try {
            iBinder.linkToDeath(new IBinder.DeathRecipient(this, iBinder, filterComparison) { // from class: com.gbox.entity.ServiceRecord.1
                final ServiceRecord this$0;
                final Intent.FilterComparison val$filterComparison;
                final IBinder val$iBinder;

                {
                    this.this$0 = this;
                    this.val$iBinder = iBinder;
                    this.val$filterComparison = filterComparison;
                }

                @Override // android.os.IBinder.DeathRecipient
                public void binderDied() {
                    this.val$iBinder.unlinkToDeath(this, 0);
                    this.this$0.mBounds.remove(this.val$filterComparison);
                }
            }, 0);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public boolean decreaseConnectionCount(Intent intent) {
        BoundInfo boundInfo = this.mBounds.get(new Intent.FilterComparison(intent));
        boolean z = true;
        if (boundInfo == null) {
            return true;
        }
        if (boundInfo.decrementAndGetBindCount() > 0) {
            z = false;
        }
        return z;
    }

    public IBinder getBinder(Intent intent) {
        return getOrCreateBoundInfo(intent).getIBinder();
    }

    public BoundInfo getOrCreateBoundInfo(Intent intent) {
        Intent.FilterComparison filterComparison = new Intent.FilterComparison(intent);
        BoundInfo boundInfo = this.mBounds.get(filterComparison);
        BoundInfo boundInfo2 = boundInfo;
        if (boundInfo == null) {
            boundInfo2 = new BoundInfo();
            this.mBounds.put(filterComparison, boundInfo2);
        }
        return boundInfo2;
    }

    public Service getService() {
        return this.mService;
    }

    public int getStartId() {
        return this.mStartId;
    }

    public boolean hasBinder(Intent intent) {
        return getOrCreateBoundInfo(intent).getIBinder() != null;
    }

    public void incrementAndGetBindCount(Intent intent) {
        getOrCreateBoundInfo(intent).incrementAndGetBindCount();
    }

    public boolean isRebind() {
        return this.rebind;
    }

    public void setRebind(boolean z) {
        this.rebind = z;
    }

    public void setService(Service service) {
        this.mService = service;
    }

    public void setStartId(int i) {
        this.mStartId = i;
    }
}
