package com.gbox.utils.compat;

import android.os.Build;
import com.kgo.loader.service.RecorderFakeUtils;
/* loaded from: classes.jar:com/gbox/utils/compat/BuildCompat.class */
public class BuildCompat {
    private static ROMType sRomType;

    /* loaded from: classes.jar:com/gbox/utils/compat/BuildCompat$ROMType.class */
    public enum ROMType {
        EMUI,
        MIUI,
        FLYME,
        COLOR_OS,
        LETV,
        VIVO,
        _360,
        SAMSUNG,
        OTHER
    }

    public static ROMType getROMType() {
        if (sRomType == null) {
            if (isEMUI()) {
                sRomType = ROMType.EMUI;
            } else if (isMIUI()) {
                sRomType = ROMType.MIUI;
            } else if (isFlyme()) {
                sRomType = ROMType.FLYME;
            } else if (isColorOS()) {
                sRomType = ROMType.COLOR_OS;
            } else if (is360UI()) {
                sRomType = ROMType._360;
            } else if (isLetv()) {
                sRomType = ROMType.LETV;
            } else if (isVivo()) {
                sRomType = ROMType.VIVO;
            } else if (isSamsung()) {
                sRomType = ROMType.SAMSUNG;
            } else {
                sRomType = ROMType.OTHER;
            }
        }
        return sRomType;
    }

    public static boolean is360UI() {
        String str = SystemPropertiesCompat.get("ro.build.uiversion");
        return str != null && str.toUpperCase().contains("360UI");
    }

    public static boolean isColorOS() {
        return SystemPropertiesCompat.isExist("ro.build.version.opporom") || SystemPropertiesCompat.isExist("ro.rom.different.version");
    }

    public static boolean isEMUI() {
        boolean z = true;
        if (Build.DISPLAY.toUpperCase().startsWith(RecorderFakeUtils.ROM_EMUI)) {
            return true;
        }
        String str = SystemPropertiesCompat.get("ro.build.version.emui");
        if (str == null || !str.contains("EmotionUI")) {
            z = false;
        }
        return z;
    }

    public static boolean isFlyme() {
        return Build.DISPLAY.toLowerCase().contains("flyme");
    }

    public static boolean isL() {
        return true;
    }

    public static boolean isLetv() {
        return Build.MANUFACTURER.equalsIgnoreCase("Letv");
    }

    public static boolean isM() {
        return Build.VERSION.SDK_INT >= 23;
    }

    public static boolean isMIUI() {
        boolean z = false;
        if (SystemPropertiesCompat.getInt("ro.miui.ui.version.code", 0) > 0) {
            z = true;
        }
        return z;
    }

    public static boolean isN() {
        int i;
        boolean z = true;
        if (Build.VERSION.SDK_INT < 24) {
            if (Build.VERSION.SDK_INT >= 23) {
                i = Build.VERSION.PREVIEW_SDK_INT;
                if (i == 1) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    public static boolean isN_MR1() {
        int i;
        boolean z = true;
        if (Build.VERSION.SDK_INT < 25) {
            if (Build.VERSION.SDK_INT >= 24) {
                i = Build.VERSION.PREVIEW_SDK_INT;
                if (i == 1) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    public static boolean isOreo() {
        int i;
        boolean z = true;
        if (Build.VERSION.SDK_INT < 26) {
            if (Build.VERSION.SDK_INT >= 25) {
                i = Build.VERSION.PREVIEW_SDK_INT;
                if (i == 1) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    public static boolean isPie() {
        int i;
        boolean z = true;
        if (Build.VERSION.SDK_INT < 28) {
            if (Build.VERSION.SDK_INT >= 27) {
                i = Build.VERSION.PREVIEW_SDK_INT;
                if (i == 1) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    public static boolean isQ() {
        int i;
        boolean z = true;
        if (Build.VERSION.SDK_INT < 29) {
            if (Build.VERSION.SDK_INT >= 28) {
                i = Build.VERSION.PREVIEW_SDK_INT;
                if (i == 1) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    public static boolean isR() {
        int i;
        boolean z = true;
        if (Build.VERSION.SDK_INT < 30) {
            if (Build.VERSION.SDK_INT >= 29) {
                i = Build.VERSION.PREVIEW_SDK_INT;
                if (i == 1) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    public static boolean isS() {
        int i;
        boolean z = true;
        if (Build.VERSION.SDK_INT < 31) {
            if (Build.VERSION.SDK_INT >= 30) {
                i = Build.VERSION.PREVIEW_SDK_INT;
                if (i == 1) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    public static boolean isSamsung() {
        return "samsung".equalsIgnoreCase(Build.BRAND) || "samsung".equalsIgnoreCase(Build.MANUFACTURER);
    }

    public static boolean isT() {
        int i;
        boolean z = true;
        if (Build.VERSION.SDK_INT < 33) {
            if (Build.VERSION.SDK_INT >= 31) {
                i = Build.VERSION.PREVIEW_SDK_INT;
                if (i == 1) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    public static boolean isU() {
        int i;
        boolean z = true;
        if (Build.VERSION.SDK_INT < 34) {
            if (Build.VERSION.SDK_INT >= 33) {
                i = Build.VERSION.PREVIEW_SDK_INT;
                if (i == 1) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    public static boolean isV() {
        int i;
        boolean z = true;
        if (Build.VERSION.SDK_INT < 35) {
            if (Build.VERSION.SDK_INT >= 34) {
                i = Build.VERSION.PREVIEW_SDK_INT;
                if (i == 1) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    public static boolean isVivo() {
        return SystemPropertiesCompat.isExist("ro.vivo.os.build.display.id");
    }
}
