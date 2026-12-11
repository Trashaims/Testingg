package com.gbox.core.system.location;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.gbox.entity.location.BCell;
import com.gbox.entity.location.BLocation;
import java.util.List;
/* loaded from: classes.jar:com/gbox/core/system/location/IBLocationManagerService.class */
public interface IBLocationManagerService extends IInterface {
    public static final String DESCRIPTOR = "com.gbox.core.system.location.IBLocationManagerService";

    /* loaded from: classes.jar:com/gbox/core/system/location/IBLocationManagerService$Default.class */
    public static class Default implements IBLocationManagerService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public List<BCell> getAllCell(int i, String str) throws RemoteException {
            return null;
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public BCell getCell(int i, String str) throws RemoteException {
            return null;
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public BLocation getGlobalLocation() throws RemoteException {
            return null;
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public List<BCell> getGlobalNeighboringCell() throws RemoteException {
            return null;
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public BLocation getLocation(int i, String str) throws RemoteException {
            return null;
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public List<BCell> getNeighboringCell(int i, String str) throws RemoteException {
            return null;
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public int getPattern(int i, String str) throws RemoteException {
            return 0;
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public void removeUpdates(IBinder iBinder) throws RemoteException {
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public void requestLocationUpdates(IBinder iBinder, String str, int i) throws RemoteException {
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public void setAllCell(int i, String str, List<BCell> list) throws RemoteException {
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public void setCell(int i, String str, BCell bCell) throws RemoteException {
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public void setGlobalAllCell(List<BCell> list) throws RemoteException {
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public void setGlobalCell(BCell bCell) throws RemoteException {
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public void setGlobalLocation(BLocation bLocation) throws RemoteException {
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public void setGlobalNeighboringCell(List<BCell> list) throws RemoteException {
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public void setLocation(int i, String str, BLocation bLocation) throws RemoteException {
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public void setNeighboringCell(int i, String str, List<BCell> list) throws RemoteException {
        }

        @Override // com.gbox.core.system.location.IBLocationManagerService
        public void setPattern(int i, String str, int i2) throws RemoteException {
        }
    }

    /* loaded from: classes.jar:com/gbox/core/system/location/IBLocationManagerService$Stub.class */
    public static abstract class Stub extends Binder implements IBLocationManagerService {
        static final int TRANSACTION_getAllCell = 12;
        static final int TRANSACTION_getCell = 11;
        static final int TRANSACTION_getGlobalLocation = 16;
        static final int TRANSACTION_getGlobalNeighboringCell = 10;
        static final int TRANSACTION_getLocation = 14;
        static final int TRANSACTION_getNeighboringCell = 6;
        static final int TRANSACTION_getPattern = 1;
        static final int TRANSACTION_removeUpdates = 18;
        static final int TRANSACTION_requestLocationUpdates = 17;
        static final int TRANSACTION_setAllCell = 4;
        static final int TRANSACTION_setCell = 3;
        static final int TRANSACTION_setGlobalAllCell = 8;
        static final int TRANSACTION_setGlobalCell = 7;
        static final int TRANSACTION_setGlobalLocation = 15;
        static final int TRANSACTION_setGlobalNeighboringCell = 9;
        static final int TRANSACTION_setLocation = 13;
        static final int TRANSACTION_setNeighboringCell = 5;
        static final int TRANSACTION_setPattern = 2;

        /* loaded from: classes.jar:com/gbox/core/system/location/IBLocationManagerService$Stub$Proxy.class */
        private static class Proxy implements IBLocationManagerService {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public List<BCell> getAllCell(int i, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    this.mRemote.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(BCell.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public BCell getCell(int i, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    this.mRemote.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                    return (BCell) _Parcel.readTypedObject(obtain2, BCell.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public BLocation getGlobalLocation() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    this.mRemote.transact(16, obtain, obtain2, 0);
                    obtain2.readException();
                    return (BLocation) _Parcel.readTypedObject(obtain2, BLocation.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public List<BCell> getGlobalNeighboringCell() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    this.mRemote.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(BCell.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IBLocationManagerService.DESCRIPTOR;
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public BLocation getLocation(int i, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    this.mRemote.transact(14, obtain, obtain2, 0);
                    obtain2.readException();
                    return (BLocation) _Parcel.readTypedObject(obtain2, BLocation.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public List<BCell> getNeighboringCell(int i, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(BCell.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public int getPattern(int i, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public void removeUpdates(IBinder iBinder) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    obtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(18, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public void requestLocationUpdates(IBinder iBinder, String str, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    this.mRemote.transact(17, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public void setAllCell(int i, String str, List<BCell> list) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    _Parcel.writeTypedList(obtain, list, 0);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public void setCell(int i, String str, BCell bCell) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    _Parcel.writeTypedObject(obtain, bCell, 0);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public void setGlobalAllCell(List<BCell> list) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    _Parcel.writeTypedList(obtain, list, 0);
                    this.mRemote.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public void setGlobalCell(BCell bCell) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, bCell, 0);
                    this.mRemote.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public void setGlobalLocation(BLocation bLocation) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, bLocation, 0);
                    this.mRemote.transact(15, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public void setGlobalNeighboringCell(List<BCell> list) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    _Parcel.writeTypedList(obtain, list, 0);
                    this.mRemote.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public void setLocation(int i, String str, BLocation bLocation) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    _Parcel.writeTypedObject(obtain, bLocation, 0);
                    this.mRemote.transact(13, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public void setNeighboringCell(int i, String str, List<BCell> list) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    _Parcel.writeTypedList(obtain, list, 0);
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.location.IBLocationManagerService
            public void setPattern(int i, String str, int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBLocationManagerService.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeInt(i2);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBLocationManagerService.DESCRIPTOR);
        }

        public static IBLocationManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IBLocationManagerService.DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IBLocationManagerService)) ? new Proxy(iBinder) : (IBLocationManagerService) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IBLocationManagerService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IBLocationManagerService.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    int pattern = getPattern(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(pattern);
                    return true;
                case 2:
                    setPattern(parcel.readInt(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    setCell(parcel.readInt(), parcel.readString(), (BCell) _Parcel.readTypedObject(parcel, BCell.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    setAllCell(parcel.readInt(), parcel.readString(), parcel.createTypedArrayList(BCell.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    setNeighboringCell(parcel.readInt(), parcel.readString(), parcel.createTypedArrayList(BCell.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    List<BCell> neighboringCell = getNeighboringCell(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, neighboringCell, 1);
                    return true;
                case 7:
                    setGlobalCell((BCell) _Parcel.readTypedObject(parcel, BCell.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 8:
                    setGlobalAllCell(parcel.createTypedArrayList(BCell.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 9:
                    setGlobalNeighboringCell(parcel.createTypedArrayList(BCell.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 10:
                    List<BCell> globalNeighboringCell = getGlobalNeighboringCell();
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, globalNeighboringCell, 1);
                    return true;
                case 11:
                    BCell cell = getCell(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, cell, 1);
                    return true;
                case 12:
                    List<BCell> allCell = getAllCell(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, allCell, 1);
                    return true;
                case 13:
                    setLocation(parcel.readInt(), parcel.readString(), (BLocation) _Parcel.readTypedObject(parcel, BLocation.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 14:
                    BLocation location = getLocation(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, location, 1);
                    return true;
                case 15:
                    setGlobalLocation((BLocation) _Parcel.readTypedObject(parcel, BLocation.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 16:
                    BLocation globalLocation = getGlobalLocation();
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, globalLocation, 1);
                    return true;
                case 17:
                    requestLocationUpdates(parcel.readStrongBinder(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    removeUpdates(parcel.readStrongBinder());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    /* loaded from: classes.jar:com/gbox/core/system/location/IBLocationManagerService$_Parcel.class */
    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedList(Parcel parcel, List<T> list, int i) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                writeTypedObject(parcel, list.get(i2), i);
            }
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

    List<BCell> getAllCell(int i, String str) throws RemoteException;

    BCell getCell(int i, String str) throws RemoteException;

    BLocation getGlobalLocation() throws RemoteException;

    List<BCell> getGlobalNeighboringCell() throws RemoteException;

    BLocation getLocation(int i, String str) throws RemoteException;

    List<BCell> getNeighboringCell(int i, String str) throws RemoteException;

    int getPattern(int i, String str) throws RemoteException;

    void removeUpdates(IBinder iBinder) throws RemoteException;

    void requestLocationUpdates(IBinder iBinder, String str, int i) throws RemoteException;

    void setAllCell(int i, String str, List<BCell> list) throws RemoteException;

    void setCell(int i, String str, BCell bCell) throws RemoteException;

    void setGlobalAllCell(List<BCell> list) throws RemoteException;

    void setGlobalCell(BCell bCell) throws RemoteException;

    void setGlobalLocation(BLocation bLocation) throws RemoteException;

    void setGlobalNeighboringCell(List<BCell> list) throws RemoteException;

    void setLocation(int i, String str, BLocation bLocation) throws RemoteException;

    void setNeighboringCell(int i, String str, List<BCell> list) throws RemoteException;

    void setPattern(int i, String str, int i2) throws RemoteException;
}
