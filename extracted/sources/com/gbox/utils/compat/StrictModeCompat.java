package com.gbox.utils.compat;

import black.android.os.BRStrictMode;
/* loaded from: classes.jar:com/gbox/utils/compat/StrictModeCompat.class */
public class StrictModeCompat {
    public static int DETECT_VM_FILE_URI_EXPOSURE;
    public static int PENALTY_DEATH_ON_FILE_URI_EXPOSURE;

    static {
        DETECT_VM_FILE_URI_EXPOSURE = BRStrictMode.get().DETECT_VM_FILE_URI_EXPOSURE() == null ? 8192 : BRStrictMode.get().DETECT_VM_FILE_URI_EXPOSURE().intValue();
        PENALTY_DEATH_ON_FILE_URI_EXPOSURE = BRStrictMode.get().PENALTY_DEATH_ON_FILE_URI_EXPOSURE() == null ? 67108864 : BRStrictMode.get().PENALTY_DEATH_ON_FILE_URI_EXPOSURE().intValue();
    }

    public static void disableDeathOnFileUriExposure() {
        try {
            BRStrictMode.get().disableDeathOnFileUriExposure();
        } catch (Throwable th) {
            try {
                BRStrictMode.get()._set_sVmPolicyMask(Integer.valueOf(BRStrictMode.get().sVmPolicyMask().intValue() & ((DETECT_VM_FILE_URI_EXPOSURE | PENALTY_DEATH_ON_FILE_URI_EXPOSURE) ^ (-1))));
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }
}
