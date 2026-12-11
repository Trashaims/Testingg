package com.gbox.fake.delegate;

import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;
import android.util.ArrayMap;
import black.android.app.BRActivityThread;
import black.android.app.BRActivityThreadProviderClientRecordP;
import black.android.app.BRIActivityManagerContentProviderHolder;
import black.android.content.BRContentProviderHolderOreo;
import black.android.providers.BRSettingsContentProviderHolder;
import black.android.providers.BRSettingsGlobal;
import black.android.providers.BRSettingsNameValueCache;
import black.android.providers.BRSettingsNameValueCacheOreo;
import black.android.providers.BRSettingsSecure;
import black.android.providers.BRSettingsSystem;
import com.gbox.GBoxCore;
import com.gbox.fake.service.context.providers.ContentProviderStub;
import com.gbox.fake.service.context.providers.SystemProviderStub;
import com.gbox.utils.compat.BuildCompat;
import java.lang.reflect.Proxy;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.jar:com/gbox/fake/delegate/ContentProviderDelegate.class */
public class ContentProviderDelegate {
    public static final String TAG = "ContentProviderDelegate";
    private static final Set<String> sInjected = new HashSet();

    private static void clearContentProvider(Object obj) {
        if (!BuildCompat.isOreo()) {
            BRSettingsNameValueCache.get(obj)._set_mContentProvider(null);
            return;
        }
        Object mProviderHolder = BRSettingsNameValueCacheOreo.get(obj).mProviderHolder();
        if (mProviderHolder != null) {
            BRSettingsContentProviderHolder.get(mProviderHolder)._set_mContentProvider(null);
        }
    }

    public static void clearSettingProvider() {
        Object sNameValueCache;
        Object sNameValueCache2 = BRSettingsSystem.get().sNameValueCache();
        if (sNameValueCache2 != null) {
            clearContentProvider(sNameValueCache2);
        }
        Object sNameValueCache3 = BRSettingsSecure.get().sNameValueCache();
        if (sNameValueCache3 != null) {
            clearContentProvider(sNameValueCache3);
        }
        if (BRSettingsGlobal.getRealClass() == null || (sNameValueCache = BRSettingsGlobal.get().sNameValueCache()) == null) {
            return;
        }
        clearContentProvider(sNameValueCache);
    }

    public static void init() {
        clearSettingProvider();
        GBoxCore.getContext().getContentResolver().call(Uri.parse("content://settings"), "", (String) null, (Bundle) null);
        for (Object obj : ((ArrayMap) BRActivityThread.get(GBoxCore.mainThread()).mProviderMap()).values()) {
            String[] mNames = BRActivityThreadProviderClientRecordP.get(obj).mNames();
            if (mNames != null && mNames.length > 0) {
                String str = mNames[0];
                Set<String> set = sInjected;
                if (!set.contains(str)) {
                    set.add(str);
                    BRActivityThreadProviderClientRecordP.get(obj)._set_mProvider(new ContentProviderStub().wrapper(BRActivityThreadProviderClientRecordP.get(obj).mProvider(), GBoxCore.getHostPkg()));
                    BRActivityThreadProviderClientRecordP.get(obj)._set_mNames(new String[]{str});
                }
            }
        }
    }

    public static void update(Object obj, String str) {
        IInterface provider = BuildCompat.isOreo() ? BRContentProviderHolderOreo.get(obj).provider() : BRIActivityManagerContentProviderHolder.get(obj).provider();
        if (provider instanceof Proxy) {
            return;
        }
        IInterface wrapper = str.equals("settings") ? new SystemProviderStub().wrapper(provider, GBoxCore.getHostPkg()) : new ContentProviderStub().wrapper(provider, GBoxCore.getHostPkg());
        if (BuildCompat.isOreo()) {
            BRContentProviderHolderOreo.get(obj)._set_provider(wrapper);
        } else {
            BRIActivityManagerContentProviderHolder.get(obj)._set_provider(wrapper);
        }
    }
}
