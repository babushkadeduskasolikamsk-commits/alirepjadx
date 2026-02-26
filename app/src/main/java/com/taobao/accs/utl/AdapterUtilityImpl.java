package com.taobao.accs.utl;

import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.net.NetworkInfo;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import com.p118ta.utdid2.device.UTDevice;
import com.taobao.accs.IProcessName;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import java.io.File;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class AdapterUtilityImpl {
    public static String BACK_APP_KEY = "";
    private static final String TAG = "AdapterUtilityImpl";
    public static final String channelService = "com.taobao.accs.ChannelService";
    private static String currentProcess = "";
    public static String mAgooAppSecret = null;
    private static boolean mChecked = false;
    private static boolean mIsMainProc = true;
    private static String mainProcess = "";
    public static final String msgService = "com.taobao.accs.data.MsgDistributeService";

    public static final boolean checkIsWritable(String str, int i11) {
        if (str == null) {
            return false;
        }
        StatFs statFs = new StatFs(str);
        int blockSize = statFs.getBlockSize();
        long availableBlocks = statFs.getAvailableBlocks();
        statFs.getAvailableBlocks();
        statFs.getAvailableBlocks();
        return statFs.getAvailableBlocks() > 10 && availableBlocks * ((long) blockSize) > ((long) i11);
    }

    public static String getDeviceId(Context context) {
        return UTDevice.getUtdid(context);
    }

    public static String getProcessName(Context context, int i11) {
        IProcessName iProcessName = AdapterGlobalClientInfo.mProcessNameImpl;
        if (iProcessName != null) {
            return iProcessName.getCurrProcessName();
        }
        String str = "";
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : AdapterGlobalClientInfo.getInstance(context).getActivityManager().getRunningAppProcesses()) {
            try {
                if (runningAppProcessInfo.pid == i11) {
                    str = runningAppProcessInfo.processName;
                }
            } catch (Exception unused) {
            }
        }
        return str;
    }

    public static String getStackMsg(Throwable th2) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            StackTraceElement[] stackTrace = th2.getStackTrace();
            if (stackTrace != null && stackTrace.length > 0) {
                for (StackTraceElement stackTraceElement : stackTrace) {
                    stringBuffer.append(stackTraceElement.toString() + "\n");
                }
            }
        } catch (Exception unused) {
        }
        return stringBuffer.toString();
    }

    public static long getUsableSpace() {
        try {
            File dataDirectory = Environment.getDataDirectory();
            if (dataDirectory == null) {
                return -1L;
            }
            return dataDirectory.getUsableSpace();
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "getUsableSpace", th2, new Object[0]);
            return -1L;
        }
    }

    public static boolean isMainProcess(Context context) {
        String str;
        if (mChecked) {
            return mIsMainProc;
        }
        try {
            if (TextUtils.isEmpty(AdapterGlobalClientInfo.mMainProcessName)) {
                if (TextUtils.isEmpty(mainProcess)) {
                    mainProcess = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.processName;
                }
                str = mainProcess;
            } else {
                str = AdapterGlobalClientInfo.mMainProcessName;
            }
            if (TextUtils.isEmpty(currentProcess)) {
                currentProcess = getProcessName(context, Process.myPid());
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(currentProcess)) {
                mIsMainProc = str.equalsIgnoreCase(currentProcess);
                mChecked = true;
            }
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "isMainProcess", th2, new Object[0]);
        }
        return mIsMainProc;
    }

    public static boolean isNetworkConnected(Context context) {
        if (context == null) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = AdapterGlobalClientInfo.getInstance(context).getConnectivityManager().getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public static String isNotificationEnabled(Context context) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String packageName = context.getApplicationContext().getPackageName();
            int i11 = applicationInfo.uid;
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            boolean z11 = true;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(appOpsManager);
            num.intValue();
            if (((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i11), packageName)).intValue() != 0) {
                z11 = false;
            }
            return String.valueOf(z11);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "isNotificationEnabled", th2, new Object[0]);
            return "unknown";
        }
    }
}
