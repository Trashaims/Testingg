package com.gbox.fake.provider;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import com.gbox.utils.compat.BuildCompat;
import java.io.File;
/* loaded from: classes.jar:com/gbox/fake/provider/FileProviderHandler.class */
public class FileProviderHandler {
    public static File convertFile(Context context, Uri uri) {
        for (ProviderInfo providerInfo : GActivityThread.getProviders()) {
            try {
                File fileForUri = FileProvider.getFileForUri(context, providerInfo.authority, uri);
                if (fileForUri != null && fileForUri.exists()) {
                    return fileForUri;
                }
            } catch (Exception e) {
            }
        }
        return null;
    }

    public static Uri convertFileUri(Context context, Uri uri) {
        if (BuildCompat.isN()) {
            File convertFile = convertFile(context, uri);
            if (convertFile == null) {
                return null;
            }
            return GBoxCore.getBStorageManager().getUriForFile(convertFile.getAbsolutePath());
        }
        return uri;
    }
}
