package p315j$.util.stream;

import java.util.Comparator;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import p315j$.util.C17035M;
import p315j$.util.Objects;
import p315j$.util.Optional;
import p315j$.util.Spliterator;
import p315j$.util.concurrent.C17072t;
import p315j$.util.function.C17080a;
import p315j$.util.function.C17086g;

/* renamed from: j$.util.stream.b2 */
/* loaded from: classes2.dex */
public abstract class AbstractC17238b2 extends AbstractC17229a implements Stream {
    @Override // p315j$.util.stream.Stream
    public final Stream sorted() {
        return new C17123E2(this);
    }

    @Override // p315j$.util.stream.Stream
    public final Stream distinct() {
        return new C17290m(this, EnumC17207V2.f50072m | EnumC17207V2.f50079t);
    }

    @Override // p315j$.util.stream.Stream
    public final Optional min(Comparator comparator) {
        Objects.requireNonNull(comparator);
        return reduce(new C17080a(comparator, 1));
    }

    @Override // p315j$.util.stream.Stream
    public final Optional findAny() {
        return (Optional) m56448H0(C17130G.f49943d);
    }

    @Override // p315j$.util.stream.Stream
    public final Optional findFirst() {
        return (Optional) m56448H0(C17130G.f49942c);
    }

    @Override // p315j$.util.stream.Stream
    public final Stream sorted(Comparator comparator) {
        return new C17123E2(this, comparator);
    }

    @Override // p315j$.util.stream.Stream
    public final Object reduce(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
        Objects.requireNonNull(biFunction);
        Objects.requireNonNull(binaryOperator);
        return m56448H0(new C17352y1(EnumC17212W2.REFERENCE, binaryOperator, biFunction, obj, 2));
    }

    @Override // p315j$.util.stream.Stream
    public final Object reduce(Object obj, BinaryOperator binaryOperator) {
        Objects.requireNonNull(binaryOperator);
        Objects.requireNonNull(binaryOperator);
        return m56448H0(new C17352y1(EnumC17212W2.REFERENCE, binaryOperator, binaryOperator, obj, 2));
    }

    public void forEach(Consumer consumer) {
        Objects.requireNonNull(consumer);
        m56448H0(new C17165N(consumer, false));
    }

    public void forEachOrdered(Consumer consumer) {
        Objects.requireNonNull(consumer);
        m56448H0(new C17165N(consumer, true));
    }

    @Override // p315j$.util.stream.Stream
    public final Optional max(Comparator comparator) {
        Objects.requireNonNull(comparator);
        return reduce(new C17080a(comparator, 0));
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: L0 */
    public final EnumC17212W2 mo56442L0() {
        return EnumC17212W2.REFERENCE;
    }

    @Override // p315j$.util.stream.Stream
    public final Optional reduce(BinaryOperator binaryOperator) {
        Objects.requireNonNull(binaryOperator);
        return (Optional) m56448H0(new C17342w1(EnumC17212W2.REFERENCE, binaryOperator, 2));
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: J0 */
    public final InterfaceC17121E0 mo56440J0(AbstractC17229a abstractC17229a, Spliterator spliterator, boolean z11, IntFunction intFunction) {
        return AbstractC17327t1.m56516a0(abstractC17229a, spliterator, z11, intFunction);
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: T0 */
    public final Spliterator mo56443T0(AbstractC17229a abstractC17229a, Supplier supplier, boolean z11) {
        return new C17124E3(abstractC17229a, supplier, z11);
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: M0 */
    public final Spliterator mo56430M0(Supplier supplier) {
        return new C17274i3(supplier);
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: K0 */
    public final boolean mo56441K0(Spliterator spliterator, InterfaceC17278j2 interfaceC17278j2) {
        boolean zMo56350e;
        do {
            zMo56350e = interfaceC17278j2.mo56350e();
            if (zMo56350e) {
                break;
            }
        } while (spliterator.tryAdvance(interfaceC17278j2));
        return zMo56350e;
    }

    @Override // p315j$.util.stream.AbstractC17327t1
    /* renamed from: A0 */
    public final InterfaceC17341w0 mo56439A0(long j11, IntFunction intFunction) {
        return AbstractC17327t1.m56514Y(j11, intFunction);
    }

    @Override // p315j$.util.stream.BaseStream
    public final Iterator iterator() {
        Spliterator spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new C17035M(spliterator);
    }

    @Override // p315j$.util.stream.Stream
    public final Stream filter(Predicate predicate) {
        Objects.requireNonNull(predicate);
        return new C17310q(this, EnumC17207V2.f50079t, predicate, 4);
    }

    @Override // p315j$.util.stream.Stream
    public final Stream map(Function function) {
        Objects.requireNonNull(function);
        return new C17310q(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n, function, 5);
    }

    @Override // p315j$.util.stream.Stream
    public final IntStream mapToInt(ToIntFunction toIntFunction) {
        Objects.requireNonNull(toIntFunction);
        return new C17194T(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n, toIntFunction, 2);
    }

    @Override // p315j$.util.stream.Stream
    public final Object collect(Supplier supplier, BiConsumer biConsumer, BiConsumer biConsumer2) {
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(biConsumer);
        Objects.requireNonNull(biConsumer2);
        return m56448H0(new C17352y1(EnumC17212W2.REFERENCE, biConsumer2, biConsumer, supplier, 3));
    }

    @Override // p315j$.util.stream.Stream
    public final LongStream mapToLong(ToLongFunction toLongFunction) {
        Objects.requireNonNull(toLongFunction);
        return new C17251e0(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n, toLongFunction, 3);
    }

    @Override // p315j$.util.stream.Stream
    public final DoubleStream mapToDouble(ToDoubleFunction toDoubleFunction) {
        Objects.requireNonNull(toDoubleFunction);
        return new C17335v(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n, toDoubleFunction, 2);
    }

    @Override // p315j$.util.stream.Stream
    public final long count() {
        return ((Long) m56448H0(new C17102A1(2))).longValue();
    }

    @Override // p315j$.util.stream.Stream
    /* renamed from: d */
    public final Stream mo56419d(C17086g c17086g) {
        Objects.requireNonNull(c17086g);
        return new C17310q(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n | EnumC17207V2.f50079t, c17086g, 6);
    }

    @Override // p315j$.util.stream.Stream
    /* renamed from: B */
    public final IntStream mo56418B(C17086g c17086g) {
        Objects.requireNonNull(c17086g);
        return new C17194T(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n | EnumC17207V2.f50079t, c17086g, 3);
    }

    @Override // p315j$.util.stream.Stream
    /* renamed from: y */
    public final DoubleStream mo56421y(C17086g c17086g) {
        Objects.requireNonNull(c17086g);
        return new C17335v(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n | EnumC17207V2.f50079t, c17086g, 3);
    }

    @Override // p315j$.util.stream.Stream
    public final Object collect(Collector collector) {
        Collector collector2;
        Object objM56448H0;
        if (!this.f50118h.f50129s || !collector.characteristics().contains(EnumC17260g.CONCURRENT) || (EnumC17207V2.ORDERED.m56428m(this.f50123m) && !collector.characteristics().contains(EnumC17260g.UNORDERED))) {
            Supplier supplier = ((Collector) Objects.requireNonNull(collector)).supplier();
            collector2 = collector;
            objM56448H0 = m56448H0(new C17127F1(EnumC17212W2.REFERENCE, collector.combiner(), collector.accumulator(), supplier, collector2));
        } else {
            objM56448H0 = collector.supplier().get();
            forEach(new C17072t(7, collector.accumulator(), objM56448H0));
            collector2 = collector;
        }
        return collector2.characteristics().contains(EnumC17260g.IDENTITY_FINISH) ? objM56448H0 : collector2.finisher().apply(objM56448H0);
    }

    @Override // p315j$.util.stream.Stream
    /* renamed from: q */
    public final LongStream mo56420q(C17086g c17086g) {
        Objects.requireNonNull(c17086g);
        return new C17251e0(this, EnumC17207V2.f50075p | EnumC17207V2.f50073n | EnumC17207V2.f50079t, c17086g, 2);
    }

    @Override // p315j$.util.stream.Stream
    public final Stream peek(Consumer consumer) {
        Objects.requireNonNull(consumer);
        return new C17310q(this, consumer);
    }

    @Override // p315j$.util.stream.Stream
    public final Stream limit(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException(Long.toString(j11));
        }
        return AbstractC17327t1.m56492C0(this, 0L, j11);
    }

    @Override // p315j$.util.stream.Stream
    public final Stream skip(long j11) {
        if (j11 >= 0) {
            return j11 == 0 ? this : AbstractC17327t1.m56492C0(this, j11, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j11));
    }

    @Override // p315j$.util.stream.Stream
    public final Stream takeWhile(Predicate predicate) {
        int i11 = AbstractC17234a4.f50132a;
        Objects.requireNonNull(predicate);
        return new C17149J3(this, AbstractC17234a4.f50132a, predicate, 0);
    }

    @Override // p315j$.util.stream.Stream
    public final Stream dropWhile(Predicate predicate) {
        int i11 = AbstractC17234a4.f50132a;
        Objects.requireNonNull(predicate);
        return new C17149J3(this, AbstractC17234a4.f50133b, predicate, 1);
    }

    @Override // p315j$.util.stream.Stream
    public final Object[] toArray(IntFunction intFunction) {
        return AbstractC17327t1.m56524m0(m56449I0(intFunction), intFunction).mo56370m(intFunction);
    }

    @Override // p315j$.util.stream.Stream
    public final Object[] toArray() {
        return toArray(new C17230a0(16));
    }

    @Override // p315j$.util.stream.Stream
    public final boolean anyMatch(Predicate predicate) {
        return ((Boolean) m56448H0(AbstractC17327t1.m56490B0(EnumC17316r0.ANY, predicate))).booleanValue();
    }

    @Override // p315j$.util.stream.Stream
    public final boolean allMatch(Predicate predicate) {
        return ((Boolean) m56448H0(AbstractC17327t1.m56490B0(EnumC17316r0.ALL, predicate))).booleanValue();
    }

    @Override // p315j$.util.stream.Stream
    public final boolean noneMatch(Predicate predicate) {
        return ((Boolean) m56448H0(AbstractC17327t1.m56490B0(EnumC17316r0.NONE, predicate))).booleanValue();
    }
}
