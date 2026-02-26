package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import androidx.annotation.GuardedBy;
import com.google.firebase.C12096f;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import n00.AbstractC19281o;

/* loaded from: classes.dex */
class Metadata {
    private static final String ACTION_C2DM_REGISTER = "com.google.android.c2dm.intent.REGISTER";
    private static final String ACTION_IID_TOKEN_REQUEST = "com.google.iid.TOKEN_REQUEST";
    static final int GMSCORE_NOT_FOUND = 0;
    private static final String GMSCORE_SEND_PERMISSION = "com.google.android.c2dm.permission.SEND";
    static final String GMS_PACKAGE = "com.google.android.gms";
    static final int IID_VIA_RECEIVER = 2;
    static final int IID_VIA_SERVICE = 1;

    @GuardedBy
    private String appVersionCode;

    @GuardedBy
    private String appVersionName;
    private final Context context;

    @GuardedBy
    private int gmsVersionCode;

    @GuardedBy
    private int iidImplementation = 0;

    public Metadata(Context context) {
        this.context = context;
    }

    public static String getDefaultSenderId(C12096f c12096f) {
        String strM43629d = c12096f.m43500p().m43629d();
        if (strM43629d != null) {
            return strM43629d;
        }
        String strM43628c = c12096f.m43500p().m43628c();
        if (!strM43628c.startsWith("1:")) {
            return strM43628c;
        }
        String[] strArrSplit = strM43628c.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private PackageInfo getPackageInfo(String str) {
        try {
            return this.context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e11) {
            e11.toString();
            return null;
        }
    }

    private synchronized void populateAppVersionInfo() {
        PackageInfo packageInfo = getPackageInfo(this.context.getPackageName());
        if (packageInfo != null) {
            this.appVersionCode = Integer.toString(packageInfo.versionCode);
            this.appVersionName = packageInfo.versionName;
        }
    }

    public synchronized String getAppVersionCode() {
        try {
            if (this.appVersionCode == null) {
                populateAppVersionInfo();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.appVersionCode;
    }

    public synchronized String getAppVersionName() {
        try {
            if (this.appVersionName == null) {
                populateAppVersionInfo();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.appVersionName;
    }

    public synchronized int getGmsVersionCode() {
        PackageInfo packageInfo;
        try {
            if (this.gmsVersionCode == 0 && (packageInfo = getPackageInfo(GMS_PACKAGE)) != null) {
                this.gmsVersionCode = packageInfo.versionCode;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.gmsVersionCode;
    }

    public synchronized int getIidImplementation() {
        int i11 = this.iidImplementation;
        if (i11 != 0) {
            return i11;
        }
        PackageManager packageManager = this.context.getPackageManager();
        if (packageManager.checkPermission(GMSCORE_SEND_PERMISSION, GMS_PACKAGE) == -1) {
            Log.e(Constants.TAG, "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!AbstractC19281o.m61936e()) {
            Intent intent = new Intent(ACTION_C2DM_REGISTER);
            intent.setPackage(GMS_PACKAGE);
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.iidImplementation = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent(ACTION_IID_TOKEN_REQUEST);
        intent2.setPackage(GMS_PACKAGE);
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.iidImplementation = 2;
            return 2;
        }
        if (AbstractC19281o.m61936e()) {
            this.iidImplementation = 2;
        } else {
            this.iidImplementation = 1;
        }
        return this.iidImplementation;
    }

    public boolean isGmscorePresent() {
        return getIidImplementation() != 0;
    }
}
