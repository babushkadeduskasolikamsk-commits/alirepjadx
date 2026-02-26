package com.taobao.tao.log;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.android.tlog.protocol.TLogSecret;
import java.util.Iterator;

/* loaded from: classes.dex */
public class TLogNative {
    public static final int AppednerModeAsync = 0;
    public static final int AppednerModeSync = 1;
    private static final int MAX_CACHE_CAPACITY = 100;
    private static LogWriteMonitor mLogWriteMonitor;
    private String TAG = "TLOG.TLogNative";
    private static final ConcurrentLRUCache<XLoggerInfo> sInitCache = new ConcurrentLRUCache<>(100);
    private static int pid = -1;
    private static volatile boolean sOpenSoSuccess = false;

    /* loaded from: classes5.dex */
    public interface LogWriteMonitor {
        void onLogWrite(int i11, String str, String str2, String str3, String str4, String str5, String str6);
    }

    public static class XLoggerInfo {
        public String clientID;
        public String filename;
        public String funcname;
        public int level;
        public int line;
        public String log;
        public long maintid;
        public String module;
        public long pid;
        public String serverID;
        public String tag;
        public long tid;
        public String type;
    }

    public static native void addModuleFilter(String str, int i11);

    public static native void appenderClose();

    public static native void appenderFlush(boolean z11);

    public static void appenderFlushData(boolean z11) {
        try {
            if (pid == Process.myPid()) {
                appenderFlush(z11);
            }
        } catch (Exception e11) {
            Log.e("TLogNative", "appenderFlushData failure", e11);
        } catch (UnsatisfiedLinkError e12) {
            Log.e("TLogNative", "appenderFlushData failure, unsatisfied link error", e12);
        }
    }

    public static void appenderOpen(int i11, String str, String str2, String str3, String str4, long j11) {
        try {
            System.loadLibrary("c++_shared");
            System.loadLibrary("tbmarsxlog");
            sOpenSoSuccess = appenderOpen(i11, 0, str, str2, str3, str4, j11);
            pid = Process.myPid();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static native boolean appenderOpen(int i11, int i12, String str, String str2, String str3, String str4, long j11);

    public static native void cleanModuleFilter();

    public static void dispatch(int i11, String str, String str2, String str3, String str4, String str5, String str6) {
        if (TLogInitializer.getInstance().getInitState() == 2) {
            ConcurrentLRUCache<XLoggerInfo> concurrentLRUCache = sInitCache;
            if (concurrentLRUCache.size() > 0) {
                Iterator<XLoggerInfo> it = concurrentLRUCache.iterator();
                concurrentLRUCache.clear();
                Log.e("tlog", "flush log in asyncInit Mode");
                while (it.hasNext()) {
                    XLoggerInfo next = it.next();
                    logWrite(next.level, safeString(next.module), safeString(next.tag), safeString(next.type), safeString(next.clientID), safeString(next.serverID), safeString(next.log));
                }
            }
            logWrite(i11, str, str2, str3, str4, str5, str6);
            return;
        }
        if (TLogInitializer.getInstance().isInitSync()) {
            Log.e("tlog", "tlog isn't init,please call init() ,or initSync(bool) method !");
            return;
        }
        XLoggerInfo xLoggerInfo = new XLoggerInfo();
        xLoggerInfo.level = i11;
        xLoggerInfo.module = str;
        xLoggerInfo.tag = str2;
        xLoggerInfo.type = str3;
        xLoggerInfo.clientID = str4;
        xLoggerInfo.serverID = str5;
        xLoggerInfo.log = str6;
        sInitCache.add(xLoggerInfo);
    }

    public static native int getLogLevel();

    public static String getRc4EncryptSecretyKeyValue() {
        try {
            return TLogSecret.getInstance().getRc4EncryptSecretValue(TLogInitializer.getInstance().getSecurityKey());
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static String getRsaPublicKeyMd5Value() {
        return TLogSecret.getInstance().getRsaMd5Value();
    }

    public static String getSecurityKey() {
        String securityKey = TLogInitializer.getInstance().getSecurityKey();
        if (TextUtils.isEmpty(securityKey)) {
            securityKey = "t_remote_debugger";
        }
        TLogInitializer.getInstance().isDebugable();
        return securityKey;
    }

    public static boolean isSoOpen() {
        return sOpenSoSuccess;
    }

    private static void logWrite(int i11, String str, String str2, String str3, String str4, String str5, String str6) {
        if (pid != Process.myPid()) {
            Log.e("tlog", "在fork的进程写tlog");
            return;
        }
        if (!sOpenSoSuccess) {
            Log.e("tlog", "sOpenSoSuccess:" + sOpenSoSuccess);
            return;
        }
        if (TextUtils.isEmpty(str) && str2.contains(".")) {
            str = str2.substring(0, str2.indexOf("."));
            str2 = str2.substring(str2.indexOf(".") + 1, str2.length());
        }
        if (TextUtils.isEmpty(str)) {
            str = "module";
        }
        String str7 = str;
        if (TextUtils.isEmpty(str2)) {
            str2 = "tag";
        }
        String str8 = str2;
        try {
            logWrite2(i11, str7, str8, str3, str4, str5, str6);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            LogWriteMonitor logWriteMonitor = mLogWriteMonitor;
            if (logWriteMonitor != null) {
                logWriteMonitor.onLogWrite(i11, str7, str8, str3, str4, str5, str6);
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    private static native void logWrite(XLoggerInfo xLoggerInfo, String str);

    private static native void logWrite2(int i11, String str, String str2, String str3, String str4, String str5, String str6);

    private static String safeString(String str) {
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public static native void setAppenderMode(int i11);

    public static native void setConsoleLogOpen(boolean z11);

    public static native void setLogLevel(int i11);

    private static void setLogWriteMonitor(LogWriteMonitor logWriteMonitor) {
        mLogWriteMonitor = logWriteMonitor;
    }
}
