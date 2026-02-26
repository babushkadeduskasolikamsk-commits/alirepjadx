package com.taobao.android.launcher.statistics.common.processes;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Process;
import com.taobao.android.launcher.statistics.common.processes.AndroidAppProcess;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class AndroidProcesses {
    private static final int AID_READPROC = 3009;
    public static final String TAG = "AndroidProcesses";
    private static boolean loggingEnabled;

    public AndroidProcesses() {
        throw new AssertionError("no instances");
    }

    public static List<AndroidAppProcess> getRunningAppProcesses() {
        ArrayList arrayList = new ArrayList();
        for (File file : new File("/proc").listFiles()) {
            if (file.isDirectory()) {
                try {
                    int i11 = Integer.parseInt(file.getName());
                    try {
                        arrayList.add(new AndroidAppProcess(i11));
                    } catch (IOException e11) {
                        log(e11, "Error reading from /proc/%d.", Integer.valueOf(i11));
                    }
                } catch (AndroidAppProcess.NotAndroidAppProcessException | NumberFormatException unused) {
                }
            }
        }
        return arrayList;
    }

    public static List<AndroidAppProcess> getRunningForegroundApps(Context context) throws NumberFormatException {
        int i11;
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = new File("/proc").listFiles();
        PackageManager packageManager = context.getPackageManager();
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                try {
                    int i12 = Integer.parseInt(file.getName());
                    try {
                        AndroidAppProcess androidAppProcess = new AndroidAppProcess(i12);
                        if (androidAppProcess.foreground && (((i11 = androidAppProcess.uid) < 1000 || i11 > 9999) && !androidAppProcess.name.contains(StringUtils.PROCESS_POSTFIX_DELIMITER) && packageManager.getLaunchIntentForPackage(androidAppProcess.getPackageName()) != null)) {
                            arrayList.add(androidAppProcess);
                        }
                    } catch (IOException e11) {
                        log(e11, "Error reading from /proc/%d.", Integer.valueOf(i12));
                    }
                } catch (AndroidAppProcess.NotAndroidAppProcessException | NumberFormatException unused) {
                }
            }
        }
        return arrayList;
    }

    public static List<AndroidProcess> getRunningProcesses() throws NumberFormatException {
        ArrayList arrayList = new ArrayList();
        for (File file : new File("/proc").listFiles()) {
            if (file.isDirectory()) {
                try {
                    int i11 = Integer.parseInt(file.getName());
                    try {
                        arrayList.add(new AndroidProcess(i11));
                    } catch (IOException e11) {
                        log(e11, "Error reading from /proc/%d.", Integer.valueOf(i11));
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return arrayList;
    }

    public static boolean isLoggingEnabled() {
        return loggingEnabled;
    }

    public static boolean isMyProcessInTheForeground() {
        try {
            return new AndroidAppProcess(Process.myPid()).foreground;
        } catch (Exception e11) {
            log(e11, "Error finding our own process", new Object[0]);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        if (r2[3].contains("hidepid=1") != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        if (r2[3].contains("hidepid=2") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        r3.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0069 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean isProcessInfoHidden() throws java.lang.Throwable {
        /*
            r0 = 0
            r1 = 1
            r2 = 0
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
            java.io.FileReader r4 = new java.io.FileReader     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
            java.lang.String r5 = "/proc/mounts"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
        Lf:
            java.lang.String r2 = r3.readLine()     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42
            if (r2 == 0) goto L4a
            java.lang.String r4 = "\\s+"
            java.lang.String[] r2 = r2.split(r4)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42
            int r4 = r2.length     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42
            r5 = 6
            if (r4 != r5) goto Lf
            r4 = r2[r1]     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42
            java.lang.String r5 = "/proc"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42
            if (r4 == 0) goto Lf
            r4 = 3
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42
            java.lang.String r6 = "hidepid=1"
            boolean r5 = r5.contains(r6)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42
            if (r5 != 0) goto L45
            r2 = r2[r4]     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42
            java.lang.String r4 = "hidepid=2"
            boolean r2 = r2.contains(r4)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42
            if (r2 == 0) goto L46
            goto L45
        L3f:
            r0 = move-exception
            r2 = r3
            goto L54
        L42:
            r2 = r3
            goto L5a
        L45:
            r0 = 1
        L46:
            r3.close()     // Catch: java.io.IOException -> L49
        L49:
            return r0
        L4a:
            r3.close()     // Catch: java.io.IOException -> L4e
            goto L5f
        L4e:
            goto L5f
        L50:
            r0 = move-exception
            goto L54
        L52:
            goto L5a
        L54:
            if (r2 == 0) goto L59
            r2.close()     // Catch: java.io.IOException -> L59
        L59:
            throw r0
        L5a:
            if (r2 == 0) goto L5f
            r2.close()     // Catch: java.io.IOException -> L4e
        L5f:
            java.lang.String r2 = "readproc"
            int r2 = android.os.Process.getUidForName(r2)
            r3 = 3009(0xbc1, float:4.217E-42)
            if (r2 != r3) goto L6a
            r0 = 1
        L6a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.android.launcher.statistics.common.processes.AndroidProcesses.isProcessInfoHidden():boolean");
    }

    public static void log(String str, Object... objArr) {
        if (!loggingEnabled || objArr.length == 0) {
            return;
        }
        String.format(str, objArr);
    }

    public static void setLoggingEnabled(boolean z11) {
        loggingEnabled = z11;
    }

    public static void log(Throwable th2, String str, Object... objArr) {
        if (!loggingEnabled || objArr.length == 0) {
            return;
        }
        String.format(str, objArr);
    }
}
