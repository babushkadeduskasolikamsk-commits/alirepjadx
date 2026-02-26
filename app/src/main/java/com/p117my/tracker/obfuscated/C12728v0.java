package com.p117my.tracker.obfuscated;

import android.util.Log;

/* renamed from: com.my.tracker.obfuscated.v0 */
/* loaded from: classes.dex */
public final class C12728v0 {

    /* renamed from: a */
    private static volatile boolean f38380a = false;

    /* renamed from: a */
    public static void m46439a(String str) {
    }

    /* renamed from: b */
    public static void m46443b(String str) {
        if (f38380a) {
            if (str == null) {
                str = "null";
            }
            Log.e("[myTracker]", str);
        }
    }

    /* renamed from: c */
    public static void m46445c(String str) {
    }

    /* renamed from: a */
    public static void m46440a(String str, Throwable th2) {
    }

    /* renamed from: b */
    public static void m46444b(String str, Throwable th2) {
        if (f38380a) {
            if (str == null) {
                str = "null";
            }
            Log.e("[myTracker]", str, th2);
        }
    }

    /* renamed from: a */
    public static void m46441a(boolean z11) {
        f38380a = z11;
    }

    /* renamed from: a */
    public static boolean m46442a() {
        return f38380a;
    }
}
