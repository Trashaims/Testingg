package com.gbox.core.system.accounts;

import android.accounts.Account;
import android.accounts.AuthenticatorDescription;
import android.accounts.IAccountAuthenticator;
import android.accounts.IAccountAuthenticatorResponse;
import android.accounts.IAccountManagerResponse;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.core.util.AtomicFile;
import androidx.core.util.Preconditions;
import black.com.android.internal.BRRstyleable;
import black.com.android.internal.RstyleableStatic;
import com.gbox.GBoxCore;
import com.gbox.core.env.GEnvironment;
import com.gbox.core.system.GProcessManagerService;
import com.gbox.core.system.ISystemService;
import com.gbox.core.system.ProcessRecord;
import com.gbox.core.system.accounts.IBAccountManagerService;
import com.gbox.core.system.pm.BPackageManagerService;
import com.gbox.core.system.pm.PackageMonitor;
import com.gbox.utils.ArrayUtils;
import com.gbox.utils.CloseUtils;
import com.gbox.utils.FileUtils;
import com.gbox.utils.Slog;
import com.gbox.utils.compat.AccountManagerCompat;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
/* loaded from: classes.jar:com/gbox/core/system/accounts/BAccountManagerService.class */
public class BAccountManagerService extends IBAccountManagerService.Stub implements ISystemService, PackageMonitor {
    private static final int MESSAGE_COPY_SHARED_ACCOUNT = 4;
    private static final int MESSAGE_TIMED_OUT = 3;
    private static final String TAG = "AccountManagerService";
    private static final BAccountManagerService sService = new BAccountManagerService();
    private static final Account[] EMPTY_ACCOUNT_ARRAY = new Account[0];
    private final Map<Integer, BUserAccounts> mUserAccountsMap = new HashMap();
    private final AuthenticatorCache mAuthenticatorCache = new AuthenticatorCache();
    private final LinkedList<TokenCache> mTokenCaches = new LinkedList<>();
    private final LinkedHashMap<String, Session> mSessions = new LinkedHashMap<>();
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final Context mContext = GBoxCore.getContext();
    private final BPackageManagerService mPms = BPackageManagerService.get();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.jar:com/gbox/core/system/accounts/BAccountManagerService$AuthenticatorCache.class */
    public static final class AuthenticatorCache {
        final Map<String, AuthenticatorInfo> authenticators;

        private AuthenticatorCache() {
            this.authenticators = new HashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.jar:com/gbox/core/system/accounts/BAccountManagerService$AuthenticatorInfo.class */
    public static final class AuthenticatorInfo {
        final AuthenticatorDescription desc;
        final ServiceInfo serviceInfo;

        AuthenticatorInfo(AuthenticatorDescription authenticatorDescription, ServiceInfo serviceInfo) {
            this.desc = authenticatorDescription;
            this.serviceInfo = serviceInfo;
        }
    }

    /* loaded from: classes.jar:com/gbox/core/system/accounts/BAccountManagerService$GetAccountsByTypeAndFeatureSession.class */
    private class GetAccountsByTypeAndFeatureSession extends Session {
        private volatile Account[] mAccountsOfType;
        private volatile ArrayList<Account> mAccountsWithFeatures;
        private volatile int mCurrentAccount;
        private final String[] mFeatures;
        private final boolean mIncludeManagedNotVisible;
        private final String mPackageName;
        private final int mUserId;
        final BAccountManagerService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetAccountsByTypeAndFeatureSession(BAccountManagerService bAccountManagerService, BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr, int i, String str2, boolean z) {
            super(bAccountManagerService, bUserAccounts, iAccountManagerResponse, str, false, true, null, false);
            this.this$0 = bAccountManagerService;
            this.mAccountsOfType = null;
            this.mAccountsWithFeatures = null;
            this.mCurrentAccount = 0;
            this.mUserId = i;
            this.mFeatures = strArr;
            this.mPackageName = str2;
            this.mIncludeManagedNotVisible = z;
        }

        public void checkAccount() {
            if (this.mCurrentAccount >= this.mAccountsOfType.length) {
                sendResult();
                return;
            }
            IAccountAuthenticator iAccountAuthenticator = this.mAuthenticator;
            if (iAccountAuthenticator != null) {
                try {
                    iAccountAuthenticator.hasFeatures(this, this.mAccountsOfType[this.mCurrentAccount], this.mFeatures);
                } catch (RemoteException e) {
                    onError(1, "remote exception");
                }
            } else if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                Log.v(BAccountManagerService.TAG, "checkAccount: aborting session since we are no longer connected to the authenticator, " + toDebugString());
            }
        }

        @Override // com.gbox.core.system.accounts.BAccountManagerService.Session, android.accounts.IAccountAuthenticatorResponse
        public void onResult(Bundle bundle) {
            this.mNumResults++;
            if (bundle == null) {
                onError(5, "null bundle");
                return;
            }
            if (bundle.getBoolean("booleanResult", false)) {
                this.mAccountsWithFeatures.add(this.mAccountsOfType[this.mCurrentAccount]);
            }
            this.mCurrentAccount++;
            checkAccount();
        }

        @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
        public void run() {
            this.mAccountsOfType = this.this$0.getAccountsFromCache(this.mAccounts, this.mAccountType, this.mPackageName, this.mIncludeManagedNotVisible);
            this.mAccountsWithFeatures = new ArrayList<>(this.mAccountsOfType.length);
            this.mCurrentAccount = 0;
            checkAccount();
        }

        public void sendResult() {
            IAccountManagerResponse responseAndClose = getResponseAndClose();
            if (responseAndClose != null) {
                try {
                    int size = this.mAccountsWithFeatures.size();
                    Account[] accountArr = new Account[size];
                    for (int i = 0; i < size; i++) {
                        accountArr[i] = this.mAccountsWithFeatures.get(i);
                    }
                    if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                        Log.v(BAccountManagerService.TAG, getClass().getSimpleName() + " calling onResult() on response " + responseAndClose);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putParcelableArray("accounts", accountArr);
                    responseAndClose.onResult(bundle);
                } catch (RemoteException e) {
                    if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                        Log.v(BAccountManagerService.TAG, "failure while notifying response", e);
                    }
                }
            }
        }

        @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
        protected String toDebugString(long j) {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toDebugString(j));
            sb.append(", getAccountsByTypeAndFeatures, ");
            String[] strArr = this.mFeatures;
            sb.append(strArr != null ? TextUtils.join(",", strArr) : null);
            return sb.toString();
        }
    }

    /* loaded from: classes.jar:com/gbox/core/system/accounts/BAccountManagerService$RemoveAccountSession.class */
    private class RemoveAccountSession extends Session {
        final Account mAccount;
        final BAccountManagerService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RemoveAccountSession(BAccountManagerService bAccountManagerService, BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, Account account, boolean z) {
            super(bAccountManagerService, bUserAccounts, iAccountManagerResponse, account.type, z, true, account.name, false);
            this.this$0 = bAccountManagerService;
            this.mAccount = account;
        }

        @Override // com.gbox.core.system.accounts.BAccountManagerService.Session, android.accounts.IAccountAuthenticatorResponse
        public void onResult(Bundle bundle) {
            if (bundle != null && bundle.containsKey("booleanResult") && !bundle.containsKey("intent")) {
                if (bundle.getBoolean("booleanResult")) {
                    this.this$0.removeAccountInternal(this.mAccounts, this.mAccount);
                }
                IAccountManagerResponse responseAndClose = getResponseAndClose();
                if (responseAndClose != null) {
                    if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                        Log.v(BAccountManagerService.TAG, getClass().getSimpleName() + " calling onResult() on response " + responseAndClose);
                    }
                    try {
                        responseAndClose.onResult(bundle);
                    } catch (RemoteException e) {
                        Slog.e(BAccountManagerService.TAG, "Error calling onResult()", e);
                    }
                }
            }
            super.onResult(bundle);
        }

        @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
        public void run() throws RemoteException {
            this.mAuthenticator.getAccountRemovalAllowed(this, this.mAccount);
        }

        @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
        protected String toDebugString(long j) {
            return super.toDebugString(j) + ", removeAccount, account " + this.mAccount;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.jar:com/gbox/core/system/accounts/BAccountManagerService$Session.class */
    public abstract class Session extends IAccountAuthenticatorResponse.Stub implements IBinder.DeathRecipient, ServiceConnection {
        final String mAccountName;
        final String mAccountType;
        protected final BUserAccounts mAccounts;
        final boolean mAuthDetailsRequired;
        IAccountAuthenticator mAuthenticator;
        final long mCreationTime;
        final boolean mExpectActivityLaunch;
        private int mNumErrors;
        private int mNumRequestContinued;
        public int mNumResults;
        IAccountManagerResponse mResponse;
        private final boolean mStripAuthTokenFromResult;
        final boolean mUpdateLastAuthenticatedTime;
        final BAccountManagerService this$0;

        public Session(BAccountManagerService bAccountManagerService, BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, String str, boolean z, boolean z2, String str2, boolean z3) {
            this(bAccountManagerService, bUserAccounts, iAccountManagerResponse, str, z, z2, str2, z3, false);
        }

        public Session(BAccountManagerService bAccountManagerService, BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, String str, boolean z, boolean z2, String str2, boolean z3, boolean z4) {
            this.this$0 = bAccountManagerService;
            this.mNumResults = 0;
            this.mNumRequestContinued = 0;
            this.mNumErrors = 0;
            this.mAuthenticator = null;
            if (str == null) {
                throw new IllegalArgumentException("accountType is null");
            }
            this.mAccounts = bUserAccounts;
            this.mStripAuthTokenFromResult = z2;
            this.mResponse = iAccountManagerResponse;
            this.mAccountType = str;
            this.mExpectActivityLaunch = z;
            this.mCreationTime = SystemClock.elapsedRealtime();
            this.mAccountName = str2;
            this.mAuthDetailsRequired = z3;
            this.mUpdateLastAuthenticatedTime = z4;
            synchronized (bAccountManagerService.mSessions) {
                bAccountManagerService.mSessions.put(toString(), this);
            }
            if (iAccountManagerResponse != null) {
                try {
                    iAccountManagerResponse.asBinder().linkToDeath(this, 0);
                } catch (RemoteException e) {
                    this.mResponse = null;
                    binderDied();
                }
            }
        }

        private boolean bindToAuthenticator(String str) {
            AuthenticatorInfo authenticatorInfo = this.this$0.mAuthenticatorCache.authenticators.get(str);
            if (authenticatorInfo == null) {
                if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                    Log.v(BAccountManagerService.TAG, "there is no authenticator for " + str + ", bailing out");
                    return false;
                }
                return false;
            }
            Intent intent = new Intent();
            intent.setAction("android.accounts.AccountAuthenticator");
            ComponentName componentName = new ComponentName(authenticatorInfo.serviceInfo.packageName, authenticatorInfo.serviceInfo.name);
            intent.setComponent(componentName);
            intent.putExtra("_B_|_UserId", this.mAccounts.userId);
            if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                Log.v(BAccountManagerService.TAG, "performing bindService to " + componentName);
            }
            if (this.this$0.mContext.bindService(intent, this, 1)) {
                return true;
            }
            if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                Log.v(BAccountManagerService.TAG, "bindService to " + componentName + " failed");
                return false;
            }
            return false;
        }

        private void close() {
            synchronized (this.this$0.mSessions) {
                if (this.this$0.mSessions.remove(toString()) == null) {
                    return;
                }
                IAccountManagerResponse iAccountManagerResponse = this.mResponse;
                if (iAccountManagerResponse != null) {
                    iAccountManagerResponse.asBinder().unlinkToDeath(this, 0);
                    this.mResponse = null;
                }
                cancelTimeout();
                unbind();
            }
        }

        private void unbind() {
            if (this.mAuthenticator != null) {
                this.mAuthenticator = null;
                this.this$0.mContext.unbindService(this);
            }
        }

        void bind() {
            if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                Log.v(BAccountManagerService.TAG, "initiating bind to authenticator type " + this.mAccountType);
            }
            if (bindToAuthenticator(this.mAccountType)) {
                return;
            }
            Log.d(BAccountManagerService.TAG, "bind attempt failed for " + toDebugString());
            onError(1, "bind failure");
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            this.mResponse = null;
            close();
        }

        public void cancelTimeout() {
            this.this$0.mHandler.removeMessages(3, this);
        }

        protected boolean checkKeyIntent(int i, Intent intent) {
            if (intent.getClipData() == null) {
                intent.setClipData(ClipData.newPlainText(null, null));
            }
            intent.setFlags(intent.getFlags() & (-196));
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                boolean z = false;
                if (this.this$0.mPms.resolveActivity(intent, 0, null, this.mAccounts.userId) != null) {
                    z = true;
                }
                Binder.restoreCallingIdentity(clearCallingIdentity);
                return z;
            } catch (Throwable th) {
                Binder.restoreCallingIdentity(clearCallingIdentity);
                throw th;
            }
        }

        IAccountManagerResponse getResponseAndClose() {
            IAccountManagerResponse iAccountManagerResponse = this.mResponse;
            if (iAccountManagerResponse == null) {
                return null;
            }
            close();
            return iAccountManagerResponse;
        }

        public void onError(int i, String str) {
            this.mNumErrors++;
            IAccountManagerResponse responseAndClose = getResponseAndClose();
            if (responseAndClose == null) {
                if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                    Log.v(BAccountManagerService.TAG, "Session.onError: already closed");
                    return;
                }
                return;
            }
            if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                Log.v(BAccountManagerService.TAG, getClass().getSimpleName() + " calling onError() on response " + responseAndClose);
            }
            try {
                responseAndClose.onError(i, str);
            } catch (RemoteException e) {
                if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                    Log.v(BAccountManagerService.TAG, "Session.onError: caught RemoteException while responding", e);
                }
            }
        }

        @Override // android.accounts.IAccountAuthenticatorResponse
        public void onRequestContinued() {
            this.mNumRequestContinued++;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onResult(android.os.Bundle r8) {
            /*
                Method dump skipped, instructions count: 582
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.gbox.core.system.accounts.BAccountManagerService.Session.onResult(android.os.Bundle):void");
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            this.mAuthenticator = IAccountAuthenticator.Stub.asInterface(iBinder);
            try {
                run();
            } catch (RemoteException e) {
                onError(1, "remote exception");
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            this.mAuthenticator = null;
            IAccountManagerResponse responseAndClose = getResponseAndClose();
            if (responseAndClose != null) {
                try {
                    responseAndClose.onError(1, "disconnected");
                } catch (RemoteException e) {
                    if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                        Log.v(BAccountManagerService.TAG, "Session.onServiceDisconnected: caught RemoteException while responding", e);
                    }
                }
            }
        }

        public void onTimedOut() {
            IAccountManagerResponse responseAndClose = getResponseAndClose();
            if (responseAndClose != null) {
                try {
                    responseAndClose.onError(1, "timeout");
                } catch (RemoteException e) {
                    if (Log.isLoggable(BAccountManagerService.TAG, 2)) {
                        Log.v(BAccountManagerService.TAG, "Session.onTimedOut: caught RemoteException while responding", e);
                    }
                }
            }
        }

        public abstract void run() throws RemoteException;

        protected String toDebugString() {
            return toDebugString(SystemClock.elapsedRealtime());
        }

        protected String toDebugString(long j) {
            StringBuilder sb = new StringBuilder("Session: expectLaunch ");
            sb.append(this.mExpectActivityLaunch);
            sb.append(", connected ");
            sb.append(this.mAuthenticator != null);
            sb.append(", stats (");
            sb.append(this.mNumResults);
            sb.append("/");
            sb.append(this.mNumRequestContinued);
            sb.append("/");
            sb.append(this.mNumErrors);
            sb.append("), lifetime ");
            sb.append((j - this.mCreationTime) / 1000.0d);
            return sb.toString();
        }
    }

    private boolean addAccountInternal(BUserAccounts bUserAccounts, Account account, String str, Bundle bundle, Map<String, Integer> map) {
        BUserAccounts bUserAccounts2 = bUserAccounts;
        if (bUserAccounts == null) {
            bUserAccounts2 = new BUserAccounts();
        }
        synchronized (bUserAccounts2.lock) {
            if (bUserAccounts2.getAccount(account) != null) {
                Slog.d(TAG, "skipping since insertExtra failed for key " + account);
                return false;
            }
            BAccount addAccount = bUserAccounts2.addAccount(account);
            addAccount.password = str;
            if (bundle != null) {
                for (String str2 : bundle.keySet()) {
                    addAccount.insertExtra(str2, bundle.getString(str2));
                }
            }
            if (map != null) {
                for (Map.Entry<String, Integer> entry : map.entrySet()) {
                    setAccountVisibility(account, entry.getKey(), entry.getValue().intValue(), bUserAccounts2);
                }
            }
            saveAllAccounts();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void completeCloningAccount(IAccountManagerResponse iAccountManagerResponse, Bundle bundle, Account account, BUserAccounts bUserAccounts, int i) {
        new Session(this, bUserAccounts, iAccountManagerResponse, account.type, false, false, account.name, false, account, i, bundle) { // from class: com.gbox.core.system.accounts.BAccountManagerService.8
            final BAccountManagerService this$0;
            final Account val$account;
            final Bundle val$accountCredentials;
            final int val$parentUserId;

            {
                this.this$0 = this;
                this.val$account = account;
                this.val$parentUserId = i;
                this.val$accountCredentials = bundle;
            }

            @Override // com.gbox.core.system.accounts.BAccountManagerService.Session, android.accounts.IAccountAuthenticatorResponse
            public void onError(int i2, String str) {
                super.onError(i2, str);
            }

            @Override // com.gbox.core.system.accounts.BAccountManagerService.Session, android.accounts.IAccountAuthenticatorResponse
            public void onResult(Bundle bundle2) {
                super.onResult(bundle2);
            }

            @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
            public void run() throws RemoteException {
                BAccountManagerService bAccountManagerService = this.this$0;
                for (Account account2 : bAccountManagerService.getAccounts(this.val$parentUserId, bAccountManagerService.mContext.getPackageName())) {
                    if (account2.equals(this.val$account)) {
                        this.mAuthenticator.addAccountFromCredentials(this, this.val$account, this.val$accountCredentials);
                        return;
                    }
                }
            }

            @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
            protected String toDebugString(long j) {
                return super.toDebugString(j) + ", getAccountCredentialsForClone, " + this.val$account.type;
            }
        }.bind();
    }

    private Account[] filterAccounts(BUserAccounts bUserAccounts, Account[] accountArr, String str, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Account account : accountArr) {
            Integer resolveAccountVisibility = resolveAccountVisibility(account, str, bUserAccounts);
            int intValue = resolveAccountVisibility.intValue();
            if (intValue == 1 || intValue == 2 || (z && intValue == 4)) {
                linkedHashMap.put(account, resolveAccountVisibility);
            }
        }
        return (Account[]) linkedHashMap.keySet().toArray(new Account[0]);
    }

    private void generateServicesMap(List<ResolveInfo> list, Map<String, AuthenticatorInfo> map, RegisteredServicesParser registeredServicesParser) {
        int next;
        AuthenticatorDescription parseAuthenticatorDescription;
        for (ResolveInfo resolveInfo : list) {
            XmlResourceParser parser = registeredServicesParser.getParser(this.mContext, resolveInfo.serviceInfo, "android.accounts.AccountAuthenticator");
            if (parser != null) {
                try {
                    AttributeSet asAttributeSet = Xml.asAttributeSet(parser);
                    do {
                        next = parser.next();
                        if (next == 1) {
                            break;
                        }
                    } while (next != 2);
                    if ("account-authenticator".equals(parser.getName()) && (parseAuthenticatorDescription = parseAuthenticatorDescription(registeredServicesParser.getResources(this.mContext, resolveInfo.serviceInfo.applicationInfo), resolveInfo.serviceInfo.packageName, asAttributeSet)) != null) {
                        map.put(parseAuthenticatorDescription.type, new AuthenticatorInfo(parseAuthenticatorDescription, resolveInfo.serviceInfo));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static BAccountManagerService get() {
        return sService;
    }

    private int getAccountVisibilityFromCache(Account account, String str, BUserAccounts bUserAccounts) {
        int intValue;
        synchronized (bUserAccounts.lock) {
            Integer num = getPackagesAndVisibilityForAccountLocked(account, bUserAccounts).get(str);
            intValue = num != null ? num.intValue() : 0;
        }
        return intValue;
    }

    private String getCallingPackageName() {
        int callingPid = Binder.getCallingPid();
        ProcessRecord findProcessByPid = GProcessManagerService.get().findProcessByPid(callingPid);
        if (findProcessByPid != null) {
            return findProcessByPid.getPackageName();
        }
        throw new IllegalArgumentException("ProcessRecord is null, PID: " + callingPid);
    }

    private Map<String, Integer> getPackagesAndVisibilityForAccountLocked(Account account, BUserAccounts bUserAccounts) {
        return bUserAccounts.getVisibility(account);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleGetAccountsResult(IAccountManagerResponse iAccountManagerResponse, Account[] accountArr, String str, int i) {
        if (needToStartChooseAccountActivity(accountArr, str, i)) {
            return;
        }
        if (accountArr.length != 1) {
            onResult(iAccountManagerResponse, new Bundle());
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("authAccount", accountArr[0].name);
        bundle.putString("accountType", accountArr[0].type);
        onResult(iAccountManagerResponse, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAccountPresentForCaller(String str, String str2, int i) {
        BUserAccounts userAccounts = getUserAccounts(i);
        boolean z = false;
        if (userAccounts != null) {
            z = false;
            if (userAccounts.getAccount(new Account(str, str2)) != null) {
                z = true;
            }
        }
        return z;
    }

    private void loadAccounts() {
        FileInputStream fileInputStream;
        Parcel obtain = Parcel.obtain();
        try {
            try {
                if (!GEnvironment.getAccountsConf().exists()) {
                    obtain.recycle();
                    CloseUtils.close(null);
                    return;
                }
                fileInputStream = new FileInputStream(GEnvironment.getAccountsConf());
                try {
                    byte[] byteArray = FileUtils.toByteArray(fileInputStream);
                    obtain.unmarshall(byteArray, 0, byteArray.length);
                    obtain.setDataPosition(0);
                    HashMap readHashMap = obtain.readHashMap(BUserAccounts.class.getClassLoader());
                    if (readHashMap == null) {
                        obtain.recycle();
                        CloseUtils.close(fileInputStream);
                        return;
                    }
                    synchronized (this.mUserAccountsMap) {
                        this.mUserAccountsMap.clear();
                        for (Integer num : readHashMap.keySet()) {
                            this.mUserAccountsMap.put(num, (BUserAccounts) readHashMap.get(num));
                        }
                    }
                    obtain.recycle();
                    CloseUtils.close(fileInputStream);
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    obtain.recycle();
                    CloseUtils.close(fileInputStream);
                }
            } catch (Throwable th) {
                th = th;
                obtain.recycle();
                CloseUtils.close(null);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            obtain.recycle();
            CloseUtils.close(null);
            throw th;
        }
    }

    private boolean needToStartChooseAccountActivity(Account[] accountArr, String str, int i) {
        boolean z = false;
        if (accountArr.length < 1) {
            return false;
        }
        if (accountArr.length > 1) {
            return true;
        }
        if (resolveAccountVisibility(accountArr[0], str, getUserAccounts(i)).intValue() == 4) {
            z = true;
        }
        return z;
    }

    private void onResult(IAccountManagerResponse iAccountManagerResponse, Bundle bundle) {
        if (bundle == null) {
            Log.e(TAG, "the result is unexpectedly null", new Exception());
        }
        if (Log.isLoggable(TAG, 2)) {
            Log.v(TAG, getClass().getSimpleName() + " calling onResult() on response " + iAccountManagerResponse);
        }
        try {
            iAccountManagerResponse.onResult(bundle);
        } catch (RemoteException e) {
            if (Log.isLoggable(TAG, 2)) {
                Log.v(TAG, "failure while notifying response", e);
            }
        }
    }

    private static AuthenticatorDescription parseAuthenticatorDescription(Resources resources, String str, AttributeSet attributeSet) {
        RstyleableStatic rstyleableStatic = BRRstyleable.get();
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, rstyleableStatic.AccountAuthenticator());
        try {
            String string = obtainAttributes.getString(rstyleableStatic.AccountAuthenticator_accountType().intValue());
            int resourceId = obtainAttributes.getResourceId(rstyleableStatic.AccountAuthenticator_label().intValue(), 0);
            int resourceId2 = obtainAttributes.getResourceId(rstyleableStatic.AccountAuthenticator_icon().intValue(), 0);
            int resourceId3 = obtainAttributes.getResourceId(rstyleableStatic.AccountAuthenticator_smallIcon().intValue(), 0);
            int resourceId4 = obtainAttributes.getResourceId(rstyleableStatic.AccountAuthenticator_accountPreferences().intValue(), 0);
            boolean z = obtainAttributes.getBoolean(rstyleableStatic.AccountAuthenticator_customTokens().intValue(), false);
            if (TextUtils.isEmpty(string)) {
                obtainAttributes.recycle();
                return null;
            }
            return new AuthenticatorDescription(string, str, resourceId, resourceId2, resourceId3, resourceId4, z);
        } finally {
            obtainAttributes.recycle();
        }
    }

    private String readUserDataInternal(BUserAccounts bUserAccounts, Account account, String str) {
        String str2;
        if (bUserAccounts == null) {
            return null;
        }
        synchronized (bUserAccounts.lock) {
            str2 = bUserAccounts.getAccountUserData(account).get(str);
        }
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean removeAccountInternal(BUserAccounts bUserAccounts, Account account) {
        boolean delAccount;
        synchronized (bUserAccounts.lock) {
            delAccount = bUserAccounts.delAccount(account);
            if (delAccount) {
                saveAllAccounts();
            }
        }
        return delAccount;
    }

    private Integer resolveAccountVisibility(Account account, String str, BUserAccounts bUserAccounts) {
        int accountVisibilityFromCache;
        if (bUserAccounts != null && bUserAccounts.getAccount(account) != null && (accountVisibilityFromCache = getAccountVisibilityFromCache(account, str, bUserAccounts)) != 0) {
            return Integer.valueOf(accountVisibilityFromCache);
        }
        return 3;
    }

    private void saveAllAccounts() {
        synchronized (this.mUserAccountsMap) {
            Parcel obtain = Parcel.obtain();
            AtomicFile atomicFile = new AtomicFile(GEnvironment.getAccountsConf());
            obtain.writeMap(this.mUserAccountsMap);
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
            obtain.recycle();
        }
    }

    private boolean setAccountVisibility(Account account, String str, int i, BUserAccounts bUserAccounts) {
        synchronized (bUserAccounts.lock) {
            BAccount account2 = bUserAccounts.getAccount(account);
            if (account2 == null) {
                return false;
            }
            account2.visibility.put(str, Integer.valueOf(i));
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean updateLastAuthenticatedTime(BUserAccounts bUserAccounts, Account account) {
        bUserAccounts.updateLastAuthenticatedTime(account);
        return true;
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public boolean accountAuthenticated(Account account, int i) {
        Objects.requireNonNull(account, "account cannot be null");
        BUserAccounts userAccounts = getUserAccounts(i);
        if (userAccounts == null) {
            return false;
        }
        return updateLastAuthenticatedTime(userAccounts, account);
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void addAccount(IAccountManagerResponse iAccountManagerResponse, String str, String str2, String[] strArr, boolean z, Bundle bundle, int i) {
        if (iAccountManagerResponse == null) {
            throw new IllegalArgumentException("response is null");
        }
        if (str == null) {
            throw new IllegalArgumentException("accountType is null");
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        new Session(this, getUserAccounts(i), iAccountManagerResponse, str, z, true, null, false, true, str2, strArr, bundle, str) { // from class: com.gbox.core.system.accounts.BAccountManagerService.4
            final BAccountManagerService this$0;
            final String val$accountType;
            final String val$authTokenType;
            final Bundle val$options;
            final String[] val$requiredFeatures;

            {
                this.this$0 = this;
                this.val$authTokenType = str2;
                this.val$requiredFeatures = strArr;
                this.val$options = bundle;
                this.val$accountType = str;
            }

            @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
            public void run() throws RemoteException {
                this.mAuthenticator.addAccount(this, this.mAccountType, this.val$authTokenType, this.val$requiredFeatures, this.val$options);
            }

            @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
            protected String toDebugString(long j) {
                return super.toDebugString(j) + ", addAccount, accountType " + this.val$accountType + ", requiredFeatures " + Arrays.toString(this.val$requiredFeatures);
            }
        }.bind();
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void addAccountAsUser(IAccountManagerResponse iAccountManagerResponse, String str, String str2, String[] strArr, boolean z, Bundle bundle, int i) {
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public boolean addAccountExplicitly(Account account, String str, Bundle bundle, int i) {
        return addAccountExplicitlyWithVisibility(account, str, bundle, null, i);
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public boolean addAccountExplicitlyWithVisibility(Account account, String str, Bundle bundle, Map map, int i) {
        return addAccountInternal(getUserAccounts(i), account, str, bundle, map);
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void clearPassword(Account account, int i) {
        setPassword(account, null, i);
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void confirmCredentialsAsUser(IAccountManagerResponse iAccountManagerResponse, Account account, Bundle bundle, boolean z, int i) {
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void copyAccountToUser(IAccountManagerResponse iAccountManagerResponse, Account account, int i, int i2) {
        BUserAccounts userAccounts = getUserAccounts(i);
        BUserAccounts userAccounts2 = getUserAccounts(i2);
        if (userAccounts != null && userAccounts2 != null) {
            Slog.d(TAG, "Copying account " + account.toString() + " from user " + i + " to user " + i2);
            new Session(this, userAccounts, iAccountManagerResponse, account.type, false, false, account.name, false, account, iAccountManagerResponse, userAccounts2, i) { // from class: com.gbox.core.system.accounts.BAccountManagerService.2
                final BAccountManagerService this$0;
                final Account val$account;
                final IAccountManagerResponse val$response;
                final BUserAccounts val$toAccounts;
                final int val$userFrom;

                {
                    this.this$0 = this;
                    this.val$account = account;
                    this.val$response = iAccountManagerResponse;
                    this.val$toAccounts = userAccounts2;
                    this.val$userFrom = i;
                }

                @Override // com.gbox.core.system.accounts.BAccountManagerService.Session, android.accounts.IAccountAuthenticatorResponse
                public void onResult(Bundle bundle) {
                    if (bundle == null || !bundle.getBoolean("booleanResult", false)) {
                        super.onResult(bundle);
                    } else {
                        this.this$0.completeCloningAccount(this.val$response, bundle, this.val$account, this.val$toAccounts, this.val$userFrom);
                    }
                }

                @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
                public void run() throws RemoteException {
                    this.mAuthenticator.getAccountCredentialsForCloning(this, this.val$account);
                }

                @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
                protected String toDebugString(long j) {
                    return super.toDebugString(j) + ", getAccountCredentialsForClone, " + this.val$account.type;
                }
            }.bind();
        } else if (iAccountManagerResponse != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("booleanResult", false);
            try {
                iAccountManagerResponse.onResult(bundle);
            } catch (RemoteException e) {
                Slog.w(TAG, "Failed to report error back to the client." + e);
            }
        }
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void editProperties(IAccountManagerResponse iAccountManagerResponse, String str, boolean z, int i) {
        if (iAccountManagerResponse == null) {
            throw new IllegalArgumentException("response is null");
        }
        if (str == null) {
            throw new IllegalArgumentException("accountType is null");
        }
        new Session(this, getUserAccounts(i), iAccountManagerResponse, str, z, true, null, false, str) { // from class: com.gbox.core.system.accounts.BAccountManagerService.6
            final BAccountManagerService this$0;
            final String val$accountType;

            {
                this.this$0 = this;
                this.val$accountType = str;
            }

            @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
            public void run() throws RemoteException {
                this.mAuthenticator.editProperties(this, this.mAccountType);
            }

            @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
            protected String toDebugString(long j) {
                return super.toDebugString(j) + ", editProperties, accountType " + this.val$accountType;
            }
        }.bind();
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void getAccountByTypeAndFeatures(IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr, int i) {
        if (iAccountManagerResponse == null) {
            throw new IllegalArgumentException("response is null");
        }
        if (str == null) {
            throw new IllegalArgumentException("accountType is null");
        }
        String callingPackageName = getCallingPackageName();
        BUserAccounts userAccounts = getUserAccounts(i);
        if (ArrayUtils.isEmpty(strArr)) {
            handleGetAccountsResult(iAccountManagerResponse, getAccountsFromCache(userAccounts, str, callingPackageName, true), callingPackageName, i);
        } else {
            new GetAccountsByTypeAndFeatureSession(this, userAccounts, new IAccountManagerResponse.Stub(this, iAccountManagerResponse, callingPackageName, i) { // from class: com.gbox.core.system.accounts.BAccountManagerService.1
                final BAccountManagerService this$0;
                final String val$opPackageName;
                final IAccountManagerResponse val$response;
                final int val$userId;

                {
                    this.this$0 = this;
                    this.val$response = iAccountManagerResponse;
                    this.val$opPackageName = callingPackageName;
                    this.val$userId = i;
                }

                @Override // android.accounts.IAccountManagerResponse
                public void onError(int i2, String str2) {
                }

                @Override // android.accounts.IAccountManagerResponse
                public void onResult(Bundle bundle) {
                    Parcelable[] parcelableArray = bundle.getParcelableArray("accounts");
                    Account[] accountArr = new Account[parcelableArray.length];
                    for (int i2 = 0; i2 < parcelableArray.length; i2++) {
                        accountArr[i2] = (Account) parcelableArray[i2];
                    }
                    this.this$0.handleGetAccountsResult(this.val$response, accountArr, this.val$opPackageName, this.val$userId);
                }
            }, str, strArr, i, callingPackageName, true).bind();
        }
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public int getAccountVisibility(Account account, String str, int i) {
        Objects.requireNonNull(account, "account cannot be null");
        Objects.requireNonNull(str, "packageName cannot be null");
        BUserAccounts userAccounts = getUserAccounts(i);
        if ("android:accounts:key_legacy_visible".equals(str)) {
            int accountVisibilityFromCache = getAccountVisibilityFromCache(account, str, userAccounts);
            if (accountVisibilityFromCache != 0) {
                return accountVisibilityFromCache;
            }
            return 2;
        } else if ("android:accounts:key_legacy_not_visible".equals(str)) {
            int accountVisibilityFromCache2 = getAccountVisibilityFromCache(account, str, userAccounts);
            if (accountVisibilityFromCache2 != 0) {
                return accountVisibilityFromCache2;
            }
            return 4;
        } else {
            return resolveAccountVisibility(account, str, userAccounts).intValue();
        }
    }

    public Account[] getAccounts(int i, String str) {
        return (Account[]) getUserAccounts(i).accounts.toArray(new Account[0]);
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public Map getAccountsAndVisibilityForPackage(String str, String str2, int i) {
        Integer num;
        HashMap hashMap = new HashMap();
        BUserAccounts userAccounts = getUserAccounts(i);
        synchronized (userAccounts.lock) {
            for (BAccount bAccount : userAccounts.accounts) {
                if (bAccount.account.type.equals(str2) && (num = userAccounts.getVisibility(bAccount.account).get(str)) != null) {
                    hashMap.put(bAccount.account, num);
                }
            }
        }
        return hashMap;
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public Account[] getAccountsAsUser(String str, int i) {
        BUserAccounts userAccounts = getUserAccounts(i);
        ArrayList arrayList = new ArrayList();
        synchronized (userAccounts.lock) {
            for (BAccount bAccount : userAccounts.accounts) {
                if (bAccount.account.type.equals(str)) {
                    arrayList.add(bAccount.account);
                }
            }
        }
        return (Account[]) arrayList.toArray(new Account[0]);
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void getAccountsByFeatures(IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr, int i) {
        if (iAccountManagerResponse == null) {
            throw new IllegalArgumentException("response is null");
        }
        if (str == null) {
            throw new IllegalArgumentException("accountType is null");
        }
        String callingPackageName = getCallingPackageName();
        BUserAccounts userAccounts = getUserAccounts(i);
        if (strArr != null && strArr.length != 0) {
            new GetAccountsByTypeAndFeatureSession(this, userAccounts, iAccountManagerResponse, str, strArr, i, callingPackageName, false).bind();
            return;
        }
        Account[] accountsFromCache = getAccountsFromCache(userAccounts, str, callingPackageName, false);
        Bundle bundle = new Bundle();
        bundle.putParcelableArray("accounts", accountsFromCache);
        onResult(iAccountManagerResponse, bundle);
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public Account[] getAccountsByTypeForPackage(String str, String str2, int i) {
        Integer num;
        BUserAccounts userAccounts = getUserAccounts(i);
        ArrayList arrayList = new ArrayList();
        synchronized (userAccounts.lock) {
            for (BAccount bAccount : userAccounts.accounts) {
                if (bAccount.account.type.equals(str) && (num = bAccount.visibility.get(str2)) != null && num.intValue() == 1) {
                    arrayList.add(bAccount.account);
                }
            }
        }
        return (Account[]) arrayList.toArray(new Account[0]);
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public Account[] getAccountsForPackage(String str, int i, int i2) {
        BUserAccounts userAccounts = getUserAccounts(i2);
        ArrayList arrayList = new ArrayList();
        synchronized (userAccounts.lock) {
            for (BAccount bAccount : userAccounts.accounts) {
                Integer num = bAccount.visibility.get(str);
                if (num != null && num.intValue() == 1) {
                    arrayList.add(bAccount.account);
                }
            }
        }
        return (Account[]) arrayList.toArray(new Account[0]);
    }

    protected Account[] getAccountsFromCache(BUserAccounts bUserAccounts, String str, String str2, boolean z) {
        Account[] accountsByType;
        if (str != null) {
            synchronized (bUserAccounts.lock) {
                accountsByType = bUserAccounts.getAccountsByType(str);
            }
            return accountsByType == null ? EMPTY_ACCOUNT_ARRAY : filterAccounts(bUserAccounts, (Account[]) Arrays.copyOf(accountsByType, accountsByType.length), str2, z);
        }
        synchronized (this.mUserAccountsMap) {
            int i = 0;
            for (BUserAccounts bUserAccounts2 : this.mUserAccountsMap.values()) {
                i += bUserAccounts2.toAccounts().length;
            }
            if (i == 0) {
                return EMPTY_ACCOUNT_ARRAY;
            }
            Account[] accountArr = new Account[i];
            int i2 = 0;
            for (BUserAccounts bUserAccounts3 : this.mUserAccountsMap.values()) {
                Account[] accounts = bUserAccounts3.toAccounts();
                System.arraycopy(accounts, 0, accountArr, i2, accounts.length);
                i2 += accounts.length;
            }
            return filterAccounts(bUserAccounts, accountArr, str2, z);
        }
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void getAuthToken(IAccountManagerResponse iAccountManagerResponse, Account account, String str, boolean z, boolean z2, Bundle bundle, int i) {
        String readCachedTokenInternal;
        String readAuthTokenInternal;
        Preconditions.checkArgument(iAccountManagerResponse != null, "response cannot be null");
        try {
            if (account == null) {
                Slog.w(TAG, "getAuthToken called with null account");
                iAccountManagerResponse.onError(7, "account is null");
            } else if (str == null) {
                Slog.w(TAG, "getAuthToken called with null authTokenType");
                iAccountManagerResponse.onError(7, "authTokenType is null");
            } else {
                BUserAccounts userAccounts = getUserAccounts(i);
                AuthenticatorInfo authenticatorInfo = this.mAuthenticatorCache.authenticators.get(account.type);
                boolean z3 = authenticatorInfo != null && authenticatorInfo.desc.customTokens;
                String string = bundle.getString(AccountManagerCompat.KEY_ANDROID_PACKAGE_NAME);
                bundle.putInt("callerUid", Binder.getCallingUid());
                bundle.putInt("callerPid", Binder.getCallingPid());
                if (z) {
                    bundle.putBoolean(AccountManagerCompat.KEY_NOTIFY_ON_FAILURE, true);
                }
                if (!z3 && (readAuthTokenInternal = readAuthTokenInternal(userAccounts, account, str)) != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("authtoken", readAuthTokenInternal);
                    bundle2.putString("authAccount", account.name);
                    bundle2.putString("accountType", account.type);
                    onResult(iAccountManagerResponse, bundle2);
                } else if (!z3 || (readCachedTokenInternal = readCachedTokenInternal(userAccounts, account, str, string)) == null) {
                    new Session(this, userAccounts, iAccountManagerResponse, account.type, z2, false, account.name, false, bundle, account, str, z, z3, string) { // from class: com.gbox.core.system.accounts.BAccountManagerService.3
                        final BAccountManagerService this$0;
                        final Account val$account;
                        final String val$authTokenType;
                        final String val$callerPkg;
                        final boolean val$customTokens;
                        final Bundle val$loginOptions;
                        final boolean val$notifyOnAuthFailure;

                        {
                            this.this$0 = this;
                            this.val$loginOptions = bundle;
                            this.val$account = account;
                            this.val$authTokenType = str;
                            this.val$notifyOnAuthFailure = z;
                            this.val$customTokens = z3;
                            this.val$callerPkg = string;
                        }

                        @Override // com.gbox.core.system.accounts.BAccountManagerService.Session, android.accounts.IAccountAuthenticatorResponse
                        public void onResult(Bundle bundle3) {
                            if (bundle3 != null) {
                                String string2 = bundle3.getString("authtoken");
                                if (string2 != null) {
                                    String string3 = bundle3.getString("authAccount");
                                    String string4 = bundle3.getString("accountType");
                                    if (TextUtils.isEmpty(string4) || TextUtils.isEmpty(string3)) {
                                        onError(5, "the type and name should not be empty");
                                        return;
                                    }
                                    Account account2 = new Account(string3, string4);
                                    if (!this.val$customTokens) {
                                        this.this$0.saveAuthTokenToDatabase(this.mAccounts, account2, this.val$authTokenType, string2);
                                    }
                                    long j = bundle3.getLong(AccountManagerCompat.KEY_CUSTOM_TOKEN_EXPIRY, 0L);
                                    if (this.val$customTokens && j > System.currentTimeMillis()) {
                                        this.this$0.saveCachedToken(this.mAccounts, this.val$account, this.val$callerPkg, this.val$authTokenType, string2, j);
                                    }
                                }
                                Intent intent = (Intent) bundle3.getParcelable("intent");
                            }
                            super.onResult(bundle3);
                        }

                        @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
                        public void run() throws RemoteException {
                            this.mAuthenticator.getAuthToken(this, this.val$account, this.val$authTokenType, this.val$loginOptions);
                        }

                        @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
                        protected String toDebugString(long j) {
                            Bundle bundle3 = this.val$loginOptions;
                            if (bundle3 != null) {
                                bundle3.keySet();
                            }
                            return super.toDebugString(j) + ", getAuthToken, " + this.val$account + ", authTokenType " + this.val$authTokenType + ", loginOptions " + this.val$loginOptions + ", notifyOnAuthFailure " + this.val$notifyOnAuthFailure;
                        }
                    }.bind();
                } else {
                    if (Log.isLoggable(TAG, 2)) {
                        Log.v(TAG, "getAuthToken: cache hit ofr custom token authenticator.");
                    }
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("authtoken", readCachedTokenInternal);
                    bundle3.putString("authAccount", account.name);
                    bundle3.putString("accountType", account.type);
                    onResult(iAccountManagerResponse, bundle3);
                }
            }
        } catch (RemoteException e) {
            Slog.w(TAG, "Failed to report error back to the client." + e);
        }
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void getAuthTokenLabel(IAccountManagerResponse iAccountManagerResponse, String str, String str2, int i) {
        Preconditions.checkArgument(str != null, "accountType cannot be null");
        Preconditions.checkArgument(str2 != null, "authTokenType cannot be null");
        new Session(this, getUserAccounts(i), iAccountManagerResponse, str, false, false, null, false, str, str2) { // from class: com.gbox.core.system.accounts.BAccountManagerService.7
            final BAccountManagerService this$0;
            final String val$accountType;
            final String val$authTokenType;

            {
                this.this$0 = this;
                this.val$accountType = str;
                this.val$authTokenType = str2;
            }

            @Override // com.gbox.core.system.accounts.BAccountManagerService.Session, android.accounts.IAccountAuthenticatorResponse
            public void onResult(Bundle bundle) {
                if (bundle == null) {
                    super.onResult(bundle);
                    return;
                }
                String string = bundle.getString("authTokenLabelKey");
                Bundle bundle2 = new Bundle();
                bundle2.putString("authTokenLabelKey", string);
                super.onResult(bundle2);
            }

            @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
            public void run() throws RemoteException {
                this.mAuthenticator.getAuthTokenLabel(this, this.val$authTokenType);
            }

            @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
            protected String toDebugString(long j) {
                return super.toDebugString(j) + ", getAuthTokenLabel, " + this.val$accountType + ", authTokenType " + this.val$authTokenType;
            }
        }.bind();
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public AuthenticatorDescription[] getAuthenticatorTypes(int i) {
        BUserAccounts userAccounts = getUserAccounts(i);
        ArrayList arrayList = new ArrayList();
        synchronized (userAccounts.lock) {
            for (BAccount bAccount : userAccounts.accounts) {
                AuthenticatorInfo authenticatorInfo = this.mAuthenticatorCache.authenticators.get(bAccount.account.type);
                if (authenticatorInfo != null) {
                    arrayList.add(authenticatorInfo.desc);
                }
            }
        }
        return (AuthenticatorDescription[]) arrayList.toArray(new AuthenticatorDescription[0]);
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public Map getPackagesAndVisibilityForAccount(Account account, int i) {
        return new HashMap();
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public String getPassword(Account account, int i) {
        if (Log.isLoggable(TAG, 2)) {
            Log.v(TAG, "getPassword: " + account + ", caller's uid " + Binder.getCallingUid() + ", pid " + Binder.getCallingPid());
        }
        if (account != null) {
            return readPasswordInternal(getUserAccounts(i), account);
        }
        throw new IllegalArgumentException("account is null");
    }

    public BUserAccounts getUserAccounts(int i) {
        BUserAccounts bUserAccounts;
        synchronized (this.mUserAccountsMap) {
            if (this.mUserAccountsMap.get(Integer.valueOf(i)) == null) {
                this.mUserAccountsMap.put(Integer.valueOf(i), new BUserAccounts());
            }
            bUserAccounts = this.mUserAccountsMap.get(Integer.valueOf(i));
        }
        return bUserAccounts;
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public String getUserData(Account account, String str, int i) {
        if (Log.isLoggable(TAG, 2)) {
            Log.v(TAG, String.format("getUserData( account: %s, key: %s, callerUid: %s, pid: %s", account, str, Integer.valueOf(Binder.getCallingUid()), Integer.valueOf(Binder.getCallingPid())));
        }
        Objects.requireNonNull(account, "account cannot be null");
        Objects.requireNonNull(str, "key cannot be null");
        return readUserDataInternal(getUserAccounts(i), account, str);
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void invalidateAuthToken(String str, String str2, int i) {
        BUserAccounts userAccounts = getUserAccounts(i);
        synchronized (userAccounts.lock) {
            boolean z = false;
            for (BAccount bAccount : userAccounts.accounts) {
                if (bAccount.account.type.equals(str)) {
                    bAccount.accountUserData.values().remove(str2);
                    z = true;
                }
            }
            if (z) {
                saveAllAccounts();
            }
        }
        synchronized (this.mTokenCaches) {
            Iterator<TokenCache> it = this.mTokenCaches.iterator();
            while (it.hasNext()) {
                TokenCache next = it.next();
                if (next.account.type.equals(str) && next.userId == i && next.authToken.equals(str2)) {
                    it.remove();
                }
            }
        }
    }

    public void loadAuthenticatorCache(String str) {
        this.mAuthenticatorCache.authenticators.clear();
        Intent intent = new Intent("android.accounts.AccountAuthenticator");
        if (str != null) {
            intent.setPackage(str);
        }
        generateServicesMap(this.mPms.queryIntentServices(intent, 128, -1), this.mAuthenticatorCache.authenticators, new RegisteredServicesParser());
    }

    @Override // com.gbox.core.system.pm.PackageMonitor
    public void onPackageInstalled(String str, int i) {
        loadAuthenticatorCache(str);
    }

    @Override // com.gbox.core.system.pm.PackageMonitor
    public void onPackageUninstalled(String str, boolean z, int i) {
        loadAuthenticatorCache(null);
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public String peekAuthToken(Account account, String str, int i) {
        String str2;
        Objects.requireNonNull(account, "account cannot be null");
        Objects.requireNonNull(str, "authTokenType cannot be null");
        BUserAccounts userAccounts = getUserAccounts(i);
        if (userAccounts == null) {
            return null;
        }
        synchronized (userAccounts.lock) {
            str2 = userAccounts.getAuthToken(account).get(str);
        }
        return str2;
    }

    protected String readAuthTokenInternal(BUserAccounts bUserAccounts, Account account, String str) {
        String str2;
        if (bUserAccounts == null) {
            return null;
        }
        synchronized (bUserAccounts.lock) {
            str2 = bUserAccounts.getAuthToken(account).get(str);
        }
        return str2;
    }

    protected String readCachedTokenInternal(BUserAccounts bUserAccounts, Account account, String str, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.mTokenCaches) {
            Iterator<TokenCache> it = this.mTokenCaches.iterator();
            while (it.hasNext()) {
                TokenCache next = it.next();
                if (next.userId == bUserAccounts.userId && next.account.equals(account) && next.authTokenType.equals(str) && next.packageName.equals(str2)) {
                    if (next.expiryEpochMillis > currentTimeMillis) {
                        return next.authToken;
                    }
                    it.remove();
                }
            }
            return null;
        }
    }

    public String readPasswordInternal(BUserAccounts bUserAccounts, Account account) {
        if (bUserAccounts == null) {
            return null;
        }
        synchronized (bUserAccounts.lock) {
            BAccount account2 = bUserAccounts.getAccount(account);
            if (account2 == null) {
                return null;
            }
            return account2.password;
        }
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void registerAccountListener(String[] strArr, String str, int i) {
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void removeAccountAsUser(IAccountManagerResponse iAccountManagerResponse, Account account, boolean z, int i) {
        Preconditions.checkArgument(account != null, "account cannot be null");
        Preconditions.checkArgument(iAccountManagerResponse != null, "response cannot be null");
        new RemoveAccountSession(this, getUserAccounts(i), iAccountManagerResponse, account, z).bind();
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public boolean removeAccountExplicitly(Account account, int i) {
        int callingUid = Binder.getCallingUid();
        if (Log.isLoggable(TAG, 2)) {
            Log.v(TAG, "removeAccountExplicitly: " + account + ", caller's uid " + callingUid + ", pid " + Binder.getCallingPid());
        }
        if (account == null) {
            Log.e(TAG, "account is null");
            return false;
        }
        return removeAccountInternal(getUserAccounts(i), account);
    }

    protected void saveAuthTokenToDatabase(BUserAccounts bUserAccounts, Account account, String str, String str2) {
        if (bUserAccounts == null) {
            return;
        }
        synchronized (bUserAccounts.lock) {
            bUserAccounts.getAuthToken(account).put(str, str2);
            saveAllAccounts();
        }
    }

    protected void saveCachedToken(BUserAccounts bUserAccounts, Account account, String str, String str2, String str3, long j) {
        if (account == null || str2 == null || str == null) {
            return;
        }
        TokenCache tokenCache = new TokenCache(bUserAccounts.userId, account, str, str2, str3, j);
        synchronized (this.mTokenCaches) {
            this.mTokenCaches.add(tokenCache);
        }
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public boolean setAccountVisibility(Account account, String str, int i, int i2) {
        Objects.requireNonNull(account, "account cannot be null");
        Objects.requireNonNull(str, "packageName cannot be null");
        BUserAccounts userAccounts = getUserAccounts(i2);
        if (userAccounts == null) {
            return false;
        }
        return setAccountVisibility(account, str, i, userAccounts);
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void setAuthToken(Account account, String str, String str2, int i) {
        Objects.requireNonNull(account, "account cannot be null");
        Objects.requireNonNull(str, "authTokenType cannot be null");
        BUserAccounts userAccounts = getUserAccounts(i);
        if (userAccounts == null) {
            return;
        }
        synchronized (userAccounts.lock) {
            userAccounts.getAuthToken(account).put(str, str2);
            saveAllAccounts();
        }
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void setPassword(Account account, String str, int i) {
        Objects.requireNonNull(account, "account cannot be null");
        BUserAccounts userAccounts = getUserAccounts(i);
        if (userAccounts == null) {
            return;
        }
        synchronized (userAccounts.lock) {
            BAccount account2 = userAccounts.getAccount(account);
            account2.password = str;
            account2.authTokens.clear();
            saveAllAccounts();
        }
        synchronized (this.mTokenCaches) {
            Iterator<TokenCache> it = this.mTokenCaches.iterator();
            while (it.hasNext()) {
                TokenCache next = it.next();
                if (next.account.equals(account) && next.userId == i) {
                    it.remove();
                }
            }
        }
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void setUserData(Account account, String str, String str2, int i) {
        if (str == null) {
            throw new IllegalArgumentException("key is null");
        }
        if (account == null) {
            throw new IllegalArgumentException("account is null");
        }
        BUserAccounts userAccounts = getUserAccounts(i);
        if (userAccounts == null) {
            return;
        }
        synchronized (userAccounts.lock) {
            userAccounts.getAccountUserData(account).put(str, str2);
            saveAllAccounts();
        }
    }

    @Override // com.gbox.core.system.ISystemService
    public void systemReady() {
        loadAccounts();
        loadAuthenticatorCache(null);
        this.mPms.addPackageMonitor(this);
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void unregisterAccountListener(String[] strArr, String str, int i) {
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void updateAppPermission(Account account, String str, int i, boolean z) {
    }

    @Override // com.gbox.core.system.accounts.IBAccountManagerService
    public void updateCredentials(IAccountManagerResponse iAccountManagerResponse, Account account, String str, boolean z, Bundle bundle, int i) {
        if (iAccountManagerResponse == null) {
            throw new IllegalArgumentException("response is null");
        }
        if (account == null) {
            throw new IllegalArgumentException("account is null");
        }
        clearCallingIdentity();
        new Session(this, getUserAccounts(i), iAccountManagerResponse, account.type, z, true, account.name, false, true, account, str, bundle) { // from class: com.gbox.core.system.accounts.BAccountManagerService.5
            final BAccountManagerService this$0;
            final Account val$account;
            final String val$authTokenType;
            final Bundle val$loginOptions;

            {
                this.this$0 = this;
                this.val$account = account;
                this.val$authTokenType = str;
                this.val$loginOptions = bundle;
            }

            @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
            public void run() throws RemoteException {
                this.mAuthenticator.updateCredentials(this, this.val$account, this.val$authTokenType, this.val$loginOptions);
            }

            @Override // com.gbox.core.system.accounts.BAccountManagerService.Session
            protected String toDebugString(long j) {
                Bundle bundle2 = this.val$loginOptions;
                if (bundle2 != null) {
                    bundle2.keySet();
                }
                return super.toDebugString(j) + ", updateCredentials, " + this.val$account + ", authTokenType " + this.val$authTokenType + ", loginOptions " + this.val$loginOptions;
            }
        }.bind();
    }
}
