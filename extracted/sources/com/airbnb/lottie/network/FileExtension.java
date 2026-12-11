package com.airbnb.lottie.network;
/* loaded from: classes.jar:com/airbnb/lottie/network/FileExtension.class */
public enum FileExtension {
    JSON(".json"),
    ZIP(".zip"),
    GZIP(".gz");
    
    public final String extension;

    FileExtension(String str) {
        this.extension = str;
    }

    public String tempExtension() {
        return ".temp" + this.extension;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.extension;
    }
}
