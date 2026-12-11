package com.gbox.core.system.pm;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.gbox.entity.pm.InstalledModule;
import java.util.List;
/* loaded from: classes.jar:com/gbox/core/system/pm/IBXposedManagerService.class */
public interface IBXposedManagerService extends IInterface {
    public static final String DESCRIPTOR = "com.gbox.core.system.pm.IBXposedManagerService";

    /* loaded from: classes.jar:com/gbox/core/system/pm/IBXposedManagerService$Default.class */
    public static class Default implements IBXposedManagerService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.gbox.core.system.pm.IBXposedManagerService
        public List<InstalledModule> getInstalledModules() throws RemoteException {
            return null;
        }

        @Override // com.gbox.core.system.pm.IBXposedManagerService
        public boolean isModuleEnable(String str) throws RemoteException {
            return false;
        }

        @Override // com.gbox.core.system.pm.IBXposedManagerService
        public boolean isXPEnable() throws RemoteException {
            return false;
        }

        @Override // com.gbox.core.system.pm.IBXposedManagerService
        public void setModuleEnable(String str, boolean z) throws RemoteException {
        }

        @Override // com.gbox.core.system.pm.IBXposedManagerService
        public void setXPEnable(boolean z) throws RemoteException {
        }
    }

    /* loaded from: classes.jar:com/gbox/core/system/pm/IBXposedManagerService$Stub.class */
    public static abstract class Stub extends Binder implements IBXposedManagerService {
        static final int TRANSACTION_getInstalledModules = 5;
        static final int TRANSACTION_isModuleEnable = 3;
        static final int TRANSACTION_isXPEnable = 1;
        static final int TRANSACTION_setModuleEnable = 4;
        static final int TRANSACTION_setXPEnable = 2;

        /* loaded from: classes.jar:com/gbox/core/system/pm/IBXposedManagerService$Stub$Proxy.class */
        private static class Proxy implements IBXposedManagerService {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.gbox.core.system.pm.IBXposedManagerService
            public List<InstalledModule> getInstalledModules() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBXposedManagerService.DESCRIPTOR);
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(InstalledModule.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IBXposedManagerService.DESCRIPTOR;
            }

            @Override // com.gbox.core.system.pm.IBXposedManagerService
            public boolean isModuleEnable(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBXposedManagerService.DESCRIPTOR);
                    obtain.writeString(str);
                    boolean z = false;
                    this.mRemote.transact(3, obtain, obtain2, 0);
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

            @Override // com.gbox.core.system.pm.IBXposedManagerService
            public boolean isXPEnable() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBXposedManagerService.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(1, obtain, obtain2, 0);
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

            @Override // com.gbox.core.system.pm.IBXposedManagerService
            public void setModuleEnable(String str, boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBXposedManagerService.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.gbox.core.system.pm.IBXposedManagerService
            public void setXPEnable(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IBXposedManagerService.DESCRIPTOR);
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBXposedManagerService.DESCRIPTOR);
        }

        public static IBXposedManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IBXposedManagerService.DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IBXposedManagerService)) ? new Proxy(iBinder) : (IBXposedManagerService) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IBXposedManagerService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IBXposedManagerService.DESCRIPTOR);
                return true;
            } else if (i == 1) {
                boolean isXPEnable = isXPEnable();
                parcel2.writeNoException();
                parcel2.writeInt(isXPEnable ? 1 : 0);
                return true;
            } else {
                boolean z = false;
                if (i == 2) {
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    setXPEnable(z);
                    parcel2.writeNoException();
                    return true;
                } else if (i == 3) {
                    boolean isModuleEnable = isModuleEnable(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(isModuleEnable ? 1 : 0);
                    return true;
                } else if (i != 4) {
                    if (i != 5) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    List<InstalledModule> installedModules = getInstalledModules();
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, installedModules, 1);
                    return true;
                } else {
                    String readString = parcel.readString();
                    boolean z2 = false;
                    if (parcel.readInt() != 0) {
                        z2 = true;
                    }
                    setModuleEnable(readString, z2);
                    parcel2.writeNoException();
                    return true;
                }
            }
        }
    }

    /* loaded from: classes.jar:com/gbox/core/system/pm/IBXposedManagerService$_Parcel.class */
    public static class _Parcel {
        private static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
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

        private static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
                return;
            }
            parcel.writeInt(1);
            t.writeToParcel(parcel, i);
        }
    }

    List<InstalledModule> getInstalledModules() throws RemoteException;

    boolean isModuleEnable(String str) throws RemoteException;

    boolean isXPEnable() throws RemoteException;

    void setModuleEnable(String str, boolean z) throws RemoteException;

    void setXPEnable(boolean z) throws RemoteException;
}
