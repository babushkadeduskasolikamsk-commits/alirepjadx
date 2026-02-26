package p315j$.util.stream;

import java.util.IntSummaryStatistics;
import java.util.Iterator;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.IntToDoubleFunction;
import java.util.function.IntToLongFunction;
import java.util.function.IntUnaryOperator;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;
import java.util.stream.BaseStream;
import java.util.stream.DoubleStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17025C;
import p315j$.util.C17026D;
import p315j$.util.C17034L;
import p315j$.util.C17089i;
import p315j$.util.C17092l;
import p315j$.util.C17093m;
import p315j$.util.C17099s;
import p315j$.util.C17360t;
import p315j$.util.InterfaceC17027E;
import p315j$.util.Spliterator;
import p315j$.util.stream.Stream;

/* loaded from: classes2.dex */
public interface IntStream extends BaseStream<Integer, IntStream> {
    /* renamed from: a */
    IntStream mo56382a();

    DoubleStream asDoubleStream();

    LongStream asLongStream();

    C17092l average();

    /* renamed from: b */
    IntStream mo56383b();

    Stream boxed();

    /* renamed from: c */
    IntStream mo56384c();

    Object collect(Supplier supplier, ObjIntConsumer objIntConsumer, BiConsumer biConsumer);

    long count();

    IntStream distinct();

    /* renamed from: e */
    IntStream mo56385e();

    C17093m findAny();

    C17093m findFirst();

    void forEach(IntConsumer intConsumer);

    void forEachOrdered(IntConsumer intConsumer);

    /* renamed from: g */
    DoubleStream mo56386g();

    @Override // p315j$.util.stream.BaseStream
    Iterator<Integer> iterator();

    /* renamed from: k */
    LongStream mo56387k();

    IntStream limit(long j11);

    Stream mapToObj(IntFunction intFunction);

    C17093m max();

    C17093m min();

    /* renamed from: n */
    boolean mo56388n();

    /* renamed from: p */
    IntStream mo56389p(C17145J c17145j);

    @Override // p315j$.util.stream.BaseStream
    IntStream parallel();

    IntStream peek(IntConsumer intConsumer);

    /* renamed from: r */
    boolean mo56390r();

    int reduce(int i11, IntBinaryOperator intBinaryOperator);

    C17093m reduce(IntBinaryOperator intBinaryOperator);

    @Override // p315j$.util.stream.BaseStream
    IntStream sequential();

    IntStream skip(long j11);

    IntStream sorted();

    @Override // p315j$.util.stream.BaseStream
    InterfaceC17027E spliterator();

    int sum();

    C17089i summaryStatistics();

    int[] toArray();

    /* renamed from: w */
    boolean mo56391w();

    public final /* synthetic */ class Wrapper implements java.util.stream.IntStream {
        public /* synthetic */ Wrapper() {
        }

        public static /* synthetic */ java.util.stream.IntStream convert(IntStream intStream) {
            if (intStream == null) {
                return null;
            }
            return intStream instanceof VivifiedWrapper ? ((VivifiedWrapper) intStream).f49970a : intStream.new Wrapper();
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ boolean allMatch(IntPredicate intPredicate) {
            return IntStream.this.mo56388n();
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ boolean anyMatch(IntPredicate intPredicate) {
            return IntStream.this.mo56391w();
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ DoubleStream asDoubleStream() {
            return C17105B.m56348f(IntStream.this.asDoubleStream());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ LongStream asLongStream() {
            return C17281k0.m56471f(IntStream.this.asLongStream());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ OptionalDouble average() {
            return AbstractC16906a.m55927J(IntStream.this.average());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ Stream boxed() {
            return Stream.Wrapper.convert(IntStream.this.boxed());
        }

        @Override // java.util.stream.BaseStream, java.lang.AutoCloseable
        public final /* synthetic */ void close() throws Exception {
            IntStream.this.close();
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ Object collect(Supplier supplier, ObjIntConsumer objIntConsumer, BiConsumer biConsumer) {
            return IntStream.this.collect(supplier, objIntConsumer, biConsumer);
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ long count() {
            return IntStream.this.count();
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream distinct() {
            return convert(IntStream.this.distinct());
        }

        public final /* synthetic */ java.util.stream.IntStream dropWhile(IntPredicate intPredicate) {
            return convert(IntStream.this.mo56384c());
        }

        public final /* synthetic */ boolean equals(Object obj) {
            IntStream intStream = IntStream.this;
            if (obj instanceof Wrapper) {
                obj = IntStream.this;
            }
            return intStream.equals(obj);
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream filter(IntPredicate intPredicate) {
            return convert(IntStream.this.mo56383b());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ OptionalInt findAny() {
            return AbstractC16906a.m55928K(IntStream.this.findAny());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ OptionalInt findFirst() {
            return AbstractC16906a.m55928K(IntStream.this.findFirst());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ void forEach(IntConsumer intConsumer) {
            IntStream.this.forEach(intConsumer);
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ void forEachOrdered(IntConsumer intConsumer) {
            IntStream.this.forEachOrdered(intConsumer);
        }

        public final /* synthetic */ int hashCode() {
            return IntStream.this.hashCode();
        }

        @Override // java.util.stream.BaseStream
        public final /* synthetic */ boolean isParallel() {
            return IntStream.this.isParallel();
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        public final /* synthetic */ Iterator<Integer> iterator() {
            return IntStream.this.iterator();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [j$.util.PrimitiveIterator$OfInt] */
        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        /* renamed from: iterator, reason: avoid collision after fix types in other method */
        public final /* synthetic */ Iterator<Integer> iterator2() {
            ?? it = IntStream.this.iterator();
            if (it == 0) {
                return null;
            }
            return it instanceof C17099s ? ((C17099s) it).f49892a : new C17360t(it);
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream limit(long j11) {
            return convert(IntStream.this.limit(j11));
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream map(IntUnaryOperator intUnaryOperator) {
            return convert(IntStream.this.mo56385e());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ DoubleStream mapToDouble(IntToDoubleFunction intToDoubleFunction) {
            return C17105B.m56348f(IntStream.this.mo56386g());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ LongStream mapToLong(IntToLongFunction intToLongFunction) {
            return C17281k0.m56471f(IntStream.this.mo56387k());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.Stream mapToObj(IntFunction intFunction) {
            return Stream.Wrapper.convert(IntStream.this.mapToObj(intFunction));
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ OptionalInt max() {
            return AbstractC16906a.m55928K(IntStream.this.max());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ OptionalInt min() {
            return AbstractC16906a.m55928K(IntStream.this.min());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ boolean noneMatch(IntPredicate intPredicate) {
            return IntStream.this.mo56390r();
        }

        @Override // java.util.stream.BaseStream
        public final /* synthetic */ BaseStream onClose(Runnable runnable) {
            return C17255f.m56464f(IntStream.this.onClose(runnable));
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        public final /* synthetic */ BaseStream parallel() {
            return C17255f.m56464f(IntStream.this.parallel());
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        public final /* synthetic */ java.util.stream.IntStream parallel() {
            return convert(IntStream.this.parallel());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream peek(IntConsumer intConsumer) {
            return convert(IntStream.this.peek(intConsumer));
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ int reduce(int i11, IntBinaryOperator intBinaryOperator) {
            return IntStream.this.reduce(i11, intBinaryOperator);
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ OptionalInt reduce(IntBinaryOperator intBinaryOperator) {
            return AbstractC16906a.m55928K(IntStream.this.reduce(intBinaryOperator));
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        public final /* synthetic */ BaseStream sequential() {
            return C17255f.m56464f(IntStream.this.sequential());
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        public final /* synthetic */ java.util.stream.IntStream sequential() {
            return convert(IntStream.this.sequential());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream skip(long j11) {
            return convert(IntStream.this.skip(j11));
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream sorted() {
            return convert(IntStream.this.sorted());
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        public final /* synthetic */ Spliterator<Integer> spliterator() {
            return C17026D.m56275a(IntStream.this.spliterator());
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        /* renamed from: spliterator, reason: avoid collision after fix types in other method */
        public final /* synthetic */ Spliterator<Integer> spliterator2() {
            return Spliterator.Wrapper.convert(IntStream.this.spliterator());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ int sum() {
            return IntStream.this.sum();
        }

        public final /* synthetic */ java.util.stream.IntStream takeWhile(IntPredicate intPredicate) {
            return convert(IntStream.this.mo56382a());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ int[] toArray() {
            return IntStream.this.toArray();
        }

        @Override // java.util.stream.BaseStream
        public final /* synthetic */ BaseStream unordered() {
            return C17255f.m56464f(IntStream.this.unordered());
        }

        @Override // java.util.stream.IntStream
        public final IntSummaryStatistics summaryStatistics() {
            IntStream.this.summaryStatistics();
            throw new Error("Java 8+ API desugaring (library desugaring) cannot convert to java.util.IntSummaryStatistics");
        }

        @Override // java.util.stream.IntStream
        public final java.util.stream.IntStream flatMap(IntFunction intFunction) {
            IntStream intStream = IntStream.this;
            C17145J c17145j = new C17145J();
            c17145j.f49972a = intFunction;
            return convert(intStream.mo56389p(c17145j));
        }
    }

    public final /* synthetic */ class VivifiedWrapper implements IntStream {

        /* renamed from: a */
        public final /* synthetic */ java.util.stream.IntStream f49970a;

        public /* synthetic */ VivifiedWrapper(java.util.stream.IntStream intStream) {
            this.f49970a = intStream;
        }

        public static /* synthetic */ IntStream convert(java.util.stream.IntStream intStream) {
            if (intStream == null) {
                return null;
            }
            return intStream instanceof Wrapper ? IntStream.this : new VivifiedWrapper(intStream);
        }

        @Override // p315j$.util.stream.IntStream
        /* renamed from: a */
        public final /* synthetic */ IntStream mo56382a() {
            return convert(this.f49970a.takeWhile(null));
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ DoubleStream asDoubleStream() {
            return C17100A.m56334f(this.f49970a.asDoubleStream());
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ LongStream asLongStream() {
            return C17276j0.m56470f(this.f49970a.asLongStream());
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ C17092l average() {
            return AbstractC16906a.m55923F(this.f49970a.average());
        }

        @Override // p315j$.util.stream.IntStream
        /* renamed from: b */
        public final /* synthetic */ IntStream mo56383b() {
            return convert(this.f49970a.filter(null));
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ Stream boxed() {
            return Stream.VivifiedWrapper.convert(this.f49970a.boxed());
        }

        @Override // p315j$.util.stream.IntStream
        /* renamed from: c */
        public final /* synthetic */ IntStream mo56384c() {
            return convert(this.f49970a.dropWhile(null));
        }

        @Override // java.lang.AutoCloseable
        public final /* synthetic */ void close() {
            this.f49970a.close();
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ Object collect(Supplier supplier, ObjIntConsumer objIntConsumer, BiConsumer biConsumer) {
            return this.f49970a.collect(supplier, objIntConsumer, biConsumer);
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ long count() {
            return this.f49970a.count();
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ IntStream distinct() {
            return convert(this.f49970a.distinct());
        }

        @Override // p315j$.util.stream.IntStream
        /* renamed from: e */
        public final /* synthetic */ IntStream mo56385e() {
            return convert(this.f49970a.map(null));
        }

        public final /* synthetic */ boolean equals(Object obj) {
            java.util.stream.IntStream intStream = this.f49970a;
            if (obj instanceof VivifiedWrapper) {
                obj = ((VivifiedWrapper) obj).f49970a;
            }
            return intStream.equals(obj);
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ C17093m findAny() {
            return AbstractC16906a.m55924G(this.f49970a.findAny());
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ C17093m findFirst() {
            return AbstractC16906a.m55924G(this.f49970a.findFirst());
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ void forEach(IntConsumer intConsumer) {
            this.f49970a.forEach(intConsumer);
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ void forEachOrdered(IntConsumer intConsumer) {
            this.f49970a.forEachOrdered(intConsumer);
        }

        @Override // p315j$.util.stream.IntStream
        /* renamed from: g */
        public final /* synthetic */ DoubleStream mo56386g() {
            return C17100A.m56334f(this.f49970a.mapToDouble(null));
        }

        public final /* synthetic */ int hashCode() {
            return this.f49970a.hashCode();
        }

        @Override // p315j$.util.stream.BaseStream
        public final /* synthetic */ boolean isParallel() {
            return this.f49970a.isParallel();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.PrimitiveIterator$OfInt] */
        @Override // p315j$.util.stream.IntStream, p315j$.util.stream.BaseStream
        public final /* synthetic */ Iterator<Integer> iterator() {
            ?? it = this.f49970a.iterator();
            if (it == 0) {
                return null;
            }
            return it instanceof C17360t ? ((C17360t) it).f50305a : new C17099s(it);
        }

        @Override // p315j$.util.stream.BaseStream
        /* renamed from: iterator, reason: avoid collision after fix types in other method */
        public final /* synthetic */ Iterator<Integer> iterator2() {
            return this.f49970a.iterator();
        }

        @Override // p315j$.util.stream.IntStream
        /* renamed from: k */
        public final /* synthetic */ LongStream mo56387k() {
            return C17276j0.m56470f(this.f49970a.mapToLong(null));
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ IntStream limit(long j11) {
            return convert(this.f49970a.limit(j11));
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ Stream mapToObj(IntFunction intFunction) {
            return Stream.VivifiedWrapper.convert(this.f49970a.mapToObj(intFunction));
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ C17093m max() {
            return AbstractC16906a.m55924G(this.f49970a.max());
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ C17093m min() {
            return AbstractC16906a.m55924G(this.f49970a.min());
        }

        @Override // p315j$.util.stream.IntStream
        /* renamed from: n */
        public final /* synthetic */ boolean mo56388n() {
            return this.f49970a.allMatch(null);
        }

        @Override // p315j$.util.stream.BaseStream
        public final /* synthetic */ BaseStream onClose(Runnable runnable) {
            return C17250e.m56463f(this.f49970a.onClose(runnable));
        }

        @Override // p315j$.util.stream.BaseStream
        public final /* synthetic */ BaseStream parallel() {
            return C17250e.m56463f(this.f49970a.parallel());
        }

        @Override // p315j$.util.stream.IntStream, p315j$.util.stream.BaseStream
        public final /* synthetic */ IntStream parallel() {
            return convert(this.f49970a.parallel());
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ IntStream peek(IntConsumer intConsumer) {
            return convert(this.f49970a.peek(intConsumer));
        }

        @Override // p315j$.util.stream.IntStream
        /* renamed from: r */
        public final /* synthetic */ boolean mo56390r() {
            return this.f49970a.noneMatch(null);
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ int reduce(int i11, IntBinaryOperator intBinaryOperator) {
            return this.f49970a.reduce(i11, intBinaryOperator);
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ C17093m reduce(IntBinaryOperator intBinaryOperator) {
            return AbstractC16906a.m55924G(this.f49970a.reduce(intBinaryOperator));
        }

        @Override // p315j$.util.stream.BaseStream
        public final /* synthetic */ BaseStream sequential() {
            return C17250e.m56463f(this.f49970a.sequential());
        }

        @Override // p315j$.util.stream.IntStream, p315j$.util.stream.BaseStream
        public final /* synthetic */ IntStream sequential() {
            return convert(this.f49970a.sequential());
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ IntStream skip(long j11) {
            return convert(this.f49970a.skip(j11));
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ IntStream sorted() {
            return convert(this.f49970a.sorted());
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Spliterator$OfInt] */
        @Override // p315j$.util.stream.IntStream, p315j$.util.stream.BaseStream
        public final /* synthetic */ InterfaceC17027E spliterator() {
            return C17025C.m56273a(this.f49970a.spliterator());
        }

        @Override // p315j$.util.stream.BaseStream
        public final /* synthetic */ p315j$.util.Spliterator spliterator() {
            return C17034L.m56280a(this.f49970a.spliterator());
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ int sum() {
            return this.f49970a.sum();
        }

        @Override // p315j$.util.stream.IntStream
        public final /* synthetic */ int[] toArray() {
            return this.f49970a.toArray();
        }

        @Override // p315j$.util.stream.BaseStream
        public final /* synthetic */ BaseStream unordered() {
            return C17250e.m56463f(this.f49970a.unordered());
        }

        @Override // p315j$.util.stream.IntStream
        /* renamed from: w */
        public final /* synthetic */ boolean mo56391w() {
            return this.f49970a.anyMatch(null);
        }

        @Override // p315j$.util.stream.IntStream
        public final C17089i summaryStatistics() {
            this.f49970a.summaryStatistics();
            throw new Error("Java 8+ API desugaring (library desugaring) cannot convert from java.util.IntSummaryStatistics");
        }

        @Override // p315j$.util.stream.IntStream
        /* renamed from: p */
        public final IntStream mo56389p(C17145J c17145j) {
            java.util.stream.IntStream intStream = this.f49970a;
            C17145J c17145j2 = new C17145J();
            c17145j2.f49972a = c17145j;
            return convert(intStream.flatMap(c17145j2));
        }
    }
}
