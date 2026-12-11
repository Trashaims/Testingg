package com.gbox.fake.service;

import android.app.Notification;
import black.android.app.BRNotificationManager;
import black.android.content.pm.BRParceledListSlice;
import com.gbox.GBoxCore$$ExternalSyntheticApiModelOutline0;
import com.gbox.app.GActivityThread;
import com.gbox.fake.frameworks.BNotificationManager;
import com.gbox.fake.hook.BinderInvocationStub;
import com.gbox.fake.hook.MethodHook;
import com.gbox.fake.hook.ProxyMethod;
import com.gbox.utils.MethodParameterUtils;
import com.gbox.utils.compat.BuildCompat;
import com.gbox.utils.compat.ParceledListSliceCompat;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.jar:com/gbox/fake/service/INotificationManagerProxy.class */
public class INotificationManagerProxy extends BinderInvocationStub {
    public static final String TAG = "INotificationManagerProxy";

    @ProxyMethod("cancelNotificationWithTag")
    /* loaded from: classes.jar:com/gbox/fake/service/INotificationManagerProxy$CancelNotificationWithTag.class */
    public static class CancelNotificationWithTag extends MethodHook {
        public int getIdIndex() {
            return getTagIndex() + 1;
        }

        public int getTagIndex() {
            return BuildCompat.isR() ? 2 : 1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            String str = (String) objArr[getTagIndex()];
            BNotificationManager.get().cancelNotificationWithTag(((Integer) objArr[getIdIndex()]).intValue(), str);
            return 0;
        }
    }

    @ProxyMethod("createNotificationChannelGroups")
    /* loaded from: classes.jar:com/gbox/fake/service/INotificationManagerProxy$CreateNotificationChannelGroups.class */
    public static class CreateNotificationChannelGroups extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            Iterator<?> it = BRParceledListSlice.get(objArr[1]).getList().iterator();
            while (it.hasNext()) {
                BNotificationManager.get().createNotificationChannelGroup(GBoxCore$$ExternalSyntheticApiModelOutline0.m816m(it.next()));
            }
            return 0;
        }
    }

    @ProxyMethod("createNotificationChannels")
    /* loaded from: classes.jar:com/gbox/fake/service/INotificationManagerProxy$CreateNotificationChannels.class */
    public static class CreateNotificationChannels extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            List<?> list = BRParceledListSlice.get(objArr[1]).getList();
            if (list == null) {
                return 0;
            }
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                BNotificationManager.get().createNotificationChannel(GBoxCore$$ExternalSyntheticApiModelOutline0.m(it.next()));
            }
            return 0;
        }
    }

    @ProxyMethod("deleteNotificationChannel")
    /* loaded from: classes.jar:com/gbox/fake/service/INotificationManagerProxy$DeleteNotificationChannel.class */
    public static class DeleteNotificationChannel extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            BNotificationManager.get().deleteNotificationChannel((String) objArr[1]);
            return 0;
        }
    }

    @ProxyMethod("deleteNotificationChannelGroup")
    /* loaded from: classes.jar:com/gbox/fake/service/INotificationManagerProxy$DeleteNotificationChannelGroup.class */
    public static class DeleteNotificationChannelGroup extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            BNotificationManager.get().deleteNotificationChannelGroup((String) objArr[1]);
            return 0;
        }
    }

    @ProxyMethod("enqueueNotificationWithTag")
    /* loaded from: classes.jar:com/gbox/fake/service/INotificationManagerProxy$EnqueueNotificationWithTag.class */
    public static class EnqueueNotificationWithTag extends MethodHook {
        public int getIdIndex() {
            return getTagIndex() + 1;
        }

        public int getTagIndex() {
            return 2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            String str = (String) objArr[getTagIndex()];
            BNotificationManager.get().enqueueNotificationWithTag(((Integer) objArr[getIdIndex()]).intValue(), str, (Notification) MethodParameterUtils.getFirstParam(objArr, Notification.class));
            return 0;
        }
    }

    @ProxyMethod("getNotificationChannel")
    /* loaded from: classes.jar:com/gbox/fake/service/INotificationManagerProxy$GetNotificationChannel.class */
    public static class GetNotificationChannel extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return BNotificationManager.get().getNotificationChannel((String) objArr[objArr.length - 1]);
        }
    }

    @ProxyMethod("getNotificationChannelGroups")
    /* loaded from: classes.jar:com/gbox/fake/service/INotificationManagerProxy$GetNotificationChannelGroups.class */
    public static class GetNotificationChannelGroups extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return ParceledListSliceCompat.create(BNotificationManager.get().getNotificationChannelGroups(GActivityThread.getAppPackageName()));
        }
    }

    @ProxyMethod("getNotificationChannels")
    /* loaded from: classes.jar:com/gbox/fake/service/INotificationManagerProxy$GetNotificationChannels.class */
    public static class GetNotificationChannels extends MethodHook {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.gbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
            return ParceledListSliceCompat.create(BNotificationManager.get().getNotificationChannels(GActivityThread.getAppPackageName()));
        }
    }

    public INotificationManagerProxy() {
        super(BRNotificationManager.get().getService().asBinder());
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected Object getWho() {
        return BRNotificationManager.get().getService();
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    protected void inject(Object obj, Object obj2) {
        BRNotificationManager.get()._set_sService(getProxyInvocation());
        replaceSystemService("notification");
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        MethodParameterUtils.replaceAllAppPkg(objArr);
        return super.invoke(obj, method, objArr);
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
