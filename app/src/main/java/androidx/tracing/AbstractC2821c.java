package androidx.tracing;

import android.os.Trace;

/* renamed from: androidx.tracing.c */
/* loaded from: classes3.dex */
public abstract class AbstractC2821c {
    /* renamed from: a */
    public static void m13268a(String str, int i11) {
        Trace.beginAsyncSection(str, i11);
    }

    /* renamed from: b */
    public static void m13269b(String str, int i11) {
        Trace.endAsyncSection(str, i11);
    }

    /* renamed from: c */
    public static boolean m13270c() {
        return Trace.isEnabled();
    }

    /* renamed from: d */
    public static void m13271d(String str, int i11) {
        Trace.setCounter(str, i11);
    }
}
