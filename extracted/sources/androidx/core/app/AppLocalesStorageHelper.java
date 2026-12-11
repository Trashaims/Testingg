package androidx.core.app;
/* loaded from: classes.jar:androidx/core/app/AppLocalesStorageHelper.class */
public class AppLocalesStorageHelper {
    static final String APPLICATION_LOCALES_RECORD_FILE = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file";
    static final boolean DEBUG = false;
    static final String LOCALE_RECORD_ATTRIBUTE_TAG = "application_locales";
    static final String LOCALE_RECORD_FILE_TAG = "locales";
    static final String TAG = "AppLocalesStorageHelper";
    private static final Object sAppLocaleStorageSync = new Object();

    private AppLocalesStorageHelper() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005f, code lost:
        if (r0 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0062, code lost:
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0078, code lost:
        if (r0 == null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void persistLocales(android.content.Context r7, java.lang.String r8) {
        /*
            java.lang.Object r0 = androidx.core.app.AppLocalesStorageHelper.sAppLocaleStorageSync
            r9 = r0
            r0 = r9
            monitor-enter(r0)
            r0 = r8
            java.lang.String r1 = ""
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> La3
            if (r0 == 0) goto L19
            r0 = r7
            java.lang.String r1 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            boolean r0 = r0.deleteFile(r1)     // Catch: java.lang.Throwable -> La3
            r0 = r9
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La3
            return
        L19:
            r0 = r7
            java.lang.String r1 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r2 = 0
            java.io.FileOutputStream r0 = r0.openFileOutput(r1, r2)     // Catch: java.io.FileNotFoundException -> L8b java.lang.Throwable -> La3
            r7 = r0
            org.xmlpull.v1.XmlSerializer r0 = android.util.Xml.newSerializer()     // Catch: java.io.FileNotFoundException -> L8b java.lang.Throwable -> La3 java.lang.Throwable -> La3
            r10 = r0
            r0 = r10
            r1 = r7
            r2 = 0
            r0.setOutput(r1, r2)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6d
            r0 = r10
            java.lang.String r1 = "UTF-8"
            r2 = 1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6d
            r0.startDocument(r1, r2)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6d
            r0 = r10
            r1 = 0
            java.lang.String r2 = "locales"
            org.xmlpull.v1.XmlSerializer r0 = r0.startTag(r1, r2)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6d
            r0 = r10
            r1 = 0
            java.lang.String r2 = "application_locales"
            r3 = r8
            org.xmlpull.v1.XmlSerializer r0 = r0.attribute(r1, r2, r3)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6d
            r0 = r10
            r1 = 0
            java.lang.String r2 = "locales"
            org.xmlpull.v1.XmlSerializer r0 = r0.endTag(r1, r2)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6d
            r0 = r10
            r0.endDocument()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6d
            r0 = r7
            if (r0 == 0) goto L7e
        L62:
            r0 = r7
            r0.close()     // Catch: java.lang.Throwable -> La3 java.io.IOException -> La8
            goto L7e
        L69:
            r8 = move-exception
            goto L81
        L6d:
            r8 = move-exception
            java.lang.String r0 = "AppLocalesStorageHelper"
            java.lang.String r1 = "Storing App Locales : Failed to persist app-locales in storage "
            r2 = r8
            int r0 = android.util.Log.w(r0, r1, r2)     // Catch: java.lang.Throwable -> L69
            r0 = r7
            if (r0 == 0) goto L7e
            goto L62
        L7e:
            r0 = r9
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La3
            return
        L81:
            r0 = r7
            if (r0 == 0) goto L89
            r0 = r7
            r0.close()     // Catch: java.lang.Throwable -> La3 java.io.IOException -> Lac
        L89:
            r0 = r8
            throw r0     // Catch: java.lang.Throwable -> La3
        L8b:
            r7 = move-exception
            java.lang.String r0 = "AppLocalesStorageHelper"
            java.lang.String r1 = "Storing App Locales : FileNotFoundException: Cannot open file %s for writing "
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> La3
            r3 = r2
            r4 = 0
            java.lang.String r5 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r3[r4] = r5     // Catch: java.lang.Throwable -> La3
            java.lang.String r1 = java.lang.String.format(r1, r2)     // Catch: java.lang.Throwable -> La3
            int r0 = android.util.Log.w(r0, r1)     // Catch: java.lang.Throwable -> La3
            r0 = r9
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La3
            return
        La3:
            r7 = move-exception
            r0 = r9
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La3
            r0 = r7
            throw r0
        La8:
            r7 = move-exception
            goto L7e
        Lac:
            r7 = move-exception
            goto L89
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.AppLocalesStorageHelper.persistLocales(android.content.Context, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
        r7 = r0.getAttributeValue(null, androidx.core.app.AppLocalesStorageHelper.LOCALE_RECORD_ATTRIBUTE_TAG);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
        if (r0 != null) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String readLocales(android.content.Context r4) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.AppLocalesStorageHelper.readLocales(android.content.Context):java.lang.String");
    }
}
