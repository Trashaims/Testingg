package com.gbox.core;

import android.content.pm.PackageManager;
import com.gbox.GBoxCore;
import com.gbox.entity.pm.InstallResult;
import java.util.HashSet;
import java.util.Set;
import org.lsposed.lsparanoid.Deobfuscator$GameLoaderEsp$GCore;
/* loaded from: classes.jar:com/gbox/core/GmsCore.class */
public class GmsCore {
    private static final HashSet<String> GOOGLE_APP;
    private static final HashSet<String> GOOGLE_SERVICE;
    private static final String TAG = Deobfuscator$GameLoaderEsp$GCore.getString(-3631229993591L);
    public static final String GMS_PKG = Deobfuscator$GameLoaderEsp$GCore.getString(-3665589731959L);
    public static final String GSF_PKG = Deobfuscator$GameLoaderEsp$GCore.getString(-3764373979767L);
    public static final String VENDING_PKG = Deobfuscator$GameLoaderEsp$GCore.getString(-3863158227575L);

    static {
        HashSet<String> hashSet = new HashSet<>();
        GOOGLE_APP = hashSet;
        HashSet<String> hashSet2 = new HashSet<>();
        GOOGLE_SERVICE = hashSet2;
        hashSet.add(Deobfuscator$GameLoaderEsp$GCore.getString(-3949057573495L));
        hashSet.add(Deobfuscator$GameLoaderEsp$GCore.getString(-4034956919415L));
        hashSet.add(Deobfuscator$GameLoaderEsp$GCore.getString(-4163805938295L));
        hashSet.add(Deobfuscator$GameLoaderEsp$GCore.getString(-4301244891767L));
        hashSet2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-4451568747127L));
        hashSet2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-4550352994935L));
        hashSet2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-4649137242743L));
        hashSet2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-4773691294327L));
        hashSet2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-4924015149687L));
        hashSet2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-5035684299383L));
        hashSet2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-5177418220151L));
        hashSet2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-5353511879287L));
        hashSet2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-5473770963575L));
        hashSet2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-5636979720823L));
        hashSet2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-5774418674295L));
        hashSet2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-5907562660471L));
    }

    public static InstallResult installGApps(int i) {
        HashSet hashSet = new HashSet();
        hashSet.addAll(GOOGLE_SERVICE);
        hashSet.addAll(GOOGLE_APP);
        InstallResult installPackages = installPackages(hashSet, i);
        if (!installPackages.success) {
            uninstallGApps(i);
        }
        return installPackages;
    }

    private static InstallResult installPackages(Set<String> set, int i) {
        GBoxCore gBoxCore = GBoxCore.get();
        for (String str : set) {
            if (!gBoxCore.isInstalled(str, i)) {
                try {
                    GBoxCore.getContext().getPackageManager().getApplicationInfo(str, 0);
                    InstallResult installPackageAsUser = gBoxCore.installPackageAsUser(str, i);
                    if (!installPackageAsUser.success) {
                        return installPackageAsUser;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                }
            }
        }
        return new InstallResult();
    }

    public static boolean isGoogleAppOrService(String str) {
        return GOOGLE_APP.contains(str) || GOOGLE_SERVICE.contains(str);
    }

    public static boolean isGoogleService(String str) {
        return GOOGLE_SERVICE.contains(str);
    }

    public static boolean isInstalledGoogleService(int i) {
        return GBoxCore.get().isInstalled(Deobfuscator$GameLoaderEsp$GCore.getString(-3532445745783L), i);
    }

    public static boolean isSupportGms() {
        boolean z = false;
        try {
            GBoxCore.getPackageManager().getPackageInfo(Deobfuscator$GameLoaderEsp$GCore.getString(-3433661497975L), 0);
            z = true;
        } catch (PackageManager.NameNotFoundException e) {
        }
        return z;
    }

    public static void remove(String str) {
        GOOGLE_SERVICE.remove(str);
        GOOGLE_APP.remove(str);
    }

    public static void uninstallGApps(int i) {
        uninstallPackages(GOOGLE_SERVICE, i);
        uninstallPackages(GOOGLE_APP, i);
    }

    private static void uninstallPackages(Set<String> set, int i) {
        GBoxCore gBoxCore = GBoxCore.get();
        for (String str : set) {
            gBoxCore.uninstallPackageAsUser(str, i);
        }
    }
}
