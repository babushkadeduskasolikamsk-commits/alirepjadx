package com.taobao.process.interaction.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.process.interaction.IpcChannelManager;
import com.taobao.process.interaction.api.PREnvironmentService;
import com.taobao.process.interaction.common.PRProxy;
import com.taobao.process.interaction.ipc.RemoteCallClient;
import com.taobao.process.interaction.utils.log.PLogger;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ProcessUtils {
    private static final String TAG = "ProcessUtils";
    private static Boolean isMainProcess;

    public static Context getContext() {
        return ((PREnvironmentService) PRProxy.get(PREnvironmentService.class)).getApplicationContext();
    }

    public static int getLpid() {
        return ((PREnvironmentService) PRProxy.get(PREnvironmentService.class)).getLpid();
    }

    public static int getParcelSizeInBytes(Parcelable parcelable) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeParcelable(parcelable, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall.length;
    }

    public static int getPid() {
        return Process.myPid();
    }

    public static String getProcessName() {
        return ((PREnvironmentService) PRProxy.get(PREnvironmentService.class)).getProcessName();
    }

    public static boolean isMainProcess() {
        if (isMainProcess == null) {
            Context context = getContext();
            if (context == null) {
                PLogger.m46643e(TAG, "Can't get context, forget to call init()?");
                return true;
            }
            String processName = getProcessName();
            if (!TextUtils.isEmpty(processName)) {
                isMainProcess = Boolean.valueOf(TextUtils.equals(processName, context.getPackageName()));
            }
        }
        return isMainProcess.booleanValue();
    }

    public static boolean isMainProcessAlive(Context context) {
        try {
            Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses().iterator();
            while (it.hasNext()) {
                if (it.next().processName.equals(context.getPackageName())) {
                    return true;
                }
            }
            return false;
        } catch (Exception e11) {
            Log.e(TAG, "isMainProcessAlive exception:", e11);
            return false;
        }
    }

    public static boolean isMainProcessBindSubProcess(int i11) {
        return isMainProcess() && IpcChannelManager.getInstance().getClientChannel((long) i11) != null;
    }

    public static boolean isSubProcessBind() {
        if (isMainProcess()) {
            return false;
        }
        return RemoteCallClient.isBind();
    }

    public static boolean isUiThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static void runWhenForeground(Application application, final Runnable runnable) {
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.taobao.process.interaction.utils.ProcessUtils.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                try {
                    runnable.run();
                } catch (Exception unused) {
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean isMainProcess(android.content.Context r7) {
        /*
            java.lang.String r0 = ""
            android.content.Context r1 = getContext()
            if (r1 == 0) goto Ld
            boolean r7 = isMainProcess()
            return r7
        Ld:
            r1 = 1
            java.lang.String r2 = "android.app.ActivityThread"
            java.lang.String r3 = "currentActivityThread"
            java.lang.Object r2 = com.taobao.process.interaction.utils.ReflectUtils.invokeMethod(r2, r3)     // Catch: java.lang.Throwable -> L1f
            java.lang.String r3 = "getProcessName"
            java.lang.Object r2 = com.taobao.process.interaction.utils.ReflectUtils.invokeMethod(r2, r3)     // Catch: java.lang.Throwable -> L1f
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L1f
            goto L26
        L1f:
            r2 = move-exception
            java.lang.String r3 = "getProcessName error!"
            android.util.Log.e(r0, r3, r2)     // Catch: java.lang.Exception -> L54
            r2 = r0
        L26:
            if (r2 != 0) goto L5b
            if (r7 != 0) goto L2b
            return r1
        L2b:
            int r3 = android.os.Process.myPid()     // Catch: java.lang.Exception -> L52
            java.lang.String r4 = "activity"
            java.lang.Object r4 = r7.getSystemService(r4)     // Catch: java.lang.Exception -> L52
            android.app.ActivityManager r4 = (android.app.ActivityManager) r4     // Catch: java.lang.Exception -> L52
            java.util.List r4 = r4.getRunningAppProcesses()     // Catch: java.lang.Exception -> L52
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Exception -> L52
        L3f:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Exception -> L52
            if (r5 == 0) goto L5b
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Exception -> L52
            android.app.ActivityManager$RunningAppProcessInfo r5 = (android.app.ActivityManager.RunningAppProcessInfo) r5     // Catch: java.lang.Exception -> L52
            int r6 = r5.pid     // Catch: java.lang.Exception -> L52
            if (r6 != r3) goto L3f
            java.lang.String r2 = r5.processName     // Catch: java.lang.Exception -> L52
            goto L3f
        L52:
            r3 = move-exception
            goto L56
        L54:
            r3 = move-exception
            r2 = r0
        L56:
            java.lang.String r4 = "getProcessName error"
            android.util.Log.e(r0, r4, r3)
        L5b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "Fallback isMainProcess "
            r0.append(r3)
            java.lang.Boolean r3 = com.taobao.process.interaction.utils.ProcessUtils.isMainProcess
            r0.append(r3)
            java.lang.String r3 = " processName: "
            r0.append(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "ProcessUtils"
            com.taobao.process.interaction.utils.log.PLogger.m46642d(r3, r0)
            if (r7 == 0) goto L8c
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L8c
            java.lang.String r7 = r7.getPackageName()
            boolean r7 = android.text.TextUtils.equals(r2, r7)
            return r7
        L8c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.process.interaction.utils.ProcessUtils.isMainProcess(android.content.Context):boolean");
    }
}
