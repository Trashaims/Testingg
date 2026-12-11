package com.gbox.fake.service;

import black.android.os.BRBuild;
import com.gbox.fake.hook.ClassInvocationStub;
/* loaded from: classes.jar:com/gbox/fake/service/BuildProxy.class */
public class BuildProxy extends ClassInvocationStub {
    @Override // com.gbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return BRBuild.get();
    }

    @Override // com.gbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        BRBuild.get()._set_BOARD("umi");
        BRBuild.get()._set_BRAND("Xiaomi");
        BRBuild.get()._set_DEVICE("umi");
        BRBuild.get()._set_DISPLAY("QKQ1.191117.002 test-keys");
        BRBuild.get()._set_HOST("c5-miui-ota-bd074.bj");
        BRBuild.get()._set_ID("QKQ1.191117.002");
        BRBuild.get()._set_MANUFACTURER("Xiaomi");
        BRBuild.get()._set_MODEL("Mi 10");
        BRBuild.get()._set_PRODUCT("umi");
        BRBuild.get()._set_TAGS("release-keys");
        BRBuild.get()._set_TYPE("user");
        BRBuild.get()._set_USER("builder");
    }

    @Override // com.gbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
