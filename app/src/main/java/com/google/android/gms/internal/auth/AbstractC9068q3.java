package com.google.android.gms.internal.auth;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.KotlinVersion;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.auth.q3 */
/* loaded from: classes5.dex */
public abstract class AbstractC9068q3 {

    /* renamed from: a */
    public static final Unsafe f28706a;

    /* renamed from: b */
    public static final Class f28707b;

    /* renamed from: c */
    public static final boolean f28708c;

    /* renamed from: d */
    public static final AbstractC9063p3 f28709d;

    /* renamed from: e */
    public static final boolean f28710e;

    /* renamed from: f */
    public static final boolean f28711f;

    /* renamed from: g */
    public static final boolean f28712g;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    static {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.AbstractC9068q3.<clinit>():void");
    }

    /* renamed from: a */
    public static double m34494a(Object obj, long j11) {
        return f28709d.mo34460a(obj, j11);
    }

    /* renamed from: b */
    public static float m34495b(Object obj, long j11) {
        return f28709d.mo34461b(obj, j11);
    }

    /* renamed from: c */
    public static int m34496c(Object obj, long j11) {
        return f28709d.m34482i(obj, j11);
    }

    /* renamed from: d */
    public static long m34497d(Object obj, long j11) {
        return f28709d.m34483j(obj, j11);
    }

    /* renamed from: e */
    public static Object m34498e(Class cls) {
        try {
            return f28706a.allocateInstance(cls);
        } catch (InstantiationException e11) {
            throw new IllegalStateException(e11);
        }
    }

    /* renamed from: f */
    public static Object m34499f(Object obj, long j11) {
        return f28709d.m34485l(obj, j11);
    }

    /* renamed from: g */
    public static Unsafe m34500g() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C9048m3());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static /* bridge */ /* synthetic */ void m34501h(Throwable th2) {
        Logger.getLogger(AbstractC9068q3.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
    }

    /* renamed from: i */
    public static /* synthetic */ void m34502i(Object obj, long j11, boolean z11) {
        long j12 = (-4) & j11;
        AbstractC9063p3 abstractC9063p3 = f28709d;
        int iM34482i = abstractC9063p3.m34482i(obj, j12);
        int i11 = ((~((int) j11)) & 3) << 3;
        abstractC9063p3.m34486m(obj, j12, ((z11 ? 1 : 0) << i11) | ((~(KotlinVersion.MAX_COMPONENT_VALUE << i11)) & iM34482i));
    }

    /* renamed from: j */
    public static /* synthetic */ void m34503j(Object obj, long j11, boolean z11) {
        long j12 = (-4) & j11;
        AbstractC9063p3 abstractC9063p3 = f28709d;
        int i11 = (((int) j11) & 3) << 3;
        abstractC9063p3.m34486m(obj, j12, ((z11 ? 1 : 0) << i11) | ((~(KotlinVersion.MAX_COMPONENT_VALUE << i11)) & abstractC9063p3.m34482i(obj, j12)));
    }

    /* renamed from: k */
    public static void m34504k(Object obj, long j11, boolean z11) {
        f28709d.mo34462c(obj, j11, z11);
    }

    /* renamed from: l */
    public static void m34505l(Object obj, long j11, double d11) {
        f28709d.mo34463d(obj, j11, d11);
    }

    /* renamed from: m */
    public static void m34506m(Object obj, long j11, float f11) {
        f28709d.mo34464e(obj, j11, f11);
    }

    /* renamed from: n */
    public static void m34507n(Object obj, long j11, int i11) {
        f28709d.m34486m(obj, j11, i11);
    }

    /* renamed from: o */
    public static void m34508o(Object obj, long j11, long j12) {
        f28709d.m34487n(obj, j11, j12);
    }

    /* renamed from: p */
    public static void m34509p(Object obj, long j11, Object obj2) {
        f28709d.m34488o(obj, j11, obj2);
    }

    /* renamed from: q */
    public static /* bridge */ /* synthetic */ boolean m34510q(Object obj, long j11) {
        return ((byte) ((f28709d.m34482i(obj, (-4) & j11) >>> ((int) (((~j11) & 3) << 3))) & KotlinVersion.MAX_COMPONENT_VALUE)) != 0;
    }

    /* renamed from: r */
    public static /* bridge */ /* synthetic */ boolean m34511r(Object obj, long j11) {
        return ((byte) ((f28709d.m34482i(obj, (-4) & j11) >>> ((int) ((j11 & 3) << 3))) & KotlinVersion.MAX_COMPONENT_VALUE)) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s */
    public static boolean m34512s(Class cls) {
        int i11 = AbstractC9110z0.f28768a;
        try {
            Class cls2 = f28707b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: t */
    public static boolean m34513t(Object obj, long j11) {
        return f28709d.mo34465f(obj, j11);
    }

    /* renamed from: u */
    public static boolean m34514u() {
        return f28711f;
    }

    /* renamed from: v */
    public static boolean m34515v() {
        return f28710e;
    }

    /* renamed from: w */
    public static int m34516w(Class cls) {
        if (f28711f) {
            return f28709d.m34480g(cls);
        }
        return -1;
    }

    /* renamed from: x */
    public static int m34517x(Class cls) {
        if (f28711f) {
            return f28709d.m34481h(cls);
        }
        return -1;
    }

    /* renamed from: y */
    public static Field m34518y() {
        int i11 = AbstractC9110z0.f28768a;
        Field fieldM34519z = m34519z(Buffer.class, "effectiveDirectAddress");
        if (fieldM34519z != null) {
            return fieldM34519z;
        }
        Field fieldM34519z2 = m34519z(Buffer.class, "address");
        if (fieldM34519z2 == null || fieldM34519z2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM34519z2;
    }

    /* renamed from: z */
    public static Field m34519z(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
