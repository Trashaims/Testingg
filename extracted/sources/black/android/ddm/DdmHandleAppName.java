package black.android.ddm;

import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;
@BClassName("android.ddm.DdmHandleAppName")
/* loaded from: classes.jar:black/android/ddm/DdmHandleAppName.class */
public interface DdmHandleAppName {
    @BStaticMethod
    void setAppName(String str, int i);
}
