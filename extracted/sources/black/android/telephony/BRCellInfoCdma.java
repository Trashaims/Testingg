package black.android.telephony;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;
/* loaded from: classes.jar:black/android/telephony/BRCellInfoCdma.class */
public class BRCellInfoCdma {
    public static CellInfoCdmaContext get(Object obj) {
        return (CellInfoCdmaContext) BlackReflection.create(CellInfoCdmaContext.class, obj, false);
    }

    public static CellInfoCdmaStatic get() {
        return (CellInfoCdmaStatic) BlackReflection.create(CellInfoCdmaStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady(CellInfoCdmaContext.class);
    }

    public static CellInfoCdmaContext getWithException(Object obj) {
        return (CellInfoCdmaContext) BlackReflection.create(CellInfoCdmaContext.class, obj, true);
    }

    public static CellInfoCdmaStatic getWithException() {
        return (CellInfoCdmaStatic) BlackReflection.create(CellInfoCdmaStatic.class, null, true);
    }
}
