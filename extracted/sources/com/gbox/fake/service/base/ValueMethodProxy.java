package com.gbox.fake.service.base;

import com.gbox.fake.hook.MethodHook;
import java.lang.reflect.Method;
/* loaded from: classes.jar:com/gbox/fake/service/base/ValueMethodProxy.class */
public class ValueMethodProxy extends MethodHook {
    String mName;
    Object mValue;

    public ValueMethodProxy(String str, Object obj) {
        this.mValue = obj;
        this.mName = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gbox.fake.hook.MethodHook
    public String getMethodName() {
        return this.mName;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gbox.fake.hook.MethodHook
    public Object hook(Object obj, Method method, Object[] objArr) throws Throwable {
        return this.mValue;
    }
}
