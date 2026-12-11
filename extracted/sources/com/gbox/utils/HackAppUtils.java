package com.gbox.utils;
/* loaded from: classes.jar:com/gbox/utils/HackAppUtils.class */
public class HackAppUtils {
    public static void enableQQLogOutput(String str, ClassLoader classLoader) {
        if ("com.tencent.mobileqq".equals(str)) {
            try {
                Reflector.on("com.tencent.qphone.base.util.QLog", true, classLoader).field("UIN_REPORTLOG_LEVEL").set(100);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
