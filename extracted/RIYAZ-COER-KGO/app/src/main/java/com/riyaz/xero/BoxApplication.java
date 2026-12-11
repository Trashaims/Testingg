package com.riyaz.xero;

import com.riyaz.xero.utils.FLog;
import top.niunaijun.blackbox.core.system.api.MetaActivationManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import com.riyaz.xero.utils.FPrefs;
import java.io.File;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.configuration.AppLifecycleCallback;
import top.niunaijun.blackbox.app.configuration.ClientConfiguration;
import com.Jagdish.tastytoast.TastyToast;

public class BoxApplication extends Application {
    public static final String STATUS_BY = "online";
    private native String BoxApp();
    public static BoxApplication gApp;
    
    public static BoxApplication get() {
        return gApp;
    }
    
    static {
        try {
            System.loadLibrary("MCoreEsp");
        } catch (UnsatisfiedLinkError w) {
            FLog.error(w.getMessage());
        }
    }
    
    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        try {
            BlackBoxCore.get().doAttachBaseContext(base, new ClientConfiguration() {
                @Override
                public String getHostPackageName() {
                    return base.getPackageName();
                }
                @Override
                public boolean isHideRoot() {
                    return true;
                }

                @Override
                public boolean isHideXposed() {
                    return true;
                }

                @Override
                public boolean isEnableDaemonService(){
                    return true;
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    @Override
    public void onCreate() {
        super.onCreate();
        gApp = this;
        BlackBoxCore.get().doCreate();
        try {
            MetaActivationManager.activateSdk(BoxApp());
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }
    
    public void showToastWithImage(String msg, int type) {
        TastyToast.makeText(BoxApplication.get(), msg, TastyToast.LENGTH_LONG, type).show();
    }


}
