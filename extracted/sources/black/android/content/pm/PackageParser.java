package black.android.content.pm;

import android.content.ComponentName;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageParser;
import android.content.pm.PermissionGroupInfo;
import android.content.pm.PermissionInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.util.DisplayMetrics;
import java.io.File;
import java.util.List;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BConstructor;
import top.niunaijun.blackreflection.annotation.BField;
import top.niunaijun.blackreflection.annotation.BMethod;
@BClassName("android.content.pm.PackageParser")
/* loaded from: classes.jar:black/android/content/pm/PackageParser.class */
public interface PackageParser {

    @BClassName("android.content.pm.PackageParser$Activity")
    /* loaded from: classes.jar:black/android/content/pm/PackageParser$Activity.class */
    public interface Activity {
        @BField
        ActivityInfo info();
    }

    @BClassName("android.content.pm.PackageParser$Component")
    /* loaded from: classes.jar:black/android/content/pm/PackageParser$Component.class */
    public interface Component {
        @BField
        String className();

        @BField
        ComponentName componentName();

        @BField
        List<IntentFilter> intents();
    }

    @BClassName("android.content.pm.PackageParser$Package")
    /* loaded from: classes.jar:black/android/content/pm/PackageParser$Package.class */
    public interface Package {
        @BField
        List activities();

        @BField
        Bundle mAppMetaData();

        @BField
        String mSharedUserId();

        @BField
        Signature[] mSignatures();

        @BField
        Object mSigningDetails();

        @BField
        Integer mVersionCode();

        @BField
        String packageName();

        @BField
        List permissionGroups();

        @BField
        List permissions();

        @BField
        List<String> protectedBroadcasts();

        @BField
        List providers();

        @BField
        List receivers();

        @BField
        List<String> requestedPermissions();

        @BField
        List services();
    }

    @BClassName("android.content.pm.PackageParser$Permission")
    /* loaded from: classes.jar:black/android/content/pm/PackageParser$Permission.class */
    public interface Permission {
        @BField
        PermissionInfo info();
    }

    @BClassName("android.content.pm.PackageParser$PermissionGroup")
    /* loaded from: classes.jar:black/android/content/pm/PackageParser$PermissionGroup.class */
    public interface PermissionGroup {
        @BField
        PermissionGroupInfo info();
    }

    @BClassName("android.content.pm.PackageParser$Provider")
    /* loaded from: classes.jar:black/android/content/pm/PackageParser$Provider.class */
    public interface Provider {
        @BField
        ProviderInfo info();
    }

    @BClassName("android.content.pm.PackageParser$Service")
    /* loaded from: classes.jar:black/android/content/pm/PackageParser$Service.class */
    public interface Service {
        @BField
        ServiceInfo info();
    }

    @BClassName("android.content.pm.PackageParser$SigningDetails")
    /* loaded from: classes.jar:black/android/content/pm/PackageParser$SigningDetails.class */
    public interface SigningDetails {
        @BMethod
        Boolean hasPastSigningCertificates();

        @BMethod
        Boolean hasSignatures();

        @BField
        Signature[] pastSigningCertificates();

        @BField
        Signature[] signatures();
    }

    @BConstructor
    android.content.pm.PackageParser _new(String str);

    @BMethod
    void collectCertificates(PackageParser.Package r1, int i);

    @BMethod
    PackageParser.Package parsePackage(File file, String str, DisplayMetrics displayMetrics, int i);
}
