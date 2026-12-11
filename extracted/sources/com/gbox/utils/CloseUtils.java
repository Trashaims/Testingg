package com.gbox.utils;

import java.io.Closeable;
import java.io.IOException;
/* loaded from: classes.jar:com/gbox/utils/CloseUtils.class */
public class CloseUtils {
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0024 -> B:11:0x001d). Please submit an issue!!! */
    public static void close(Closeable... closeableArr) {
        if (closeableArr == null) {
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e) {
                }
            }
        }
    }
}
