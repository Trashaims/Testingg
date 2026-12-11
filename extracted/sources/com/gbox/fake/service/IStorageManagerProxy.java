package com.gbox.fake.service;

import android.os.storage.StorageVolume;
import black.android.os.BRServiceManager;
import black.android.os.mount.BRIMountServiceStub;
import black.android.os.storage.BRIStorageManagerStub;
import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import com.gbox.utils.compat.BuildCompat;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/IStorageManagerProxy.class */
public class IStorageManagerProxy extends BinderInvocationStub {

    @ProxyMethod("getVolumeList")
    /* loaded from: classes.jar:com/gbox/fake/service/IStorageManagerProxy$GetVolumeList.class */
    public static class GetVolumeList extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            if (objArr == null) {
                StorageVolume[] volumeList = GBoxCore.getBStorageManager().getVolumeList(GActivityThread.getBUid(), null, 0, GActivityThread.getUserId());
                return volumeList == null ? method.invoke(obj, null) : volumeList;
            }
            try {
                StorageVolume[] volumeList2 = GBoxCore.getBStorageManager().getVolumeList(((Integer) objArr[0]).intValue(), (String) objArr[1], IStorageManagerProxy.getFlags(objArr[2]), GActivityThread.getUserId());
                return volumeList2 == null ? method.invoke(obj, objArr) : volumeList2;
            } catch (Throwable th) {
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("mkdirs")
    /* loaded from: classes.jar:com/gbox/fake/service/IStorageManagerProxy$mkdirs.class */
    public static class mkdirs extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    public IStorageManagerProxy() {
        super(BRServiceManager.get().getService("mount"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getFlags(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        return 0;
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BuildCompat.isOreo() ? BRIStorageManagerStub.get().asInterface(BRServiceManager.get().getService("mount")) : BRIMountServiceStub.get().asInterface(BRServiceManager.get().getService("mount"));
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        replaceSystemService("mount");
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
