package com.gbox.core.system.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.AtomicFile;
import android.util.SparseArray;
import black.android.location.BRILocationListener;
import black.android.location.BRILocationListenerStub;
import com.gbox.GBoxCore;
import com.gbox.core.env.GEnvironment;
import com.gbox.core.system.ISystemService;
import com.gbox.core.system.location.IBLocationManagerService;
import com.gbox.entity.location.BCell;
import com.gbox.entity.location.BLocation;
import com.gbox.entity.location.BLocationConfig;
import com.gbox.utils.CloseUtils;
import com.gbox.utils.FileUtils;
import com.gbox.utils.Slog;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
/* loaded from: classes.jar:com/gbox/core/system/location/BLocationManagerService.class */
public class BLocationManagerService extends IBLocationManagerService.Stub implements ISystemService {
    public static final String TAG = "BLocationManagerService";
    private static final BLocationManagerService sService = new BLocationManagerService();
    private final SparseArray<HashMap<String, BLocationConfig>> mLocationConfigs = new SparseArray<>();
    private final BLocationConfig mGlobalConfig = new BLocationConfig();
    private final Map<IBinder, LocationRecord> mLocationListeners = new HashMap();
    private final Executor mThreadPool = Executors.newCachedThreadPool();

    private void addTask(final IBinder iBinder) {
        this.mThreadPool.execute(new Runnable(this, iBinder) { // from class: com.gbox.core.system.location.BLocationManagerService$$ExternalSyntheticLambda1
            public final BLocationManagerService f$0;
            public final IBinder f$1;

            {
                this.f$0 = this;
                this.f$1 = iBinder;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m846x953959c6(this.f$1);
            }
        });
    }

    public static BLocationManagerService get() {
        return sService;
    }

    private BLocationConfig getOrCreateConfig(int i, String str) {
        BLocationConfig bLocationConfig;
        synchronized (this.mLocationConfigs) {
            HashMap<String, BLocationConfig> hashMap = this.mLocationConfigs.get(i);
            HashMap<String, BLocationConfig> hashMap2 = hashMap;
            if (hashMap == null) {
                hashMap2 = new HashMap<>();
                this.mLocationConfigs.put(i, hashMap2);
            }
            BLocationConfig bLocationConfig2 = hashMap2.get(str);
            bLocationConfig = bLocationConfig2;
            if (bLocationConfig2 == null) {
                bLocationConfig = new BLocationConfig();
                bLocationConfig.pattern = 0;
                hashMap2.put(str, bLocationConfig);
            }
        }
        return bLocationConfig;
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public List<BCell> getAllCell(int i, String str) {
        BLocationConfig orCreateConfig = getOrCreateConfig(i, str);
        int i2 = orCreateConfig.pattern;
        if (i2 != 1) {
            if (i2 != 2) {
                return null;
            }
            return orCreateConfig.allCell;
        }
        return this.mGlobalConfig.allCell;
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public BCell getCell(int i, String str) {
        BLocationConfig orCreateConfig = getOrCreateConfig(i, str);
        int i2 = orCreateConfig.pattern;
        if (i2 != 1) {
            if (i2 != 2) {
                return null;
            }
            return orCreateConfig.cell;
        }
        return this.mGlobalConfig.cell;
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public BLocation getGlobalLocation() {
        BLocation bLocation;
        synchronized (this.mGlobalConfig) {
            bLocation = this.mGlobalConfig.location;
        }
        return bLocation;
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public List<BCell> getGlobalNeighboringCell() {
        List<BCell> list;
        synchronized (this.mGlobalConfig) {
            list = this.mGlobalConfig.neighboringCellInfo;
        }
        return list;
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public BLocation getLocation(int i, String str) {
        BLocationConfig orCreateConfig = getOrCreateConfig(i, str);
        int i2 = orCreateConfig.pattern;
        if (i2 != 1) {
            if (i2 != 2) {
                return null;
            }
            return orCreateConfig.location;
        }
        return this.mGlobalConfig.location;
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public List<BCell> getNeighboringCell(int i, String str) {
        List<BCell> list;
        synchronized (this.mLocationConfigs) {
            list = getOrCreateConfig(i, str).allCell;
        }
        return list;
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public int getPattern(int i, String str) {
        int i2;
        synchronized (this.mLocationConfigs) {
            i2 = getOrCreateConfig(i, str).pattern;
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$addTask$1$com-gbox-core-system-location-BLocationManagerService  reason: not valid java name */
    public /* synthetic */ void m846x953959c6(IBinder iBinder) {
        final BLocation location;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = null;
        while (iBinder.pingBinder()) {
            final IInterface asInterface = BRILocationListenerStub.get().asInterface(iBinder);
            LocationRecord locationRecord = this.mLocationListeners.get(iBinder);
            if (locationRecord != null && (location = getLocation(locationRecord.userId, locationRecord.packageName)) != null) {
                if (!location.equals(obj) || System.currentTimeMillis() - currentTimeMillis >= 3000) {
                    currentTimeMillis = System.currentTimeMillis();
                    GBoxCore.get().getHandler().post(new Runnable(asInterface, location) { // from class: com.gbox.core.system.location.BLocationManagerService$$ExternalSyntheticLambda0
                        public final IInterface f$0;
                        public final BLocation f$1;

                        {
                            this.f$0 = asInterface;
                            this.f$1 = location;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            BRILocationListener.get(this.f$0).onLocationChanged(this.f$1.convert2SystemLocation());
                        }
                    });
                    obj = location;
                } else {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e) {
                    }
                }
            }
        }
    }

    public void loadConfig() {
        FileInputStream fileInputStream;
        Parcel obtain = Parcel.obtain();
        try {
            try {
                if (!GEnvironment.getFakeLocationConf().exists()) {
                    obtain.recycle();
                    CloseUtils.close(null);
                    return;
                }
                fileInputStream = new FileInputStream(GEnvironment.getFakeLocationConf());
                try {
                    byte[] byteArray = FileUtils.toByteArray(fileInputStream);
                    obtain.unmarshall(byteArray, 0, byteArray.length);
                    obtain.setDataPosition(0);
                    synchronized (this.mGlobalConfig) {
                        this.mGlobalConfig.refresh(obtain);
                    }
                    synchronized (this.mLocationConfigs) {
                        this.mLocationConfigs.clear();
                        int readInt = obtain.readInt();
                        for (int i = 0; i < readInt; i++) {
                            int readInt2 = obtain.readInt();
                            HashMap<String, BLocationConfig> readHashMap = obtain.readHashMap(BLocationConfig.class.getClassLoader());
                            this.mLocationConfigs.put(readInt2, readHashMap);
                            Slog.d(TAG, "load userId: " + readInt2 + ", config: " + readHashMap);
                        }
                    }
                    obtain.recycle();
                    CloseUtils.close(fileInputStream);
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    FileInputStream fileInputStream2 = fileInputStream;
                    Slog.d(TAG, "bad config");
                    FileInputStream fileInputStream3 = fileInputStream;
                    FileUtils.deleteDir(GEnvironment.getFakeLocationConf());
                    obtain.recycle();
                    CloseUtils.close(fileInputStream);
                }
            } catch (Throwable th) {
                th = th;
                obtain.recycle();
                CloseUtils.close(null);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            obtain.recycle();
            CloseUtils.close(null);
            throw th;
        }
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public void removeUpdates(IBinder iBinder) {
        if (iBinder == null || !iBinder.pingBinder()) {
            return;
        }
        this.mLocationListeners.remove(iBinder);
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public void requestLocationUpdates(IBinder iBinder, String str, int i) throws RemoteException {
        if (iBinder == null || !iBinder.pingBinder() || this.mLocationListeners.containsKey(iBinder)) {
            return;
        }
        iBinder.linkToDeath(new IBinder.DeathRecipient(this, iBinder) { // from class: com.gbox.core.system.location.BLocationManagerService.1
            final BLocationManagerService this$0;
            final IBinder val$listener;

            {
                this.this$0 = this;
                this.val$listener = iBinder;
            }

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                this.val$listener.unlinkToDeath(this, 0);
                this.this$0.mLocationListeners.remove(this.val$listener);
            }
        }, 0);
        this.mLocationListeners.put(iBinder, new LocationRecord(str, i));
        addTask(iBinder);
    }

    public void save() {
        synchronized (this.mGlobalConfig) {
            synchronized (this.mLocationConfigs) {
                Parcel obtain = Parcel.obtain();
                AtomicFile atomicFile = new AtomicFile(GEnvironment.getFakeLocationConf());
                FileOutputStream fileOutputStream = null;
                try {
                    this.mGlobalConfig.writeToParcel(obtain, 0);
                    obtain.writeInt(this.mLocationConfigs.size());
                    for (int i = 0; i < this.mLocationConfigs.size(); i++) {
                        int keyAt = this.mLocationConfigs.keyAt(i);
                        HashMap<String, BLocationConfig> valueAt = this.mLocationConfigs.valueAt(i);
                        obtain.writeInt(keyAt);
                        obtain.writeMap(valueAt);
                    }
                    obtain.setDataPosition(0);
                    FileOutputStream startWrite = atomicFile.startWrite();
                    FileUtils.writeParcelToOutput(obtain, startWrite);
                    fileOutputStream = startWrite;
                    atomicFile.finishWrite(startWrite);
                    obtain.recycle();
                    CloseUtils.close(startWrite);
                } catch (Throwable th) {
                    try {
                        th.printStackTrace();
                        atomicFile.failWrite(fileOutputStream);
                        obtain.recycle();
                        CloseUtils.close(fileOutputStream);
                    } catch (Throwable th2) {
                        obtain.recycle();
                        CloseUtils.close(fileOutputStream);
                        throw th2;
                    }
                }
            }
        }
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public void setAllCell(int i, String str, List<BCell> list) {
        synchronized (this.mLocationConfigs) {
            getOrCreateConfig(i, str).allCell = list;
            save();
        }
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public void setCell(int i, String str, BCell bCell) {
        synchronized (this.mLocationConfigs) {
            getOrCreateConfig(i, str).cell = bCell;
            save();
        }
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public void setGlobalAllCell(List<BCell> list) {
        synchronized (this.mGlobalConfig) {
            this.mGlobalConfig.allCell = list;
            save();
        }
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public void setGlobalCell(BCell bCell) {
        synchronized (this.mGlobalConfig) {
            this.mGlobalConfig.cell = bCell;
            save();
        }
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public void setGlobalLocation(BLocation bLocation) {
        synchronized (this.mGlobalConfig) {
            this.mGlobalConfig.location = bLocation;
            save();
        }
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public void setGlobalNeighboringCell(List<BCell> list) {
        synchronized (this.mGlobalConfig) {
            this.mGlobalConfig.neighboringCellInfo = list;
            save();
        }
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public void setLocation(int i, String str, BLocation bLocation) {
        synchronized (this.mLocationConfigs) {
            getOrCreateConfig(i, str).location = bLocation;
            save();
        }
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public void setNeighboringCell(int i, String str, List<BCell> list) {
        synchronized (this.mLocationConfigs) {
            getOrCreateConfig(i, str).allCell = list;
            save();
        }
    }

    @Override // com.gbox.core.system.location.IBLocationManagerService
    public void setPattern(int i, String str, int i2) {
        synchronized (this.mLocationConfigs) {
            getOrCreateConfig(i, str).pattern = i2;
            save();
        }
    }

    @Override // com.gbox.core.system.ISystemService
    public void systemReady() {
        loadConfig();
        for (IBinder iBinder : this.mLocationListeners.keySet()) {
            addTask(iBinder);
        }
    }
}
