package com.gbox.fake.service.base;

import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import com.gbox.fake.hook.MethodHook;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/base/UidMethodProxy.class */
public class UidMethodProxy extends MethodHook {
    private final int index;
    private final String name;

    public UidMethodProxy(String str, int i) {
        this.index = i;
        this.name = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gbox.fake.hook.MethodHook
    public String getMethodName() {
        return this.name;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gbox.fake.hook.MethodHook
    public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
        if (((Integer) objArr[this.index]).intValue() == GActivityThread.getBUid()) {
            objArr[this.index] = Integer.valueOf(GBoxCore.getHostUid());
        }
        return method.invoke(obj, objArr);
    }
}
