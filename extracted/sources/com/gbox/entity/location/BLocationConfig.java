package com.gbox.entity.location;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
/* loaded from: classes.jar:com/gbox/entity/location/BLocationConfig.class */
public class BLocationConfig implements Parcelable {
    public static final Parcelable.Creator<BLocationConfig> CREATOR = new Parcelable.Creator<BLocationConfig>() { // from class: com.gbox.entity.location.BLocationConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BLocationConfig createFromParcel(Parcel parcel) {
            return new BLocationConfig(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BLocationConfig[] newArray(int i) {
            return new BLocationConfig[i];
        }
    };
    public List<BCell> allCell;
    public BCell cell;
    public BLocation location;
    public List<BCell> neighboringCellInfo;
    public int pattern;

    public BLocationConfig() {
    }

    public BLocationConfig(Parcel parcel) {
        refresh(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void refresh(Parcel parcel) {
        this.pattern = parcel.readInt();
        this.cell = (BCell) parcel.readParcelable(BCell.class.getClassLoader());
        this.allCell = parcel.createTypedArrayList(BCell.CREATOR);
        this.neighboringCellInfo = parcel.createTypedArrayList(BCell.CREATOR);
        this.location = (BLocation) parcel.readParcelable(BLocation.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.pattern);
        parcel.writeParcelable(this.cell, i);
        parcel.writeTypedList(this.allCell);
        parcel.writeTypedList(this.neighboringCellInfo);
        parcel.writeParcelable(this.location, i);
    }
}
