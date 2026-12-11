package com.gbox.app;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.gbox.GBoxCore;
import com.gbox.R;
import com.gbox.utils.Slog;
/* loaded from: classes.jar:com/gbox/app/LauncherActivity.class */
public class LauncherActivity extends Activity {
    public static final String KEY_INTENT = "launch_intent";
    public static final String KEY_PKG = "launch_pkg";
    public static final String KEY_USER_ID = "launch_user_id";
    public static final String TAG = "SplashScreen";
    private boolean isRunning = false;

    public static void launch(Intent intent, int i) {
        Intent intent2 = new Intent();
        intent2.setClass(GBoxCore.getContext(), LauncherActivity.class);
        intent2.addFlags(268435456);
        intent2.putExtra(KEY_INTENT, intent);
        intent2.putExtra(KEY_PKG, intent.getPackage());
        intent2.putExtra(KEY_USER_ID, i);
        GBoxCore.getContext().startActivity(intent2);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        final Intent intent2 = (Intent) intent.getParcelableExtra(KEY_INTENT);
        String stringExtra = intent.getStringExtra(KEY_PKG);
        final int intExtra = intent.getIntExtra(KEY_USER_ID, 0);
        PackageInfo packageInfo = GBoxCore.getBPackageManager().getPackageInfo(stringExtra, 0, intExtra);
        if (packageInfo != null) {
            Drawable loadIcon = packageInfo.applicationInfo.loadIcon(GBoxCore.getPackageManager());
            setContentView(R.layout.activity_launcher);
            findViewById(R.id.app_icon).setBackground(loadIcon);
            new Thread(new Runnable(intent2, intExtra) { // from class: com.gbox.app.LauncherActivity$$ExternalSyntheticLambda0
                public final Intent f$0;
                public final int f$1;

                {
                    this.f$0 = intent2;
                    this.f$1 = intExtra;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    GBoxCore.getBActivityManager().startActivity(this.f$0, this.f$1);
                }
            }).start();
            return;
        }
        Slog.e(TAG, stringExtra + "Not Installed!");
        finish();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.isRunning = true;
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.isRunning) {
            finish();
        }
    }
}
