package com.gbox.utils;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.ProviderInfo;
import com.gbox.app.GActivityThread;
import java.util.Objects;
/* loaded from: classes.jar:com/gbox/utils/ComponentUtils.class */
public class ComponentUtils {
    public static String getFirstAuthority(ProviderInfo providerInfo) {
        if (providerInfo == null) {
            return null;
        }
        String[] split = providerInfo.authority.split(";");
        return split.length == 0 ? providerInfo.authority : split[0];
    }

    public static String getProcessName(ComponentInfo componentInfo) {
        String str = componentInfo.processName;
        String str2 = str;
        if (str == null) {
            str2 = componentInfo.packageName;
            componentInfo.processName = str2;
        }
        return str2;
    }

    public static String getTaskAffinity(ActivityInfo activityInfo) {
        if (activityInfo.launchMode != 3) {
            return (activityInfo.taskAffinity == null && activityInfo.applicationInfo.taskAffinity == null) ? activityInfo.packageName : activityInfo.taskAffinity != null ? activityInfo.taskAffinity : activityInfo.applicationInfo.taskAffinity;
        }
        return "-SingleInstance-" + activityInfo.packageName + "/" + activityInfo.name;
    }

    public static boolean intentFilterEquals(Intent intent, Intent intent2) {
        if (intent == null || intent2 == null) {
            return true;
        }
        if (Objects.equals(intent.getAction(), intent2.getAction()) && Objects.equals(intent.getData(), intent2.getData()) && Objects.equals(intent.getType(), intent2.getType())) {
            String str = intent.getPackage();
            String str2 = str;
            if (str == null) {
                str2 = str;
                if (intent.getComponent() != null) {
                    str2 = intent.getComponent().getPackageName();
                }
            }
            String str3 = intent2.getPackage();
            String str4 = str3;
            if (str3 == null) {
                str4 = str3;
                if (intent2.getComponent() != null) {
                    str4 = intent2.getComponent().getPackageName();
                }
            }
            return Objects.equals(str2, str4) && Objects.equals(intent.getComponent(), intent2.getComponent()) && Objects.equals(intent.getCategories(), intent2.getCategories());
        }
        return false;
    }

    public static boolean isRequestInstall(Intent intent) {
        return "application/vnd.android.package-archive".equals(intent.getType());
    }

    public static boolean isSameComponent(ComponentInfo componentInfo, ComponentInfo componentInfo2) {
        boolean z = false;
        if (componentInfo != null) {
            z = false;
            if (componentInfo2 != null) {
                String str = componentInfo.name + "";
                String str2 = componentInfo2.name + "";
                z = false;
                if ((componentInfo.packageName + "").equals(componentInfo2.packageName + "")) {
                    z = false;
                    if (str.equals(str2)) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public static boolean isSelf(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null || GActivityThread.getAppPackageName() == null) {
            return false;
        }
        return component.getPackageName().equals(GActivityThread.getAppPackageName());
    }

    public static boolean isSelf(Intent[] intentArr) {
        for (Intent intent : intentArr) {
            if (!isSelf(intent)) {
                return false;
            }
        }
        return true;
    }

    public static ComponentName toComponentName(ComponentInfo componentInfo) {
        return new ComponentName(componentInfo.packageName, componentInfo.name);
    }
}
