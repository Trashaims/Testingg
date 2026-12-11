package com.gbox.entity.pm;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Parcel;
import android.os.Parcelable;
import com.gbox.GBoxCore;
/* loaded from: classes.jar:com/gbox/entity/pm/InstalledModule.class */
public class InstalledModule implements Parcelable {
    public static final Parcelable.Creator<InstalledModule> CREATOR = new Parcelable.Creator<InstalledModule>() { // from class: com.gbox.entity.pm.InstalledModule.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InstalledModule createFromParcel(Parcel parcel) {
            return new InstalledModule(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InstalledModule[] newArray(int i) {
            return new InstalledModule[i];
        }
    };
    public String desc;
    public boolean enable;
    public String main;
    public String name;
    public String packageName;

    public InstalledModule() {
    }

    protected InstalledModule(Parcel parcel) {
        this.packageName = parcel.readString();
        this.name = parcel.readString();
        this.desc = parcel.readString();
        this.main = parcel.readString();
        this.enable = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ApplicationInfo getApplication() {
        return GBoxCore.getBPackageManager().getApplicationInfo(this.packageName, 128, -4);
    }

    public PackageInfo getPackageInfo() {
        return GBoxCore.getBPackageManager().getPackageInfo(this.packageName, 128, -4);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.packageName);
        parcel.writeString(this.name);
        parcel.writeString(this.desc);
        parcel.writeString(this.main);
        parcel.writeByte(this.enable ? (byte) 1 : (byte) 0);
    }
}
