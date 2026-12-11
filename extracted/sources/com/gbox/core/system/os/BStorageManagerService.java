package com.gbox.core.system.os;

import android.net.Uri;
import android.os.Process;
import android.os.storage.StorageVolume;
import black.android.os.storage.BRStorageManager;
import black.android.os.storage.BRStorageVolume;
import com.gbox.GBoxCore;
import com.gbox.core.env.GEnvironment;
import com.gbox.core.system.ISystemService;
import com.gbox.core.system.os.IBStorageManagerService;
import com.gbox.core.system.user.BUserHandle;
import com.gbox.fake.provider.FileProvider;
import com.gbox.proxy.ProxyManifest;
import com.gbox.utils.compat.BuildCompat;
import java.io.File;
/* loaded from: classes.jar:com/gbox/core/system/os/BStorageManagerService.class */
public class BStorageManagerService extends IBStorageManagerService.Stub implements ISystemService {
    private static final BStorageManagerService sService = new BStorageManagerService();

    public static BStorageManagerService get() {
        return sService;
    }

    @Override // com.gbox.core.system.os.IBStorageManagerService
    public Uri getUriForFile(String str) {
        return FileProvider.getUriForFile(GBoxCore.getContext(), ProxyManifest.getProxyFileProvider(), new File(str));
    }

    @Override // com.gbox.core.system.os.IBStorageManagerService
    public StorageVolume[] getVolumeList(int i, String str, int i2, int i3) {
        if (BRStorageManager.get().getVolumeList(0, 0) == null) {
            return null;
        }
        try {
            StorageVolume[] volumeList = BRStorageManager.get().getVolumeList(BUserHandle.getUserId(Process.myUid()), 0);
            if (volumeList == null) {
                return null;
            }
            for (StorageVolume storageVolume : volumeList) {
                BRStorageVolume.get(storageVolume)._set_mPath(GEnvironment.getExternalStorageDirectory());
                if (BuildCompat.isPie()) {
                    BRStorageVolume.get(storageVolume)._set_mInternalPath(GEnvironment.getExternalStorageDirectory());
                }
            }
            return volumeList;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.gbox.core.system.ISystemService
    public void systemReady() {
    }
}
