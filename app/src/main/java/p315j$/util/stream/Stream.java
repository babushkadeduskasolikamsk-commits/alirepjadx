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
import java.util.stream.BaseStream;
import java.util.stream.Collector;
import java.util.stream.DoubleStream;
import java.util.stream.LongStream;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17034L;
import p315j$.util.Optional;
import p315j$.util.Spliterator;
import p315j$.util.function.C17086g;
import p315j$.util.stream.IntStream;

/* loaded from: classes2.dex */
public interface Stream<T> extends BaseStream<T, Stream<T>> {

    public final /* synthetic */ class VivifiedWrapper implements Stream {

        /* renamed from: a */
        public final /* synthetic */ java.util.stream.Stream f50040a;

        public /* synthetic */ VivifiedWrapper(java.util.stream.Stream stream) {
            this.f50040a = stream;
        }

        public static /* synthetic */ Stream convert(java.util.stream.Stream stream) {
            if (stream == null) {
                return null;
            }
            return stream instanceof Wrapper ? Stream.this : new VivifiedWrapper(stream);
        }

        @Override // p315j$.util.stream.Stream
        /* renamed from: B */
        public final /* synthetic */ IntStream mo56418B(C17086g c17086g) {
            return IntStream.VivifiedWrapper.convert(this.f50040a.flatMapToInt(AbstractC17327t1.m56529r0(c17086g)));
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ boolean allMatch(Predicate predicate) {
            return this.f50040a.allMatch(predicate);
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ boolean anyMatch(Predicate predicate) {
            return this.f50040a.anyMatch(predicate);
        }

        @Override // java.lang.AutoCloseable
        public final /* synthetic */ void close() {
            this.f50040a.close();
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Object collect(Collector collector) {
            return this.f50040a.collect(collector == null ? null : collector instanceof C17265h ? ((C17265h) collector).f50164a : new C17270i(collector));
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Object collect(Supplier supplier, BiConsumer biConsumer, BiConsumer biConsumer2) {
            return this.f50040a.collect(supplier, biConsumer, biConsumer2);
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ long count() {
            return this.f50040a.count();
        }

        @Override // p315j$.util.stream.Stream
        /* renamed from: d */
        public final /* synthetic */ Stream mo56419d(C17086g c17086g) {
            return convert(this.f50040a.flatMap(AbstractC17327t1.m56529r0(c17086g)));
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Stream distinct() {
            return convert(this.f50040a.distinct());
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Stream dropWhile(Predicate predicate) {
            return convert(this.f50040a.dropWhile(predicate));
        }

        public final /* synthetic */ boolean equals(Object obj) {
            java.util.stream.Stream stream = this.f50040a;
            if (obj instanceof VivifiedWrapper) {
                obj = ((VivifiedWrapper) obj).f50040a;
            }
            return stream.equals(obj);
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Stream filter(Predicate predicate) {
            return convert(this.f50040a.filter(predicate));
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Optional findAny() {
            return AbstractC16906a.m55922E(this.f50040a.findAny());
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Optional findFirst() {
            return AbstractC16906a.m55922E(this.f50040a.findFirst());
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ void forEach(Consumer consumer) {
            this.f50040a.forEach(consumer);
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ void forEachOrdered(Consumer consumer) {
            this.f50040a.forEachOrdered(consumer);
        }

        public final /* synthetic */ int hashCode() {
            return this.f50040a.hashCode();
        }

        @Override // p315j$.util.stream.BaseStream
        public final /* synthetic */ boolean isParallel() {
            return this.f50040a.isParallel();
        }

        @Override // p315j$.util.stream.BaseStream
        public final /* synthetic */ Iterator iterator() {
            return this.f50040a.iterator();
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Stream limit(long j11) {
            return convert(this.f50040a.limit(j11));
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Stream map(Function function) {
            return convert(this.f50040a.map(function));
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ DoubleStream mapToDouble(ToDoubleFunction toDoubleFunction) {
            return C17100A.m56334f(this.f50040a.mapToDouble(toDoubleFunction));
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ IntStream mapToInt(ToIntFunction toIntFunction) {
            return IntStream.VivifiedWrapper.convert(this.f50040a.mapToInt(toIntFunction));
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ LongStream mapToLong(ToLongFunction toLongFunction) {
            return C17276j0.m56470f(this.f50040a.mapToLong(toLongFunction));
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Optional max(Comparator comparator) {
            return AbstractC16906a.m55922E(this.f50040a.max(comparator));
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Optional min(Comparator comparator) {
            return AbstractC16906a.m55922E(this.f50040a.min(comparator));
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ boolean noneMatch(Predicate predicate) {
            return this.f50040a.noneMatch(predicate);
        }

        @Override // p315j$.util.stream.BaseStream
        public final /* synthetic */ BaseStream onClose(Runnable runnable) {
            return C17250e.m56463f(this.f50040a.onClose(runnable));
        }

        @Override // p315j$.util.stream.BaseStream
        public final /* synthetic */ BaseStream parallel() {
            return C17250e.m56463f(this.f50040a.parallel());
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Stream peek(Consumer consumer) {
            return convert(this.f50040a.peek(consumer));
        }

        @Override // p315j$.util.stream.Stream
        /* renamed from: q */
        public final /* synthetic */ LongStream mo56420q(C17086g c17086g) {
            return C17276j0.m56470f(this.f50040a.flatMapToLong(AbstractC17327t1.m56529r0(c17086g)));
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Optional reduce(BinaryOperator binaryOperator) {
            return AbstractC16906a.m55922E(this.f50040a.reduce(binaryOperator));
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Object reduce(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
            return this.f50040a.reduce(obj, biFunction, binaryOperator);
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Object reduce(Object obj, BinaryOperator binaryOperator) {
            return this.f50040a.reduce(obj, binaryOperator);
        }

        @Override // p315j$.util.stream.BaseStream
        public final /* synthetic */ BaseStream sequential() {
            return C17250e.m56463f(this.f50040a.sequential());
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Stream skip(long j11) {
            return convert(this.f50040a.skip(j11));
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Stream sorted() {
            return convert(this.f50040a.sorted());
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Stream sorted(Comparator comparator) {
            return convert(this.f50040a.sorted(comparator));
        }

        @Override // p315j$.util.stream.BaseStream
        public final /* synthetic */ Spliterator spliterator() {
            return C17034L.m56280a(this.f50040a.spliterator());
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Stream takeWhile(Predicate predicate) {
            return convert(this.f50040a.takeWhile(predicate));
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Object[] toArray() {
            return this.f50040a.toArray();
        }

        @Override // p315j$.util.stream.Stream
        public final /* synthetic */ Object[] toArray(IntFunction intFunction) {
            return this.f50040a.toArray(intFunction);
        }

        @Override // p315j$.util.stream.BaseStream
        public final /* synthetic */ BaseStream unordered() {
            return C17250e.m56463f(this.f50040a.unordered());
        }

        @Override // p315j$.util.stream.Stream
        /* renamed from: y */
        public final /* synthetic */ DoubleStream mo56421y(C17086g c17086g) {
            return C17100A.m56334f(this.f50040a.flatMapToDouble(AbstractC17327t1.m56529r0(c17086g)));
        }
    }

    public final /* synthetic */ class Wrapper implements java.util.stream.Stream {
        public /* synthetic */ Wrapper() {
        }

        public static /* synthetic */ java.util.stream.Stream convert(Stream stream) {
            if (stream == null) {
                return null;
            }
            return stream instanceof VivifiedWrapper ? ((VivifiedWrapper) stream).f50040a : new Wrapper();
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ boolean allMatch(Predicate predicate) {
            return Stream.this.allMatch(predicate);
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ boolean anyMatch(Predicate predicate) {
            return Stream.this.anyMatch(predicate);
        }

        @Override // java.util.stream.BaseStream, java.lang.AutoCloseable
        public final /* synthetic */ void close() throws Exception {
            Stream.this.close();
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ Object collect(Supplier supplier, BiConsumer biConsumer, BiConsumer biConsumer2) {
            return Stream.this.collect(supplier, biConsumer, biConsumer2);
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ Object collect(Collector collector) {
            return Stream.this.collect(collector == null ? null : collector instanceof C17270i ? ((C17270i) collector).f50170a : new C17265h(collector));
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ long count() {
            return Stream.this.count();
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.stream.Stream distinct() {
            return convert(Stream.this.distinct());
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.stream.Stream dropWhile(Predicate predicate) {
            return convert(Stream.this.dropWhile(predicate));
        }

        public final /* synthetic */ boolean equals(Object obj) {
            Stream stream = Stream.this;
            if (obj instanceof Wrapper) {
                obj = Stream.this;
            }
            return stream.equals(obj);
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.stream.Stream filter(Predicate predicate) {
            return convert(Stream.this.filter(predicate));
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.Optional findAny() {
            return AbstractC16906a.m55926I(Stream.this.findAny());
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.Optional findFirst() {
            return AbstractC16906a.m55926I(Stream.this.findFirst());
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.stream.Stream flatMap(Function function) {
            return convert(Stream.this.mo56419d(AbstractC17327t1.m56529r0(function)));
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ DoubleStream flatMapToDouble(Function function) {
            return C17105B.m56348f(Stream.this.mo56421y(AbstractC17327t1.m56529r0(function)));
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.stream.IntStream flatMapToInt(Function function) {
            return IntStream.Wrapper.convert(Stream.this.mo56418B(AbstractC17327t1.m56529r0(function)));
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ LongStream flatMapToLong(Function function) {
            return C17281k0.m56471f(Stream.this.mo56420q(AbstractC17327t1.m56529r0(function)));
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ void forEach(Consumer consumer) {
            Stream.this.forEach(consumer);
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ void forEachOrdered(Consumer consumer) {
            Stream.this.forEachOrdered(consumer);
        }

        public final /* synthetic */ int hashCode() {
            return Stream.this.hashCode();
        }

        @Override // java.util.stream.BaseStream
        public final /* synthetic */ boolean isParallel() {
            return Stream.this.isParallel();
        }

        @Override // java.util.stream.BaseStream
        public final /* synthetic */ Iterator iterator() {
            return Stream.this.iterator();
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.stream.Stream limit(long j11) {
            return convert(Stream.this.limit(j11));
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.stream.Stream map(Function function) {
            return convert(Stream.this.map(function));
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ DoubleStream mapToDouble(ToDoubleFunction toDoubleFunction) {
            return C17105B.m56348f(Stream.this.mapToDouble(toDoubleFunction));
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.stream.IntStream mapToInt(ToIntFunction toIntFunction) {
            return IntStream.Wrapper.convert(Stream.this.mapToInt(toIntFunction));
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ LongStream mapToLong(ToLongFunction toLongFunction) {
            return C17281k0.m56471f(Stream.this.mapToLong(toLongFunction));
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.Optional max(Comparator comparator) {
            return AbstractC16906a.m55926I(Stream.this.max(comparator));
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.Optional min(Comparator comparator) {
            return AbstractC16906a.m55926I(Stream.this.min(comparator));
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ boolean noneMatch(Predicate predicate) {
            return Stream.this.noneMatch(predicate);
        }

        @Override // java.util.stream.BaseStream
        public final /* synthetic */ BaseStream onClose(Runnable runnable) {
            return C17255f.m56464f(Stream.this.onClose(runnable));
        }

        @Override // java.util.stream.BaseStream
        public final /* synthetic */ BaseStream parallel() {
            return C17255f.m56464f(Stream.this.parallel());
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.stream.Stream peek(Consumer consumer) {
            return convert(Stream.this.peek(consumer));
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ Object reduce(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
            return Stream.this.reduce(obj, biFunction, binaryOperator);
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ Object reduce(Object obj, BinaryOperator binaryOperator) {
            return Stream.this.reduce(obj, binaryOperator);
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.Optional reduce(BinaryOperator binaryOperator) {
            return AbstractC16906a.m55926I(Stream.this.reduce(binaryOperator));
        }

        @Override // java.util.stream.BaseStream
        public final /* synthetic */ BaseStream sequential() {
            return C17255f.m56464f(Stream.this.sequential());
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.stream.Stream skip(long j11) {
            return convert(Stream.this.skip(j11));
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.stream.Stream sorted() {
            return convert(Stream.this.sorted());
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.stream.Stream sorted(Comparator comparator) {
            return convert(Stream.this.sorted(comparator));
        }

        @Override // java.util.stream.BaseStream
        public final /* synthetic */ java.util.Spliterator spliterator() {
            return Spliterator.Wrapper.convert(Stream.this.spliterator());
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ java.util.stream.Stream takeWhile(Predicate predicate) {
            return convert(Stream.this.takeWhile(predicate));
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ Object[] toArray() {
            return Stream.this.toArray();
        }

        @Override // java.util.stream.Stream
        public final /* synthetic */ Object[] toArray(IntFunction intFunction) {
            return Stream.this.toArray(intFunction);
        }

        @Override // java.util.stream.BaseStream
        public final /* synthetic */ BaseStream unordered() {
            return C17255f.m56464f(Stream.this.unordered());
        }
    }

    /* renamed from: B */
    IntStream mo56418B(C17086g c17086g);

    boolean allMatch(Predicate predicate);

    boolean anyMatch(Predicate predicate);

    <R, A> R collect(Collector<? super T, A, R> collector);

    Object collect(Supplier supplier, BiConsumer biConsumer, BiConsumer biConsumer2);

    long count();

    /* renamed from: d */
    Stream mo56419d(C17086g c17086g);

    Stream distinct();

    Stream dropWhile(Predicate predicate);

    Stream filter(Predicate predicate);

    Optional findAny();

    Optional findFirst();

    void forEach(Consumer<? super T> consumer);

    void forEachOrdered(Consumer consumer);

    Stream limit(long j11);

    Stream map(Function function);

    DoubleStream mapToDouble(ToDoubleFunction toDoubleFunction);

    IntStream mapToInt(ToIntFunction toIntFunction);

    LongStream mapToLong(ToLongFunction toLongFunction);

    Optional max(Comparator comparator);

    Optional min(Comparator comparator);

    boolean noneMatch(Predicate predicate);

    Stream peek(Consumer consumer);

    /* renamed from: q */
    LongStream mo56420q(C17086g c17086g);

    Optional reduce(BinaryOperator binaryOperator);

    Object reduce(Object obj, BiFunction biFunction, BinaryOperator binaryOperator);

    Object reduce(Object obj, BinaryOperator binaryOperator);

    Stream skip(long j11);

    Stream sorted();

    Stream sorted(Comparator comparator);

    Stream takeWhile(Predicate predicate);

    Object[] toArray();

    Object[] toArray(IntFunction intFunction);

    /* renamed from: y */
    DoubleStream mo56421y(C17086g c17086g);
}
