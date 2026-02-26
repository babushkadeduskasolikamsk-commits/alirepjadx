package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import android.text.TextUtils;
import com.p125uc.webview.export.cyclone.ErrorCode;
import com.p125uc.webview.export.cyclone.UCLogger;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.utility.C13256h;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;
import com.p125uc.webview.export.internal.utility.UCMPackageInfo;
import java.io.File;
import java.util.Locale;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.uc.webview.export.internal.setup.g */
/* loaded from: classes5.dex */
public final class C13208g {

    /* renamed from: a */
    private static final int f39319a = -1;

    /* renamed from: b */
    private static Boolean f39320b;

    /* renamed from: c */
    private static final Object f39321c = new Object();

    /* renamed from: a */
    public static final void m47097a(C13194bt c13194bt, ConcurrentHashMap<String, Object> concurrentHashMap, boolean z11, boolean z12, boolean z13) {
        Boolean boolValueOf;
        if (z11) {
            if (z13) {
                boolValueOf = null;
            } else {
                z13 = C13264p.m47393a((Boolean) concurrentHashMap.get(UCCore.OPTION_SKIP_OLD_KERNEL));
                boolValueOf = Boolean.valueOf(z13);
            }
            if (z13) {
                UCLogger.print(f39319a, "checkParamSkipOldKernel:true", new Throwable[0]);
                throw new UCSetupException(4006, String.format("UCM [%s] is excluded by param skip_old_extra_kernel value [%s].", c13194bt.dataDir, boolValueOf));
            }
        }
    }

    /* renamed from: b */
    public static final void m47101b(C13194bt c13194bt, Context context, ClassLoader classLoader, int i11) {
        C13233b.m47169a(31);
        String[][] strArrM47305e = C13256h.m47305e(classLoader);
        if (strArrM47305e == null) {
            throw new UCSetupException(3029, "getPkgAssets failed");
        }
        if (strArrM47305e.length == 0) {
            Log.m47241d("EnvUtils", "getPkgAssets empty");
            return;
        }
        String str = c13194bt.resDirPath;
        if (str == null) {
            return;
        }
        String absolutePath = new File(str, "").getAbsolutePath();
        File file = new File(absolutePath, C13194bt.RES_PAKS_DIR_NAME);
        if (file.exists()) {
            absolutePath = file.getAbsolutePath();
        }
        boolean z11 = (i11 & 64) != 0;
        for (String[] strArr : strArrM47305e) {
            String str2 = strArr[0];
            long jM47414d = C13264p.m47414d(strArr[1]);
            File file2 = new File(absolutePath, str2);
            if (file2.length() != jM47414d) {
                Log.m47241d("EnvUtils", "组件校验 Pak Size Failed [" + file2.getAbsolutePath() + "]");
                throw new UCSetupException(ErrorCode.PAK_FILE_LENGTH_MISMATCH, String.format(Locale.CHINA, "So file [%s] with length [%d] mismatch to predefined [%d].", file2, Long.valueOf(file2.length()), Long.valueOf(jM47414d)));
            }
            UCLogger.print(f39319a, String.format(Locale.CHINA, "Check file size ok [%s].", file2), new Throwable[0]);
        }
        if (z11) {
            C13209h.m47107b(context, absolutePath, strArrM47305e, Integer.valueOf(i11));
        }
        C13233b.m47169a(215);
    }

    /* renamed from: a */
    public static final void m47098a(ClassLoader classLoader, String str, String str2) {
        m47099a(str, C13256h.m47300a(classLoader));
        m47099a(str2, C13256h.m47302b(classLoader));
    }

    /* renamed from: a */
    private static final void m47099a(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                String[] strArrSplit = str.split(",");
                if (strArrSplit.length == 0) {
                    return;
                }
                for (String str3 : strArrSplit) {
                    String strTrim = str3.trim();
                    if (strTrim.length() != 0 && (str2.startsWith(strTrim) || str2.matches(strTrim))) {
                        throw new UCSetupException(4013, String.format("UCM version [%s] is excluded by rules [%s].", str2, str));
                    }
                }
            }
        } catch (Exception e11) {
            throw new UCSetupException(4012, e11);
        }
    }

    /* renamed from: a */
    public static final void m47096a(C13194bt c13194bt, Context context, ClassLoader classLoader, ConcurrentHashMap<String, Object> concurrentHashMap) {
        C13233b.m47169a(30);
        C13256h.m47301a((UCMPackageInfo) c13194bt, context, classLoader, concurrentHashMap);
        C13233b.m47169a(214);
    }

    /* renamed from: a */
    public static final void m47095a(C13194bt c13194bt, Context context, ClassLoader classLoader, int i11) {
        C13233b.m47169a(35);
        String[][] strArrM47304d = C13256h.m47304d(classLoader);
        if (strArrM47304d != null) {
            if (strArrM47304d.length == 0) {
                Log.m47241d("EnvUtils", "getNativeLibraries empty");
                return;
            }
            String str = c13194bt.soDirPath;
            if (str == null) {
                str = context.getApplicationInfo().nativeLibraryDir;
            }
            boolean z11 = (i11 & 16) != 0;
            for (String[] strArr : strArrM47304d) {
                String str2 = strArr[0];
                long jM47414d = C13264p.m47414d(strArr[1]);
                File file = new File(str, str2);
                if (file.length() == jM47414d) {
                    UCLogger.print(f39319a, String.format(Locale.CHINA, "Check file size ok [%s].", file), new Throwable[0]);
                } else {
                    Log.m47241d("EnvUtils", "组件校验 So Size Failed [" + file.getAbsolutePath() + "]");
                    throw new UCSetupException(1008, String.format(Locale.CHINA, "So file [%s] with length [%d] mismatch to predefined [%d].", file, Long.valueOf(file.length()), Long.valueOf(jM47414d)));
                }
            }
            if (z11) {
                C13209h.m47104a(context, c13194bt.soDirPath, strArrM47304d, Integer.valueOf(i11));
            }
            C13233b.m47169a(219);
            return;
        }
        throw new UCSetupException(3019, "getNativeLibraries failed");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m47100a(android.content.Context r3, com.p125uc.webview.export.internal.setup.C13194bt r4, p315j$.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r5) {
        /*
            java.lang.Object r0 = com.p125uc.webview.export.internal.setup.C13208g.f39321c
            monitor-enter(r0)
            java.lang.Boolean r1 = com.p125uc.webview.export.internal.setup.C13208g.f39320b     // Catch: java.lang.Throwable -> L24
            if (r1 != 0) goto L62
            java.lang.String r1 = r4.dataDir     // Catch: java.lang.Throwable -> L24
            boolean r1 = com.p125uc.webview.export.internal.utility.C13264p.m47395a(r1)     // Catch: java.lang.Throwable -> L24
            if (r1 != 0) goto L5b
            java.lang.String r1 = "ucmZipFile"
            java.lang.Object r1 = r5.get(r1)     // Catch: java.lang.Throwable -> L24
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L24
            boolean r2 = com.p125uc.webview.export.internal.utility.C13264p.m47395a(r1)     // Catch: java.lang.Throwable -> L24
            if (r2 != 0) goto L26
            java.lang.String r4 = r4.dataDir     // Catch: java.lang.Throwable -> L24
            boolean r3 = com.p125uc.webview.export.internal.utility.C13264p.m47412c(r3, r4, r1)     // Catch: java.lang.Throwable -> L24
            goto L5c
        L24:
            r3 = move-exception
            goto L6a
        L26:
            java.lang.String r1 = "ucmUpdUrl"
            java.lang.Object r5 = r5.get(r1)     // Catch: java.lang.Throwable -> L24
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L24
            boolean r1 = com.p125uc.webview.export.internal.utility.C13264p.m47395a(r5)     // Catch: java.lang.Throwable -> L24
            if (r1 != 0) goto L5b
            java.io.File r3 = com.p125uc.webview.export.internal.update.C13241b.m47228b(r3)     // Catch: java.lang.Throwable -> L24
            java.lang.String r1 = r4.dataDir     // Catch: java.lang.Throwable -> L24
            java.lang.String r2 = r3.getAbsolutePath()     // Catch: java.lang.Throwable -> L24
            boolean r1 = r1.startsWith(r2)     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L5b
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L24
            java.lang.String r5 = com.p125uc.webview.export.cyclone.UCCyclone.getSourceHash(r5)     // Catch: java.lang.Throwable -> L24
            r1.<init>(r3, r5)     // Catch: java.lang.Throwable -> L24
            java.lang.String r3 = r4.dataDir     // Catch: java.lang.Throwable -> L24
            java.lang.String r4 = r1.getAbsolutePath()     // Catch: java.lang.Throwable -> L24
            boolean r3 = r3.startsWith(r4)     // Catch: java.lang.Throwable -> L24
            if (r3 != 0) goto L5b
            r3 = 1
            goto L5c
        L5b:
            r3 = 0
        L5c:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L24
            com.p125uc.webview.export.internal.setup.C13208g.f39320b = r3     // Catch: java.lang.Throwable -> L24
        L62:
            java.lang.Boolean r3 = com.p125uc.webview.export.internal.setup.C13208g.f39320b     // Catch: java.lang.Throwable -> L24
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Throwable -> L24
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            return r3
        L6a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.setup.C13208g.m47100a(android.content.Context, com.uc.webview.export.internal.setup.bt, j$.util.concurrent.ConcurrentHashMap):boolean");
    }
}
