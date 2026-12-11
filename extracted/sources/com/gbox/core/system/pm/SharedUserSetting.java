package com.gbox.core.system.pm;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.AtomicFile;
import com.gbox.core.env.GEnvironment;
import com.gbox.utils.FileUtils;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.jar:com/gbox/core/system/pm/SharedUserSetting.class */
public final class SharedUserSetting implements Parcelable {
    String name;
    int seInfoTargetSdkVersion;
    int userId;
    public static final Map<String, SharedUserSetting> sSharedUsers = new HashMap();
    public static final Parcelable.Creator<SharedUserSetting> CREATOR = new Parcelable.Creator<SharedUserSetting>() { // from class: com.gbox.core.system.pm.SharedUserSetting.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SharedUserSetting createFromParcel(Parcel parcel) {
            return new SharedUserSetting(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SharedUserSetting[] newArray(int i) {
            return new SharedUserSetting[i];
        }
    };

    protected SharedUserSetting(Parcel parcel) {
        this.name = parcel.readString();
        this.userId = parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SharedUserSetting(String str) {
        this.name = str;
    }

    public static void loadSharedUsers() {
        Parcel obtain = Parcel.obtain();
        try {
            byte[] byteArray = FileUtils.toByteArray(GEnvironment.getSharedUserConf());
            obtain.unmarshall(byteArray, 0, byteArray.length);
            obtain.setDataPosition(0);
            HashMap readHashMap = obtain.readHashMap(SharedUserSetting.class.getClassLoader());
            Map<String, SharedUserSetting> map = sSharedUsers;
            synchronized (map) {
                map.clear();
                map.putAll(readHashMap);
            }
        } catch (Exception e) {
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
        obtain.recycle();
    }

    public static void saveSharedUsers() {
        Parcel obtain = Parcel.obtain();
        AtomicFile atomicFile = new AtomicFile(GEnvironment.getSharedUserConf());
        FileOutputStream fileOutputStream = null;
        try {
            try {
                obtain.writeMap(sSharedUsers);
                FileOutputStream startWrite = atomicFile.startWrite();
                FileUtils.writeParcelToOutput(obtain, startWrite);
                fileOutputStream = startWrite;
                atomicFile.finishWrite(startWrite);
            } catch (Exception e) {
                e.printStackTrace();
                atomicFile.failWrite(fileOutputStream);
            }
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void readFromParcel(Parcel parcel) {
        this.name = parcel.readString();
        this.userId = parcel.readInt();
    }

    public String toString() {
        return "SharedUserSetting{" + Integer.toHexString(System.identityHashCode(this)) + " " + this.name + "/" + this.userId + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeInt(this.userId);
        parcel.writeInt(this.seInfoTargetSdkVersion);
    }
}
