package com.gbox.core.system.pm;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
/* loaded from: classes.jar:com/gbox/core/system/pm/IBPackageInstallerService.class */
public interface IBPackageInstallerService extends IInterface {
    public static final String DESCRIPTOR = "com.gbox.core.system.pm.IBPackageInstallerService";

    /* loaded from: classes.jar:com/gbox/core/system/pm/IBPackageInstallerService$Default.class */
    public static class Default implements IBPackageInstallerService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.gbox.core.system.pm.IBPackageInstallerService
        public int clearPackage(BPackageSettings bPackageSettings, int i) throws RemoteException {
            return 0;
        }

        @Override // com.gbox.core.system.pm.IBPackageInstallerService
        public int installPackageAsUser(BPackageSettings bPackageSettings, int i) throws RemoteException {
            return 0;
        }

        @Override // com.gbox.core.system.pm.IBPackageInstallerService
        public int uninstallPackageAsUser(BPackageSettings bPackageSettings, boolean z, int i) throws RemoteException {
            return 0;
        }

        @Override // com.gbox.core.system.pm.IBPackageInstallerService
        public int updatePackage(BPackageSettings bPackageSettings) throws RemoteException {
            return 0;
        }
    }

    /* loaded from: classes.jar:com/gbox/core/system/pm/IBPackageInstallerService$Stub.class */
    public static abstract class Stub extends Binder implements IBPackageInstallerService {
        static final int TRANSACTION_clearPackage = 3;
        static final int TRANSACTION_installPackageAsUser = 1;
        static final int TRANSACTION_uninstallPackageAsUser = 2;
        static final int TRANSACTION_updatePackage = 4;

        /* loaded from: classes.jar:com/gbox/core/system/pm/IBPackageInstallerService$Stub$Proxy.class */
        private static class Proxy implements IBPackageInstallerService {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.gbox.core.system.pm.IBPackageInstallerService
            public int clearPackage(BPackageSettings bPackageSettings, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBPackageInstallerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, bPackageSettings, 0);
                    obtain.writeInt(i);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IBPackageInstallerService.DESCRIPTOR;
            }

            @Override // com.gbox.core.system.pm.IBPackageInstallerService
            public int installPackageAsUser(BPackageSettings bPackageSettings, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBPackageInstallerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, bPackageSettings, 0);
                    obtain.writeInt(i);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.pm.IBPackageInstallerService
            public int uninstallPackageAsUser(BPackageSettings bPackageSettings, boolean z, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBPackageInstallerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, bPackageSettings, 0);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeInt(i);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.pm.IBPackageInstallerService
            public int updatePackage(BPackageSettings bPackageSettings) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBPackageInstallerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, bPackageSettings, 0);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBPackageInstallerService.DESCRIPTOR);
        }

        public static IBPackageInstallerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IBPackageInstallerService.DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IBPackageInstallerService)) ? new Proxy(iBinder) : (IBPackageInstallerService) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IBPackageInstallerService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IBPackageInstallerService.DESCRIPTOR);
                return true;
            } else if (i == 1) {
                int installPackageAsUser = installPackageAsUser((BPackageSettings) _Parcel.readTypedObject(parcel, BPackageSettings.CREATOR), parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(installPackageAsUser);
                return true;
            } else if (i == 2) {
                int uninstallPackageAsUser = uninstallPackageAsUser((BPackageSettings) _Parcel.readTypedObject(parcel, BPackageSettings.CREATOR), parcel.readInt() != 0, parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(uninstallPackageAsUser);
                return true;
            } else if (i == 3) {
                int clearPackage = clearPackage((BPackageSettings) _Parcel.readTypedObject(parcel, BPackageSettings.CREATOR), parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(clearPackage);
                return true;
            } else if (i != 4) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                int updatePackage = updatePackage((BPackageSettings) _Parcel.readTypedObject(parcel, BPackageSettings.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(updatePackage);
                return true;
            }
        }
    }

    /* loaded from: classes.jar:com/gbox/core/system/pm/IBPackageInstallerService$_Parcel.class */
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

    int clearPackage(BPackageSettings bPackageSettings, int i) throws RemoteException;

    int installPackageAsUser(BPackageSettings bPackageSettings, int i) throws RemoteException;

    int uninstallPackageAsUser(BPackageSettings bPackageSettings, boolean z, int i) throws RemoteException;

    int updatePackage(BPackageSettings bPackageSettings) throws RemoteException;
}
