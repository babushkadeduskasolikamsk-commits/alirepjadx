package org.android.agoo.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class Config {
    public static final String AGOO_CLEAR_TIME = "agoo_clear_time";
    public static final String AGOO_ENABLE_DAEMONSERVER = "agoo_enable_daemonserver";
    public static final String AGOO_UNREPORT_TIMES = "agoo_UnReport_times";
    private static String DEVICETOKEN = null;
    public static final String KEY_DEVICE_TOKEN = "deviceId";
    public static final String PREFERENCES = "Agoo_AppStore";
    public static final String PROPERTY_AGOO_SERVICE_MODE = "agoo_service_mode";
    public static final String PROPERTY_APP_KEY = "agoo_app_key";
    public static final String PROPERTY_APP_VERSION = "app_version";
    public static final String PROPERTY_DEVICE_TOKEN = "app_device_token";
    public static final String PROPERTY_PUSH_USER_TOKEN = "app_push_user_token";
    public static final String PROPERTY_TT_ID = "app_tt_id";
    public static final String TAG = "Config";
    public static String mAccsConfigTag;
    private static String mAgooAppkey;

    public static void clear(Context context) {
        try {
            SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
            editorEdit.putInt(PROPERTY_APP_VERSION, Integer.MIN_VALUE);
            editorEdit.remove(PROPERTY_DEVICE_TOKEN);
            editorEdit.remove(PROPERTY_APP_KEY);
            editorEdit.remove(PROPERTY_TT_ID);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static void clearReportTimes(Context context) {
        try {
            SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
            editorEdit.putInt(AGOO_UNREPORT_TIMES, 0);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static String getAccsConfigTag(Context context) {
        return TextUtils.isEmpty(mAccsConfigTag) ? ACCSManager.getDefaultConfig(context) : mAccsConfigTag;
    }

    public static String getAgooAppKey(Context context) {
        String string = mAgooAppkey;
        try {
            string = getAgooPreferences(context).getString(PROPERTY_APP_KEY, mAgooAppkey);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "getAgooAppKey", th2, new Object[0]);
        }
        if (TextUtils.isEmpty(string)) {
            ALog.m46595e(TAG, "getAgooAppKey null!!", new Object[0]);
        }
        ALog.m46593d(TAG, "getAgooAppKey", "appkey", string);
        return string;
    }

    private static SharedPreferences getAgooPreferences(Context context) {
        return context.getSharedPreferences(PREFERENCES, 4);
    }

    public static String getDeviceToken(Context context) {
        String string = DEVICETOKEN;
        try {
            string = getAgooPreferences(context).getString("deviceId", DEVICETOKEN);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "getDeviceToken", th2, new Object[0]);
        }
        ALog.m46596i(TAG, "getDeviceToken", "token", string);
        return string;
    }

    public static String getPushAliasToken(Context context) {
        try {
            return getAgooPreferences(context).getString(PROPERTY_PUSH_USER_TOKEN, "");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int getReportCacheMsg(Context context) {
        try {
            return getAgooPreferences(context).getInt(AGOO_UNREPORT_TIMES, 0);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static boolean isClearTime(Context context, long j11) {
        long j12;
        try {
            long j13 = getAgooPreferences(context).getLong(AGOO_CLEAR_TIME, 0L);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("now=");
            sb2.append(j11);
            sb2.append(",now - lastTime=");
            j12 = j11 - j13;
            sb2.append(j12);
            sb2.append(",istrue=");
            sb2.append(j12 > 86400000);
            ALog.m46593d("isClearTime", sb2.toString(), new Object[0]);
        } catch (Throwable unused) {
        }
        return j11 != 0 && j12 > 86400000;
    }

    public static boolean isEnableDaemonServer(Context context) {
        try {
            return getAgooPreferences(context).getBoolean(AGOO_ENABLE_DAEMONSERVER, true);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isReportCacheMsg(Context context) {
        return getAgooPreferences(context).getInt(AGOO_UNREPORT_TIMES, 0) > 0;
    }

    public static void setAgooAppKey(Context context, String str) {
        try {
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "setAgooAppKey", th2, new Object[0]);
        }
        if (TextUtils.isEmpty(str)) {
            ALog.m46595e(TAG, "setAgooAppKey appkey null", new Object[0]);
            return;
        }
        mAgooAppkey = str;
        SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
        editorEdit.putString(PROPERTY_APP_KEY, str);
        editorEdit.apply();
        ALog.m46593d(TAG, "setAgooAppKey", "appkey", str);
    }

    public static void setClearTimes(Context context, long j11) {
        try {
            SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
            editorEdit.putLong(AGOO_CLEAR_TIME, j11);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static void setDaemonServerFlag(Context context, boolean z11) {
        try {
            SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
            editorEdit.putBoolean(AGOO_ENABLE_DAEMONSERVER, z11);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static void setDeviceToken(Context context, String str) {
        ALog.m46596i(TAG, "setDeviceToken", "token", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        DEVICETOKEN = str;
        try {
            SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
            editorEdit.putString("deviceId", str);
            editorEdit.apply();
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "setDeviceToken", th2, new Object[0]);
        }
    }

    public static void setPushAliasToken(Context context, String str) {
        try {
            SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
            if (!TextUtils.isEmpty(str)) {
                editorEdit.putString(PROPERTY_PUSH_USER_TOKEN, str);
            }
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static void setReportTimes(Context context, int i11) {
        try {
            SharedPreferences agooPreferences = getAgooPreferences(context);
            SharedPreferences.Editor editorEdit = agooPreferences.edit();
            editorEdit.putInt(AGOO_UNREPORT_TIMES, agooPreferences.getInt(AGOO_UNREPORT_TIMES, 0) + i11);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }
}
