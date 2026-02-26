package com.google.protobuf;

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

/* renamed from: com.google.protobuf.i1 */
/* loaded from: classes.dex */
public abstract class AbstractC12554i1 {

    /* renamed from: a */
    public static final Unsafe f37641a = m45495H();

    /* renamed from: b */
    public static final Class f37642b = AbstractC12537d.m45306b();

    /* renamed from: c */
    public static final boolean f37643c = m45529q(Long.TYPE);

    /* renamed from: d */
    public static final boolean f37644d = m45529q(Integer.TYPE);

    /* renamed from: e */
    public static final e f37645e = m45493F();

    /* renamed from: f */
    public static final boolean f37646f = m45512Y();

    /* renamed from: g */
    public static final boolean f37647g = m45511X();

    /* renamed from: h */
    public static final long f37648h;

    /* renamed from: i */
    public static final long f37649i;

    /* renamed from: j */
    public static final long f37650j;

    /* renamed from: k */
    public static final long f37651k;

    /* renamed from: l */
    public static final long f37652l;

    /* renamed from: m */
    public static final long f37653m;

    /* renamed from: n */
    public static final long f37654n;

    /* renamed from: o */
    public static final long f37655o;

    /* renamed from: p */
    public static final long f37656p;

    /* renamed from: q */
    public static final long f37657q;

    /* renamed from: r */
    public static final long f37658r;

    /* renamed from: s */
    public static final long f37659s;

    /* renamed from: t */
    public static final long f37660t;

    /* renamed from: u */
    public static final long f37661u;

    /* renamed from: v */
    public static final int f37662v;

    /* renamed from: w */
    public static final boolean f37663w;

    /* renamed from: com.google.protobuf.i1$a */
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

    /* renamed from: com.google.protobuf.i1$b */
    /* loaded from: classes5.dex */
    public static final class b extends e {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: c */
        public void mo45540c(long j11, byte[] bArr, long j12, long j13) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: d */
        public boolean mo45541d(Object obj, long j11) {
            return AbstractC12554i1.f37663w ? AbstractC12554i1.m45533u(obj, j11) : AbstractC12554i1.m45534v(obj, j11);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: e */
        public byte mo45542e(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: f */
        public byte mo45543f(Object obj, long j11) {
            return AbstractC12554i1.f37663w ? AbstractC12554i1.m45537y(obj, j11) : AbstractC12554i1.m45538z(obj, j11);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: g */
        public double mo45544g(Object obj, long j11) {
            return Double.longBitsToDouble(m45556k(obj, j11));
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: h */
        public float mo45545h(Object obj, long j11) {
            return Float.intBitsToFloat(m45555i(obj, j11));
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: j */
        public long mo45546j(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: n */
        public void mo45547n(Object obj, long j11, boolean z11) {
            if (AbstractC12554i1.f37663w) {
                AbstractC12554i1.m45501N(obj, j11, z11);
            } else {
                AbstractC12554i1.m45502O(obj, j11, z11);
            }
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: o */
        public void mo45548o(Object obj, long j11, byte b11) {
            if (AbstractC12554i1.f37663w) {
                AbstractC12554i1.m45504Q(obj, j11, b11);
            } else {
                AbstractC12554i1.m45505R(obj, j11, b11);
            }
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: p */
        public void mo45549p(Object obj, long j11, double d11) {
            m45560s(obj, j11, Double.doubleToLongBits(d11));
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: q */
        public void mo45550q(Object obj, long j11, float f11) {
            m45559r(obj, j11, Float.floatToIntBits(f11));
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: v */
        public boolean mo45551v() {
            return false;
        }
    }

    /* renamed from: com.google.protobuf.i1$c */
    public static final class c extends e {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: c */
        public void mo45540c(long j11, byte[] bArr, long j12, long j13) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: d */
        public boolean mo45541d(Object obj, long j11) {
            return AbstractC12554i1.f37663w ? AbstractC12554i1.m45533u(obj, j11) : AbstractC12554i1.m45534v(obj, j11);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: e */
        public byte mo45542e(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: f */
        public byte mo45543f(Object obj, long j11) {
            return AbstractC12554i1.f37663w ? AbstractC12554i1.m45537y(obj, j11) : AbstractC12554i1.m45538z(obj, j11);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: g */
        public double mo45544g(Object obj, long j11) {
            return Double.longBitsToDouble(m45556k(obj, j11));
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: h */
        public float mo45545h(Object obj, long j11) {
            return Float.intBitsToFloat(m45555i(obj, j11));
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: j */
        public long mo45546j(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: n */
        public void mo45547n(Object obj, long j11, boolean z11) {
            if (AbstractC12554i1.f37663w) {
                AbstractC12554i1.m45501N(obj, j11, z11);
            } else {
                AbstractC12554i1.m45502O(obj, j11, z11);
            }
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: o */
        public void mo45548o(Object obj, long j11, byte b11) {
            if (AbstractC12554i1.f37663w) {
                AbstractC12554i1.m45504Q(obj, j11, b11);
            } else {
                AbstractC12554i1.m45505R(obj, j11, b11);
            }
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: p */
        public void mo45549p(Object obj, long j11, double d11) {
            m45560s(obj, j11, Double.doubleToLongBits(d11));
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: q */
        public void mo45550q(Object obj, long j11, float f11) {
            m45559r(obj, j11, Float.floatToIntBits(f11));
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: v */
        public boolean mo45551v() {
            return false;
        }
    }

    /* renamed from: com.google.protobuf.i1$d */
    /* loaded from: classes5.dex */
    public static final class d extends e {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: c */
        public void mo45540c(long j11, byte[] bArr, long j12, long j13) {
            this.f37664a.copyMemory((Object) null, j11, bArr, AbstractC12554i1.f37648h + j12, j13);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: d */
        public boolean mo45541d(Object obj, long j11) {
            return this.f37664a.getBoolean(obj, j11);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: e */
        public byte mo45542e(long j11) {
            return this.f37664a.getByte(j11);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: f */
        public byte mo45543f(Object obj, long j11) {
            return this.f37664a.getByte(obj, j11);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: g */
        public double mo45544g(Object obj, long j11) {
            return this.f37664a.getDouble(obj, j11);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: h */
        public float mo45545h(Object obj, long j11) {
            return this.f37664a.getFloat(obj, j11);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: j */
        public long mo45546j(long j11) {
            return this.f37664a.getLong(j11);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: n */
        public void mo45547n(Object obj, long j11, boolean z11) {
            this.f37664a.putBoolean(obj, j11, z11);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: o */
        public void mo45548o(Object obj, long j11, byte b11) {
            this.f37664a.putByte(obj, j11, b11);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: p */
        public void mo45549p(Object obj, long j11, double d11) {
            this.f37664a.putDouble(obj, j11, d11);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: q */
        public void mo45550q(Object obj, long j11, float f11) {
            this.f37664a.putFloat(obj, j11, f11);
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: u */
        public boolean mo45552u() {
            if (!super.mo45552u()) {
                return false;
            }
            try {
                Class<?> cls = this.f37664a.getClass();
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
                AbstractC12554i1.m45498K(th2);
                return false;
            }
        }

        @Override // com.google.protobuf.AbstractC12554i1.e
        /* renamed from: v */
        public boolean mo45551v() {
            if (!super.mo45551v()) {
                return false;
            }
            try {
                Class<?> cls = this.f37664a.getClass();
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
                AbstractC12554i1.m45498K(th2);
                return false;
            }
        }
    }

    /* renamed from: com.google.protobuf.i1$e */
    public static abstract class e {

        /* renamed from: a */
        public Unsafe f37664a;

        public e(Unsafe unsafe) {
            this.f37664a = unsafe;
        }

        /* renamed from: a */
        public final int m45553a(Class cls) {
            return this.f37664a.arrayBaseOffset(cls);
        }

        /* renamed from: b */
        public final int m45554b(Class cls) {
            return this.f37664a.arrayIndexScale(cls);
        }

        /* renamed from: c */
        public abstract void mo45540c(long j11, byte[] bArr, long j12, long j13);

        /* renamed from: d */
        public abstract boolean mo45541d(Object obj, long j11);

        /* renamed from: e */
        public abstract byte mo45542e(long j11);

        /* renamed from: f */
        public abstract byte mo45543f(Object obj, long j11);

        /* renamed from: g */
        public abstract double mo45544g(Object obj, long j11);

        /* renamed from: h */
        public abstract float mo45545h(Object obj, long j11);

        /* renamed from: i */
        public final int m45555i(Object obj, long j11) {
            return this.f37664a.getInt(obj, j11);
        }

        /* renamed from: j */
        public abstract long mo45546j(long j11);

        /* renamed from: k */
        public final long m45556k(Object obj, long j11) {
            return this.f37664a.getLong(obj, j11);
        }

        /* renamed from: l */
        public final Object m45557l(Object obj, long j11) {
            return this.f37664a.getObject(obj, j11);
        }

        /* renamed from: m */
        public final long m45558m(Field field) {
            return this.f37664a.objectFieldOffset(field);
        }

        /* renamed from: n */
        public abstract void mo45547n(Object obj, long j11, boolean z11);

        /* renamed from: o */
        public abstract void mo45548o(Object obj, long j11, byte b11);

        /* renamed from: p */
        public abstract void mo45549p(Object obj, long j11, double d11);

        /* renamed from: q */
        public abstract void mo45550q(Object obj, long j11, float f11);

        /* renamed from: r */
        public final void m45559r(Object obj, long j11, int i11) {
            this.f37664a.putInt(obj, j11, i11);
        }

        /* renamed from: s */
        public final void m45560s(Object obj, long j11, long j12) {
            this.f37664a.putLong(obj, j11, j12);
        }

        /* renamed from: t */
        public final void m45561t(Object obj, long j11, Object obj2) {
            this.f37664a.putObject(obj, j11, obj2);
        }

        /* renamed from: u */
        public boolean mo45552u() {
            Unsafe unsafe = this.f37664a;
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
                AbstractC12554i1.m45498K(th2);
                return false;
            }
        }

        /* renamed from: v */
        public boolean mo45551v() {
            Unsafe unsafe = this.f37664a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return AbstractC12554i1.m45527o() != null;
            } catch (Throwable th2) {
                AbstractC12554i1.m45498K(th2);
                return false;
            }
        }
    }

    static {
        long jM45525m = m45525m(byte[].class);
        f37648h = jM45525m;
        f37649i = m45525m(boolean[].class);
        f37650j = m45526n(boolean[].class);
        f37651k = m45525m(int[].class);
        f37652l = m45526n(int[].class);
        f37653m = m45525m(long[].class);
        f37654n = m45526n(long[].class);
        f37655o = m45525m(float[].class);
        f37656p = m45526n(float[].class);
        f37657q = m45525m(double[].class);
        f37658r = m45526n(double[].class);
        f37659s = m45525m(Object[].class);
        f37660t = m45526n(Object[].class);
        f37661u = m45531s(m45527o());
        f37662v = (int) (jM45525m & 7);
        f37663w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* renamed from: A */
    public static double m45488A(Object obj, long j11) {
        return f37645e.mo45544g(obj, j11);
    }

    /* renamed from: B */
    public static float m45489B(Object obj, long j11) {
        return f37645e.mo45545h(obj, j11);
    }

    /* renamed from: C */
    public static int m45490C(Object obj, long j11) {
        return f37645e.m45555i(obj, j11);
    }

    /* renamed from: D */
    public static long m45491D(long j11) {
        return f37645e.mo45546j(j11);
    }

    /* renamed from: E */
    public static long m45492E(Object obj, long j11) {
        return f37645e.m45556k(obj, j11);
    }

    /* renamed from: F */
    public static e m45493F() {
        Unsafe unsafe = f37641a;
        if (unsafe == null) {
            return null;
        }
        if (!AbstractC12537d.m45307c()) {
            return new d(unsafe);
        }
        if (f37643c) {
            return new c(unsafe);
        }
        if (f37644d) {
            return new b(unsafe);
        }
        return null;
    }

    /* renamed from: G */
    public static Object m45494G(Object obj, long j11) {
        return f37645e.m45557l(obj, j11);
    }

    /* renamed from: H */
    public static Unsafe m45495H() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: I */
    public static boolean m45496I() {
        return f37647g;
    }

    /* renamed from: J */
    public static boolean m45497J() {
        return f37646f;
    }

    /* renamed from: K */
    public static void m45498K(Throwable th2) {
        Logger.getLogger(AbstractC12554i1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    /* renamed from: L */
    public static long m45499L(Field field) {
        return f37645e.m45558m(field);
    }

    /* renamed from: M */
    public static void m45500M(Object obj, long j11, boolean z11) {
        f37645e.mo45547n(obj, j11, z11);
    }

    /* renamed from: N */
    public static void m45501N(Object obj, long j11, boolean z11) {
        m45504Q(obj, j11, z11 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: O */
    public static void m45502O(Object obj, long j11, boolean z11) {
        m45505R(obj, j11, z11 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: P */
    public static void m45503P(byte[] bArr, long j11, byte b11) {
        f37645e.mo45548o(bArr, f37648h + j11, b11);
    }

    /* renamed from: Q */
    public static void m45504Q(Object obj, long j11, byte b11) {
        long j12 = (-4) & j11;
        int iM45490C = m45490C(obj, j12);
        int i11 = ((~((int) j11)) & 3) << 3;
        m45508U(obj, j12, ((255 & b11) << i11) | (iM45490C & (~(KotlinVersion.MAX_COMPONENT_VALUE << i11))));
    }

    /* renamed from: R */
    public static void m45505R(Object obj, long j11, byte b11) {
        long j12 = (-4) & j11;
        int i11 = (((int) j11) & 3) << 3;
        m45508U(obj, j12, ((255 & b11) << i11) | (m45490C(obj, j12) & (~(KotlinVersion.MAX_COMPONENT_VALUE << i11))));
    }

    /* renamed from: S */
    public static void m45506S(Object obj, long j11, double d11) {
        f37645e.mo45549p(obj, j11, d11);
    }

    /* renamed from: T */
    public static void m45507T(Object obj, long j11, float f11) {
        f37645e.mo45550q(obj, j11, f11);
    }

    /* renamed from: U */
    public static void m45508U(Object obj, long j11, int i11) {
        f37645e.m45559r(obj, j11, i11);
    }

    /* renamed from: V */
    public static void m45509V(Object obj, long j11, long j12) {
        f37645e.m45560s(obj, j11, j12);
    }

    /* renamed from: W */
    public static void m45510W(Object obj, long j11, Object obj2) {
        f37645e.m45561t(obj, j11, obj2);
    }

    /* renamed from: X */
    public static boolean m45511X() {
        e eVar = f37645e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo45552u();
    }

    /* renamed from: Y */
    public static boolean m45512Y() {
        e eVar = f37645e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo45551v();
    }

    /* renamed from: k */
    public static long m45523k(ByteBuffer byteBuffer) {
        return f37645e.m45556k(byteBuffer, f37661u);
    }

    /* renamed from: l */
    public static Object m45524l(Class cls) {
        try {
            return f37641a.allocateInstance(cls);
        } catch (InstantiationException e11) {
            throw new IllegalStateException(e11);
        }
    }

    /* renamed from: m */
    public static int m45525m(Class cls) {
        if (f37647g) {
            return f37645e.m45553a(cls);
        }
        return -1;
    }

    /* renamed from: n */
    public static int m45526n(Class cls) {
        if (f37647g) {
            return f37645e.m45554b(cls);
        }
        return -1;
    }

    /* renamed from: o */
    public static Field m45527o() {
        Field fieldM45530r;
        if (AbstractC12537d.m45307c() && (fieldM45530r = m45530r(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldM45530r;
        }
        Field fieldM45530r2 = m45530r(Buffer.class, "address");
        if (fieldM45530r2 == null || fieldM45530r2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM45530r2;
    }

    /* renamed from: p */
    public static void m45528p(long j11, byte[] bArr, long j12, long j13) {
        f37645e.mo45540c(j11, bArr, j12, j13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public static boolean m45529q(Class cls) {
        if (!AbstractC12537d.m45307c()) {
            return false;
        }
        try {
            Class cls2 = f37642b;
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
    public static Field m45530r(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: s */
    public static long m45531s(Field field) {
        e eVar;
        if (field == null || (eVar = f37645e) == null) {
            return -1L;
        }
        return eVar.m45558m(field);
    }

    /* renamed from: t */
    public static boolean m45532t(Object obj, long j11) {
        return f37645e.mo45541d(obj, j11);
    }

    /* renamed from: u */
    public static boolean m45533u(Object obj, long j11) {
        return m45537y(obj, j11) != 0;
    }

    /* renamed from: v */
    public static boolean m45534v(Object obj, long j11) {
        return m45538z(obj, j11) != 0;
    }

    /* renamed from: w */
    public static byte m45535w(long j11) {
        return f37645e.mo45542e(j11);
    }

    /* renamed from: x */
    public static byte m45536x(byte[] bArr, long j11) {
        return f37645e.mo45543f(bArr, f37648h + j11);
    }

    /* renamed from: y */
    public static byte m45537y(Object obj, long j11) {
        return (byte) ((m45490C(obj, (-4) & j11) >>> ((int) (((~j11) & 3) << 3))) & KotlinVersion.MAX_COMPONENT_VALUE);
    }

    /* renamed from: z */
    public static byte m45538z(Object obj, long j11) {
        return (byte) ((m45490C(obj, (-4) & j11) >>> ((int) ((j11 & 3) << 3))) & KotlinVersion.MAX_COMPONENT_VALUE);
    }
}
