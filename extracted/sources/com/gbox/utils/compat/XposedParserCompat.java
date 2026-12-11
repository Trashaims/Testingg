package com.gbox.utils.compat;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.gbox.GBoxCore;
import com.gbox.entity.pm.InstalledModule;
import com.gbox.utils.CloseUtils;
import com.gbox.utils.ShellUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
/* loaded from: classes.jar:com/gbox/utils/compat/XposedParserCompat.class */
public class XposedParserCompat {
    private static String getInputStreamContent(InputStream inputStream) {
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader2 = null;
                BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(inputStream));
                while (true) {
                    try {
                        String readLine = bufferedReader3.readLine();
                        if (readLine == null) {
                            break;
                        } else if (!readLine.startsWith("#")) {
                            sb.append(readLine);
                            sb.append(ShellUtils.COMMAND_LINE_END);
                        }
                    } catch (Exception e) {
                        bufferedReader = bufferedReader3;
                        e = e;
                        bufferedReader2 = bufferedReader;
                        e.printStackTrace();
                        CloseUtils.close(bufferedReader);
                        return sb.toString();
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader2 = bufferedReader3;
                        CloseUtils.close(bufferedReader2);
                        throw th;
                    }
                }
                CloseUtils.close(bufferedReader3);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
            bufferedReader = null;
        }
        return sb.toString();
    }

    public static boolean isXPModule(String str) {
        boolean z = false;
        try {
            if (readMain(str) != null) {
                z = true;
            }
        } catch (Throwable th) {
        }
        return z;
    }

    public static InstalledModule parseModule(ApplicationInfo applicationInfo) {
        try {
            PackageManager packageManager = GBoxCore.getPackageManager();
            InstalledModule installedModule = new InstalledModule();
            installedModule.packageName = applicationInfo.packageName;
            installedModule.enable = false;
            installedModule.desc = applicationInfo.metaData.getString("xposeddescription");
            installedModule.name = applicationInfo.loadLabel(packageManager).toString();
            installedModule.main = readMain(applicationInfo.sourceDir);
            return installedModule;
        } catch (RuntimeException e) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static String readMain(String str) {
        ZipFile zipFile;
        try {
            try {
                zipFile = new ZipFile(new File(str));
                try {
                    ZipEntry entry = zipFile.getEntry("assets/xposed_init");
                    if (entry != null) {
                        String trim = getInputStreamContent(zipFile.getInputStream(entry)).trim();
                        CloseUtils.close(zipFile);
                        return trim;
                    }
                    throw new RuntimeException();
                } catch (IOException e) {
                    e = e;
                    e.printStackTrace();
                    CloseUtils.close(zipFile);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                CloseUtils.close(str);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            zipFile = null;
        } catch (Throwable th2) {
            th = th2;
            str = null;
            CloseUtils.close(str);
            throw th;
        }
    }
}
