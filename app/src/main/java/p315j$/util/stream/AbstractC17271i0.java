package p315j$.util.stream;

import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.IntFunction;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import p315j$.time.C16944d;
import p315j$.util.C17037O;
import p315j$.util.C17091k;
import p315j$.util.C17092l;
import p315j$.util.C17094n;
import p315j$.util.C17361u;
import p315j$.util.InterfaceC17030H;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.function.C17086g;

/* renamed from: j$.util.stream.i0 */
/* loaded from: classes2.dex */
public abstract class AbstractC17271i0 extends AbstractC17229a implements LongStream {
    @Override // p315j$.util.stream.LongStream
    public final C17094n findAny() {
        return (C17094n) m56448H0(C17125F.f49933d);
    }

    @Override // p315j$.util.stream.LongStream
    public final C17094n findFirst() {
        return (C17094n) m56448H0(C17125F.f49932c);
    }

    @Override // p315j$.util.stream.LongStream
    public final LongStream sorted() {
        return new C17118D2(this, EnumC17207V2.f50076q | EnumC17207V2.f50074o, 0);
    }

    public void forEach(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        m56448H0(new C17160M(longConsumer, false));
    }

    public void forEachOrdered(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        m56448H0(new C17160M(longConsumer, true));
    }

    /* renamed from: U0 */
    public static InterfaceC17030H m56468U0(Spliterator spliterator) {
        if (spliterator instanceof InterfaceC17030H) {
            return (InterfaceC17030H) spliterator;
        }
        if (AbstractC17144I3.f49969a) {
            AbstractC17144I3.m56381a(AbstractC17229a.class, "using LongStream.adapt(Spliterator<Long> s)");
            throw null;
        }
        throw new UnsupportedOperationException("LongStream.adapt(Spliterator<Long> s)");
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: L0 */
    public final EnumC17212W2 mo56442L0() {
        return EnumC17212W2.LONG_VALUE;
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: J0 */
    public final InterfaceC17121E0 mo56440J0(AbstractC17229a abstractC17229a, Spliterator spliterator, boolean z11, IntFunction intFunction) {
        return AbstractC17327t1.m56519d0(abstractC17229a, spliterator, z11);
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: T0 */
    public final Spliterator mo56443T0(AbstractC17229a abstractC17229a, Supplier supplier, boolean z11) {
        return new C17309p3(abstractC17229a, supplier, z11);
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: K0 */
    public final boolean mo56441K0(Spliterator spliterator, InterfaceC17278j2 interfaceC17278j2) {
        LongConsumer c17361u;
        boolean zMo56350e;
        InterfaceC17030H interfaceC17030HM56468U0 = m56468U0(spliterator);
        if (interfaceC17278j2 instanceof LongConsumer) {
            c17361u = (LongConsumer) interfaceC17278j2;
        } else {
            if (AbstractC17144I3.f49969a) {
                AbstractC17144I3.m56381a(AbstractC17229a.class, "using LongStream.adapt(Sink<Long> s)");
                throw null;
            }
            Objects.requireNonNull(interfaceC17278j2);
            c17361u = new C17361u(interfaceC17278j2, 1);
        }
        do {
            zMo56350e = interfaceC17278j2.mo56350e();
            if (zMo56350e) {
                break;
            }
        } while (interfaceC17030HM56468U0.tryAdvance(c17361u));
        return zMo56350e;
    }

    @Override // p315j$.util.stream.AbstractC17327t1
    /* renamed from: A0 */
    public final InterfaceC17341w0 mo56439A0(long j11, IntFunction intFunction) {
        return AbstractC17327t1.m56531t0(j11);
    }

    @Override // p315j$.util.stream.BaseStream
    /* renamed from: iterator */
    public final Iterator<Long> iterator2() {
        InterfaceC17030H interfaceC17030HSpliterator = spliterator();
        Objects.requireNonNull(interfaceC17030HSpliterator);
        return new C17037O(interfaceC17030HSpliterator);
    }

    @Override // p315j$.util.stream.AbstractC17229a, p315j$.util.stream.BaseStream
    public final InterfaceC17030H spliterator() {
        return m56468U0(super.spliterator());
    }

    @Override // p315j$.util.stream.LongStream
    public final DoubleStream asDoubleStream() {
        return new C17315r(this, EnumC17207V2.f50073n, 5);
    }

    @Override // p315j$.util.stream.LongStream
    public final Stream boxed() {
        return new C17310q(this, 0, new C17230a0(1), 2);
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: e */
    public final LongStream mo56401e() {
        Objects.requireNonNull(null);
        return new C17325t(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n, 3);
    }

    @Override // p315j$.util.stream.LongStream
    public final Stream mapToObj(LongFunction longFunction) {
        Objects.requireNonNull(longFunction);
        return new C17310q(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n, longFunction, 2);
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: z */
    public final IntStream mo56406z() {
        Objects.requireNonNull(null);
        return new C17320s(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n, 4);
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: j */
    public final DoubleStream mo56402j() {
        Objects.requireNonNull(null);
        return new C17315r(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n, 6);
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: d */
    public final LongStream mo56400d(C17086g c17086g) {
        Objects.requireNonNull(c17086g);
        return new C17251e0(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n | EnumC17207V2.f50079t, c17086g, 0);
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: b */
    public final LongStream mo56398b() {
        Objects.requireNonNull(null);
        return new C17325t(this, EnumC17207V2.f50079t, 5);
    }

    @Override // p315j$.util.stream.LongStream
    public final LongStream peek(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        return new C17251e0(this, longConsumer);
    }

    @Override // p315j$.util.stream.LongStream
    public final LongStream limit(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException(Long.toString(j11));
        }
        return AbstractC17327t1.m56537z0(this, 0L, j11);
    }

    @Override // p315j$.util.stream.LongStream
    public final LongStream skip(long j11) {
        if (j11 >= 0) {
            return j11 == 0 ? this : AbstractC17327t1.m56537z0(this, j11, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j11));
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: a */
    public final LongStream mo56397a() {
        int i11 = AbstractC17234a4.f50132a;
        Objects.requireNonNull(null);
        return new C17118D2(this, AbstractC17234a4.f50132a, 1);
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: c */
    public final LongStream mo56399c() {
        int i11 = AbstractC17234a4.f50132a;
        Objects.requireNonNull(null);
        return new C17118D2(this, AbstractC17234a4.f50133b, 2);
    }

    @Override // p315j$.util.stream.LongStream
    public final LongStream distinct() {
        return ((AbstractC17238b2) boxed()).distinct().mapToLong(new C17295n(28));
    }

    @Override // p315j$.util.stream.LongStream
    public final long sum() {
        return reduce(0L, new C17230a0(6));
    }

    @Override // p315j$.util.stream.LongStream
    public final C17094n min() {
        return reduce(new C17295n(27));
    }

    @Override // p315j$.util.stream.LongStream
    public final C17094n max() {
        return reduce(new C17230a0(5));
    }

    @Override // p315j$.util.stream.LongStream
    public final C17092l average() {
        long j11 = ((long[]) collect(new C17230a0(2), new C17230a0(3), new C17230a0(4)))[0];
        return j11 > 0 ? new C17092l(r0[1] / j11) : C17092l.f49877c;
    }

    @Override // p315j$.util.stream.LongStream
    public final long reduce(long j11, LongBinaryOperator longBinaryOperator) {
        Objects.requireNonNull(longBinaryOperator);
        return ((Long) m56448H0(new C17332u1(EnumC17212W2.LONG_VALUE, longBinaryOperator, j11))).longValue();
    }

    @Override // p315j$.util.stream.LongStream
    public final C17091k summaryStatistics() {
        return (C17091k) collect(new C16944d(17), new C17295n(26), new C17295n(29));
    }

    @Override // p315j$.util.stream.LongStream
    public final Object collect(Supplier supplier, ObjLongConsumer objLongConsumer, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        C17300o c17300o = new C17300o(biConsumer, 2);
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(objLongConsumer);
        Objects.requireNonNull(c17300o);
        return m56448H0(new C17352y1(EnumC17212W2.LONG_VALUE, c17300o, objLongConsumer, supplier, 0));
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: o */
    public final boolean mo56404o() {
        return ((Boolean) m56448H0(AbstractC17327t1.m56536y0(EnumC17316r0.ANY))).booleanValue();
    }

    @Override // p315j$.util.stream.LongStream
    public final C17094n reduce(LongBinaryOperator longBinaryOperator) {
        Objects.requireNonNull(longBinaryOperator);
        return (C17094n) m56448H0(new C17342w1(EnumC17212W2.LONG_VALUE, longBinaryOperator, 0));
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: v */
    public final boolean mo56405v() {
        return ((Boolean) m56448H0(AbstractC17327t1.m56536y0(EnumC17316r0.ALL))).booleanValue();
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: l */
    public final boolean mo56403l() {
        return ((Boolean) m56448H0(AbstractC17327t1.m56536y0(EnumC17316r0.NONE))).booleanValue();
    }

    @Override // p315j$.util.stream.LongStream
    public final long[] toArray() {
        return (long[]) AbstractC17327t1.m56527p0((InterfaceC17111C0) m56449I0(new C17230a0(0))).mo56361b();
    }

    @Override // p315j$.util.stream.LongStream
    public final long count() {
        return ((Long) m56448H0(new C17102A1(0))).longValue();
    }
}
