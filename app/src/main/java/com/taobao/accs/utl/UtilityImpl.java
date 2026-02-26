package com.taobao.accs.utl;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.orange.OConstant;
import com.taobao.tao.log.TLogInitializer;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.android.spdy.SpdyProtocol;
import p601s5.AbstractC21431d;

/* loaded from: classes.dex */
public class UtilityImpl {
    public static final String NET_TYPE_2G = "2g";
    public static final String NET_TYPE_3G = "3g";
    public static final String NET_TYPE_4G = "4g";
    public static final String NET_TYPE_UNKNOWN = "unknown";
    public static final String NET_TYPE_WIFI = "wifi";
    private static final String SSL_TIKET_KEY = "accs_ssl_ticket_key";
    private static final String SSL_TIKET_KEY2 = "accs_ssl_key2_";
    private static final String TAG = "UtilityImpl";
    public static final int TNET_FILE_NUM = 5;
    public static final int TNET_FILE_SIZE = 5242880;
    private static final byte[] mLock = new byte[0];

    public static byte[] SecurityGuardGetSslTicket2(Context context, String str, String str2, String str3) {
        SecurityGuardManager securityGuardManager;
        IDynamicDataStoreComponent dynamicDataStoreComp;
        if (context == null || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2)) {
            ALog.m46596i(TAG, "get sslticket input null", new Object[0]);
            return null;
        }
        try {
            if (!isSecurityOff(str) && (securityGuardManager = SecurityGuardManager.getInstance(context)) != null && (dynamicDataStoreComp = securityGuardManager.getDynamicDataStoreComp()) != null) {
                return dynamicDataStoreComp.getByteArray(SSL_TIKET_KEY2 + str3);
            }
            return null;
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "SecurityGuardGetSslTicket2", th2, new Object[0]);
            return null;
        }
    }

    public static int SecurityGuardPutSslTicket2(Context context, String str, String str2, String str3, byte[] bArr) {
        SecurityGuardManager securityGuardManager;
        IDynamicDataStoreComponent dynamicDataStoreComp;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && context != null && bArr != null) {
            try {
                if (!isSecurityOff(str) && (securityGuardManager = SecurityGuardManager.getInstance(context)) != null && (dynamicDataStoreComp = securityGuardManager.getDynamicDataStoreComp()) != null) {
                    return dynamicDataStoreComp.putByteArray(SSL_TIKET_KEY2 + str3, bArr);
                }
            } catch (Throwable th2) {
                ALog.m46594e(TAG, "SecurityGuardPutSslTicket2", th2, new Object[0]);
            }
        }
        return -1;
    }

    public static int String2Int(String str) {
        try {
            return Integer.valueOf(str).intValue();
        } catch (Exception e11) {
            ALog.m46594e(TAG, "String2Int", e11, new Object[0]);
            return 0;
        }
    }

    public static boolean appVersionChanged(Context context) {
        String str;
        int i11;
        synchronized (mLock) {
            try {
                PackageInfo packageInfo = GlobalClientInfo.getInstance(context).getPackageInfo();
                int i12 = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).getInt(Constants.KEY_APP_VERSION_CODE, -1);
                String string = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).getString(Constants.KEY_APP_VERSION_NAME, "");
                if (packageInfo != null) {
                    i11 = packageInfo.versionCode;
                    str = packageInfo.versionName;
                } else {
                    str = null;
                    i11 = 0;
                }
                if (i12 == i11 && string.equals(str)) {
                    return false;
                }
                saveAppVersion(context);
                ALog.m46596i(TAG, "appVersionChanged", "oldV", Integer.valueOf(i12), "nowV", Integer.valueOf(i11), "oldN", string, "nowN", str);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void clearCookie(Context context) {
        try {
            GlobalClientInfo.mCookieSec = null;
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_COOKIE_FILE_NAME, 0).edit();
            editorEdit.clear();
            editorEdit.apply();
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "clearCookie fail", th2, new Object[0]);
        }
    }

    public static void clearSharePreferences(Context context) {
        try {
            synchronized (mLock) {
                try {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(Constants.SP_FILE_NAME, 0);
                    String string = sharedPreferences.getString("appkey", null);
                    String string2 = sharedPreferences.getString("app_sercet", null);
                    String string3 = sharedPreferences.getString(Constants.KEY_PROXY_HOST, null);
                    int i11 = sharedPreferences.getInt(Constants.KEY_PROXY_PORT, -1);
                    int i12 = sharedPreferences.getInt("version", -1);
                    int i13 = sharedPreferences.getInt(Constants.SP_KEY_DEBUG_MODE, 0);
                    SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
                    editorEdit.clear();
                    if (!TextUtils.isEmpty(string)) {
                        editorEdit.putString("appkey", string);
                    }
                    if (!TextUtils.isEmpty(string2)) {
                        editorEdit.putString("app_sercet", string2);
                    }
                    if (!TextUtils.isEmpty(string3)) {
                        editorEdit.putString(Constants.KEY_PROXY_HOST, string3);
                    }
                    if (i11 > 0) {
                        editorEdit.putInt(Constants.KEY_PROXY_PORT, i11);
                    }
                    if (i12 > 0) {
                        editorEdit.putInt("version", i12);
                    }
                    if (i13 == 2 || i13 == 1) {
                        editorEdit.putInt(Constants.SP_KEY_DEBUG_MODE, i13);
                    }
                    editorEdit.commit();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            ALog.m46594e(TAG, "clearSharePreferences", th3, new Object[0]);
        }
    }

    public static void disableService(Context context) {
        ComponentName componentName = new ComponentName(context, AdapterUtilityImpl.channelService);
        PackageManager packageManager = context.getPackageManager();
        try {
            ALog.m46593d(TAG, "disableService,comptName=" + componentName.toString(), new Object[0]);
            if (packageManager.getServiceInfo(componentName, 128).enabled) {
                packageManager.setComponentEnabledSetting(componentName, 2, 1);
                killService(context);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static void enableService(Context context) {
        ComponentName componentName = new ComponentName(context, AdapterUtilityImpl.channelService);
        ALog.m46593d(TAG, "enableService", "comptName", componentName);
        try {
            context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
        } catch (Exception e11) {
            ALog.m46598w(TAG, "enableService", e11, new Object[0]);
        }
    }

    public static void focusDisableService(Context context) {
        try {
            synchronized (mLock) {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
                editorEdit.putBoolean(Constants.KEY_FOUCE_DISABLE, true);
                editorEdit.apply();
                disableService(context);
            }
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "focusDisableService", th2, new Object[0]);
        }
    }

    public static void focusEnableService(Context context) {
        try {
            synchronized (mLock) {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
                editorEdit.putBoolean(Constants.KEY_FOUCE_DISABLE, false);
                editorEdit.apply();
                enableService(context);
            }
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "focusEnableService", th2, new Object[0]);
        }
    }

    public static String formatDay(long j11) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Long.valueOf(j11));
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "formatDay", th2, new Object[0]);
            return "";
        }
    }

    public static boolean getAgooServiceEnabled(Context context) {
        ComponentName componentName = new ComponentName(context, AdapterGlobalClientInfo.getAgooCustomServiceName(context.getPackageName()));
        PackageManager packageManager = context.getPackageManager();
        if (!componentName.getPackageName().equals("!")) {
            return packageManager.getServiceInfo(componentName, 128).enabled;
        }
        ALog.m46595e(TAG, "getAgooServiceEnabled,exception,comptName.getPackageName()=" + componentName.getPackageName(), new Object[0]);
        return false;
    }

    public static String getAppVersion(Context context) {
        try {
            return GlobalClientInfo.getInstance(context).getPackageInfo().versionName;
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public static String[] getAppkey(Context context) {
        String[] appkey;
        synchronized (mLock) {
            appkey = ACCSManager.getAppkey(context);
        }
        return appkey;
    }

    public static String getAppsign(Context context, String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            ALog.m46595e(TAG, "getAppsign appkey null", new Object[0]);
            return null;
        }
        try {
            if (isSecurityOff(str4)) {
                if (TextUtils.isEmpty(str2)) {
                    ALog.m46595e(TAG, "getAppsign secret null", new Object[0]);
                    return null;
                }
                return AbstractC21431d.m68802b(str2.getBytes(), (str + str3).getBytes());
            }
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
            if (securityGuardManager == null) {
                ALog.m46593d(TAG, "getAppsign SecurityGuardManager is null", new Object[0]);
                return null;
            }
            ALog.m46593d(TAG, "getAppsign SecurityGuardManager not null!", new Object[0]);
            ISecureSignatureComponent secureSignatureComp = securityGuardManager.getSecureSignatureComp();
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.appKey = str;
            securityGuardParamContext.paramMap.put("INPUT", str3 + str);
            securityGuardParamContext.requestType = 3;
            AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str4);
            return secureSignatureComp.signRequest(securityGuardParamContext, configByTag != null ? configByTag.getAuthCode() : null);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "getAppsign", th2, new Object[0]);
            return null;
        }
    }

    public static int getByteLen(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return str.getBytes(OConstant.UTF_8).length;
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    public static String getDeviceId(Context context) {
        return AdapterUtilityImpl.getDeviceId(context);
    }

    public static String getEmuiVersion() throws ClassNotFoundException {
        Class<?>[] clsArr = {String.class};
        Object[] objArr = {"ro.build.version.emui"};
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getDeclaredMethod("get", clsArr).invoke(cls, objArr);
            ALog.m46593d(TAG, "getEmuiVersion", IWaStat.KEY_VERIFY_RESULT, str);
            return !TextUtils.isEmpty(str) ? str : "";
        } catch (Exception e11) {
            ALog.m46594e(TAG, "getEmuiVersion", e11, new Object[0]);
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean getFocusDisableStatus(Context context) throws Throwable {
        boolean z11;
        if (context == null) {
            return false;
        }
        try {
            try {
                synchronized (mLock) {
                    try {
                        return context.getSharedPreferences(Constants.SP_FILE_NAME, 0).getBoolean(Constants.KEY_FOUCE_DISABLE, false);
                    } catch (Throwable th2) {
                        th = th2;
                        z11 = 0;
                        try {
                            throw th;
                        } catch (Exception e11) {
                            e = e11;
                            ALog.m46594e(TAG, "getFocusDisableStatus", e, new Object[0]);
                            return z11;
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                z11 = context;
            }
        } catch (Exception e12) {
            e = e12;
            z11 = 0;
        }
    }

    public static final Map<String, String> getHeader(Map<String, List<String>> map) {
        HashMap map2 = new HashMap();
        try {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    String strList2String = list2String(entry.getValue());
                    if (!TextUtils.isEmpty(strList2String)) {
                        if (!key.startsWith(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
                            key = key.toLowerCase(Locale.US);
                        }
                        map2.put(key, strList2String);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return map2;
    }

    public static String getImsi(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getNetworkType(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return "unknown";
        }
        if (activeNetworkInfo.getType() == 1) {
            return "wifi";
        }
        String subtypeName = activeNetworkInfo.getSubtypeName();
        return !TextUtils.isEmpty(subtypeName) ? subtypeName.replaceAll(" ", "") : "";
    }

    public static String getNetworkTypeExt(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e11) {
            ALog.m46594e(TAG, "getNetworkTypeExt", e11, new Object[0]);
            return null;
        }
        if (activeNetworkInfo == null) {
            return "unknown";
        }
        if (activeNetworkInfo.getType() == 1) {
            return "wifi";
        }
        switch (activeNetworkInfo.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return NET_TYPE_2G;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return NET_TYPE_3G;
            case 13:
                return NET_TYPE_4G;
            default:
                String subtypeName = activeNetworkInfo.getSubtypeName();
                if (TextUtils.isEmpty(subtypeName)) {
                    return "unknown";
                }
                if (!subtypeName.equalsIgnoreCase("td-scdma") && !subtypeName.equalsIgnoreCase("td_scdma")) {
                    if (!subtypeName.equalsIgnoreCase("tds_hsdpa")) {
                        return "unknown";
                    }
                }
                return NET_TYPE_3G;
        }
        ALog.m46594e(TAG, "getNetworkTypeExt", e11, new Object[0]);
        return null;
    }

    public static String getOperator(Context context) {
        String imsi = getImsi(context);
        return (imsi == null || imsi.length() <= 5) ? "null" : imsi.substring(0, 5);
    }

    public static String getProxy() {
        String str = getProxyIp() + StringUtils.PROCESS_POSTFIX_DELIMITER + getProxyPort();
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m46593d(TAG, "getProxy:" + str, new Object[0]);
        }
        return str;
    }

    public static String getProxyHost(Context context) {
        String string = context.getSharedPreferences(Constants.SP_FILE_NAME, 4).getString(Constants.KEY_PROXY_HOST, null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String proxyIp = getProxyIp();
        if (TextUtils.isEmpty(proxyIp)) {
            return null;
        }
        return proxyIp;
    }

    public static String getProxyIp() {
        return System.getProperty("http.proxyHost");
    }

    public static int getProxyPort(Context context) {
        int i11 = context.getSharedPreferences(Constants.SP_FILE_NAME, 4).getInt(Constants.KEY_PROXY_PORT, -1);
        if (i11 > 0) {
            return i11;
        }
        if (getProxyHost(context) == null) {
            return -1;
        }
        try {
            return getProxyPort();
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static long getServiceAliveTime(Context context) {
        SharedPreferences sharedPreferences;
        long j11;
        long j12 = 0;
        try {
            sharedPreferences = context.getSharedPreferences(Constants.SP_CHANNEL_FILE_NAME, 0);
            long j13 = sharedPreferences.getLong(Constants.SP_KEY_SERVICE_START, 0L);
            j11 = j13 > 0 ? sharedPreferences.getLong(Constants.SP_KEY_SERVICE_END, 0L) - j13 : 0L;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putLong(Constants.SP_KEY_SERVICE_START, 0L);
            editorEdit.putLong(Constants.SP_KEY_SERVICE_END, 0L);
            editorEdit.apply();
            return j11;
        } catch (Throwable th3) {
            th = th3;
            j12 = j11;
            ALog.m46594e(TAG, "getServiceAliveTime:", th, new Object[0]);
            return j12;
        }
    }

    public static boolean getServiceEnabled(Context context) {
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
            ALog.m46595e(TAG, getStackMsg(e11), new Object[0]);
        }
        return context.getPackageManager().getServiceInfo(new ComponentName(context, AdapterUtilityImpl.channelService), 128).enabled;
    }

    public static String getStackMsg(Throwable th2) {
        return AdapterUtilityImpl.getStackMsg(th2);
    }

    public static String getTnetLogFilePath(Context context, String str) {
        try {
            File externalFilesDir = context.getExternalFilesDir("tnetlogs");
            if (externalFilesDir == null || !externalFilesDir.exists() || !externalFilesDir.canWrite()) {
                externalFilesDir = context.getDir(TLogInitializer.DEFAULT_DIR, 0);
            }
            ALog.m46593d(TAG, "getTnetLogFilePath :" + externalFilesDir, new Object[0]);
            return externalFilesDir + "/" + str.toLowerCase();
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "getTnetLogFilePath", th2, new Object[0]);
            return null;
        }
    }

    public static long getUsableSpace() {
        return AdapterUtilityImpl.getUsableSpace();
    }

    public static String int2String(int i11) {
        try {
            return String.valueOf(i11);
        } catch (Exception e11) {
            ALog.m46594e(TAG, "int2String", e11, new Object[0]);
            return null;
        }
    }

    public static boolean isForeground(Context context) {
        long jCurrentTimeMillis;
        String packageName;
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
            packageName = GlobalClientInfo.getInstance(context).getActivityManager().getRunningTasks(1).get(0).topActivity.getPackageName();
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "isForeground error ", th2, new Object[0]);
        }
        if (!TextUtils.isEmpty(packageName) && packageName.equals(context.getPackageName())) {
            return true;
        }
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m46593d(TAG, "isForeground time " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        }
        return false;
    }

    public static boolean isMainProcess(Context context) {
        return AdapterUtilityImpl.isMainProcess(context);
    }

    public static boolean isNetworkConnected(Context context) {
        if (context == null) {
            return true;
        }
        try {
            NetworkInfo activeNetworkInfo = GlobalClientInfo.getInstance(context).getConnectivityManager().getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return true;
        }
    }

    public static String isNotificationEnabled(Context context) {
        return AdapterUtilityImpl.isNotificationEnabled(context);
    }

    private static boolean isSecurityOff(String str) {
        AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
        return (configByTag == null ? 0 : configByTag.getSecurity()) == 2;
    }

    public static boolean isServiceRunning(Context context, String str) {
        if (str != null && str.length() != 0) {
            for (ActivityManager.RunningServiceInfo runningServiceInfo : ((ActivityManager) context.getSystemService("activity")).getRunningServices(30)) {
                if (runningServiceInfo.service.getPackageName().equals(str) && runningServiceInfo.service.getClassName().equals(AdapterUtilityImpl.channelService)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void killService(Context context) {
        try {
            int iMyUid = Process.myUid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null) {
                return;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                if (runningAppProcessInfo.uid == iMyUid) {
                    if (!TextUtils.isEmpty(AdapterGlobalClientInfo.mChannelProcessName) && AdapterGlobalClientInfo.mChannelProcessName.equals(runningAppProcessInfo.processName)) {
                        ALog.m46595e(TAG, "killService", "processName", runningAppProcessInfo.processName);
                        Process.killProcess(runningAppProcessInfo.pid);
                        return;
                    } else if (runningAppProcessInfo.processName.endsWith(":channel")) {
                        ALog.m46595e(TAG, "killService", "processName", runningAppProcessInfo.processName);
                        Process.killProcess(runningAppProcessInfo.pid);
                        return;
                    }
                }
            }
            ALog.m46595e(TAG, "kill nothing", new Object[0]);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "killService", th2, new Object[0]);
        }
    }

    public static final String list2String(List<String> list) {
        StringBuffer stringBuffer = new StringBuffer();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            stringBuffer.append(list.get(i11));
            if (i11 < size - 1) {
                stringBuffer.append(",");
            }
        }
        return stringBuffer.toString();
    }

    public static boolean packageExist(Context context, String str) throws PackageManager.NameNotFoundException {
        try {
            context.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            ALog.m46595e(TAG, "package not exist", "pkg", str);
            return false;
        }
    }

    public static String restoreCookie(Context context) {
        try {
            return context.getSharedPreferences(Constants.SP_COOKIE_FILE_NAME, 4).getString(Constants.SP_KEY_COOKIE_SEC, null);
        } catch (Exception e11) {
            ALog.m46594e(TAG, "reStoreCookie fail", e11, new Object[0]);
            return null;
        }
    }

    public static void saveAppKey(Context context, String str, String str2) {
        try {
            synchronized (mLock) {
                try {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(Constants.SP_FILE_NAME, 0);
                    String string = sharedPreferences.getString("appkey", "");
                    if (!TextUtils.isEmpty(str) && !string.equals(str) && !string.contains(str)) {
                        if (!TextUtils.isEmpty(string)) {
                            str = string + "|" + str;
                        }
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString("appkey", str);
                        editorEdit.commit();
                    }
                } finally {
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private static void saveAppVersion(Context context) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
            editorEdit.putInt(Constants.KEY_APP_VERSION_CODE, GlobalClientInfo.getInstance(context).getPackageInfo().versionCode);
            editorEdit.putString(Constants.KEY_APP_VERSION_NAME, GlobalClientInfo.getInstance(context).getPackageInfo().versionName);
            editorEdit.apply();
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "saveAppVersion", th2, new Object[0]);
        }
    }

    public static void saveUtdid(String str, Context context) {
        try {
            synchronized (mLock) {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
                editorEdit.putString("utdid", getDeviceId(context));
                editorEdit.apply();
            }
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "saveUtdid", th2, new Object[0]);
        }
    }

    public static void setServiceTime(Context context, String str, long j11) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_CHANNEL_FILE_NAME, 0).edit();
            editorEdit.putLong(str, j11);
            editorEdit.apply();
            ALog.m46593d(TAG, "setServiceTime:" + j11, new Object[0]);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "setServiceTime:", th2, new Object[0]);
        }
    }

    public static byte[] staticBinarySafeDecryptNoB64(Context context, String str, String str2, byte[] bArr) {
        IStaticDataEncryptComponent staticDataEncryptComp;
        byte[] bArrStaticBinarySafeDecryptNoB64 = null;
        if (isSecurityOff(str)) {
            return null;
        }
        if (context == null || bArr == null) {
            ALog.m46595e(TAG, "staticBinarySafeDecryptNoB64 input null!", new Object[0]);
            return null;
        }
        try {
            AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
            String authCode = configByTag != null ? configByTag.getAuthCode() : null;
            ALog.m46596i(TAG, "staticBinarySafeDecryptNoB64", "appkey", str2, "authcode", authCode);
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
            if (securityGuardManager != null && (staticDataEncryptComp = securityGuardManager.getStaticDataEncryptComp()) != null) {
                bArrStaticBinarySafeDecryptNoB64 = staticDataEncryptComp.staticBinarySafeDecryptNoB64(16, SpdyProtocol.TNET_PUBKEY_SG_KEY, bArr, authCode);
            }
            if (bArrStaticBinarySafeDecryptNoB64 == null) {
                ALog.m46595e(TAG, "staticBinarySafeDecryptNoB64 null", new Object[0]);
            }
            return bArrStaticBinarySafeDecryptNoB64;
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "staticBinarySafeDecryptNoB64", th2, new Object[0]);
            return bArrStaticBinarySafeDecryptNoB64;
        }
    }

    public static void storeCookie(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            GlobalClientInfo.mCookieSec = str;
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_COOKIE_FILE_NAME, 0).edit();
            editorEdit.putString(Constants.SP_KEY_COOKIE_SEC, str);
            editorEdit.apply();
        } catch (Exception e11) {
            ALog.m46594e(TAG, "storeCookie fail", e11, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean utdidChanged(String str, Context context) {
        boolean z11;
        try {
            try {
                synchronized (mLock) {
                    try {
                        String deviceId = getDeviceId(context);
                        return !context.getSharedPreferences(str, 0).getString("utdid", deviceId).equals(deviceId);
                    } catch (Throwable th2) {
                        th = th2;
                        z11 = 0;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            th = th3;
                            ALog.m46594e(TAG, "saveUtdid", th, new Object[0]);
                            return z11;
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                z11 = str;
            }
        } catch (Throwable th5) {
            th = th5;
            z11 = 0;
        }
    }

    public static int getProxyPort() {
        try {
            return Integer.parseInt(System.getProperty("http.proxyPort"));
        } catch (NumberFormatException unused) {
            return -1;
        }
    }
}
