package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Build;
import android.os.UserManager;

/* renamed from: com.google.android.gms.internal.measurement.e8 */
/* loaded from: classes5.dex */
public abstract class AbstractC9287e8 {

    /* renamed from: a */
    public static UserManager f29007a;

    /* renamed from: b */
    public static volatile boolean f29008b = !m34887a();

    /* renamed from: a */
    public static boolean m34887a() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* renamed from: b */
    public static boolean m34888b(Context context) {
        return m34887a() && !m34890d(context);
    }

    /* renamed from: c */
    public static boolean m34889c(Context context) {
        return !m34887a() || m34890d(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x003b, code lost:
    
        r5 = true;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m34890d(android.content.Context r7) {
        /*
            boolean r0 = com.google.android.gms.internal.measurement.AbstractC9287e8.f29008b
            r1 = 1
            if (r0 == 0) goto L6
            return r1
        L6:
            java.lang.Class<com.google.android.gms.internal.measurement.e8> r0 = com.google.android.gms.internal.measurement.AbstractC9287e8.class
            monitor-enter(r0)
            boolean r2 = com.google.android.gms.internal.measurement.AbstractC9287e8.f29008b     // Catch: java.lang.Throwable -> Lf
            if (r2 == 0) goto L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r1
        Lf:
            r7 = move-exception
            goto L4c
        L11:
            r2 = 1
        L12:
            r3 = 2
            r4 = 0
            r5 = 0
            if (r2 > r3) goto L42
            android.os.UserManager r3 = com.google.android.gms.internal.measurement.AbstractC9287e8.f29007a     // Catch: java.lang.Throwable -> Lf
            if (r3 != 0) goto L25
            java.lang.Class<android.os.UserManager> r3 = android.os.UserManager.class
            java.lang.Object r3 = r7.getSystemService(r3)     // Catch: java.lang.Throwable -> Lf
            android.os.UserManager r3 = (android.os.UserManager) r3     // Catch: java.lang.Throwable -> Lf
            com.google.android.gms.internal.measurement.AbstractC9287e8.f29007a = r3     // Catch: java.lang.Throwable -> Lf
        L25:
            android.os.UserManager r3 = com.google.android.gms.internal.measurement.AbstractC9287e8.f29007a     // Catch: java.lang.Throwable -> Lf
            if (r3 != 0) goto L2b
            r5 = 1
            goto L46
        L2b:
            boolean r6 = r3.isUserUnlocked()     // Catch: java.lang.Throwable -> Lf java.lang.NullPointerException -> L3d
            if (r6 != 0) goto L3b
            android.os.UserHandle r6 = android.os.Process.myUserHandle()     // Catch: java.lang.Throwable -> Lf java.lang.NullPointerException -> L3d
            boolean r7 = r3.isUserRunning(r6)     // Catch: java.lang.Throwable -> Lf java.lang.NullPointerException -> L3d
            if (r7 != 0) goto L42
        L3b:
            r5 = 1
            goto L42
        L3d:
            com.google.android.gms.internal.measurement.AbstractC9287e8.f29007a = r4     // Catch: java.lang.Throwable -> Lf
            int r2 = r2 + 1
            goto L12
        L42:
            if (r5 == 0) goto L46
            com.google.android.gms.internal.measurement.AbstractC9287e8.f29007a = r4     // Catch: java.lang.Throwable -> Lf
        L46:
            if (r5 == 0) goto L4a
            com.google.android.gms.internal.measurement.AbstractC9287e8.f29008b = r1     // Catch: java.lang.Throwable -> Lf
        L4a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r5
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC9287e8.m34890d(android.content.Context):boolean");
    }
}
