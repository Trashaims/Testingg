package com.gbox.core;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Process;
import android.text.TextUtils;
import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import com.gbox.core.env.GEnvironment;
import com.gbox.utils.FileUtils;
import com.gbox.utils.TrieTree;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import org.lsposed.lsparanoid.Deobfuscator$GameLoaderEsp$GCore;
/* loaded from: classes.jar:com/gbox/core/IOCore.class */
public class IOCore {
    private final Map<String, String> mRedirectMap = new LinkedHashMap();
    public static final String TAG = Deobfuscator$GameLoaderEsp$GCore.getString(-8652046762615L);
    private static final IOCore sIOCore = new IOCore();
    private static final TrieTree mTrieTree = new TrieTree();
    private static final TrieTree sBlackTree = new TrieTree();
    private static final Map<String, Map<String, String>> sCachePackageRedirect = new HashMap();

    public static IOCore get() {
        return sIOCore;
    }

    private void hideRoot(Map<String, String> map) {
        map.put(Deobfuscator$GameLoaderEsp$GCore.getString(-6749376250487L), Deobfuscator$GameLoaderEsp$GCore.getString(-6861045400183L));
        map.put(Deobfuscator$GameLoaderEsp$GCore.getString(-6994189386359L), Deobfuscator$GameLoaderEsp$GCore.getString(-7032844092023L));
        map.put(Deobfuscator$GameLoaderEsp$GCore.getString(-7092973634167L), Deobfuscator$GameLoaderEsp$GCore.getString(-7157398143607L));
        map.put(Deobfuscator$GameLoaderEsp$GCore.getString(-7243297489527L), Deobfuscator$GameLoaderEsp$GCore.getString(-7312016966263L));
        map.put(Deobfuscator$GameLoaderEsp$GCore.getString(-7402211279479L), Deobfuscator$GameLoaderEsp$GCore.getString(-7488110625399L));
        map.put(Deobfuscator$GameLoaderEsp$GCore.getString(-7595484807799L), Deobfuscator$GameLoaderEsp$GCore.getString(-7677089186423L));
        map.put(Deobfuscator$GameLoaderEsp$GCore.getString(-7780168401527L), Deobfuscator$GameLoaderEsp$GCore.getString(-7861772780151L));
        map.put(Deobfuscator$GameLoaderEsp$GCore.getString(-7964851995255L), Deobfuscator$GameLoaderEsp$GCore.getString(-8067931210359L));
        map.put(Deobfuscator$GameLoaderEsp$GCore.getString(-8192485261943L), Deobfuscator$GameLoaderEsp$GCore.getString(-8256909771383L));
        map.put(Deobfuscator$GameLoaderEsp$GCore.getString(-8342809117303L), Deobfuscator$GameLoaderEsp$GCore.getString(-8390053757559L));
    }

    private void proc(Map<String, String> map) {
        int appPid = GActivityThread.getAppPid();
        int myPid = Process.myPid();
        String string = Deobfuscator$GameLoaderEsp$GCore.getString(-8458773234295L);
        String str = Deobfuscator$GameLoaderEsp$GCore.getString(-8510312841847L) + myPid + Deobfuscator$GameLoaderEsp$GCore.getString(-8540377612919L);
        String absolutePath = new File(GEnvironment.getProcDir(appPid), Deobfuscator$GameLoaderEsp$GCore.getString(-8548967547511L)).getAbsolutePath();
        map.put(str + Deobfuscator$GameLoaderEsp$GCore.getString(-8583327285879L), absolutePath);
        map.put(string + Deobfuscator$GameLoaderEsp$GCore.getString(-8617687024247L), absolutePath);
    }

    public void addBlackRedirect(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        sBlackTree.add(str);
    }

    public void addRedirect(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || this.mRedirectMap.get(str) != null) {
            return;
        }
        mTrieTree.add(str);
        this.mRedirectMap.put(str, str2);
        if (!new File(str2).exists()) {
            FileUtils.mkdirs(str2);
        }
        NativeCore.addIORule(str, str2);
    }

    public void enableRedirect(Context context) {
        Map<String, String> linkedHashMap = new LinkedHashMap<>();
        HashSet<String> hashSet = new HashSet();
        try {
            int hostUserId = GBoxCore.getHostUserId();
            for (ApplicationInfo applicationInfo : GBoxCore.getBPackageManager().getInstalledApplications(128, GActivityThread.getUserId())) {
                linkedHashMap.put(String.format(Deobfuscator$GameLoaderEsp$GCore.getString(-6122311025271L), applicationInfo.packageName), applicationInfo.nativeLibraryDir);
                linkedHashMap.put(String.format(Deobfuscator$GameLoaderEsp$GCore.getString(-6199620436599L), Integer.valueOf(hostUserId), applicationInfo.packageName), applicationInfo.nativeLibraryDir);
                linkedHashMap.put(String.format(Deobfuscator$GameLoaderEsp$GCore.getString(-6289814749815L), applicationInfo.packageName), applicationInfo.dataDir);
                linkedHashMap.put(String.format(Deobfuscator$GameLoaderEsp$GCore.getString(-6349944291959L), Integer.valueOf(hostUserId), applicationInfo.packageName), applicationInfo.dataDir);
            }
            if (GBoxCore.getContext().getExternalCacheDir() != null && context.getExternalCacheDir() != null) {
                File externalStorageDirectory = GEnvironment.getExternalStorageDirectory();
                linkedHashMap.put(Deobfuscator$GameLoaderEsp$GCore.getString(-6422958735991L), externalStorageDirectory.getAbsolutePath());
                linkedHashMap.put(String.format(Deobfuscator$GameLoaderEsp$GCore.getString(-6457318474359L), Integer.valueOf(hostUserId)), externalStorageDirectory.getAbsolutePath());
                hashSet.add(Deobfuscator$GameLoaderEsp$GCore.getString(-6547512787575L));
                hashSet.add(String.format(Deobfuscator$GameLoaderEsp$GCore.getString(-6620527231607L), Integer.valueOf(hostUserId)));
            }
            if (GBoxCore.get().isHideRoot()) {
                hideRoot(linkedHashMap);
            }
            proc(linkedHashMap);
        } catch (Exception e) {
            e.printStackTrace();
        }
        for (String str : linkedHashMap.keySet()) {
            get().addRedirect(str, linkedHashMap.get(str));
        }
        for (String str2 : hashSet) {
            get().addBlackRedirect(str2);
        }
    }

    public File redirectPath(File file) {
        if (file == null) {
            return null;
        }
        return new File(redirectPath(file.getAbsolutePath()));
    }

    public File redirectPath(File file, Map<String, String> map) {
        if (file == null) {
            return null;
        }
        return new File(redirectPath(file.getAbsolutePath(), map));
    }

    public String redirectPath(String str) {
        if (!TextUtils.isEmpty(str) && !str.contains(Deobfuscator$GameLoaderEsp$GCore.getString(-6083656319607L))) {
            String search = sBlackTree.search(str);
            if (TextUtils.isEmpty(search)) {
                String search2 = mTrieTree.search(str);
                String str2 = str;
                if (!TextUtils.isEmpty(search2)) {
                    str2 = str.replace(search2, (CharSequence) Objects.requireNonNull(this.mRedirectMap.get(search2)));
                }
                return str2;
            }
            return search;
        }
        return str;
    }

    public String redirectPath(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String search = mTrieTree.search(str);
        String str2 = str;
        if (!TextUtils.isEmpty(search)) {
            str2 = str.replace(search, (CharSequence) Objects.requireNonNull(map.get(search)));
        }
        return str2;
    }
}
