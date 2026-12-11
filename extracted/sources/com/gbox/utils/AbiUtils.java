package com.gbox.utils;

import com.gbox.GBoxCore;
import java.io.File;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
/* loaded from: classes.jar:com/gbox/utils/AbiUtils.class */
public class AbiUtils {
    private static final Map<File, AbiUtils> sAbiUtilsMap = new HashMap();
    private final Set<String> mLibs = new HashSet();

    public AbiUtils(File file) {
        ZipFile zipFile;
        ZipFile zipFile2;
        ZipFile zipFile3 = null;
        try {
            try {
                zipFile2 = new ZipFile(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
            zipFile = null;
        }
        try {
            Enumeration<? extends ZipEntry> entries = zipFile2.entries();
            while (entries.hasMoreElements()) {
                String name = entries.nextElement().getName();
                if (name.startsWith("lib/arm64-v8a")) {
                    this.mLibs.add("arm64-v8a");
                } else if (name.startsWith("lib/armeabi")) {
                    this.mLibs.add("armeabi");
                } else if (name.startsWith("lib/armeabi-v7a")) {
                    this.mLibs.add("armeabi-v7a");
                }
            }
            CloseUtils.close(zipFile2);
        } catch (Exception e2) {
            zipFile = zipFile2;
            e = e2;
            zipFile3 = zipFile;
            e.printStackTrace();
            CloseUtils.close(zipFile);
        } catch (Throwable th2) {
            th = th2;
            zipFile3 = zipFile2;
            CloseUtils.close(zipFile3);
            throw th;
        }
    }

    public static boolean isSupport(File file) {
        Map<File, AbiUtils> map = sAbiUtilsMap;
        AbiUtils abiUtils = map.get(file);
        AbiUtils abiUtils2 = abiUtils;
        if (abiUtils == null) {
            abiUtils2 = new AbiUtils(file);
            map.put(file, abiUtils2);
        }
        if (abiUtils2.isEmptyAib()) {
            return true;
        }
        return GBoxCore.isBit() ? abiUtils2.is64Bit() : abiUtils2.is32Bit();
    }

    public boolean is32Bit() {
        return this.mLibs.contains("armeabi") || this.mLibs.contains("armeabi-v7a");
    }

    public boolean is64Bit() {
        return this.mLibs.contains("arm64-v8a");
    }

    public boolean isEmptyAib() {
        return this.mLibs.isEmpty();
    }
}
