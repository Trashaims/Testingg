package com.gbox.core.system.os;

import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.storage.StorageVolume;
/* loaded from: classes.jar:com/gbox/core/system/os/IBStorageManagerService.class */
public interface IBStorageManagerService extends IInterface {
    public static final String DESCRIPTOR = "com.gbox.core.system.os.IBStorageManagerService";

    /* loaded from: classes.jar:com/gbox/core/system/os/IBStorageManagerService$Default.class */
    public static class Default implements IBStorageManagerService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.gbox.core.system.os.IBStorageManagerService
        public Uri getUriForFile(String str) throws RemoteException {
            return null;
        }

        @Override // com.gbox.core.system.os.IBStorageManagerService
        public StorageVolume[] getVolumeList(int i, String str, int i2, int i3) throws RemoteException {
            return null;
        }
    }

    /* loaded from: classes.jar:com/gbox/core/system/os/IBStorageManagerService$Stub.class */
    public static abstract class Stub extends Binder implements IBStorageManagerService {
        static final int TRANSACTION_getUriForFile = 2;
        static final int TRANSACTION_getVolumeList = 1;

        /* loaded from: classes.jar:com/gbox/core/system/os/IBStorageManagerService$Stub$Proxy.class */
        private static class Proxy implements IBStorageManagerService {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IBStorageManagerService.DESCRIPTOR;
            }

            @Override // com.gbox.core.system.os.IBStorageManagerService
            public Uri getUriForFile(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBStorageManagerService.DESCRIPTOR);
                    obtain.writeString(str);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return (Uri) _Parcel.readTypedObject(obtain2, Uri.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.os.IBStorageManagerService
            public StorageVolume[] getVolumeList(int i, String str, int i2, int i3) throws RemoteException {
                Parcelable.Creator creator;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBStorageManagerService.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    creator = StorageVolume.CREATOR;
                    return (StorageVolume[]) obtain2.createTypedArray(creator);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBStorageManagerService.DESCRIPTOR);
        }

        public static IBStorageManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IBStorageManagerService.DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IBStorageManagerService)) ? new Proxy(iBinder) : (IBStorageManagerService) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IBStorageManagerService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IBStorageManagerService.DESCRIPTOR);
                return true;
            } else if (i == 1) {
                StorageVolume[] volumeList = getVolumeList(parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeTypedArray(volumeList, 1);
                return true;
            } else if (i != 2) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                Uri uriForFile = getUriForFile(parcel.readString());
                parcel2.writeNoException();
                _Parcel.writeTypedObject(parcel2, uriForFile, 1);
                return true;
            }
        }
    }

    /* loaded from: classes.jar:com/gbox/core/system/os/IBStorageManagerService$_Parcel.class */
    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
                return;
            }
            parcel.writeInt(1);
            t.writeToParcel(parcel, i);
        }
    }

    Uri getUriForFile(String str) throws RemoteException;

    StorageVolume[] getVolumeList(int i, String str, int i2, int i3) throws RemoteException;
}
