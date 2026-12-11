package com.gbox.core.env;

import android.os.Build;
import android.os.Environment;
import com.gbox.GBoxCore;
import com.gbox.utils.FileUtils;
import java.io.File;
import java.util.Locale;
import org.lsposed.lsparanoid.Deobfuscator$GameLoaderEsp$GCore;
/* loaded from: classes.jar:com/gbox/core/env/GEnvironment.class */
public class GEnvironment {
    private static final File ExternalDirectory;
    private static final File InternalDirectory;

    static {
        File dataDir;
        dataDir = GBoxCore.getContext().getDataDir();
        InternalDirectory = dataDir;
        ExternalDirectory = Environment.getExternalStorageDirectory();
    }

    public static File getAccountsConf() {
        return new File(getSystemDir(), Deobfuscator$GameLoaderEsp$GCore.getString(-2381394510455L));
    }

    public static File getAppDir(String str) {
        File file = InternalDirectory;
        return new File(file, Deobfuscator$GameLoaderEsp$GCore.getString(-3240387969655L) + str);
    }

    public static File getAppLibDir(String str) {
        return new File(getAppDir(str), Deobfuscator$GameLoaderEsp$GCore.getString(-3283337642615L));
    }

    public static File getAppRootDir() {
        return getAppDir(Deobfuscator$GameLoaderEsp$GCore.getString(-3236093002359L));
    }

    public static File getBaseApkDir(String str) {
        return new File(getAppDir(str), Deobfuscator$GameLoaderEsp$GCore.getString(-3326287315575L));
    }

    public static File getCacheDir() {
        return new File(InternalDirectory, Deobfuscator$GameLoaderEsp$GCore.getString(-2261135426167L));
    }

    public static File getDataCacheDir(String str, int i) {
        return new File(getDataDir(str, i), Deobfuscator$GameLoaderEsp$GCore.getString(-3141603721847L));
    }

    public static File getDataDatabasesDir(String str, int i) {
        return new File(getDataDir(str, i), Deobfuscator$GameLoaderEsp$GCore.getString(-3167373525623L));
    }

    public static File getDataDir(String str, int i) {
        return new File(InternalDirectory, String.format(Locale.getDefault(), Deobfuscator$GameLoaderEsp$GCore.getString(-2991279866487L), Integer.valueOf(i), str));
    }

    public static File getDataFilesDir(String str, int i) {
        return new File(getDataDir(str, i), Deobfuscator$GameLoaderEsp$GCore.getString(-3210323198583L));
    }

    public static File getDeDataDir(String str, int i) {
        return new File(InternalDirectory, String.format(Locale.getDefault(), Deobfuscator$GameLoaderEsp$GCore.getString(-3059999343223L), Integer.valueOf(i), str));
    }

    public static File getExternalDataCacheDir(String str) {
        return new File(getExternalDataDir(str), Deobfuscator$GameLoaderEsp$GCore.getString(-2883905684087L));
    }

    public static File getExternalDataDir(String str) {
        return new File(getExternalStorageDirectory(), String.format(Locale.getDefault(), Deobfuscator$GameLoaderEsp$GCore.getString(-2750761697911L), str));
    }

    public static File getExternalDataFilesDir(String str) {
        return new File(getExternalDataDir(str), Deobfuscator$GameLoaderEsp$GCore.getString(-2909675487863L));
    }

    public static File getExternalObbDir(String str) {
        return new File(getExternalStorageDirectory(), String.format(Locale.getDefault(), Deobfuscator$GameLoaderEsp$GCore.getString(-2819481174647L), str));
    }

    public static File getExternalStorageDirectory() {
        return Build.VERSION.SDK_INT == 29 ? new File(ExternalDirectory, Deobfuscator$GameLoaderEsp$GCore.getString(-2716401959543L)) : new File(ExternalDirectory, Deobfuscator$GameLoaderEsp$GCore.getString(-2720696926839L));
    }

    public static File getFakeLocationConf() {
        return new File(getSystemDir(), Deobfuscator$GameLoaderEsp$GCore.getString(-2634797580919L));
    }

    public static File getPackageConf(String str) {
        return new File(getAppDir(str), Deobfuscator$GameLoaderEsp$GCore.getString(-3364942021239L));
    }

    public static File getProcDir() {
        return new File(InternalDirectory, Deobfuscator$GameLoaderEsp$GCore.getString(-2286905229943L));
    }

    public static File getProcDir(int i) {
        File file = new File(getProcDir(), String.format(Locale.getDefault(), Deobfuscator$GameLoaderEsp$GCore.getString(-3420776596087L), Integer.valueOf(i)));
        FileUtils.mkdirs(file);
        return file;
    }

    public static File getSharedUserConf() {
        return new File(getSystemDir(), Deobfuscator$GameLoaderEsp$GCore.getString(-2480178758263L));
    }

    public static File getSystemDir() {
        return new File(InternalDirectory, Deobfuscator$GameLoaderEsp$GCore.getString(-2308380066423L));
    }

    public static File getUidConf() {
        return new File(getSystemDir(), Deobfuscator$GameLoaderEsp$GCore.getString(-2441524052599L));
    }

    public static File getUserDir(int i) {
        return new File(InternalDirectory, String.format(Locale.getDefault(), Deobfuscator$GameLoaderEsp$GCore.getString(-2935445291639L), Integer.valueOf(i)));
    }

    public static File getUserInfoConf() {
        return new File(getSystemDir(), Deobfuscator$GameLoaderEsp$GCore.getString(-2338444837495L));
    }

    public static File getXPModuleConf() {
        return new File(getSystemDir(), Deobfuscator$GameLoaderEsp$GCore.getString(-2553193202295L));
    }

    public static void load() {
        FileUtils.mkdirs(InternalDirectory);
        FileUtils.mkdirs(getSystemDir());
        FileUtils.mkdirs(getCacheDir());
        FileUtils.mkdirs(getProcDir());
    }
}
