package p315j$.util.stream;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;
import java.util.function.Predicate;
import java.util.stream.Collector;
import kotlin.jvm.internal.LongCompanionObject;
import p315j$.util.C17079f;
import p315j$.util.InterfaceC17024B;
import p315j$.util.InterfaceC17027E;
import p315j$.util.InterfaceC17030H;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.concurrent.C17072t;
import p315j$.util.function.C17086g;

/* renamed from: j$.util.stream.t1 */
/* loaded from: classes2.dex */
public abstract class AbstractC17327t1 implements InterfaceC17134G3 {

    /* renamed from: a */
    public static final C17210W0 f50253a = new C17210W0();

    /* renamed from: b */
    public static final C17200U0 f50254b = new C17200U0();

    /* renamed from: c */
    public static final C17205V0 f50255c = new C17205V0();

    /* renamed from: d */
    public static final C17195T0 f50256d = new C17195T0();

    /* renamed from: e */
    public static final int[] f50257e = new int[0];

    /* renamed from: f */
    public static final long[] f50258f = new long[0];

    /* renamed from: g */
    public static final double[] f50259g = new double[0];

    /* renamed from: A0 */
    public abstract InterfaceC17341w0 mo56439A0(long j11, IntFunction intFunction);

    /* renamed from: D0 */
    public abstract InterfaceC17172O1 mo56345D0();

    /* renamed from: E0 */
    public abstract InterfaceC17278j2 mo56445E0(Spliterator spliterator, InterfaceC17278j2 interfaceC17278j2);

    /* renamed from: F0 */
    public abstract InterfaceC17278j2 mo56446F0(InterfaceC17278j2 interfaceC17278j2);

    /* renamed from: G0 */
    public abstract Spliterator mo56447G0(Spliterator spliterator);

    /* renamed from: f0 */
    public abstract void mo56452f0(Spliterator spliterator, InterfaceC17278j2 interfaceC17278j2);

    /* renamed from: g0 */
    public abstract boolean mo56453g0(Spliterator spliterator, InterfaceC17278j2 interfaceC17278j2);

    /* renamed from: j0 */
    public abstract InterfaceC17121E0 mo56454j0(Spliterator spliterator, boolean z11, IntFunction intFunction);

    /* renamed from: k0 */
    public abstract long mo56455k0(Spliterator spliterator);

    @Override // p315j$.util.stream.InterfaceC17134G3
    /* renamed from: u */
    public /* synthetic */ int mo56321u() {
        return 0;
    }

    /* renamed from: r0 */
    public static C17086g m56529r0(Function function) {
        C17086g c17086g = new C17086g(4);
        c17086g.f49869b = function;
        return c17086g;
    }

    /* renamed from: q0 */
    public static Set m56528q0(Set set) {
        if (set == null || set.isEmpty()) {
            return set;
        }
        HashSet hashSet = new HashSet();
        Object next = set.iterator().next();
        if (next instanceof EnumC17260g) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                try {
                    EnumC17260g enumC17260g = (EnumC17260g) it.next();
                    hashSet.add(enumC17260g == null ? null : enumC17260g == EnumC17260g.CONCURRENT ? Collector.Characteristics.CONCURRENT : enumC17260g == EnumC17260g.UNORDERED ? Collector.Characteristics.UNORDERED : Collector.Characteristics.IDENTITY_FINISH);
                } catch (ClassCastException e11) {
                    C17079f.m56325a(e11, "java.util.stream.Collector.Characteristics");
                    throw null;
                }
            }
        } else {
            if (!(next instanceof Collector.Characteristics)) {
                C17079f.m56325a(next.getClass(), "java.util.stream.Collector.Characteristics");
                throw null;
            }
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                try {
                    Collector.Characteristics characteristics = (Collector.Characteristics) it2.next();
                    hashSet.add(characteristics == null ? null : characteristics == Collector.Characteristics.CONCURRENT ? EnumC17260g.CONCURRENT : characteristics == Collector.Characteristics.UNORDERED ? EnumC17260g.UNORDERED : EnumC17260g.IDENTITY_FINISH);
                } catch (ClassCastException e12) {
                    C17079f.m56325a(e12, "java.util.stream.Collector.Characteristics");
                    throw null;
                }
            }
        }
        return hashSet;
    }

    /* renamed from: W */
    public static long m56512W(long j11, long j12, long j13) {
        if (j11 >= 0) {
            return Math.max(-1L, Math.min(j11 - j12, j13));
        }
        return -1L;
    }

    /* renamed from: Z */
    public static long m56515Z(long j11, long j12) {
        long j13 = j12 >= 0 ? j11 + j12 : Long.MAX_VALUE;
        return j13 >= 0 ? j13 : LongCompanionObject.MAX_VALUE;
    }

    /* renamed from: X */
    public static Spliterator m56513X(EnumC17212W2 enumC17212W2, Spliterator spliterator, long j11, long j12) {
        long jM56515Z = m56515Z(j11, j12);
        int i11 = AbstractC17323s2.f50251a[enumC17212W2.ordinal()];
        if (i11 == 1) {
            return new C17334u3(spliterator, j11, jM56515Z);
        }
        if (i11 == 2) {
            return new C17319r3((InterfaceC17027E) spliterator, j11, jM56515Z);
        }
        if (i11 == 3) {
            return new C17324s3((InterfaceC17030H) spliterator, j11, jM56515Z);
        }
        if (i11 != 4) {
            throw new IllegalStateException("Unknown shape " + enumC17212W2);
        }
        return new C17314q3((InterfaceC17024B) spliterator, j11, jM56515Z);
    }

    /* renamed from: B0 */
    public static C17072t m56490B0(EnumC17316r0 enumC17316r0, Predicate predicate) {
        Objects.requireNonNull(predicate);
        Objects.requireNonNull(enumC17316r0);
        return new C17072t(EnumC17212W2.REFERENCE, enumC17316r0, new C17072t(5, enumC17316r0, predicate));
    }

    /* renamed from: i0 */
    public static AbstractC17215X0 m56522i0(EnumC17212W2 enumC17212W2) {
        int i11 = AbstractC17126F0.f49934a[enumC17212W2.ordinal()];
        if (i11 == 1) {
            return f50253a;
        }
        if (i11 == 2) {
            return f50254b;
        }
        if (i11 == 3) {
            return f50255c;
        }
        if (i11 == 4) {
            return f50256d;
        }
        throw new IllegalStateException("Unknown shape " + enumC17212W2);
    }

    /* renamed from: w0 */
    public static C17072t m56534w0(EnumC17316r0 enumC17316r0) {
        Objects.requireNonNull(null);
        Objects.requireNonNull(enumC17316r0);
        return new C17072t(EnumC17212W2.INT_VALUE, enumC17316r0, new C17286l0(enumC17316r0, 1));
    }

    /* renamed from: C0 */
    public static C17288l2 m56492C0(AbstractC17238b2 abstractC17238b2, long j11, long j12) {
        if (j11 < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j11);
        }
        return new C17288l2(abstractC17238b2, m56523l0(j12), j11, j12);
    }

    /* renamed from: V */
    public static InterfaceC17121E0 m56511V(InterfaceC17121E0 interfaceC17121E0, long j11, long j12, IntFunction intFunction) {
        if (j11 == 0 && j12 == interfaceC17121E0.count()) {
            return interfaceC17121E0;
        }
        Spliterator spliterator = interfaceC17121E0.spliterator();
        long j13 = j12 - j11;
        InterfaceC17341w0 interfaceC17341w0M56514Y = m56514Y(j13, intFunction);
        interfaceC17341w0M56514Y.mo56346c(j13);
        for (int i11 = 0; i11 < j11 && spliterator.tryAdvance(new C17230a0(7)); i11++) {
        }
        if (j12 == interfaceC17121E0.count()) {
            spliterator.forEachRemaining(interfaceC17341w0M56514Y);
        } else {
            for (int i12 = 0; i12 < j13 && spliterator.tryAdvance(interfaceC17341w0M56514Y); i12++) {
            }
        }
        interfaceC17341w0M56514Y.end();
        return interfaceC17341w0M56514Y.build();
    }

    /* renamed from: e0 */
    public static AbstractC17131G0 m56520e0(EnumC17212W2 enumC17212W2, InterfaceC17121E0 interfaceC17121E0, InterfaceC17121E0 interfaceC17121E02) {
        int i11 = AbstractC17126F0.f49934a[enumC17212W2.ordinal()];
        if (i11 == 1) {
            return new C17176P0(interfaceC17121E0, interfaceC17121E02);
        }
        if (i11 == 2) {
            return new C17161M0((InterfaceC17101A0) interfaceC17121E0, (InterfaceC17101A0) interfaceC17121E02);
        }
        if (i11 == 3) {
            return new C17166N0((InterfaceC17111C0) interfaceC17121E0, (InterfaceC17111C0) interfaceC17121E02);
        }
        if (i11 != 4) {
            throw new IllegalStateException("Unknown shape " + enumC17212W2);
        }
        return new C17156L0((InterfaceC17351y0) interfaceC17121E0, (InterfaceC17351y0) interfaceC17121E02);
    }

    /* renamed from: y0 */
    public static C17072t m56536y0(EnumC17316r0 enumC17316r0) {
        Objects.requireNonNull(null);
        Objects.requireNonNull(enumC17316r0);
        return new C17072t(EnumC17212W2.LONG_VALUE, enumC17316r0, new C17286l0(enumC17316r0, 0));
    }

    /* renamed from: J */
    public static void m56499J() {
        throw new IllegalStateException("called wrong accept method");
    }

    /* renamed from: u0 */
    public static C17072t m56532u0(EnumC17316r0 enumC17316r0) {
        Objects.requireNonNull(null);
        Objects.requireNonNull(enumC17316r0);
        return new C17072t(EnumC17212W2.DOUBLE_VALUE, enumC17316r0, new C17286l0(enumC17316r0, 2));
    }

    /* renamed from: K */
    public static void m56500K() {
        throw new IllegalStateException("called wrong accept method");
    }

    /* renamed from: Y */
    public static InterfaceC17341w0 m56514Y(long j11, IntFunction intFunction) {
        if (j11 >= 0 && j11 < 2147483639) {
            return new C17220Y0(j11, intFunction);
        }
        return new C17312q1();
    }

    /* renamed from: C */
    public static void m56491C() {
        throw new IllegalStateException("called wrong accept method");
    }

    /* renamed from: F */
    public static void m56495F(InterfaceC17268h2 interfaceC17268h2, Integer num) {
        if (AbstractC17144I3.f49969a) {
            AbstractC17144I3.m56381a(interfaceC17268h2.getClass(), "{0} calling Sink.OfInt.accept(Integer)");
            throw null;
        }
        interfaceC17268h2.accept(num.intValue());
    }

    /* renamed from: H */
    public static void m56497H(InterfaceC17273i2 interfaceC17273i2, Long l11) {
        if (AbstractC17144I3.f49969a) {
            AbstractC17144I3.m56381a(interfaceC17273i2.getClass(), "{0} calling Sink.OfLong.accept(Long)");
            throw null;
        }
        interfaceC17273i2.accept(l11.longValue());
    }

    /* renamed from: s0 */
    public static InterfaceC17331u0 m56530s0(long j11) {
        if (j11 < 0 || j11 >= 2147483639) {
            return new C17237b1();
        }
        return new C17231a1(j11);
    }

    /* renamed from: D */
    public static void m56493D(InterfaceC17263g2 interfaceC17263g2, Double d11) {
        if (AbstractC17144I3.f49969a) {
            AbstractC17144I3.m56381a(interfaceC17263g2.getClass(), "{0} calling Sink.OfDouble.accept(Double)");
            throw null;
        }
        interfaceC17263g2.accept(d11.doubleValue());
    }

    /* renamed from: x0 */
    public static C17298n2 m56535x0(AbstractC17224Z abstractC17224Z, long j11, long j12) {
        if (j11 < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j11);
        }
        return new C17298n2(abstractC17224Z, m56523l0(j12), j11, j12);
    }

    /* renamed from: t0 */
    public static InterfaceC17336v0 m56531t0(long j11) {
        if (j11 < 0 || j11 >= 2147483639) {
            return new C17282k1();
        }
        return new C17277j1(j11);
    }

    /* renamed from: L */
    public static Object[] m56501L(InterfaceC17116D0 interfaceC17116D0, IntFunction intFunction) {
        if (AbstractC17144I3.f49969a) {
            AbstractC17144I3.m56381a(interfaceC17116D0.getClass(), "{0} calling Node.OfPrimitive.asArray");
            throw null;
        }
        if (interfaceC17116D0.count() >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) interfaceC17116D0.count());
        interfaceC17116D0.mo56369k(objArr, 0);
        return objArr;
    }

    /* renamed from: h0 */
    public static InterfaceC17326t0 m56521h0(long j11) {
        if (j11 < 0 || j11 >= 2147483639) {
            return new C17190S0();
        }
        return new C17185R0(j11);
    }

    /* renamed from: a0 */
    public static InterfaceC17121E0 m56516a0(AbstractC17327t1 abstractC17327t1, Spliterator spliterator, boolean z11, IntFunction intFunction) {
        long jMo56455k0 = abstractC17327t1.mo56455k0(spliterator);
        if (jMo56455k0 < 0 || !spliterator.hasCharacteristics(16384)) {
            C17145J c17145j = new C17145J();
            c17145j.f49972a = intFunction;
            InterfaceC17121E0 interfaceC17121E0 = (InterfaceC17121E0) new C17146J0(abstractC17327t1, spliterator, c17145j, new C17230a0(15), 3).invoke();
            return z11 ? m56524m0(interfaceC17121E0, intFunction) : interfaceC17121E0;
        }
        if (jMo56455k0 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) jMo56455k0);
        new C17302o1(spliterator, abstractC17327t1, objArr).invoke();
        return new C17136H0(objArr);
    }

    /* renamed from: Q */
    public static void m56506Q(InterfaceC17101A0 interfaceC17101A0, Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            interfaceC17101A0.mo56363g((IntConsumer) consumer);
        } else {
            if (AbstractC17144I3.f49969a) {
                AbstractC17144I3.m56381a(interfaceC17101A0.getClass(), "{0} calling Node.OfInt.forEachRemaining(Consumer)");
                throw null;
            }
            ((InterfaceC17027E) interfaceC17101A0.spliterator()).forEachRemaining(consumer);
        }
    }

    /* renamed from: z0 */
    public static C17308p2 m56537z0(AbstractC17271i0 abstractC17271i0, long j11, long j12) {
        if (j11 < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j11);
        }
        return new C17308p2(abstractC17271i0, m56523l0(j12), j11, j12);
    }

    /* renamed from: N */
    public static void m56503N(InterfaceC17101A0 interfaceC17101A0, Integer[] numArr, int i11) {
        if (AbstractC17144I3.f49969a) {
            AbstractC17144I3.m56381a(interfaceC17101A0.getClass(), "{0} calling Node.OfInt.copyInto(Integer[], int)");
            throw null;
        }
        int[] iArr = (int[]) interfaceC17101A0.mo56361b();
        for (int i12 = 0; i12 < iArr.length; i12++) {
            numArr[i11 + i12] = Integer.valueOf(iArr[i12]);
        }
    }

    /* renamed from: T */
    public static InterfaceC17101A0 m56509T(InterfaceC17101A0 interfaceC17101A0, long j11, long j12) {
        if (j11 == 0 && j12 == interfaceC17101A0.count()) {
            return interfaceC17101A0;
        }
        long j13 = j12 - j11;
        InterfaceC17027E interfaceC17027E = (InterfaceC17027E) interfaceC17101A0.spliterator();
        InterfaceC17331u0 interfaceC17331u0M56530s0 = m56530s0(j13);
        interfaceC17331u0M56530s0.mo56346c(j13);
        for (int i11 = 0; i11 < j11 && interfaceC17027E.tryAdvance((IntConsumer) new C17356z0(0)); i11++) {
        }
        if (j12 == interfaceC17101A0.count()) {
            interfaceC17027E.forEachRemaining((IntConsumer) interfaceC17331u0M56530s0);
        } else {
            for (int i12 = 0; i12 < j13 && interfaceC17027E.tryAdvance((IntConsumer) interfaceC17331u0M56530s0); i12++) {
            }
        }
        interfaceC17331u0M56530s0.end();
        return interfaceC17331u0M56530s0.build();
    }

    /* renamed from: c0 */
    public static InterfaceC17101A0 m56518c0(AbstractC17327t1 abstractC17327t1, Spliterator spliterator, boolean z11) {
        long jMo56455k0 = abstractC17327t1.mo56455k0(spliterator);
        if (jMo56455k0 < 0 || !spliterator.hasCharacteristics(16384)) {
            InterfaceC17101A0 interfaceC17101A0 = (InterfaceC17101A0) new C17146J0(abstractC17327t1, spliterator, new C17230a0(11), new C17230a0(12), 1).invoke();
            return z11 ? m56526o0(interfaceC17101A0) : interfaceC17101A0;
        }
        if (jMo56455k0 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        int[] iArr = new int[(int) jMo56455k0];
        new C17292m1(spliterator, abstractC17327t1, iArr).invoke();
        return new C17225Z0(iArr);
    }

    /* renamed from: d0 */
    public static InterfaceC17111C0 m56519d0(AbstractC17327t1 abstractC17327t1, Spliterator spliterator, boolean z11) {
        long jMo56455k0 = abstractC17327t1.mo56455k0(spliterator);
        if (jMo56455k0 < 0 || !spliterator.hasCharacteristics(16384)) {
            InterfaceC17111C0 interfaceC17111C0 = (InterfaceC17111C0) new C17146J0(abstractC17327t1, spliterator, new C17230a0(13), new C17230a0(14), 2).invoke();
            return z11 ? m56527p0(interfaceC17111C0) : interfaceC17111C0;
        }
        if (jMo56455k0 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        long[] jArr = new long[(int) jMo56455k0];
        new C17297n1(spliterator, abstractC17327t1, jArr).invoke();
        return new C17272i1(jArr);
    }

    /* renamed from: R */
    public static void m56507R(InterfaceC17111C0 interfaceC17111C0, Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            interfaceC17111C0.mo56363g((LongConsumer) consumer);
        } else {
            if (AbstractC17144I3.f49969a) {
                AbstractC17144I3.m56381a(interfaceC17111C0.getClass(), "{0} calling Node.OfLong.forEachRemaining(Consumer)");
                throw null;
            }
            ((InterfaceC17030H) interfaceC17111C0.spliterator()).forEachRemaining(consumer);
        }
    }

    /* renamed from: O */
    public static void m56504O(InterfaceC17111C0 interfaceC17111C0, Long[] lArr, int i11) {
        if (AbstractC17144I3.f49969a) {
            AbstractC17144I3.m56381a(interfaceC17111C0.getClass(), "{0} calling Node.OfInt.copyInto(Long[], int)");
            throw null;
        }
        long[] jArr = (long[]) interfaceC17111C0.mo56361b();
        for (int i12 = 0; i12 < jArr.length; i12++) {
            lArr[i11 + i12] = Long.valueOf(jArr[i12]);
        }
    }

    /* renamed from: U */
    public static InterfaceC17111C0 m56510U(InterfaceC17111C0 interfaceC17111C0, long j11, long j12) {
        if (j11 == 0 && j12 == interfaceC17111C0.count()) {
            return interfaceC17111C0;
        }
        long j13 = j12 - j11;
        InterfaceC17030H interfaceC17030H = (InterfaceC17030H) interfaceC17111C0.spliterator();
        InterfaceC17336v0 interfaceC17336v0M56531t0 = m56531t0(j13);
        interfaceC17336v0M56531t0.mo56346c(j13);
        for (int i11 = 0; i11 < j11 && interfaceC17030H.tryAdvance((LongConsumer) new C17106B0(0)); i11++) {
        }
        if (j12 == interfaceC17111C0.count()) {
            interfaceC17030H.forEachRemaining((LongConsumer) interfaceC17336v0M56531t0);
        } else {
            for (int i12 = 0; i12 < j13 && interfaceC17030H.tryAdvance((LongConsumer) interfaceC17336v0M56531t0); i12++) {
            }
        }
        interfaceC17336v0M56531t0.end();
        return interfaceC17336v0M56531t0.build();
    }

    /* renamed from: b0 */
    public static InterfaceC17351y0 m56517b0(AbstractC17327t1 abstractC17327t1, Spliterator spliterator, boolean z11) {
        long jMo56455k0 = abstractC17327t1.mo56455k0(spliterator);
        if (jMo56455k0 < 0 || !spliterator.hasCharacteristics(16384)) {
            InterfaceC17351y0 interfaceC17351y0 = (InterfaceC17351y0) new C17146J0(abstractC17327t1, spliterator, new C17230a0(9), new C17230a0(10), 0).invoke();
            return z11 ? m56525n0(interfaceC17351y0) : interfaceC17351y0;
        }
        if (jMo56455k0 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        double[] dArr = new double[(int) jMo56455k0];
        new C17287l1(spliterator, abstractC17327t1, dArr).invoke();
        return new C17181Q0(dArr);
    }

    /* renamed from: v0 */
    public static C17318r2 m56533v0(AbstractC17355z abstractC17355z, long j11, long j12) {
        if (j11 < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j11);
        }
        return new C17318r2(abstractC17355z, m56523l0(j12), j11, j12);
    }

    /* renamed from: m0 */
    public static InterfaceC17121E0 m56524m0(InterfaceC17121E0 interfaceC17121E0, IntFunction intFunction) {
        if (interfaceC17121E0.mo56371o() <= 0) {
            return interfaceC17121E0;
        }
        long jCount = interfaceC17121E0.count();
        if (jCount >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) jCount);
        new C17322s1(interfaceC17121E0, objArr, 1).invoke();
        return new C17136H0(objArr);
    }

    /* renamed from: P */
    public static void m56505P(InterfaceC17351y0 interfaceC17351y0, Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            interfaceC17351y0.mo56363g((DoubleConsumer) consumer);
        } else {
            if (AbstractC17144I3.f49969a) {
                AbstractC17144I3.m56381a(interfaceC17351y0.getClass(), "{0} calling Node.OfLong.forEachRemaining(Consumer)");
                throw null;
            }
            ((InterfaceC17024B) interfaceC17351y0.spliterator()).forEachRemaining(consumer);
        }
    }

    /* renamed from: o0 */
    public static InterfaceC17101A0 m56526o0(InterfaceC17101A0 interfaceC17101A0) {
        if (interfaceC17101A0.mo56371o() <= 0) {
            return interfaceC17101A0;
        }
        long jCount = interfaceC17101A0.count();
        if (jCount >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        int[] iArr = new int[(int) jCount];
        new C17317r1(interfaceC17101A0, iArr, 0).invoke();
        return new C17225Z0(iArr);
    }

    /* renamed from: M */
    public static void m56502M(InterfaceC17351y0 interfaceC17351y0, Double[] dArr, int i11) {
        if (AbstractC17144I3.f49969a) {
            AbstractC17144I3.m56381a(interfaceC17351y0.getClass(), "{0} calling Node.OfDouble.copyInto(Double[], int)");
            throw null;
        }
        double[] dArr2 = (double[]) interfaceC17351y0.mo56361b();
        for (int i12 = 0; i12 < dArr2.length; i12++) {
            dArr[i11 + i12] = Double.valueOf(dArr2[i12]);
        }
    }

    /* renamed from: S */
    public static InterfaceC17351y0 m56508S(InterfaceC17351y0 interfaceC17351y0, long j11, long j12) {
        if (j11 == 0 && j12 == interfaceC17351y0.count()) {
            return interfaceC17351y0;
        }
        long j13 = j12 - j11;
        InterfaceC17024B interfaceC17024B = (InterfaceC17024B) interfaceC17351y0.spliterator();
        InterfaceC17326t0 interfaceC17326t0M56521h0 = m56521h0(j13);
        interfaceC17326t0M56521h0.mo56346c(j13);
        for (int i11 = 0; i11 < j11 && interfaceC17024B.tryAdvance((DoubleConsumer) new C17346x0(0)); i11++) {
        }
        if (j12 == interfaceC17351y0.count()) {
            interfaceC17024B.forEachRemaining((DoubleConsumer) interfaceC17326t0M56521h0);
        } else {
            for (int i12 = 0; i12 < j13 && interfaceC17024B.tryAdvance((DoubleConsumer) interfaceC17326t0M56521h0); i12++) {
            }
        }
        interfaceC17326t0M56521h0.end();
        return interfaceC17326t0M56521h0.build();
    }

    /* renamed from: p0 */
    public static InterfaceC17111C0 m56527p0(InterfaceC17111C0 interfaceC17111C0) {
        if (interfaceC17111C0.mo56371o() <= 0) {
            return interfaceC17111C0;
        }
        long jCount = interfaceC17111C0.count();
        if (jCount >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        long[] jArr = new long[(int) jCount];
        new C17317r1(interfaceC17111C0, jArr, 0).invoke();
        return new C17272i1(jArr);
    }

    /* renamed from: l0 */
    public static int m56523l0(long j11) {
        return (j11 != -1 ? EnumC17207V2.f50080u : 0) | EnumC17207V2.f50079t;
    }

    /* renamed from: n0 */
    public static InterfaceC17351y0 m56525n0(InterfaceC17351y0 interfaceC17351y0) {
        if (interfaceC17351y0.mo56371o() <= 0) {
            return interfaceC17351y0;
        }
        long jCount = interfaceC17351y0.count();
        if (jCount >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        double[] dArr = new double[(int) jCount];
        new C17317r1(interfaceC17351y0, dArr, 0).invoke();
        return new C17181Q0(dArr);
    }

    @Override // p315j$.util.stream.InterfaceC17134G3
    /* renamed from: f */
    public Object mo56319f(AbstractC17229a abstractC17229a, Spliterator spliterator) {
        InterfaceC17172O1 interfaceC17172O1Mo56345D0 = mo56345D0();
        abstractC17229a.mo56445E0(spliterator, interfaceC17172O1Mo56345D0);
        return interfaceC17172O1Mo56345D0.get();
    }

    @Override // p315j$.util.stream.InterfaceC17134G3
    /* renamed from: i */
    public Object mo56320i(AbstractC17327t1 abstractC17327t1, Spliterator spliterator) {
        return ((InterfaceC17172O1) new C17206V1(this, abstractC17327t1, spliterator).invoke()).get();
    }
}
