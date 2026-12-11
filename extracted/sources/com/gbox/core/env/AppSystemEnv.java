package com.gbox.core.env;

import android.content.ComponentName;
import com.gbox.GBoxCore;
import java.util.ArrayList;
import java.util.List;
import org.lsposed.lsparanoid.Deobfuscator$GameLoaderEsp$GCore;
/* loaded from: classes.jar:com/gbox/core/env/AppSystemEnv.class */
public class AppSystemEnv {
    private static final List<String> sPreInstallPackages;
    private static final List<String> sSuPackages;
    private static final List<String> sSystemPackages;
    private static final List<String> sXposedPackages;

    static {
        ArrayList arrayList = new ArrayList();
        sSystemPackages = arrayList;
        ArrayList arrayList2 = new ArrayList();
        sSuPackages = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        sXposedPackages = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        sPreInstallPackages = arrayList4;
        arrayList.add(Deobfuscator$GameLoaderEsp$GCore.getString(-1982628471L));
        arrayList.add(Deobfuscator$GameLoaderEsp$GCore.getString(-36342366839L));
        arrayList.add(Deobfuscator$GameLoaderEsp$GCore.getString(-152306483831L));
        arrayList.add(Deobfuscator$GameLoaderEsp$GCore.getString(-285450470007L));
        arrayList.add(Deobfuscator$GameLoaderEsp$GCore.getString(-422889423479L));
        arrayList.add(Deobfuscator$GameLoaderEsp$GCore.getString(-568918311543L));
        arrayList.add(Deobfuscator$GameLoaderEsp$GCore.getString(-654817657463L));
        arrayList.add(Deobfuscator$GameLoaderEsp$GCore.getString(-736422036087L));
        arrayList.add(Deobfuscator$GameLoaderEsp$GCore.getString(-826616349303L));
        arrayList.add(Deobfuscator$GameLoaderEsp$GCore.getString(-899630793335L));
        arrayList.add(GBoxCore.getHostPkg());
        arrayList.add(Deobfuscator$GameLoaderEsp$GCore.getString(-1058544583287L));
        arrayList.add(Deobfuscator$GameLoaderEsp$GCore.getString(-1140148961911L));
        arrayList.add(Deobfuscator$GameLoaderEsp$GCore.getString(-1243228177015L));
        arrayList.add(Deobfuscator$GameLoaderEsp$GCore.getString(-1337717457527L));
        arrayList2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-1436501705335L));
        arrayList2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-1539580920439L));
        arrayList2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-1668429939319L));
        arrayList2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-1758624252535L));
        arrayList2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-1874588369527L));
        arrayList2.add(Deobfuscator$GameLoaderEsp$GCore.getString(-1981962551927L));
        arrayList3.add(Deobfuscator$GameLoaderEsp$GCore.getString(-2050682028663L));
        arrayList4.add(Deobfuscator$GameLoaderEsp$GCore.getString(-2192415949431L));
    }

    public static List<String> getPreInstallPackages() {
        return sPreInstallPackages;
    }

    public static boolean isBlackPackage(String str) {
        boolean z = true;
        if (GBoxCore.get().isHideRoot() && sSuPackages.contains(str)) {
            return true;
        }
        if (!GBoxCore.get().isHideXposed() || !sXposedPackages.contains(str)) {
            z = false;
        }
        return z;
    }

    public static boolean isOpenPackage(ComponentName componentName) {
        return componentName != null && isOpenPackage(componentName.getPackageName());
    }

    public static boolean isOpenPackage(String str) {
        return sSystemPackages.contains(str);
    }
}
