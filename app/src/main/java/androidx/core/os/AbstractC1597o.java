package androidx.core.os;

import android.os.Build;
import android.os.Trace;
import java.lang.reflect.Method;

/* renamed from: androidx.core.os.o */
/* loaded from: classes.dex */
public abstract class AbstractC1597o {

    /* renamed from: a */
    public static long f6235a;

    /* renamed from: b */
    public static Method f6236b;

    /* renamed from: c */
    public static Method f6237c;

    /* renamed from: d */
    public static Method f6238d;

    /* renamed from: e */
    public static Method f6239e;

    /* renamed from: androidx.core.os.o$a */
    public static class a {
        /* renamed from: a */
        public static void m7100a(String str) {
            Trace.beginSection(str);
        }

        /* renamed from: b */
        public static void m7101b() {
            Trace.endSection();
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f6235a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f6236b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f6237c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f6238d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f6239e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m7098a(String str) {
        a.m7100a(str);
    }

    /* renamed from: b */
    public static void m7099b() {
        a.m7101b();
    }
}
