package androidx.datastore.preferences.protobuf;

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

/* renamed from: androidx.datastore.preferences.protobuf.j1 */
/* loaded from: classes3.dex */
public abstract class AbstractC1908j1 {

    /* renamed from: a */
    public static final Unsafe f6814a = m8841H();

    /* renamed from: b */
    public static final Class f6815b = AbstractC1888d.m8515b();

    /* renamed from: c */
    public static final boolean f6816c = m8875q(Long.TYPE);

    /* renamed from: d */
    public static final boolean f6817d = m8875q(Integer.TYPE);

    /* renamed from: e */
    public static final e f6818e = m8839F();

    /* renamed from: f */
    public static final boolean f6819f = m8858Y();

    /* renamed from: g */
    public static final boolean f6820g = m8857X();

    /* renamed from: h */
    public static final long f6821h;

    /* renamed from: i */
    public static final long f6822i;

    /* renamed from: j */
    public static final long f6823j;

    /* renamed from: k */
    public static final long f6824k;

    /* renamed from: l */
    public static final long f6825l;

    /* renamed from: m */
    public static final long f6826m;

    /* renamed from: n */
    public static final long f6827n;

    /* renamed from: o */
    public static final long f6828o;

    /* renamed from: p */
    public static final long f6829p;

    /* renamed from: q */
    public static final long f6830q;

    /* renamed from: r */
    public static final long f6831r;

    /* renamed from: s */
    public static final long f6832s;

    /* renamed from: t */
    public static final long f6833t;

    /* renamed from: u */
    public static final long f6834u;

    /* renamed from: v */
    public static final int f6835v;

    /* renamed from: w */
    public static final boolean f6836w;

    /* renamed from: androidx.datastore.preferences.protobuf.j1$a */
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

    /* renamed from: androidx.datastore.preferences.protobuf.j1$b */
    public static final class b extends e {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: c */
        public void mo8886c(long j11, byte[] bArr, long j12, long j13) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: d */
        public boolean mo8887d(Object obj, long j11) {
            return AbstractC1908j1.f6836w ? AbstractC1908j1.m8879u(obj, j11) : AbstractC1908j1.m8880v(obj, j11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: e */
        public byte mo8888e(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: f */
        public byte mo8889f(Object obj, long j11) {
            return AbstractC1908j1.f6836w ? AbstractC1908j1.m8883y(obj, j11) : AbstractC1908j1.m8884z(obj, j11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: g */
        public double mo8890g(Object obj, long j11) {
            return Double.longBitsToDouble(m8902k(obj, j11));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: h */
        public float mo8891h(Object obj, long j11) {
            return Float.intBitsToFloat(m8901i(obj, j11));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: j */
        public long mo8892j(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: n */
        public void mo8893n(Object obj, long j11, boolean z11) {
            if (AbstractC1908j1.f6836w) {
                AbstractC1908j1.m8847N(obj, j11, z11);
            } else {
                AbstractC1908j1.m8848O(obj, j11, z11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: o */
        public void mo8894o(Object obj, long j11, byte b11) {
            if (AbstractC1908j1.f6836w) {
                AbstractC1908j1.m8850Q(obj, j11, b11);
            } else {
                AbstractC1908j1.m8851R(obj, j11, b11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: p */
        public void mo8895p(Object obj, long j11, double d11) {
            m8906s(obj, j11, Double.doubleToLongBits(d11));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: q */
        public void mo8896q(Object obj, long j11, float f11) {
            m8905r(obj, j11, Float.floatToIntBits(f11));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: v */
        public boolean mo8897v() {
            return false;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.j1$c */
    public static final class c extends e {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: c */
        public void mo8886c(long j11, byte[] bArr, long j12, long j13) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: d */
        public boolean mo8887d(Object obj, long j11) {
            return AbstractC1908j1.f6836w ? AbstractC1908j1.m8879u(obj, j11) : AbstractC1908j1.m8880v(obj, j11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: e */
        public byte mo8888e(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: f */
        public byte mo8889f(Object obj, long j11) {
            return AbstractC1908j1.f6836w ? AbstractC1908j1.m8883y(obj, j11) : AbstractC1908j1.m8884z(obj, j11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: g */
        public double mo8890g(Object obj, long j11) {
            return Double.longBitsToDouble(m8902k(obj, j11));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: h */
        public float mo8891h(Object obj, long j11) {
            return Float.intBitsToFloat(m8901i(obj, j11));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: j */
        public long mo8892j(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: n */
        public void mo8893n(Object obj, long j11, boolean z11) {
            if (AbstractC1908j1.f6836w) {
                AbstractC1908j1.m8847N(obj, j11, z11);
            } else {
                AbstractC1908j1.m8848O(obj, j11, z11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: o */
        public void mo8894o(Object obj, long j11, byte b11) {
            if (AbstractC1908j1.f6836w) {
                AbstractC1908j1.m8850Q(obj, j11, b11);
            } else {
                AbstractC1908j1.m8851R(obj, j11, b11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: p */
        public void mo8895p(Object obj, long j11, double d11) {
            m8906s(obj, j11, Double.doubleToLongBits(d11));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: q */
        public void mo8896q(Object obj, long j11, float f11) {
            m8905r(obj, j11, Float.floatToIntBits(f11));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: v */
        public boolean mo8897v() {
            return false;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.j1$d */
    public static final class d extends e {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: c */
        public void mo8886c(long j11, byte[] bArr, long j12, long j13) {
            this.f6837a.copyMemory((Object) null, j11, bArr, AbstractC1908j1.f6821h + j12, j13);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: d */
        public boolean mo8887d(Object obj, long j11) {
            return this.f6837a.getBoolean(obj, j11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: e */
        public byte mo8888e(long j11) {
            return this.f6837a.getByte(j11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: f */
        public byte mo8889f(Object obj, long j11) {
            return this.f6837a.getByte(obj, j11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: g */
        public double mo8890g(Object obj, long j11) {
            return this.f6837a.getDouble(obj, j11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: h */
        public float mo8891h(Object obj, long j11) {
            return this.f6837a.getFloat(obj, j11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: j */
        public long mo8892j(long j11) {
            return this.f6837a.getLong(j11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: n */
        public void mo8893n(Object obj, long j11, boolean z11) {
            this.f6837a.putBoolean(obj, j11, z11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: o */
        public void mo8894o(Object obj, long j11, byte b11) {
            this.f6837a.putByte(obj, j11, b11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: p */
        public void mo8895p(Object obj, long j11, double d11) {
            this.f6837a.putDouble(obj, j11, d11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: q */
        public void mo8896q(Object obj, long j11, float f11) {
            this.f6837a.putFloat(obj, j11, f11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: u */
        public boolean mo8898u() {
            if (!super.mo8898u()) {
                return false;
            }
            try {
                Class<?> cls = this.f6837a.getClass();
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
                AbstractC1908j1.m8844K(th2);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1908j1.e
        /* renamed from: v */
        public boolean mo8897v() {
            if (!super.mo8897v()) {
                return false;
            }
            try {
                Class<?> cls = this.f6837a.getClass();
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
                AbstractC1908j1.m8844K(th2);
                return false;
            }
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.j1$e */
    public static abstract class e {

        /* renamed from: a */
        public Unsafe f6837a;

        public e(Unsafe unsafe) {
            this.f6837a = unsafe;
        }

        /* renamed from: a */
        public final int m8899a(Class cls) {
            return this.f6837a.arrayBaseOffset(cls);
        }

        /* renamed from: b */
        public final int m8900b(Class cls) {
            return this.f6837a.arrayIndexScale(cls);
        }

        /* renamed from: c */
        public abstract void mo8886c(long j11, byte[] bArr, long j12, long j13);

        /* renamed from: d */
        public abstract boolean mo8887d(Object obj, long j11);

        /* renamed from: e */
        public abstract byte mo8888e(long j11);

        /* renamed from: f */
        public abstract byte mo8889f(Object obj, long j11);

        /* renamed from: g */
        public abstract double mo8890g(Object obj, long j11);

        /* renamed from: h */
        public abstract float mo8891h(Object obj, long j11);

        /* renamed from: i */
        public final int m8901i(Object obj, long j11) {
            return this.f6837a.getInt(obj, j11);
        }

        /* renamed from: j */
        public abstract long mo8892j(long j11);

        /* renamed from: k */
        public final long m8902k(Object obj, long j11) {
            return this.f6837a.getLong(obj, j11);
        }

        /* renamed from: l */
        public final Object m8903l(Object obj, long j11) {
            return this.f6837a.getObject(obj, j11);
        }

        /* renamed from: m */
        public final long m8904m(Field field) {
            return this.f6837a.objectFieldOffset(field);
        }

        /* renamed from: n */
        public abstract void mo8893n(Object obj, long j11, boolean z11);

        /* renamed from: o */
        public abstract void mo8894o(Object obj, long j11, byte b11);

        /* renamed from: p */
        public abstract void mo8895p(Object obj, long j11, double d11);

        /* renamed from: q */
        public abstract void mo8896q(Object obj, long j11, float f11);

        /* renamed from: r */
        public final void m8905r(Object obj, long j11, int i11) {
            this.f6837a.putInt(obj, j11, i11);
        }

        /* renamed from: s */
        public final void m8906s(Object obj, long j11, long j12) {
            this.f6837a.putLong(obj, j11, j12);
        }

        /* renamed from: t */
        public final void m8907t(Object obj, long j11, Object obj2) {
            this.f6837a.putObject(obj, j11, obj2);
        }

        /* renamed from: u */
        public boolean mo8898u() {
            Unsafe unsafe = this.f6837a;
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
                AbstractC1908j1.m8844K(th2);
                return false;
            }
        }

        /* renamed from: v */
        public boolean mo8897v() {
            Unsafe unsafe = this.f6837a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return AbstractC1908j1.m8873o() != null;
            } catch (Throwable th2) {
                AbstractC1908j1.m8844K(th2);
                return false;
            }
        }
    }

    static {
        long jM8871m = m8871m(byte[].class);
        f6821h = jM8871m;
        f6822i = m8871m(boolean[].class);
        f6823j = m8872n(boolean[].class);
        f6824k = m8871m(int[].class);
        f6825l = m8872n(int[].class);
        f6826m = m8871m(long[].class);
        f6827n = m8872n(long[].class);
        f6828o = m8871m(float[].class);
        f6829p = m8872n(float[].class);
        f6830q = m8871m(double[].class);
        f6831r = m8872n(double[].class);
        f6832s = m8871m(Object[].class);
        f6833t = m8872n(Object[].class);
        f6834u = m8877s(m8873o());
        f6835v = (int) (jM8871m & 7);
        f6836w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* renamed from: A */
    public static double m8834A(Object obj, long j11) {
        return f6818e.mo8890g(obj, j11);
    }

    /* renamed from: B */
    public static float m8835B(Object obj, long j11) {
        return f6818e.mo8891h(obj, j11);
    }

    /* renamed from: C */
    public static int m8836C(Object obj, long j11) {
        return f6818e.m8901i(obj, j11);
    }

    /* renamed from: D */
    public static long m8837D(long j11) {
        return f6818e.mo8892j(j11);
    }

    /* renamed from: E */
    public static long m8838E(Object obj, long j11) {
        return f6818e.m8902k(obj, j11);
    }

    /* renamed from: F */
    public static e m8839F() {
        Unsafe unsafe = f6814a;
        if (unsafe == null) {
            return null;
        }
        if (!AbstractC1888d.m8516c()) {
            return new d(unsafe);
        }
        if (f6816c) {
            return new c(unsafe);
        }
        if (f6817d) {
            return new b(unsafe);
        }
        return null;
    }

    /* renamed from: G */
    public static Object m8840G(Object obj, long j11) {
        return f6818e.m8903l(obj, j11);
    }

    /* renamed from: H */
    public static Unsafe m8841H() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: I */
    public static boolean m8842I() {
        return f6820g;
    }

    /* renamed from: J */
    public static boolean m8843J() {
        return f6819f;
    }

    /* renamed from: K */
    public static void m8844K(Throwable th2) {
        Logger.getLogger(AbstractC1908j1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    /* renamed from: L */
    public static long m8845L(Field field) {
        return f6818e.m8904m(field);
    }

    /* renamed from: M */
    public static void m8846M(Object obj, long j11, boolean z11) {
        f6818e.mo8893n(obj, j11, z11);
    }

    /* renamed from: N */
    public static void m8847N(Object obj, long j11, boolean z11) {
        m8850Q(obj, j11, z11 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: O */
    public static void m8848O(Object obj, long j11, boolean z11) {
        m8851R(obj, j11, z11 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: P */
    public static void m8849P(byte[] bArr, long j11, byte b11) {
        f6818e.mo8894o(bArr, f6821h + j11, b11);
    }

    /* renamed from: Q */
    public static void m8850Q(Object obj, long j11, byte b11) {
        long j12 = (-4) & j11;
        int iM8836C = m8836C(obj, j12);
        int i11 = ((~((int) j11)) & 3) << 3;
        m8854U(obj, j12, ((255 & b11) << i11) | (iM8836C & (~(KotlinVersion.MAX_COMPONENT_VALUE << i11))));
    }

    /* renamed from: R */
    public static void m8851R(Object obj, long j11, byte b11) {
        long j12 = (-4) & j11;
        int i11 = (((int) j11) & 3) << 3;
        m8854U(obj, j12, ((255 & b11) << i11) | (m8836C(obj, j12) & (~(KotlinVersion.MAX_COMPONENT_VALUE << i11))));
    }

    /* renamed from: S */
    public static void m8852S(Object obj, long j11, double d11) {
        f6818e.mo8895p(obj, j11, d11);
    }

    /* renamed from: T */
    public static void m8853T(Object obj, long j11, float f11) {
        f6818e.mo8896q(obj, j11, f11);
    }

    /* renamed from: U */
    public static void m8854U(Object obj, long j11, int i11) {
        f6818e.m8905r(obj, j11, i11);
    }

    /* renamed from: V */
    public static void m8855V(Object obj, long j11, long j12) {
        f6818e.m8906s(obj, j11, j12);
    }

    /* renamed from: W */
    public static void m8856W(Object obj, long j11, Object obj2) {
        f6818e.m8907t(obj, j11, obj2);
    }

    /* renamed from: X */
    public static boolean m8857X() {
        e eVar = f6818e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo8898u();
    }

    /* renamed from: Y */
    public static boolean m8858Y() {
        e eVar = f6818e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo8897v();
    }

    /* renamed from: k */
    public static long m8869k(ByteBuffer byteBuffer) {
        return f6818e.m8902k(byteBuffer, f6834u);
    }

    /* renamed from: l */
    public static Object m8870l(Class cls) {
        try {
            return f6814a.allocateInstance(cls);
        } catch (InstantiationException e11) {
            throw new IllegalStateException(e11);
        }
    }

    /* renamed from: m */
    public static int m8871m(Class cls) {
        if (f6820g) {
            return f6818e.m8899a(cls);
        }
        return -1;
    }

    /* renamed from: n */
    public static int m8872n(Class cls) {
        if (f6820g) {
            return f6818e.m8900b(cls);
        }
        return -1;
    }

    /* renamed from: o */
    public static Field m8873o() {
        Field fieldM8876r;
        if (AbstractC1888d.m8516c() && (fieldM8876r = m8876r(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldM8876r;
        }
        Field fieldM8876r2 = m8876r(Buffer.class, "address");
        if (fieldM8876r2 == null || fieldM8876r2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM8876r2;
    }

    /* renamed from: p */
    public static void m8874p(long j11, byte[] bArr, long j12, long j13) {
        f6818e.mo8886c(j11, bArr, j12, j13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public static boolean m8875q(Class cls) {
        if (!AbstractC1888d.m8516c()) {
            return false;
        }
        try {
            Class cls2 = f6815b;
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
    public static Field m8876r(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: s */
    public static long m8877s(Field field) {
        e eVar;
        if (field == null || (eVar = f6818e) == null) {
            return -1L;
        }
        return eVar.m8904m(field);
    }

    /* renamed from: t */
    public static boolean m8878t(Object obj, long j11) {
        return f6818e.mo8887d(obj, j11);
    }

    /* renamed from: u */
    public static boolean m8879u(Object obj, long j11) {
        return m8883y(obj, j11) != 0;
    }

    /* renamed from: v */
    public static boolean m8880v(Object obj, long j11) {
        return m8884z(obj, j11) != 0;
    }

    /* renamed from: w */
    public static byte m8881w(long j11) {
        return f6818e.mo8888e(j11);
    }

    /* renamed from: x */
    public static byte m8882x(byte[] bArr, long j11) {
        return f6818e.mo8889f(bArr, f6821h + j11);
    }

    /* renamed from: y */
    public static byte m8883y(Object obj, long j11) {
        return (byte) ((m8836C(obj, (-4) & j11) >>> ((int) (((~j11) & 3) << 3))) & KotlinVersion.MAX_COMPONENT_VALUE);
    }

    /* renamed from: z */
    public static byte m8884z(Object obj, long j11) {
        return (byte) ((m8836C(obj, (-4) & j11) >>> ((int) ((j11 & 3) << 3))) & KotlinVersion.MAX_COMPONENT_VALUE);
    }
}
