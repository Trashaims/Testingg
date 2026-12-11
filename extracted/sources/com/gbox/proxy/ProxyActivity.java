package com.gbox.proxy;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.gbox.app.GActivityThread;
import com.gbox.fake.hook.HookManager;
import com.gbox.fake.service.HCallbackProxy;
import com.gbox.proxy.record.ProxyActivityRecord;
/* loaded from: classes.jar:com/gbox/proxy/ProxyActivity.class */
public class ProxyActivity extends Activity {
    public static final String TAG = "ProxyActivity";

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P0.class */
    public static class P0 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P1.class */
    public static class P1 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P10.class */
    public static class P10 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P11.class */
    public static class P11 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P12.class */
    public static class P12 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P13.class */
    public static class P13 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P14.class */
    public static class P14 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P15.class */
    public static class P15 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P16.class */
    public static class P16 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P17.class */
    public static class P17 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P18.class */
    public static class P18 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P19.class */
    public static class P19 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P2.class */
    public static class P2 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P20.class */
    public static class P20 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P21.class */
    public static class P21 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P22.class */
    public static class P22 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P23.class */
    public static class P23 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P24.class */
    public static class P24 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P25.class */
    public static class P25 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P26.class */
    public static class P26 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P27.class */
    public static class P27 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P28.class */
    public static class P28 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P29.class */
    public static class P29 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P3.class */
    public static class P3 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P30.class */
    public static class P30 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P31.class */
    public static class P31 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P32.class */
    public static class P32 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P33.class */
    public static class P33 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P34.class */
    public static class P34 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P35.class */
    public static class P35 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P36.class */
    public static class P36 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P37.class */
    public static class P37 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P38.class */
    public static class P38 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P39.class */
    public static class P39 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P4.class */
    public static class P4 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P40.class */
    public static class P40 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P41.class */
    public static class P41 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P42.class */
    public static class P42 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P43.class */
    public static class P43 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P44.class */
    public static class P44 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P45.class */
    public static class P45 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P46.class */
    public static class P46 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P47.class */
    public static class P47 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P48.class */
    public static class P48 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P49.class */
    public static class P49 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P5.class */
    public static class P5 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P6.class */
    public static class P6 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P7.class */
    public static class P7 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P8.class */
    public static class P8 extends ProxyActivity {
    }

    /* loaded from: classes.jar:com/gbox/proxy/ProxyActivity$P9.class */
    public static class P9 extends ProxyActivity {
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.d(TAG, "onCreate");
        finish();
        HookManager.get().checkEnv(HCallbackProxy.class);
        ProxyActivityRecord create = ProxyActivityRecord.create(getIntent());
        if (create.mTarget != null) {
            create.mTarget.setExtrasClassLoader(GActivityThread.getApplication().getClassLoader());
            startActivity(create.mTarget);
        }
    }
}
