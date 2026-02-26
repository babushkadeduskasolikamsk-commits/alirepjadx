package com.p125uc.webview.export.internal.utility;

import com.p125uc.webview.export.Build;
import com.p125uc.webview.export.cyclone.Log;
import com.p125uc.webview.export.internal.p127uc.startup.C13232a;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.uc.webview.export.internal.utility.b */
/* loaded from: classes5.dex */
public final class C13250b {

    /* renamed from: a */
    private static final AtomicBoolean f39458a = new AtomicBoolean(false);

    /* renamed from: b */
    private static String f39459b = null;

    /* renamed from: c */
    private static String f39460c = null;

    /* renamed from: d */
    private static int f39461d = 0;

    /* renamed from: e */
    private static String f39462e = null;

    /* renamed from: f */
    private static String f39463f = null;

    /* renamed from: a */
    public static String m47271a() {
        m47274d();
        return f39462e;
    }

    /* renamed from: b */
    public static String m47272b() {
        m47274d();
        return f39463f;
    }

    /* renamed from: c */
    public static void m47273c() {
        m47274d();
        String str = f39459b;
        if (str != null) {
            Build.UCM_VERSION = str;
        }
        String str2 = f39460c;
        if (str2 != null) {
            Build.UCM_SUPPORT_SDK_MIN = str2;
        }
        int i11 = f39461d;
        if (i11 != 0) {
            Build.Version.API_LEVEL = i11;
        }
        String str3 = f39462e;
        if (str3 != null) {
            Build.CORE_VERSION = str3;
        }
        String str4 = f39463f;
        if (str4 != null) {
            Build.CORE_TIME = str4;
        }
        C13252d.m47278a("ucBuildVersion", String.format("ucbs %s.%s-impl %s.%s", Build.Version.NAME, Build.TIME, Build.UCM_VERSION, Build.CORE_TIME));
        Log.m46909d("BuildInfo", "updateUCMBuildInfo {\n   ucbs: " + Build.Version.NAME + "_" + Build.TIME + "\n   impl: " + Build.UCM_VERSION + "_" + Build.CORE_TIME + "\n   apiLevel: " + Build.Version.API_LEVEL + "\n   minSupport: " + Build.UCM_SUPPORT_SDK_MIN + "\n}");
    }

    /* renamed from: d */
    private static void m47274d() {
        Object[] objArr;
        AtomicBoolean atomicBoolean = f39458a;
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (atomicBoolean) {
            if (atomicBoolean.get()) {
                return;
            }
            try {
                objArr = (Object[]) C13232a.m47163a(9011, null);
            } catch (Throwable th2) {
                Log.m46916w("BuildInfo", "checkCoreVersions failed", th2);
            }
            if (objArr == null) {
                return;
            }
            f39459b = (String) objArr[0];
            f39460c = (String) objArr[1];
            f39461d = ((Integer) objArr[2]).intValue();
            f39462e = (String) objArr[3];
            f39463f = (String) objArr[4];
            atomicBoolean.set(true);
        }
    }
}
