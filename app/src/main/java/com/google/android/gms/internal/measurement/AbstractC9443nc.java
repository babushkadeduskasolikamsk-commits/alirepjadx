package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.KotlinVersion;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.measurement.nc */
/* loaded from: classes.dex */
public abstract class AbstractC9443nc {

    /* renamed from: a */
    public static final Unsafe f29200a;

    /* renamed from: b */
    public static final Class f29201b;

    /* renamed from: c */
    public static final boolean f29202c;

    /* renamed from: d */
    public static final AbstractC9426mc f29203d;

    /* renamed from: e */
    public static final boolean f29204e;

    /* renamed from: f */
    public static final boolean f29205f;

    /* renamed from: g */
    public static final long f29206g;

    /* renamed from: h */
    public static final boolean f29207h;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    static {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC9443nc.<clinit>():void");
    }

    /* renamed from: A */
    public static /* synthetic */ boolean m35232A(Object obj, long j11) {
        return ((byte) ((f29203d.f29183a.getInt(obj, (-4) & j11) >>> ((int) ((j11 & 3) << 3))) & KotlinVersion.MAX_COMPONENT_VALUE)) != 0;
    }

    /* renamed from: D */
    public static /* synthetic */ void m35235D(Throwable th2) {
        Logger.getLogger(AbstractC9443nc.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
    }

    /* renamed from: E */
    public static int m35236E(Class cls) {
        if (f29205f) {
            return f29203d.f29183a.arrayBaseOffset(cls);
        }
        return -1;
    }

    /* renamed from: a */
    public static int m35237a(Class cls) {
        if (f29205f) {
            return f29203d.f29183a.arrayIndexScale(cls);
        }
        return -1;
    }

    /* renamed from: b */
    public static Field m35238b() {
        int i11 = AbstractC9389k9.f29145a;
        Field fieldM35239c = m35239c(Buffer.class, "effectiveDirectAddress");
        if (fieldM35239c != null) {
            return fieldM35239c;
        }
        Field fieldM35239c2 = m35239c(Buffer.class, "address");
        if (fieldM35239c2 == null || fieldM35239c2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM35239c2;
    }

    /* renamed from: c */
    public static Field m35239c(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static void m35240d(Object obj, long j11, byte b11) {
        Unsafe unsafe = f29203d.f29183a;
        long j12 = (-4) & j11;
        int i11 = unsafe.getInt(obj, j12);
        int i12 = ((~((int) j11)) & 3) << 3;
        unsafe.putInt(obj, j12, ((255 & b11) << i12) | (i11 & (~(KotlinVersion.MAX_COMPONENT_VALUE << i12))));
    }

    /* renamed from: e */
    public static void m35241e(Object obj, long j11, byte b11) {
        Unsafe unsafe = f29203d.f29183a;
        long j12 = (-4) & j11;
        int i11 = (((int) j11) & 3) << 3;
        unsafe.putInt(obj, j12, ((255 & b11) << i11) | (unsafe.getInt(obj, j12) & (~(KotlinVersion.MAX_COMPONENT_VALUE << i11))));
    }

    /* renamed from: f */
    public static boolean m35242f() {
        return f29205f;
    }

    /* renamed from: g */
    public static boolean m35243g() {
        return f29204e;
    }

    /* renamed from: h */
    public static Object m35244h(Class cls) {
        try {
            return f29200a.allocateInstance(cls);
        } catch (InstantiationException e11) {
            throw new IllegalStateException(e11);
        }
    }

    /* renamed from: i */
    public static int m35245i(Object obj, long j11) {
        return f29203d.f29183a.getInt(obj, j11);
    }

    /* renamed from: j */
    public static void m35246j(Object obj, long j11, int i11) {
        f29203d.f29183a.putInt(obj, j11, i11);
    }

    /* renamed from: k */
    public static long m35247k(Object obj, long j11) {
        return f29203d.f29183a.getLong(obj, j11);
    }

    /* renamed from: l */
    public static void m35248l(Object obj, long j11, long j12) {
        f29203d.f29183a.putLong(obj, j11, j12);
    }

    /* renamed from: m */
    public static boolean m35249m(Object obj, long j11) {
        return f29203d.mo35117b(obj, j11);
    }

    /* renamed from: n */
    public static void m35250n(Object obj, long j11, boolean z11) {
        f29203d.mo35118c(obj, j11, z11);
    }

    /* renamed from: o */
    public static float m35251o(Object obj, long j11) {
        return f29203d.mo35119d(obj, j11);
    }

    /* renamed from: p */
    public static void m35252p(Object obj, long j11, float f11) {
        f29203d.mo35120e(obj, j11, f11);
    }

    /* renamed from: q */
    public static double m35253q(Object obj, long j11) {
        return f29203d.mo35121f(obj, j11);
    }

    /* renamed from: r */
    public static void m35254r(Object obj, long j11, double d11) {
        f29203d.mo35122g(obj, j11, d11);
    }

    /* renamed from: s */
    public static Object m35255s(Object obj, long j11) {
        return f29203d.f29183a.getObject(obj, j11);
    }

    /* renamed from: t */
    public static void m35256t(Object obj, long j11, Object obj2) {
        f29203d.f29183a.putObject(obj, j11, obj2);
    }

    /* renamed from: u */
    public static void m35257u(byte[] bArr, long j11, byte b11) {
        f29203d.mo35116a(bArr, f29206g + j11, b11);
    }

    /* renamed from: v */
    public static Unsafe m35258v() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C9375jc());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public static boolean m35259w(Class cls) {
        int i11 = AbstractC9389k9.f29145a;
        try {
            Class cls2 = f29201b;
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

    /* renamed from: z */
    public static /* synthetic */ boolean m35262z(Object obj, long j11) {
        return ((byte) ((f29203d.f29183a.getInt(obj, (-4) & j11) >>> ((int) (((~j11) & 3) << 3))) & KotlinVersion.MAX_COMPONENT_VALUE)) != 0;
    }
}
