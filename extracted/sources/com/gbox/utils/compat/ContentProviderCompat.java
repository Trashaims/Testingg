package com.gbox.utils.compat;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
/* loaded from: classes.jar:com/gbox/utils/compat/ContentProviderCompat.class */
public class ContentProviderCompat {
    private static ContentProviderClient acquireContentProviderClient(Context context, Uri uri) {
        try {
            return context.getContentResolver().acquireUnstableContentProviderClient(uri);
        } catch (SecurityException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static ContentProviderClient acquireContentProviderClient(Context context, String str) {
        return context.getContentResolver().acquireUnstableContentProviderClient(str);
    }

    public static ContentProviderClient acquireContentProviderClientRetry(Context context, Uri uri, int i) {
        ContentProviderClient acquireContentProviderClient = acquireContentProviderClient(context, uri);
        ContentProviderClient contentProviderClient = acquireContentProviderClient;
        if (acquireContentProviderClient == null) {
            int i2 = 0;
            while (true) {
                contentProviderClient = acquireContentProviderClient;
                if (i2 >= i) {
                    break;
                }
                contentProviderClient = acquireContentProviderClient;
                if (acquireContentProviderClient != null) {
                    break;
                }
                SystemClock.sleep(400L);
                i2++;
                acquireContentProviderClient = acquireContentProviderClient(context, uri);
            }
        }
        return contentProviderClient;
    }

    public static ContentProviderClient acquireContentProviderClientRetry(Context context, String str, int i) {
        ContentProviderClient acquireContentProviderClient = acquireContentProviderClient(context, str);
        ContentProviderClient contentProviderClient = acquireContentProviderClient;
        if (acquireContentProviderClient == null) {
            int i2 = 0;
            while (true) {
                contentProviderClient = acquireContentProviderClient;
                if (i2 >= i) {
                    break;
                }
                contentProviderClient = acquireContentProviderClient;
                if (acquireContentProviderClient != null) {
                    break;
                }
                SystemClock.sleep(400L);
                i2++;
                acquireContentProviderClient = acquireContentProviderClient(context, str);
            }
        }
        return contentProviderClient;
    }

    public static Bundle call(Context context, Uri uri, String str, String str2, Bundle bundle, int i) throws IllegalAccessException {
        ContentProviderClient acquireContentProviderClientRetry = acquireContentProviderClientRetry(context, uri, i);
        try {
            try {
                if (acquireContentProviderClientRetry != null) {
                    Bundle call = acquireContentProviderClientRetry.call(str, str2, bundle);
                    releaseQuietly(acquireContentProviderClientRetry);
                    return call;
                }
                throw new IllegalAccessException();
            } catch (RemoteException e) {
                throw new IllegalAccessException(e.getMessage());
            }
        } catch (Throwable th) {
            releaseQuietly(acquireContentProviderClientRetry);
            throw th;
        }
    }

    private static void releaseQuietly(ContentProviderClient contentProviderClient) {
        if (contentProviderClient != null) {
            try {
                if (Build.VERSION.SDK_INT >= 24) {
                    contentProviderClient.release();
                } else {
                    contentProviderClient.release();
                }
            } catch (Exception e) {
            }
        }
    }
}
