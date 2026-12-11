package black.android.view;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/view/BRRenderScript.class */
public class BRRenderScript {
    public static RenderScriptContext get(Object obj) {
        return (RenderScriptContext) BlackReflection.create(RenderScriptContext.class, obj, false);
    }

    public static RenderScriptStatic get() {
        return (RenderScriptStatic) BlackReflection.create(RenderScriptStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(RenderScriptContext.class);
    }

    public static RenderScriptContext getWithException(Object obj) {
        return (RenderScriptContext) BlackReflection.create(RenderScriptContext.class, obj, true);
    }

    public static RenderScriptStatic getWithException() {
        return (RenderScriptStatic) BlackReflection.create(RenderScriptStatic.class, null, true);
    }
}
