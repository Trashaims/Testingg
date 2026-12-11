package com.gbox.core.system.user;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.List;
/* loaded from: classes.jar:com/gbox/core/system/user/IBUserManagerService.class */
public interface IBUserManagerService extends IInterface {
    public static final String DESCRIPTOR = "com.gbox.core.system.user.IBUserManagerService";

    /* loaded from: classes.jar:com/gbox/core/system/user/IBUserManagerService$Default.class */
    public static class Default implements IBUserManagerService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.gbox.core.system.user.IBUserManagerService
        public BUserInfo createUser(int i) throws RemoteException {
            return null;
        }

        @Override // com.gbox.core.system.user.IBUserManagerService
        public void deleteUser(int i) throws RemoteException {
        }

        @Override // com.gbox.core.system.user.IBUserManagerService
        public boolean exists(int i) throws RemoteException {
            return false;
        }

        @Override // com.gbox.core.system.user.IBUserManagerService
        public BUserInfo getUserInfo(int i) throws RemoteException {
            return null;
        }

        @Override // com.gbox.core.system.user.IBUserManagerService
        public List<BUserInfo> getUsers() throws RemoteException {
            return null;
        }
    }

    /* loaded from: classes.jar:com/gbox/core/system/user/IBUserManagerService$Stub.class */
    public static abstract class Stub extends Binder implements IBUserManagerService {
        static final int TRANSACTION_createUser = 3;
        static final int TRANSACTION_deleteUser = 5;
        static final int TRANSACTION_exists = 2;
        static final int TRANSACTION_getUserInfo = 1;
        static final int TRANSACTION_getUsers = 4;

        /* loaded from: classes.jar:com/gbox/core/system/user/IBUserManagerService$Stub$Proxy.class */
        private static class Proxy implements IBUserManagerService {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.gbox.core.system.user.IBUserManagerService
            public BUserInfo createUser(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBUserManagerService.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return (BUserInfo) _Parcel.readTypedObject(obtain2, BUserInfo.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.user.IBUserManagerService
            public void deleteUser(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBUserManagerService.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.user.IBUserManagerService
            public boolean exists(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBUserManagerService.DESCRIPTOR);
                    obtain.writeInt(i);
                    boolean z = false;
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    obtain2.recycle();
                    obtain.recycle();
                    return z;
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            public String getInterfaceDescriptor() {
                return IBUserManagerService.DESCRIPTOR;
            }

            @Override // com.gbox.core.system.user.IBUserManagerService
            public BUserInfo getUserInfo(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBUserManagerService.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return (BUserInfo) _Parcel.readTypedObject(obtain2, BUserInfo.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.user.IBUserManagerService
            public List<BUserInfo> getUsers() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBUserManagerService.DESCRIPTOR);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(BUserInfo.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBUserManagerService.DESCRIPTOR);
        }

        public static IBUserManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IBUserManagerService.DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IBUserManagerService)) ? new Proxy(iBinder) : (IBUserManagerService) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IBUserManagerService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IBUserManagerService.DESCRIPTOR);
                return true;
            } else if (i == 1) {
                BUserInfo userInfo = getUserInfo(parcel.readInt());
                parcel2.writeNoException();
                _Parcel.writeTypedObject(parcel2, userInfo, 1);
                return true;
            } else if (i == 2) {
                boolean exists = exists(parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(exists ? 1 : 0);
                return true;
            } else if (i == 3) {
                BUserInfo createUser = createUser(parcel.readInt());
                parcel2.writeNoException();
                _Parcel.writeTypedObject(parcel2, createUser, 1);
                return true;
            } else if (i == 4) {
                List<BUserInfo> users = getUsers();
                parcel2.writeNoException();
                _Parcel.writeTypedList(parcel2, users, 1);
                return true;
            } else if (i != 5) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                deleteUser(parcel.readInt());
                parcel2.writeNoException();
                return true;
            }
        }
    }

    /* loaded from: classes.jar:com/gbox/core/system/user/IBUserManagerService$_Parcel.class */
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

    BUserInfo createUser(int i) throws RemoteException;

    void deleteUser(int i) throws RemoteException;

    boolean exists(int i) throws RemoteException;

    BUserInfo getUserInfo(int i) throws RemoteException;

    List<BUserInfo> getUsers() throws RemoteException;
}
