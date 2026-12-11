package com.airbnb.lottie.model;
/* loaded from: classes.jar:com/airbnb/lottie/model/Marker.class */
public class Marker {
    private static final String CARRIAGE_RETURN = "\r";
    public final float durationFrames;
    private final String name;
    public final float startFrame;

    public Marker(String str, float f, float f2) {
        this.name = str;
        this.durationFrames = f2;
        this.startFrame = f;
    }

    public float getDurationFrames() {
        return this.durationFrames;
    }

    public String getName() {
        return this.name;
    }

    public float getStartFrame() {
        return this.startFrame;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
        if (r0.substring(0, r0.length() - 1).equalsIgnoreCase(r6) != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean matchesName(java.lang.String r6) {
        /*
            r5 = this;
            r0 = r5
            java.lang.String r0 = r0.name
            r1 = r6
            boolean r0 = r0.equalsIgnoreCase(r1)
            r8 = r0
            r0 = 1
            r7 = r0
            r0 = r8
            if (r0 == 0) goto L11
            r0 = 1
            return r0
        L11:
            r0 = r5
            java.lang.String r0 = r0.name
            java.lang.String r1 = "\r"
            boolean r0 = r0.endsWith(r1)
            if (r0 == 0) goto L3a
            r0 = r5
            java.lang.String r0 = r0.name
            r9 = r0
            r0 = r9
            r1 = 0
            r2 = r9
            int r2 = r2.length()
            r3 = 1
            int r2 = r2 - r3
            java.lang.String r0 = r0.substring(r1, r2)
            r1 = r6
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L3a
            goto L3c
        L3a:
            r0 = 0
            r7 = r0
        L3c:
            r0 = r7
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.model.Marker.matchesName(java.lang.String):boolean");
    }
}
