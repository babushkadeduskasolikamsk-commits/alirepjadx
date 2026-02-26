package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.KotlinVersion;
import sun.misc.Unsafe;

/* renamed from: com.google.crypto.tink.shaded.protobuf.g1 */
/* loaded from: classes.dex */
public abstract class AbstractC11878g1 {

    /* renamed from: a */
    public static final Unsafe f35891a = m42479H();

    /* renamed from: b */
    public static final Class f35892b = AbstractC11867d.m42366b();

    /* renamed from: c */
    public static final boolean f35893c = m42513q(Long.TYPE);

    /* renamed from: d */
    public static final boolean f35894d = m42513q(Integer.TYPE);

    /* renamed from: e */
    public static final e f35895e = m42477F();

    /* renamed from: f */
    public static final boolean f35896f = m42496Y();

    /* renamed from: g */
    public static final boolean f35897g = m42495X();

    /* renamed from: h */
    public static final long f35898h;

    /* renamed from: i */
    public static final long f35899i;

    /* renamed from: j */
    public static final long f35900j;

    /* renamed from: k */
    public static final long f35901k;

    /* renamed from: l */
    public static final long f35902l;

    /* renamed from: m */
    public static final long f35903m;

    /* renamed from: n */
    public static final long f35904n;

    /* renamed from: o */
    public static final long f35905o;

    /* renamed from: p */
    public static final long f35906p;

    /* renamed from: q */
    public static final long f35907q;

    /* renamed from: r */
    public static final long f35908r;

    /* renamed from: s */
    public static final long f35909s;

    /* renamed from: t */
    public static final long f35910t;

    /* renamed from: u */
    public static final long f35911u;

    /* renamed from: v */
    public static final int f35912v;

    /* renamed from: w */
    public static final boolean f35913w;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.g1$a */
    public class a implements PrivilegedExceptionAction {
        @Override // java.security.PrivilegedExceptionAction
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws IllegalAccessException, SecurityException, IllegalArgumentException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.g1$b */
    /* loaded from: classes5.dex */
    public static final class b extends e {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: c */
        public void mo42524c(long j11, byte[] bArr, long j12, long j13) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: d */
        public boolean mo42525d(Object obj, long j11) {
            return AbstractC11878g1.f35913w ? AbstractC11878g1.m42517u(obj, j11) : AbstractC11878g1.m42518v(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: e */
        public byte mo42526e(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: f */
        public byte mo42527f(Object obj, long j11) {
            return AbstractC11878g1.f35913w ? AbstractC11878g1.m42521y(obj, j11) : AbstractC11878g1.m42522z(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: g */
        public double mo42528g(Object obj, long j11) {
            return Double.longBitsToDouble(m42540k(obj, j11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: h */
        public float mo42529h(Object obj, long j11) {
            return Float.intBitsToFloat(m42539i(obj, j11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: j */
        public long mo42530j(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: n */
        public void mo42531n(Object obj, long j11, boolean z11) {
            if (AbstractC11878g1.f35913w) {
                AbstractC11878g1.m42485N(obj, j11, z11);
            } else {
                AbstractC11878g1.m42486O(obj, j11, z11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: o */
        public void mo42532o(Object obj, long j11, byte b11) {
            if (AbstractC11878g1.f35913w) {
                AbstractC11878g1.m42488Q(obj, j11, b11);
            } else {
                AbstractC11878g1.m42489R(obj, j11, b11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: p */
        public void mo42533p(Object obj, long j11, double d11) {
            m42544s(obj, j11, Double.doubleToLongBits(d11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: q */
        public void mo42534q(Object obj, long j11, float f11) {
            m42543r(obj, j11, Float.floatToIntBits(f11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: v */
        public boolean mo42535v() {
            return false;
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.g1$c */
    public static final class c extends e {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: c */
        public void mo42524c(long j11, byte[] bArr, long j12, long j13) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: d */
        public boolean mo42525d(Object obj, long j11) {
            return AbstractC11878g1.f35913w ? AbstractC11878g1.m42517u(obj, j11) : AbstractC11878g1.m42518v(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: e */
        public byte mo42526e(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: f */
        public byte mo42527f(Object obj, long j11) {
            return AbstractC11878g1.f35913w ? AbstractC11878g1.m42521y(obj, j11) : AbstractC11878g1.m42522z(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: g */
        public double mo42528g(Object obj, long j11) {
            return Double.longBitsToDouble(m42540k(obj, j11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: h */
        public float mo42529h(Object obj, long j11) {
            return Float.intBitsToFloat(m42539i(obj, j11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: j */
        public long mo42530j(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: n */
        public void mo42531n(Object obj, long j11, boolean z11) {
            if (AbstractC11878g1.f35913w) {
                AbstractC11878g1.m42485N(obj, j11, z11);
            } else {
                AbstractC11878g1.m42486O(obj, j11, z11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: o */
        public void mo42532o(Object obj, long j11, byte b11) {
            if (AbstractC11878g1.f35913w) {
                AbstractC11878g1.m42488Q(obj, j11, b11);
            } else {
                AbstractC11878g1.m42489R(obj, j11, b11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: p */
        public void mo42533p(Object obj, long j11, double d11) {
            m42544s(obj, j11, Double.doubleToLongBits(d11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: q */
        public void mo42534q(Object obj, long j11, float f11) {
            m42543r(obj, j11, Float.floatToIntBits(f11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: v */
        public boolean mo42535v() {
            return false;
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.g1$d */
    /* loaded from: classes5.dex */
    public static final class d extends e {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: c */
        public void mo42524c(long j11, byte[] bArr, long j12, long j13) {
            this.f35914a.copyMemory((Object) null, j11, bArr, AbstractC11878g1.f35898h + j12, j13);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: d */
        public boolean mo42525d(Object obj, long j11) {
            return this.f35914a.getBoolean(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: e */
        public byte mo42526e(long j11) {
            return this.f35914a.getByte(j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: f */
        public byte mo42527f(Object obj, long j11) {
            return this.f35914a.getByte(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: g */
        public double mo42528g(Object obj, long j11) {
            return this.f35914a.getDouble(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: h */
        public float mo42529h(Object obj, long j11) {
            return this.f35914a.getFloat(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: j */
        public long mo42530j(long j11) {
            return this.f35914a.getLong(j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: n */
        public void mo42531n(Object obj, long j11, boolean z11) {
            this.f35914a.putBoolean(obj, j11, z11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: o */
        public void mo42532o(Object obj, long j11, byte b11) {
            this.f35914a.putByte(obj, j11, b11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: p */
        public void mo42533p(Object obj, long j11, double d11) {
            this.f35914a.putDouble(obj, j11, d11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: q */
        public void mo42534q(Object obj, long j11, float f11) {
            this.f35914a.putFloat(obj, j11, f11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: u */
        public boolean mo42536u() {
            if (!super.mo42536u()) {
                return false;
            }
            try {
                Class<?> cls = this.f35914a.getClass();
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th2) {
                AbstractC11878g1.m42482K(th2);
                return false;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.e
        /* renamed from: v */
        public boolean mo42535v() {
            if (!super.mo42535v()) {
                return false;
            }
            try {
                Class<?> cls = this.f35914a.getClass();
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th2) {
                AbstractC11878g1.m42482K(th2);
                return false;
            }
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.g1$e */
    public static abstract class e {

        /* renamed from: a */
        public Unsafe f35914a;

        public e(Unsafe unsafe) {
            this.f35914a = unsafe;
        }

        /* renamed from: a */
        public final int m42537a(Class cls) {
            return this.f35914a.arrayBaseOffset(cls);
        }

        /* renamed from: b */
        public final int m42538b(Class cls) {
            return this.f35914a.arrayIndexScale(cls);
        }

        /* renamed from: c */
        public abstract void mo42524c(long j11, byte[] bArr, long j12, long j13);

        /* renamed from: d */
        public abstract boolean mo42525d(Object obj, long j11);

        /* renamed from: e */
        public abstract byte mo42526e(long j11);

        /* renamed from: f */
        public abstract byte mo42527f(Object obj, long j11);

        /* renamed from: g */
        public abstract double mo42528g(Object obj, long j11);

        /* renamed from: h */
        public abstract float mo42529h(Object obj, long j11);

        /* renamed from: i */
        public final int m42539i(Object obj, long j11) {
            return this.f35914a.getInt(obj, j11);
        }

        /* renamed from: j */
        public abstract long mo42530j(long j11);

        /* renamed from: k */
        public final long m42540k(Object obj, long j11) {
            return this.f35914a.getLong(obj, j11);
        }

        /* renamed from: l */
        public final Object m42541l(Object obj, long j11) {
            return this.f35914a.getObject(obj, j11);
        }

        /* renamed from: m */
        public final long m42542m(Field field) {
            return this.f35914a.objectFieldOffset(field);
        }

        /* renamed from: n */
        public abstract void mo42531n(Object obj, long j11, boolean z11);

        /* renamed from: o */
        public abstract void mo42532o(Object obj, long j11, byte b11);

        /* renamed from: p */
        public abstract void mo42533p(Object obj, long j11, double d11);

        /* renamed from: q */
        public abstract void mo42534q(Object obj, long j11, float f11);

        /* renamed from: r */
        public final void m42543r(Object obj, long j11, int i11) {
            this.f35914a.putInt(obj, j11, i11);
        }

        /* renamed from: s */
        public final void m42544s(Object obj, long j11, long j12) {
            this.f35914a.putLong(obj, j11, j12);
        }

        /* renamed from: t */
        public final void m42545t(Object obj, long j11, Object obj2) {
            this.f35914a.putObject(obj, j11, obj2);
        }

        /* renamed from: u */
        public boolean mo42536u() {
            Unsafe unsafe = this.f35914a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th2) {
                AbstractC11878g1.m42482K(th2);
                return false;
            }
        }

        /* renamed from: v */
        public boolean mo42535v() {
            Unsafe unsafe = this.f35914a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return AbstractC11878g1.m42511o() != null;
            } catch (Throwable th2) {
                AbstractC11878g1.m42482K(th2);
                return false;
            }
        }
    }

    static {
        long jM42509m = m42509m(byte[].class);
        f35898h = jM42509m;
        f35899i = m42509m(boolean[].class);
        f35900j = m42510n(boolean[].class);
        f35901k = m42509m(int[].class);
        f35902l = m42510n(int[].class);
        f35903m = m42509m(long[].class);
        f35904n = m42510n(long[].class);
        f35905o = m42509m(float[].class);
        f35906p = m42510n(float[].class);
        f35907q = m42509m(double[].class);
        f35908r = m42510n(double[].class);
        f35909s = m42509m(Object[].class);
        f35910t = m42510n(Object[].class);
        f35911u = m42515s(m42511o());
        f35912v = (int) (jM42509m & 7);
        f35913w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* renamed from: A */
    public static double m42472A(Object obj, long j11) {
        return f35895e.mo42528g(obj, j11);
    }

    /* renamed from: B */
    public static float m42473B(Object obj, long j11) {
        return f35895e.mo42529h(obj, j11);
    }

    /* renamed from: C */
    public static int m42474C(Object obj, long j11) {
        return f35895e.m42539i(obj, j11);
    }

    /* renamed from: D */
    public static long m42475D(long j11) {
        return f35895e.mo42530j(j11);
    }

    /* renamed from: E */
    public static long m42476E(Object obj, long j11) {
        return f35895e.m42540k(obj, j11);
    }

    /* renamed from: F */
    public static e m42477F() {
        Unsafe unsafe = f35891a;
        if (unsafe == null) {
            return null;
        }
        if (!AbstractC11867d.m42367c()) {
            return new d(unsafe);
        }
        if (f35893c) {
            return new c(unsafe);
        }
        if (f35894d) {
            return new b(unsafe);
        }
        return null;
    }

    /* renamed from: G */
    public static Object m42478G(Object obj, long j11) {
        return f35895e.m42541l(obj, j11);
    }

    /* renamed from: H */
    public static Unsafe m42479H() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: I */
    public static boolean m42480I() {
        return f35897g;
    }

    /* renamed from: J */
    public static boolean m42481J() {
        return f35896f;
    }

    /* renamed from: K */
    public static void m42482K(Throwable th2) {
        Logger.getLogger(AbstractC11878g1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    /* renamed from: L */
    public static long m42483L(Field field) {
        return f35895e.m42542m(field);
    }

    /* renamed from: M */
    public static void m42484M(Object obj, long j11, boolean z11) {
        f35895e.mo42531n(obj, j11, z11);
    }

    /* renamed from: N */
    public static void m42485N(Object obj, long j11, boolean z11) {
        m42488Q(obj, j11, z11 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: O */
    public static void m42486O(Object obj, long j11, boolean z11) {
        m42489R(obj, j11, z11 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: P */
    public static void m42487P(byte[] bArr, long j11, byte b11) {
        f35895e.mo42532o(bArr, f35898h + j11, b11);
    }

    /* renamed from: Q */
    public static void m42488Q(Object obj, long j11, byte b11) {
        long j12 = (-4) & j11;
        int iM42474C = m42474C(obj, j12);
        int i11 = ((~((int) j11)) & 3) << 3;
        m42492U(obj, j12, ((255 & b11) << i11) | (iM42474C & (~(KotlinVersion.MAX_COMPONENT_VALUE << i11))));
    }

    /* renamed from: R */
    public static void m42489R(Object obj, long j11, byte b11) {
        long j12 = (-4) & j11;
        int i11 = (((int) j11) & 3) << 3;
        m42492U(obj, j12, ((255 & b11) << i11) | (m42474C(obj, j12) & (~(KotlinVersion.MAX_COMPONENT_VALUE << i11))));
    }

    /* renamed from: S */
    public static void m42490S(Object obj, long j11, double d11) {
        f35895e.mo42533p(obj, j11, d11);
    }

    /* renamed from: T */
    public static void m42491T(Object obj, long j11, float f11) {
        f35895e.mo42534q(obj, j11, f11);
    }

    /* renamed from: U */
    public static void m42492U(Object obj, long j11, int i11) {
        f35895e.m42543r(obj, j11, i11);
    }

    /* renamed from: V */
    public static void m42493V(Object obj, long j11, long j12) {
        f35895e.m42544s(obj, j11, j12);
    }

    /* renamed from: W */
    public static void m42494W(Object obj, long j11, Object obj2) {
        f35895e.m42545t(obj, j11, obj2);
    }

    /* renamed from: X */
    public static boolean m42495X() {
        e eVar = f35895e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo42536u();
    }

    /* renamed from: Y */
    public static boolean m42496Y() {
        e eVar = f35895e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo42535v();
    }

    /* renamed from: k */
    public static long m42507k(ByteBuffer byteBuffer) {
        return f35895e.m42540k(byteBuffer, f35911u);
    }

    /* renamed from: l */
    public static Object m42508l(Class cls) {
        try {
            return f35891a.allocateInstance(cls);
        } catch (InstantiationException e11) {
            throw new IllegalStateException(e11);
        }
    }

    /* renamed from: m */
    public static int m42509m(Class cls) {
        if (f35897g) {
            return f35895e.m42537a(cls);
        }
        return -1;
    }

    /* renamed from: n */
    public static int m42510n(Class cls) {
        if (f35897g) {
            return f35895e.m42538b(cls);
        }
        return -1;
    }

    /* renamed from: o */
    public static Field m42511o() {
        Field fieldM42514r;
        if (AbstractC11867d.m42367c() && (fieldM42514r = m42514r(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldM42514r;
        }
        Field fieldM42514r2 = m42514r(Buffer.class, "address");
        if (fieldM42514r2 == null || fieldM42514r2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM42514r2;
    }

    /* renamed from: p */
    public static void m42512p(long j11, byte[] bArr, long j12, long j13) {
        f35895e.mo42524c(j11, bArr, j12, j13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public static boolean m42513q(Class cls) {
        if (!AbstractC11867d.m42367c()) {
            return false;
        }
        try {
            Class cls2 = f35892b;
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

    /* renamed from: r */
    public static Field m42514r(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: s */
    public static long m42515s(Field field) {
        e eVar;
        if (field == null || (eVar = f35895e) == null) {
            return -1L;
        }
        return eVar.m42542m(field);
    }

    /* renamed from: t */
    public static boolean m42516t(Object obj, long j11) {
        return f35895e.mo42525d(obj, j11);
    }

    /* renamed from: u */
    public static boolean m42517u(Object obj, long j11) {
        return m42521y(obj, j11) != 0;
    }

    /* renamed from: v */
    public static boolean m42518v(Object obj, long j11) {
        return m42522z(obj, j11) != 0;
    }

    /* renamed from: w */
    public static byte m42519w(long j11) {
        return f35895e.mo42526e(j11);
    }

    /* renamed from: x */
    public static byte m42520x(byte[] bArr, long j11) {
        return f35895e.mo42527f(bArr, f35898h + j11);
    }

    /* renamed from: y */
    public static byte m42521y(Object obj, long j11) {
        return (byte) ((m42474C(obj, (-4) & j11) >>> ((int) (((~j11) & 3) << 3))) & KotlinVersion.MAX_COMPONENT_VALUE);
    }

    /* renamed from: z */
    public static byte m42522z(Object obj, long j11) {
        return (byte) ((m42474C(obj, (-4) & j11) >>> ((int) ((j11 & 3) << 3))) & KotlinVersion.MAX_COMPONENT_VALUE);
    }
}
