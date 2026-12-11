package com.gbox.core.system.user;

import android.os.Parcel;
import android.os.RemoteException;
import androidx.core.util.AtomicFile;
import com.gbox.core.env.GEnvironment;
import com.gbox.core.system.ISystemService;
import com.gbox.core.system.pm.BPackageManagerService;
import com.gbox.core.system.user.IBUserManagerService;
import com.gbox.utils.CloseUtils;
import com.gbox.utils.FileUtils;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.jar:com/gbox/core/system/user/BUserManagerService.class */
public class BUserManagerService extends IBUserManagerService.Stub implements ISystemService {
    private static final BUserManagerService sService = new BUserManagerService();
    public final HashMap<Integer, BUserInfo> mUsers = new HashMap<>();
    public final Object mUserLock = new Object();

    private BUserInfo createUserLocked(int i) {
        BUserInfo bUserInfo = new BUserInfo();
        bUserInfo.id = i;
        bUserInfo.status = BUserStatus.ENABLE;
        this.mUsers.put(Integer.valueOf(i), bUserInfo);
        synchronized (this.mUsers) {
            saveUserInfoLocked();
        }
        return bUserInfo;
    }

    public static BUserManagerService get() {
        return sService;
    }

    private void saveUserInfoLocked() {
        Parcel obtain = Parcel.obtain();
        AtomicFile atomicFile = new AtomicFile(GEnvironment.getUserInfoConf());
        try {
            obtain.writeTypedList(new ArrayList(this.mUsers.values()));
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream startWrite = atomicFile.startWrite();
                FileUtils.writeParcelToOutput(obtain, startWrite);
                fileOutputStream = startWrite;
                atomicFile.finishWrite(startWrite);
                CloseUtils.close(startWrite);
            } catch (IOException e) {
                e.printStackTrace();
                FileOutputStream fileOutputStream2 = fileOutputStream;
                atomicFile.failWrite(fileOutputStream);
                CloseUtils.close(fileOutputStream);
            }
        } finally {
            obtain.recycle();
        }
    }

    private void scanUserL() {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        ArrayList createTypedArrayList;
        synchronized (this.mUserLock) {
            Parcel obtain = Parcel.obtain();
            try {
            } catch (Exception e) {
                e = e;
                fileInputStream2 = null;
            } catch (Throwable th) {
                th = th;
                fileInputStream = null;
                obtain.recycle();
                CloseUtils.close(fileInputStream);
                throw th;
            }
            if (!GEnvironment.getUserInfoConf().exists()) {
                obtain.recycle();
                CloseUtils.close(null);
                return;
            }
            fileInputStream2 = new FileInputStream(GEnvironment.getUserInfoConf());
            fileInputStream = fileInputStream2;
            try {
                try {
                    byte[] byteArray = FileUtils.toByteArray(fileInputStream2);
                    obtain.unmarshall(byteArray, 0, byteArray.length);
                    obtain.setDataPosition(0);
                    createTypedArrayList = obtain.createTypedArrayList(BUserInfo.CREATOR);
                } catch (Exception e2) {
                    e = e2;
                    fileInputStream = fileInputStream2;
                    e.printStackTrace();
                    obtain.recycle();
                    CloseUtils.close(fileInputStream2);
                }
                if (createTypedArrayList == null) {
                    obtain.recycle();
                    CloseUtils.close(fileInputStream2);
                    return;
                }
                synchronized (this.mUsers) {
                    this.mUsers.clear();
                    Iterator it = createTypedArrayList.iterator();
                    while (it.hasNext()) {
                        BUserInfo bUserInfo = (BUserInfo) it.next();
                        this.mUsers.put(Integer.valueOf(bUserInfo.id), bUserInfo);
                    }
                }
                obtain.recycle();
                CloseUtils.close(fileInputStream2);
            } catch (Throwable th2) {
                th = th2;
                obtain.recycle();
                CloseUtils.close(fileInputStream);
                throw th;
            }
        }
    }

    @Override // com.gbox.core.system.user.IBUserManagerService
    public BUserInfo createUser(int i) {
        synchronized (this.mUserLock) {
            if (exists(i)) {
                return getUserInfo(i);
            }
            return createUserLocked(i);
        }
    }

    @Override // com.gbox.core.system.user.IBUserManagerService
    public void deleteUser(int i) throws RemoteException {
        synchronized (this.mUserLock) {
            synchronized (this.mUsers) {
                BPackageManagerService.get().deleteUser(i);
                this.mUsers.remove(Integer.valueOf(i));
                saveUserInfoLocked();
                FileUtils.deleteDir(GEnvironment.getUserDir(i));
                FileUtils.deleteDir(GEnvironment.getExternalStorageDirectory());
            }
        }
    }

    @Override // com.gbox.core.system.user.IBUserManagerService
    public boolean exists(int i) {
        boolean z;
        synchronized (this.mUsers) {
            z = this.mUsers.get(Integer.valueOf(i)) != null;
        }
        return z;
    }

    public List<BUserInfo> getAllUsers() {
        ArrayList arrayList;
        synchronized (this.mUsers) {
            arrayList = new ArrayList(this.mUsers.values());
        }
        return arrayList;
    }

    @Override // com.gbox.core.system.user.IBUserManagerService
    public BUserInfo getUserInfo(int i) {
        BUserInfo bUserInfo;
        synchronized (this.mUserLock) {
            bUserInfo = this.mUsers.get(Integer.valueOf(i));
        }
        return bUserInfo;
    }

    @Override // com.gbox.core.system.user.IBUserManagerService
    public List<BUserInfo> getUsers() {
        ArrayList arrayList;
        synchronized (this.mUsers) {
            arrayList = new ArrayList();
            for (BUserInfo bUserInfo : this.mUsers.values()) {
                if (bUserInfo.id >= 0) {
                    arrayList.add(bUserInfo);
                }
            }
        }
        return arrayList;
    }

    @Override // com.gbox.core.system.ISystemService
    public void systemReady() {
        scanUserL();
    }
}
