package com.gbox.entity.pm;

import android.os.Parcel;
import android.os.Parcelable;
import com.gbox.utils.Slog;
/* loaded from: classes.jar:com/gbox/entity/pm/InstallResult.class */
public class InstallResult implements Parcelable {
    public static final Parcelable.Creator<InstallResult> CREATOR = new Parcelable.Creator<InstallResult>() { // from class: com.gbox.entity.pm.InstallResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InstallResult createFromParcel(Parcel parcel) {
            return new InstallResult(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InstallResult[] newArray(int i) {
            return new InstallResult[i];
        }
    };
    public static final String TAG = "InstallResult";
    public String msg;
    public String packageName;
    public boolean success;

    public InstallResult() {
        this.success = true;
    }

    protected InstallResult(Parcel parcel) {
        boolean z = true;
        this.success = true;
        this.success = parcel.readByte() == 0 ? false : z;
        this.packageName = parcel.readString();
        this.msg = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public InstallResult installError(String str) {
        this.msg = str;
        this.success = false;
        Slog.d(TAG, str);
        return this;
    }

    public InstallResult installError(String str, String str2) {
        this.msg = str2;
        this.success = false;
        this.packageName = str;
        Slog.d(TAG, str2);
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.success ? (byte) 1 : (byte) 0);
        parcel.writeString(this.packageName);
        parcel.writeString(this.msg);
    }
}
