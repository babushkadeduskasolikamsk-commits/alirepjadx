package p315j$.util.stream;

import java.util.Iterator;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.IntFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;
import p315j$.time.C16944d;
import p315j$.util.C17038P;
import p315j$.util.C17088h;
import p315j$.util.C17092l;
import p315j$.util.C17095o;
import p315j$.util.InterfaceC17024B;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.function.C17086g;

/* renamed from: j$.util.stream.z */
/* loaded from: classes2.dex */
public abstract class AbstractC17355z extends AbstractC17229a implements DoubleStream {
    @Override // p315j$.util.stream.DoubleStream
    public final C17092l findAny() {
        return (C17092l) m56448H0(C17115D.f49918d);
    }

    @Override // p315j$.util.stream.DoubleStream
    public final C17092l findFirst() {
        return (C17092l) m56448H0(C17115D.f49917c);
    }

    @Override // p315j$.util.stream.DoubleStream
    public final DoubleStream sorted() {
        return new C17108B2(this, EnumC17207V2.f50076q | EnumC17207V2.f50074o, 0);
    }

    /* renamed from: U0 */
    public static InterfaceC17024B m56542U0(Spliterator spliterator) {
        if (spliterator instanceof InterfaceC17024B) {
            return (InterfaceC17024B) spliterator;
        }
        if (AbstractC17144I3.f49969a) {
            AbstractC17144I3.m56381a(AbstractC17229a.class, "using DoubleStream.adapt(Spliterator<Double> s)");
            throw null;
        }
        throw new UnsupportedOperationException("DoubleStream.adapt(Spliterator<Double> s)");
    }

    public void forEach(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        m56448H0(new C17150K(doubleConsumer, false));
    }

    public void forEachOrdered(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        m56448H0(new C17150K(doubleConsumer, true));
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: L0 */
    public final EnumC17212W2 mo56442L0() {
        return EnumC17212W2.DOUBLE_VALUE;
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: J0 */
    public final InterfaceC17121E0 mo56440J0(AbstractC17229a abstractC17229a, Spliterator spliterator, boolean z11, IntFunction intFunction) {
        return AbstractC17327t1.m56517b0(abstractC17229a, spliterator, z11);
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: T0 */
    public final Spliterator mo56443T0(AbstractC17229a abstractC17229a, Supplier supplier, boolean z11) {
        return new C17289l3(abstractC17229a, supplier, z11);
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: K0 */
    public final boolean mo56441K0(Spliterator spliterator, InterfaceC17278j2 interfaceC17278j2) {
        DoubleConsumer c17095o;
        boolean zMo56350e;
        InterfaceC17024B interfaceC17024BM56542U0 = m56542U0(spliterator);
        if (interfaceC17278j2 instanceof DoubleConsumer) {
            c17095o = (DoubleConsumer) interfaceC17278j2;
        } else {
            if (AbstractC17144I3.f49969a) {
                AbstractC17144I3.m56381a(AbstractC17229a.class, "using DoubleStream.adapt(Sink<Double> s)");
                throw null;
            }
            Objects.requireNonNull(interfaceC17278j2);
            c17095o = new C17095o(interfaceC17278j2, 1);
        }
        do {
            zMo56350e = interfaceC17278j2.mo56350e();
            if (zMo56350e) {
                break;
            }
        } while (interfaceC17024BM56542U0.tryAdvance(c17095o));
        return zMo56350e;
    }

    @Override // p315j$.util.stream.AbstractC17327t1
    /* renamed from: A0 */
    public final InterfaceC17341w0 mo56439A0(long j11, IntFunction intFunction) {
        return AbstractC17327t1.m56521h0(j11);
    }

    @Override // p315j$.util.stream.BaseStream
    /* renamed from: iterator */
    public final Iterator<Double> iterator2() {
        InterfaceC17024B interfaceC17024BSpliterator = spliterator();
        Objects.requireNonNull(interfaceC17024BSpliterator);
        return new C17038P(interfaceC17024BSpliterator);
    }

    @Override // p315j$.util.stream.AbstractC17229a, p315j$.util.stream.BaseStream
    public final InterfaceC17024B spliterator() {
        return m56542U0(super.spliterator());
    }

    @Override // p315j$.util.stream.DoubleStream
    public final Stream boxed() {
        return new C17310q(this, 0, new C17295n(0), 0);
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: e */
    public final DoubleStream mo56340e() {
        Objects.requireNonNull(null);
        return new C17315r(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n, 0);
    }

    @Override // p315j$.util.stream.DoubleStream
    public final Stream mapToObj(DoubleFunction doubleFunction) {
        Objects.requireNonNull(doubleFunction);
        return new C17310q(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n, doubleFunction, 0);
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: x */
    public final IntStream mo56344x() {
        Objects.requireNonNull(null);
        return new C17320s(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n, 0);
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: t */
    public final LongStream mo56343t() {
        Objects.requireNonNull(null);
        return new C17325t(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n, 0);
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: d */
    public final DoubleStream mo56339d(C17086g c17086g) {
        Objects.requireNonNull(c17086g);
        return new C17335v(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n | EnumC17207V2.f50079t, c17086g, 0);
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: b */
    public final DoubleStream mo56337b() {
        Objects.requireNonNull(null);
        return new C17315r(this, EnumC17207V2.f50079t, 2);
    }

    @Override // p315j$.util.stream.DoubleStream
    public final DoubleStream peek(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        return new C17335v(this, doubleConsumer);
    }

    @Override // p315j$.util.stream.DoubleStream
    public final DoubleStream limit(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException(Long.toString(j11));
        }
        return AbstractC17327t1.m56533v0(this, 0L, j11);
    }

    @Override // p315j$.util.stream.DoubleStream
    public final DoubleStream skip(long j11) {
        if (j11 >= 0) {
            return j11 == 0 ? this : AbstractC17327t1.m56533v0(this, j11, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j11));
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: a */
    public final DoubleStream mo56336a() {
        int i11 = AbstractC17234a4.f50132a;
        Objects.requireNonNull(null);
        return new C17108B2(this, AbstractC17234a4.f50132a, 1);
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: c */
    public final DoubleStream mo56338c() {
        int i11 = AbstractC17234a4.f50132a;
        Objects.requireNonNull(null);
        return new C17108B2(this, AbstractC17234a4.f50133b, 2);
    }

    @Override // p315j$.util.stream.DoubleStream
    public final DoubleStream distinct() {
        return ((AbstractC17238b2) boxed()).distinct().mapToDouble(new C17295n(1));
    }

    @Override // p315j$.util.stream.DoubleStream
    public final double sum() {
        double[] dArr = (double[]) collect(new C17295n(4), new C17295n(5), new C16944d(23));
        Set set = Collectors.f49916a;
        double d11 = dArr[0] + dArr[1];
        double d12 = dArr[dArr.length - 1];
        return (Double.isNaN(d11) && Double.isInfinite(d12)) ? d12 : d11;
    }

    @Override // p315j$.util.stream.DoubleStream
    public final C17092l min() {
        return reduce(new C16944d(24));
    }

    @Override // p315j$.util.stream.DoubleStream
    public final C17092l max() {
        return reduce(new C17295n(3));
    }

    @Override // p315j$.util.stream.DoubleStream
    public final C17092l average() {
        double[] dArr = (double[]) collect(new C16944d(25), new C16944d(26), new C16944d(27));
        if (dArr[2] <= 0.0d) {
            return C17092l.f49877c;
        }
        Set set = Collectors.f49916a;
        double d11 = dArr[0] + dArr[1];
        double d12 = dArr[dArr.length - 1];
        if (Double.isNaN(d11) && Double.isInfinite(d12)) {
            d11 = d12;
        }
        return new C17092l(d11 / dArr[2]);
    }

    @Override // p315j$.util.stream.DoubleStream
    public final C17088h summaryStatistics() {
        return (C17088h) collect(new C16944d(13), new C16944d(28), new C16944d(29));
    }

    @Override // p315j$.util.stream.DoubleStream
    public final Object collect(Supplier supplier, ObjDoubleConsumer objDoubleConsumer, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        C17300o c17300o = new C17300o(biConsumer, 0);
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(objDoubleConsumer);
        Objects.requireNonNull(c17300o);
        return m56448H0(new C17352y1(EnumC17212W2.DOUBLE_VALUE, c17300o, objDoubleConsumer, supplier, 1));
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: m */
    public final boolean mo56341m() {
        return ((Boolean) m56448H0(AbstractC17327t1.m56532u0(EnumC17316r0.ANY))).booleanValue();
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: s */
    public final boolean mo56342s() {
        return ((Boolean) m56448H0(AbstractC17327t1.m56532u0(EnumC17316r0.ALL))).booleanValue();
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: A */
    public final boolean mo56335A() {
        return ((Boolean) m56448H0(AbstractC17327t1.m56532u0(EnumC17316r0.NONE))).booleanValue();
    }

    @Override // p315j$.util.stream.DoubleStream
    public final double[] toArray() {
        return (double[]) AbstractC17327t1.m56525n0((InterfaceC17351y0) m56449I0(new C17295n(2))).mo56361b();
    }

    @Override // p315j$.util.stream.DoubleStream
    public final double reduce(double d11, DoubleBinaryOperator doubleBinaryOperator) {
        Objects.requireNonNull(doubleBinaryOperator);
        return ((Double) m56448H0(new C17112C1(EnumC17212W2.DOUBLE_VALUE, doubleBinaryOperator, d11))).doubleValue();
    }

    @Override // p315j$.util.stream.DoubleStream
    public final C17092l reduce(DoubleBinaryOperator doubleBinaryOperator) {
        Objects.requireNonNull(doubleBinaryOperator);
        return (C17092l) m56448H0(new C17342w1(EnumC17212W2.DOUBLE_VALUE, doubleBinaryOperator, 1));
    }

    @Override // p315j$.util.stream.DoubleStream
    public final long count() {
        return ((Long) m56448H0(new C17102A1(1))).longValue();
    }
}
