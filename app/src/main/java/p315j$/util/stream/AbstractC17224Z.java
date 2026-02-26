package p315j$.util.stream;

import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;
import p315j$.time.C16944d;
import p315j$.util.C17036N;
import p315j$.util.C17089i;
import p315j$.util.C17092l;
import p315j$.util.C17093m;
import p315j$.util.C17098r;
import p315j$.util.InterfaceC17027E;
import p315j$.util.Objects;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.Z */
/* loaded from: classes2.dex */
public abstract class AbstractC17224Z extends AbstractC17229a implements IntStream {
    @Override // p315j$.util.stream.IntStream
    public final C17093m findAny() {
        return (C17093m) m56448H0(C17120E.f49926d);
    }

    @Override // p315j$.util.stream.IntStream
    public final C17093m findFirst() {
        return (C17093m) m56448H0(C17120E.f49925c);
    }

    @Override // p315j$.util.stream.IntStream
    public final IntStream sorted() {
        return new C17113C2(this, EnumC17207V2.f50076q | EnumC17207V2.f50074o, 0);
    }

    public void forEach(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        m56448H0(new C17155L(intConsumer, false));
    }

    public void forEachOrdered(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        m56448H0(new C17155L(intConsumer, true));
    }

    /* renamed from: U0 */
    public static InterfaceC17027E m56438U0(Spliterator spliterator) {
        if (spliterator instanceof InterfaceC17027E) {
            return (InterfaceC17027E) spliterator;
        }
        if (AbstractC17144I3.f49969a) {
            AbstractC17144I3.m56381a(AbstractC17229a.class, "using IntStream.adapt(Spliterator<Integer> s)");
            throw null;
        }
        throw new UnsupportedOperationException("IntStream.adapt(Spliterator<Integer> s)");
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: L0 */
    public final EnumC17212W2 mo56442L0() {
        return EnumC17212W2.INT_VALUE;
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: J0 */
    public final InterfaceC17121E0 mo56440J0(AbstractC17229a abstractC17229a, Spliterator spliterator, boolean z11, IntFunction intFunction) {
        return AbstractC17327t1.m56518c0(abstractC17229a, spliterator, z11);
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: T0 */
    public final Spliterator mo56443T0(AbstractC17229a abstractC17229a, Supplier supplier, boolean z11) {
        return new C17299n3(abstractC17229a, supplier, z11);
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: K0 */
    public final boolean mo56441K0(Spliterator spliterator, InterfaceC17278j2 interfaceC17278j2) {
        IntConsumer c17098r;
        boolean zMo56350e;
        InterfaceC17027E interfaceC17027EM56438U0 = m56438U0(spliterator);
        if (interfaceC17278j2 instanceof IntConsumer) {
            c17098r = (IntConsumer) interfaceC17278j2;
        } else {
            if (AbstractC17144I3.f49969a) {
                AbstractC17144I3.m56381a(AbstractC17229a.class, "using IntStream.adapt(Sink<Integer> s)");
                throw null;
            }
            Objects.requireNonNull(interfaceC17278j2);
            c17098r = new C17098r(interfaceC17278j2, 1);
        }
        do {
            zMo56350e = interfaceC17278j2.mo56350e();
            if (zMo56350e) {
                break;
            }
        } while (interfaceC17027EM56438U0.tryAdvance(c17098r));
        return zMo56350e;
    }

    @Override // p315j$.util.stream.AbstractC17327t1
    /* renamed from: A0 */
    public final InterfaceC17341w0 mo56439A0(long j11, IntFunction intFunction) {
        return AbstractC17327t1.m56530s0(j11);
    }

    @Override // p315j$.util.stream.BaseStream
    /* renamed from: iterator, reason: merged with bridge method [inline-methods] */
    public final Iterator<Integer> iterator2() {
        InterfaceC17027E interfaceC17027ESpliterator = spliterator();
        Objects.requireNonNull(interfaceC17027ESpliterator);
        return new C17036N(interfaceC17027ESpliterator);
    }

    @Override // p315j$.util.stream.AbstractC17229a, p315j$.util.stream.BaseStream
    public final InterfaceC17027E spliterator() {
        return m56438U0(super.spliterator());
    }

    @Override // p315j$.util.stream.IntStream
    public final LongStream asLongStream() {
        return new C17325t(this, 0, 1);
    }

    @Override // p315j$.util.stream.IntStream
    public final DoubleStream asDoubleStream() {
        return new C17315r(this, 0, 3);
    }

    @Override // p315j$.util.stream.IntStream
    public final Stream boxed() {
        return new C17310q(this, 0, new C17295n(17), 1);
    }

    @Override // p315j$.util.stream.IntStream
    /* renamed from: e */
    public final IntStream mo56385e() {
        Objects.requireNonNull(null);
        return new C17320s(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n, 1);
    }

    @Override // p315j$.util.stream.IntStream
    public final Stream mapToObj(IntFunction intFunction) {
        Objects.requireNonNull(intFunction);
        return new C17310q(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n, intFunction, 1);
    }

    @Override // p315j$.util.stream.IntStream
    /* renamed from: k */
    public final LongStream mo56387k() {
        Objects.requireNonNull(null);
        return new C17325t(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n, 2);
    }

    @Override // p315j$.util.stream.IntStream
    /* renamed from: g */
    public final DoubleStream mo56386g() {
        Objects.requireNonNull(null);
        return new C17315r(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n, 4);
    }

    @Override // p315j$.util.stream.IntStream
    public final int reduce(int i11, IntBinaryOperator intBinaryOperator) {
        Objects.requireNonNull(intBinaryOperator);
        return ((Integer) m56448H0(new C17147J1(EnumC17212W2.INT_VALUE, intBinaryOperator, i11))).intValue();
    }

    @Override // p315j$.util.stream.IntStream
    /* renamed from: p */
    public final IntStream mo56389p(C17145J c17145j) {
        Objects.requireNonNull(c17145j);
        return new C17194T(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n | EnumC17207V2.f50079t, c17145j, 1);
    }

    @Override // p315j$.util.stream.IntStream
    public final C17093m reduce(IntBinaryOperator intBinaryOperator) {
        Objects.requireNonNull(intBinaryOperator);
        return (C17093m) m56448H0(new C17342w1(EnumC17212W2.INT_VALUE, intBinaryOperator, 3));
    }

    @Override // p315j$.util.stream.IntStream
    /* renamed from: b */
    public final IntStream mo56383b() {
        Objects.requireNonNull(null);
        return new C17320s(this, EnumC17207V2.f50079t, 3);
    }

    @Override // p315j$.util.stream.IntStream
    public final IntStream peek(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        return new C17194T(this, intConsumer);
    }

    @Override // p315j$.util.stream.IntStream
    public final IntStream limit(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException(Long.toString(j11));
        }
        return AbstractC17327t1.m56535x0(this, 0L, j11);
    }

    @Override // p315j$.util.stream.IntStream
    public final IntStream skip(long j11) {
        if (j11 >= 0) {
            return j11 == 0 ? this : AbstractC17327t1.m56535x0(this, j11, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j11));
    }

    @Override // p315j$.util.stream.IntStream
    /* renamed from: a */
    public final IntStream mo56382a() {
        int i11 = AbstractC17234a4.f50132a;
        Objects.requireNonNull(null);
        return new C17113C2(this, AbstractC17234a4.f50132a, 1);
    }

    @Override // p315j$.util.stream.IntStream
    /* renamed from: c */
    public final IntStream mo56384c() {
        int i11 = AbstractC17234a4.f50132a;
        Objects.requireNonNull(null);
        return new C17113C2(this, AbstractC17234a4.f50133b, 2);
    }

    @Override // p315j$.util.stream.IntStream
    public final long count() {
        return ((Long) m56448H0(new C17102A1(3))).longValue();
    }

    @Override // p315j$.util.stream.IntStream
    public final IntStream distinct() {
        return ((AbstractC17238b2) boxed()).distinct().mapToInt(new C17295n(16));
    }

    @Override // p315j$.util.stream.IntStream
    public final int sum() {
        return reduce(0, new C17295n(21));
    }

    @Override // p315j$.util.stream.IntStream
    public final C17093m min() {
        return reduce(new C17295n(18));
    }

    @Override // p315j$.util.stream.IntStream
    public final C17093m max() {
        return reduce(new C17295n(22));
    }

    @Override // p315j$.util.stream.IntStream
    public final C17092l average() {
        long j11 = ((long[]) collect(new C17295n(23), new C17295n(24), new C17295n(25)))[0];
        return j11 > 0 ? new C17092l(r0[1] / j11) : C17092l.f49877c;
    }

    @Override // p315j$.util.stream.IntStream
    public final C17089i summaryStatistics() {
        return (C17089i) collect(new C16944d(16), new C17295n(19), new C17295n(20));
    }

    @Override // p315j$.util.stream.IntStream
    public final Object collect(Supplier supplier, ObjIntConsumer objIntConsumer, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        C17300o c17300o = new C17300o(biConsumer, 1);
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(objIntConsumer);
        Objects.requireNonNull(c17300o);
        return m56448H0(new C17352y1(EnumC17212W2.INT_VALUE, c17300o, objIntConsumer, supplier, 4));
    }

    @Override // p315j$.util.stream.IntStream
    /* renamed from: w */
    public final boolean mo56391w() {
        return ((Boolean) m56448H0(AbstractC17327t1.m56534w0(EnumC17316r0.ANY))).booleanValue();
    }

    @Override // p315j$.util.stream.IntStream
    /* renamed from: n */
    public final boolean mo56388n() {
        return ((Boolean) m56448H0(AbstractC17327t1.m56534w0(EnumC17316r0.ALL))).booleanValue();
    }

    @Override // p315j$.util.stream.IntStream
    /* renamed from: r */
    public final boolean mo56390r() {
        return ((Boolean) m56448H0(AbstractC17327t1.m56534w0(EnumC17316r0.NONE))).booleanValue();
    }

    @Override // p315j$.util.stream.IntStream
    public final int[] toArray() {
        return (int[]) AbstractC17327t1.m56526o0((InterfaceC17101A0) m56449I0(new C17295n(15))).mo56361b();
    }
}
