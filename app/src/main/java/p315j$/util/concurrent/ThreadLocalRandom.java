package p315j$.util.concurrent;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.security.AccessController;
import java.security.SecureRandom;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import kotlin.jvm.internal.LongCompanionObject;
import p315j$.util.C17049a0;
import p315j$.util.stream.C17105B;
import p315j$.util.stream.C17209W;
import p315j$.util.stream.C17256f0;
import p315j$.util.stream.C17281k0;
import p315j$.util.stream.C17340w;
import p315j$.util.stream.EnumC17207V2;
import p315j$.util.stream.IntStream;

/* loaded from: classes2.dex */
public class ThreadLocalRandom extends Random {
    private static final long serialVersionUID = -5851777807851030925L;

    /* renamed from: a */
    public long f49794a;

    /* renamed from: b */
    public int f49795b;

    /* renamed from: c */
    public final boolean f49796c;
    private static final ObjectStreamField[] serialPersistentFields = {new ObjectStreamField("rnd", Long.TYPE), new ObjectStreamField("initialized", Boolean.TYPE)};

    /* renamed from: d */
    public static final ThreadLocal f49790d = new ThreadLocal();

    /* renamed from: e */
    public static final AtomicInteger f49791e = new AtomicInteger();

    /* renamed from: f */
    public static final C17073u f49792f = new C17073u();

    /* renamed from: g */
    public static final AtomicLong f49793g = new AtomicLong(m56303f(System.currentTimeMillis()) ^ m56303f(System.nanoTime()));

    public /* synthetic */ ThreadLocalRandom(int i11) {
        this();
    }

    /* renamed from: e */
    public static int m56302e(long j11) {
        long j12 = (j11 ^ (j11 >>> 33)) * (-49064778989728563L);
        return (int) (((j12 ^ (j12 >>> 33)) * (-4265267296055464877L)) >>> 32);
    }

    /* renamed from: f */
    public static long m56303f(long j11) {
        long j12 = (j11 ^ (j11 >>> 33)) * (-49064778989728563L);
        long j13 = (j12 ^ (j12 >>> 33)) * (-4265267296055464877L);
        return j13 ^ (j13 >>> 33);
    }

    private ThreadLocalRandom() {
        this.f49796c = true;
    }

    /* renamed from: d */
    public static final void m56301d() {
        int iAddAndGet = f49791e.addAndGet(-1640531527);
        if (iAddAndGet == 0) {
            iAddAndGet = 1;
        }
        long jM56303f = m56303f(f49793g.getAndAdd(-4942790177534073029L));
        ThreadLocalRandom threadLocalRandom = (ThreadLocalRandom) f49792f.get();
        threadLocalRandom.f49794a = jM56303f;
        threadLocalRandom.f49795b = iAddAndGet;
    }

    public static ThreadLocalRandom current() {
        ThreadLocalRandom threadLocalRandom = (ThreadLocalRandom) f49792f.get();
        if (threadLocalRandom.f49795b == 0) {
            m56301d();
        }
        return threadLocalRandom;
    }

    @Override // java.util.Random
    public final void setSeed(long j11) {
        if (this.f49796c) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: g */
    public final long m56307g() {
        long j11 = this.f49794a - 7046029254386353131L;
        this.f49794a = j11;
        return j11;
    }

    @Override // java.util.Random
    public final int next(int i11) {
        return nextInt() >>> (32 - i11);
    }

    /* renamed from: c */
    public final long m56306c(long j11, long j12) {
        long jM56303f = m56303f(m56307g());
        if (j11 >= j12) {
            return jM56303f;
        }
        long j13 = j12 - j11;
        long j14 = j13 - 1;
        if ((j13 & j14) == 0) {
            return (jM56303f & j14) + j11;
        }
        if (j13 > 0) {
            while (true) {
                long j15 = jM56303f >>> 1;
                long j16 = j15 + j14;
                long j17 = j15 % j13;
                if (j16 - j17 >= 0) {
                    return j17 + j11;
                }
                jM56303f = m56303f(m56307g());
            }
        } else {
            while (true) {
                if (jM56303f >= j11 && jM56303f < j12) {
                    return jM56303f;
                }
                jM56303f = m56303f(m56307g());
            }
        }
    }

    /* renamed from: b */
    public final int m56305b(int i11, int i12) {
        int iM56302e = m56302e(m56307g());
        if (i11 >= i12) {
            return iM56302e;
        }
        int i13 = i12 - i11;
        int i14 = i13 - 1;
        if ((i13 & i14) == 0) {
            return (iM56302e & i14) + i11;
        }
        if (i13 > 0) {
            int iM56302e2 = iM56302e >>> 1;
            while (true) {
                int i15 = iM56302e2 + i14;
                int i16 = iM56302e2 % i13;
                if (i15 - i16 >= 0) {
                    return i16 + i11;
                }
                iM56302e2 = m56302e(m56307g()) >>> 1;
            }
        } else {
            while (true) {
                if (iM56302e >= i11 && iM56302e < i12) {
                    return iM56302e;
                }
                iM56302e = m56302e(m56307g());
            }
        }
    }

    /* renamed from: a */
    public final double m56304a(double d11, double d12) {
        double dNextLong = (nextLong() >>> 11) * 1.1102230246251565E-16d;
        if (d11 >= d12) {
            return dNextLong;
        }
        double d13 = ((d12 - d11) * dNextLong) + d11;
        return d13 >= d12 ? Double.longBitsToDouble(Double.doubleToLongBits(d12) - 1) : d13;
    }

    @Override // java.util.Random
    public final int nextInt() {
        return m56302e(m56307g());
    }

    @Override // java.util.Random
    public final int nextInt(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("bound must be positive");
        }
        int iM56302e = m56302e(m56307g());
        int i12 = i11 - 1;
        if ((i11 & i12) == 0) {
            return iM56302e & i12;
        }
        while (true) {
            int i13 = iM56302e >>> 1;
            int i14 = i13 + i12;
            int i15 = i13 % i11;
            if (i14 - i15 >= 0) {
                return i15;
            }
            iM56302e = m56302e(m56307g());
        }
    }

    public int nextInt(int i11, int i12) {
        if (i11 >= i12) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        return m56305b(i11, i12);
    }

    @Override // java.util.Random
    public final long nextLong() {
        return m56303f(m56307g());
    }

    public long nextLong(long j11) {
        if (j11 <= 0) {
            throw new IllegalArgumentException("bound must be positive");
        }
        long jM56303f = m56303f(m56307g());
        long j12 = j11 - 1;
        if ((j11 & j12) == 0) {
            return jM56303f & j12;
        }
        while (true) {
            long j13 = jM56303f >>> 1;
            long j14 = j13 + j12;
            long j15 = j13 % j11;
            if (j14 - j15 >= 0) {
                return j15;
            }
            jM56303f = m56303f(m56307g());
        }
    }

    public long nextLong(long j11, long j12) {
        if (j11 >= j12) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        return m56306c(j11, j12);
    }

    @Override // java.util.Random
    public final double nextDouble() {
        return (m56303f(m56307g()) >>> 11) * 1.1102230246251565E-16d;
    }

    public double nextDouble(double d11) {
        if (d11 <= 0.0d) {
            throw new IllegalArgumentException("bound must be positive");
        }
        double dM56303f = (m56303f(m56307g()) >>> 11) * 1.1102230246251565E-16d * d11;
        return dM56303f < d11 ? dM56303f : Double.longBitsToDouble(Double.doubleToLongBits(d11) - 1);
    }

    public final double nextDouble(double d11, double d12) {
        if (d11 >= d12) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        return m56304a(d11, d12);
    }

    @Override // java.util.Random
    public final boolean nextBoolean() {
        return m56302e(m56307g()) < 0;
    }

    @Override // java.util.Random
    public final float nextFloat() {
        return (m56302e(m56307g()) >>> 8) * 5.9604645E-8f;
    }

    @Override // java.util.Random
    public final double nextGaussian() {
        ThreadLocal threadLocal = f49790d;
        Double d11 = (Double) threadLocal.get();
        if (d11 != null) {
            threadLocal.set(null);
            return d11.doubleValue();
        }
        while (true) {
            double dNextDouble = (nextDouble() * 2.0d) - 1.0d;
            double dNextDouble2 = (nextDouble() * 2.0d) - 1.0d;
            double d12 = (dNextDouble2 * dNextDouble2) + (dNextDouble * dNextDouble);
            if (d12 < 1.0d && d12 != 0.0d) {
                double dSqrt = StrictMath.sqrt((StrictMath.log(d12) * (-2.0d)) / d12);
                f49790d.set(Double.valueOf(dNextDouble2 * dSqrt));
                return dNextDouble * dSqrt;
            }
        }
    }

    @Override // java.util.Random
    public final IntStream ints(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        C17075w c17075w = new C17075w(0L, j11, Integer.MAX_VALUE, 0);
        return IntStream.Wrapper.convert(new C17209W(c17075w, EnumC17207V2.m56426j(c17075w), false));
    }

    @Override // java.util.Random
    public final java.util.stream.IntStream ints() {
        C17075w c17075w = new C17075w(0L, LongCompanionObject.MAX_VALUE, Integer.MAX_VALUE, 0);
        return IntStream.Wrapper.convert(new C17209W(c17075w, EnumC17207V2.m56426j(c17075w), false));
    }

    @Override // java.util.Random
    public final java.util.stream.IntStream ints(long j11, int i11, int i12) {
        if (j11 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (i11 >= i12) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        C17075w c17075w = new C17075w(0L, j11, i11, i12);
        return IntStream.Wrapper.convert(new C17209W(c17075w, EnumC17207V2.m56426j(c17075w), false));
    }

    @Override // java.util.Random
    public final java.util.stream.IntStream ints(int i11, int i12) {
        if (i11 >= i12) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        C17075w c17075w = new C17075w(0L, LongCompanionObject.MAX_VALUE, i11, i12);
        return IntStream.Wrapper.convert(new C17209W(c17075w, EnumC17207V2.m56426j(c17075w), false));
    }

    @Override // java.util.Random
    public final LongStream longs(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        C17076x c17076x = new C17076x(0L, j11, LongCompanionObject.MAX_VALUE, 0L);
        return C17281k0.m56471f(new C17256f0(c17076x, EnumC17207V2.m56426j(c17076x), false));
    }

    @Override // java.util.Random
    public final LongStream longs() {
        C17076x c17076x = new C17076x(0L, LongCompanionObject.MAX_VALUE, LongCompanionObject.MAX_VALUE, 0L);
        return C17281k0.m56471f(new C17256f0(c17076x, EnumC17207V2.m56426j(c17076x), false));
    }

    @Override // java.util.Random
    public final LongStream longs(long j11, long j12, long j13) {
        if (j11 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (j12 >= j13) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        C17076x c17076x = new C17076x(0L, j11, j12, j13);
        return C17281k0.m56471f(new C17256f0(c17076x, EnumC17207V2.m56426j(c17076x), false));
    }

    @Override // java.util.Random
    public final LongStream longs(long j11, long j12) {
        if (j11 >= j12) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        C17076x c17076x = new C17076x(0L, LongCompanionObject.MAX_VALUE, j11, j12);
        return C17281k0.m56471f(new C17256f0(c17076x, EnumC17207V2.m56426j(c17076x), false));
    }

    @Override // java.util.Random
    public final DoubleStream doubles(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        C17074v c17074v = new C17074v(0L, j11, Double.MAX_VALUE, 0.0d);
        return C17105B.m56348f(new C17340w(c17074v, EnumC17207V2.m56426j(c17074v), false));
    }

    @Override // java.util.Random
    public final DoubleStream doubles() {
        C17074v c17074v = new C17074v(0L, LongCompanionObject.MAX_VALUE, Double.MAX_VALUE, 0.0d);
        return C17105B.m56348f(new C17340w(c17074v, EnumC17207V2.m56426j(c17074v), false));
    }

    @Override // java.util.Random
    public final DoubleStream doubles(long j11, double d11, double d12) {
        if (j11 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (d11 >= d12) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        C17074v c17074v = new C17074v(0L, j11, d11, d12);
        return C17105B.m56348f(new C17340w(c17074v, EnumC17207V2.m56426j(c17074v), false));
    }

    @Override // java.util.Random
    public final DoubleStream doubles(double d11, double d12) {
        if (d11 >= d12) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        C17074v c17074v = new C17074v(0L, LongCompanionObject.MAX_VALUE, d11, d12);
        return C17105B.m56348f(new C17340w(c17074v, EnumC17207V2.m56426j(c17074v), false));
    }

    static {
        if (((Boolean) AccessController.doPrivileged(new C17049a0(1))).booleanValue()) {
            byte[] seed = SecureRandom.getSeed(8);
            long j11 = seed[0] & 255;
            for (int i11 = 1; i11 < 8; i11++) {
                j11 = (j11 << 8) | (seed[i11] & 255);
            }
            f49793g.set(j11);
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        ObjectOutputStream.PutField putFieldPutFields = objectOutputStream.putFields();
        putFieldPutFields.put("rnd", this.f49794a);
        putFieldPutFields.put("initialized", true);
        objectOutputStream.writeFields();
    }

    private Object readResolve() {
        return current();
    }
}
