package com.p129ut.mini.crashhandler;

import android.content.Context;
import java.lang.Thread;

/* loaded from: classes.dex */
public class UTMiniCrashHandler implements Thread.UncaughtExceptionHandler {
    private static final String TAG = "UTCrashHandler";
    private static UTMiniCrashHandler s_instance = new UTMiniCrashHandler();
    private static volatile boolean mCrashing = false;
    private Thread.UncaughtExceptionHandler mDefaultHandler = null;
    private IUTCrashCaughtListner mListener = null;
    private Context mContext = null;
    private boolean mIsTurnOff = true;

    private UTMiniCrashHandler() {
    }

    private void _initialize() {
        if (this.mIsTurnOff) {
            this.mDefaultHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
            this.mIsTurnOff = false;
        }
    }

    public static UTMiniCrashHandler getInstance() {
        return s_instance;
    }

    public boolean isTurnOff() {
        return this.mIsTurnOff;
    }

    public void setCrashCaughtListener(IUTCrashCaughtListner iUTCrashCaughtListner) {
        this.mListener = iUTCrashCaughtListner;
    }

    public void turnOff() {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.mDefaultHandler;
        if (uncaughtExceptionHandler != null) {
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
            this.mDefaultHandler = null;
        }
        this.mIsTurnOff = true;
    }

    public void turnOn(Context context) {
        _initialize();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a2, code lost:
    
        if (r0 != null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a4, code lost:
    
        r0.uncaughtException(r12, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a8, code lost:
    
        android.os.Process.killProcess(android.os.Process.myPid());
        java.lang.System.exit(10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b8, code lost:
    
        if (r0 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bb, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0053 A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:3:0x0002, B:12:0x001a, B:14:0x001f, B:17:0x002d, B:19:0x0033, B:21:0x0037, B:23:0x003d, B:25:0x0043, B:33:0x0053, B:34:0x0058, B:36:0x008d, B:37:0x0095, B:30:0x004d, B:27:0x0047), top: B:53:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008d A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:3:0x0002, B:12:0x001a, B:14:0x001f, B:17:0x002d, B:19:0x0033, B:21:0x0037, B:23:0x003d, B:25:0x0043, B:33:0x0053, B:34:0x0058, B:36:0x008d, B:37:0x0095, B:30:0x004d, B:27:0x0047), top: B:53:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095 A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #0 {all -> 0x002a, blocks: (B:3:0x0002, B:12:0x001a, B:14:0x001f, B:17:0x002d, B:19:0x0033, B:21:0x0037, B:23:0x003d, B:25:0x0043, B:33:0x0053, B:34:0x0058, B:36:0x008d, B:37:0x0095, B:30:0x004d, B:27:0x0047), top: B:53:0x0002, inners: #2 }] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void uncaughtException(java.lang.Thread r12, java.lang.Throwable r13) {
        /*
            r11 = this;
            r1 = 10
            boolean r0 = com.p129ut.mini.crashhandler.UTMiniCrashHandler.mCrashing     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L19
            java.lang.Thread$UncaughtExceptionHandler r0 = r11.mDefaultHandler
            if (r0 == 0) goto Le
            r0.uncaughtException(r12, r13)
            return
        Le:
            int r12 = android.os.Process.myPid()
            android.os.Process.killProcess(r12)
            java.lang.System.exit(r1)
            return
        L19:
            r2 = 1
            com.p129ut.mini.crashhandler.UTMiniCrashHandler.mCrashing = r2     // Catch: java.lang.Throwable -> L2a
            r3 = 0
            if (r13 == 0) goto L2d
            java.lang.String r0 = "Caught Exception By UTCrashHandler.Please see log as follows!"
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L2a
            p326j9.AbstractC17461k.m57052i(r0, r4)     // Catch: java.lang.Throwable -> L2a
            r13.printStackTrace()     // Catch: java.lang.Throwable -> L2a
            goto L2d
        L2a:
            r0 = move-exception
            goto Lb3
        L2d:
            com.ut.mini.crashhandler.UTExceptionParser$UTExceptionItem r4 = com.p129ut.mini.crashhandler.UTExceptionParser.parse(r13)     // Catch: java.lang.Throwable -> L2a
            if (r4 == 0) goto La0
            java.lang.String r0 = r4.mCrashDetail     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto La0
            java.lang.String r0 = r4.getExpName()     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto La0
            java.lang.String r0 = r4.getMd5()     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto La0
            com.ut.mini.crashhandler.IUTCrashCaughtListner r0 = r11.mListener     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L50
            java.util.Map r0 = r0.onCrashCaught(r12, r13)     // Catch: java.lang.Throwable -> L4c
            goto L51
        L4c:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L2a
        L50:
            r0 = 0
        L51:
            if (r0 != 0) goto L58
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Throwable -> L2a
            r0.<init>()     // Catch: java.lang.Throwable -> L2a
        L58:
            r10 = r0
            java.lang.String r0 = "StackTrace"
            java.lang.String r5 = r4.getCrashDetail()     // Catch: java.lang.Throwable -> L2a
            r10.put(r0, r5)     // Catch: java.lang.Throwable -> L2a
            r5 = r4
            com.ut.mini.internal.UTOriginalCustomHitBuilder r4 = new com.ut.mini.internal.UTOriginalCustomHitBuilder     // Catch: java.lang.Throwable -> L2a
            r6 = r5
            java.lang.String r5 = "UT"
            java.lang.String r7 = r6.getMd5()     // Catch: java.lang.Throwable -> L2a
            java.lang.String r8 = r6.getExpName()     // Catch: java.lang.Throwable -> L2a
            r9 = 0
            r6 = 1
            r4.<init>(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r0 = "_priority"
            java.lang.String r5 = "5"
            r4.setProperty(r0, r5)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r0 = "_sls"
            java.lang.String r5 = "yes"
            r4.setProperty(r0, r5)     // Catch: java.lang.Throwable -> L2a
            com.ut.mini.UTAnalytics r0 = com.p129ut.mini.UTAnalytics.getInstance()     // Catch: java.lang.Throwable -> L2a
            com.ut.mini.UTTracker r0 = r0.getDefaultTracker()     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L95
            java.util.Map r2 = r4.build()     // Catch: java.lang.Throwable -> L2a
            r0.send(r2)     // Catch: java.lang.Throwable -> L2a
            goto La0
        L95:
            java.lang.String r0 = "Record crash stacktrace error"
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L2a
            java.lang.String r4 = "Fatal Error,must call setRequestAuthentication method first."
            r2[r3] = r4     // Catch: java.lang.Throwable -> L2a
            p326j9.AbstractC17461k.m57052i(r0, r2)     // Catch: java.lang.Throwable -> L2a
        La0:
            java.lang.Thread$UncaughtExceptionHandler r0 = r11.mDefaultHandler
            if (r0 == 0) goto La8
        La4:
            r0.uncaughtException(r12, r13)
            goto Lbb
        La8:
            int r12 = android.os.Process.myPid()
            android.os.Process.killProcess(r12)
            java.lang.System.exit(r1)
            goto Lbb
        Lb3:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> Lbc
            java.lang.Thread$UncaughtExceptionHandler r0 = r11.mDefaultHandler
            if (r0 == 0) goto La8
            goto La4
        Lbb:
            return
        Lbc:
            r0 = move-exception
            java.lang.Thread$UncaughtExceptionHandler r2 = r11.mDefaultHandler
            if (r2 == 0) goto Lc7
            java.lang.Thread$UncaughtExceptionHandler r1 = r11.mDefaultHandler
            r1.uncaughtException(r12, r13)
            goto Ld1
        Lc7:
            int r12 = android.os.Process.myPid()
            android.os.Process.killProcess(r12)
            java.lang.System.exit(r1)
        Ld1:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p129ut.mini.crashhandler.UTMiniCrashHandler.uncaughtException(java.lang.Thread, java.lang.Throwable):void");
    }
}
