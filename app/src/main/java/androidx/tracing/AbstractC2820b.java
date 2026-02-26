package androidx.tracing;

import android.os.Trace;

/* renamed from: androidx.tracing.b */
/* loaded from: classes.dex */
public abstract class AbstractC2820b {
    /* renamed from: a */
    public static void m13266a(String str) {
        Trace.beginSection(str);
    }

    /* renamed from: b */
    public static void m13267b() {
        Trace.endSection();
    }
}
