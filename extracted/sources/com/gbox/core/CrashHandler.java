package com.gbox.core;

import com.gbox.GBoxCore;
import java.lang.Thread;
/* loaded from: classes.jar:com/gbox/core/CrashHandler.class */
public class CrashHandler implements Thread.UncaughtExceptionHandler {
    private final Thread.UncaughtExceptionHandler mDefaultHandler = Thread.getDefaultUncaughtExceptionHandler();

    public CrashHandler() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public static void create() {
        new CrashHandler();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (GBoxCore.get().getExceptionHandler() != null) {
            GBoxCore.get().getExceptionHandler().uncaughtException(thread, th);
        }
        this.mDefaultHandler.uncaughtException(thread, th);
    }
}
