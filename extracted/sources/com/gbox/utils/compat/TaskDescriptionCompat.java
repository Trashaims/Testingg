package com.gbox.utils.compat;

import android.app.ActivityManager;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import com.gbox.utils.DrawableUtils;
import java.util.Locale;
/* loaded from: classes.jar:com/gbox/utils/compat/TaskDescriptionCompat.class */
public class TaskDescriptionCompat {
    public static ActivityManager.TaskDescription fix(ActivityManager.TaskDescription taskDescription) {
        String label = taskDescription.getLabel();
        Bitmap icon = taskDescription.getIcon();
        if (label == null || icon == null) {
            String taskDescriptionLabel = getTaskDescriptionLabel(getApplicationLabel());
            Drawable applicationIcon = getApplicationIcon();
            if (applicationIcon == null) {
                return taskDescription;
            }
            int launcherLargeIconSize = ((ActivityManager) GBoxCore.getContext().getSystemService("activity")).getLauncherLargeIconSize();
            return new ActivityManager.TaskDescription(taskDescriptionLabel, DrawableUtils.drawableToBitmap(applicationIcon, launcherLargeIconSize, launcherLargeIconSize), taskDescription.getPrimaryColor());
        }
        return taskDescription;
    }

    private static Drawable getApplicationIcon() {
        try {
            return GBoxCore.getPackageManager().getApplicationIcon(GActivityThread.getAppPackageName());
        } catch (PackageManager.NameNotFoundException e) {
            return null;
        }
    }

    private static CharSequence getApplicationLabel() {
        try {
            PackageManager packageManager = GBoxCore.getPackageManager();
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(GActivityThread.getAppPackageName(), 0));
        } catch (PackageManager.NameNotFoundException e) {
            return null;
        }
    }

    public static String getTaskDescriptionLabel(CharSequence charSequence) {
        return String.format(Locale.getDefault(), "%s", charSequence);
    }
}
