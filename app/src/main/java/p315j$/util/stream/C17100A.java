package p315j$.util.stream;

import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;
import java.util.stream.DoubleStream;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17034L;
import p315j$.util.C17088h;
import p315j$.util.C17092l;
import p315j$.util.C17096p;
import p315j$.util.C17097q;
import p315j$.util.C17366z;
import p315j$.util.InterfaceC17024B;
import p315j$.util.Spliterator;
import p315j$.util.function.C17086g;
import p315j$.util.stream.IntStream;
import p315j$.util.stream.Stream;

/* renamed from: j$.util.stream.A */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17100A implements DoubleStream {

    /* renamed from: a */
    public final /* synthetic */ DoubleStream f49893a;

    public /* synthetic */ C17100A(DoubleStream doubleStream) {
        this.f49893a = doubleStream;
    }

    /* renamed from: f */
    public static /* synthetic */ DoubleStream m56334f(DoubleStream doubleStream) {
        if (doubleStream == null) {
            return null;
        }
        return doubleStream instanceof C17105B ? ((C17105B) doubleStream).f49897a : new C17100A(doubleStream);
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: A */
    public final /* synthetic */ boolean mo56335A() {
        return this.f49893a.noneMatch(null);
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: a */
    public final /* synthetic */ DoubleStream mo56336a() {
        return m56334f(this.f49893a.takeWhile(null));
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ C17092l average() {
        return AbstractC16906a.m55923F(this.f49893a.average());
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: b */
    public final /* synthetic */ DoubleStream mo56337b() {
        return m56334f(this.f49893a.filter(null));
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ Stream boxed() {
        return Stream.VivifiedWrapper.convert(this.f49893a.boxed());
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: c */
    public final /* synthetic */ DoubleStream mo56338c() {
        return m56334f(this.f49893a.dropWhile(null));
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.f49893a.close();
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ Object collect(Supplier supplier, ObjDoubleConsumer objDoubleConsumer, BiConsumer biConsumer) {
        return this.f49893a.collect(supplier, objDoubleConsumer, biConsumer);
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ long count() {
        return this.f49893a.count();
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ DoubleStream distinct() {
        return m56334f(this.f49893a.distinct());
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: e */
    public final /* synthetic */ DoubleStream mo56340e() {
        return m56334f(this.f49893a.map(null));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        DoubleStream doubleStream = this.f49893a;
        if (obj instanceof C17100A) {
            obj = ((C17100A) obj).f49893a;
        }
        return doubleStream.equals(obj);
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ C17092l findAny() {
        return AbstractC16906a.m55923F(this.f49893a.findAny());
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ C17092l findFirst() {
        return AbstractC16906a.m55923F(this.f49893a.findFirst());
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ void forEach(DoubleConsumer doubleConsumer) {
        this.f49893a.forEach(doubleConsumer);
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ void forEachOrdered(DoubleConsumer doubleConsumer) {
        this.f49893a.forEachOrdered(doubleConsumer);
    }

    public final /* synthetic */ int hashCode() {
        return this.f49893a.hashCode();
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ boolean isParallel() {
        return this.f49893a.isParallel();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.PrimitiveIterator$OfDouble] */
    @Override // p315j$.util.stream.DoubleStream, p315j$.util.stream.BaseStream
    /* renamed from: iterator */
    public final /* synthetic */ Iterator<Double> iterator2() {
        ?? it = this.f49893a.iterator();
        if (it == 0) {
            return null;
        }
        return it instanceof C17097q ? ((C17097q) it).f49889a : new C17096p(it);
    }

    @Override // p315j$.util.stream.BaseStream
    /* renamed from: iterator, reason: avoid collision after fix types in other method */
    public final /* synthetic */ Iterator<Double> iterator2() {
        return this.f49893a.iterator();
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ DoubleStream limit(long j11) {
        return m56334f(this.f49893a.limit(j11));
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: m */
    public final /* synthetic */ boolean mo56341m() {
        return this.f49893a.anyMatch(null);
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ Stream mapToObj(DoubleFunction doubleFunction) {
        return Stream.VivifiedWrapper.convert(this.f49893a.mapToObj(doubleFunction));
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ C17092l max() {
        return AbstractC16906a.m55923F(this.f49893a.max());
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ C17092l min() {
        return AbstractC16906a.m55923F(this.f49893a.min());
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream onClose(Runnable runnable) {
        return C17250e.m56463f(this.f49893a.onClose(runnable));
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream parallel() {
        return C17250e.m56463f(this.f49893a.parallel());
    }

    @Override // p315j$.util.stream.DoubleStream, p315j$.util.stream.BaseStream
    public final /* synthetic */ DoubleStream parallel() {
        return m56334f(this.f49893a.parallel());
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ DoubleStream peek(DoubleConsumer doubleConsumer) {
        return m56334f(this.f49893a.peek(doubleConsumer));
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ double reduce(double d11, DoubleBinaryOperator doubleBinaryOperator) {
        return this.f49893a.reduce(d11, doubleBinaryOperator);
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ C17092l reduce(DoubleBinaryOperator doubleBinaryOperator) {
        return AbstractC16906a.m55923F(this.f49893a.reduce(doubleBinaryOperator));
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: s */
    public final /* synthetic */ boolean mo56342s() {
        return this.f49893a.allMatch(null);
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream sequential() {
        return C17250e.m56463f(this.f49893a.sequential());
    }

    @Override // p315j$.util.stream.DoubleStream, p315j$.util.stream.BaseStream
    public final /* synthetic */ DoubleStream sequential() {
        return m56334f(this.f49893a.sequential());
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ DoubleStream skip(long j11) {
        return m56334f(this.f49893a.skip(j11));
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ DoubleStream sorted() {
        return m56334f(this.f49893a.sorted());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Spliterator$OfDouble] */
    @Override // p315j$.util.stream.DoubleStream, p315j$.util.stream.BaseStream
    public final /* synthetic */ InterfaceC17024B spliterator() {
        return C17366z.m56544a(this.f49893a.spliterator());
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ Spliterator spliterator() {
        return C17034L.m56280a(this.f49893a.spliterator());
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ double sum() {
        return this.f49893a.sum();
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: t */
    public final /* synthetic */ LongStream mo56343t() {
        return C17276j0.m56470f(this.f49893a.mapToLong(null));
    }

    @Override // p315j$.util.stream.DoubleStream
    public final /* synthetic */ double[] toArray() {
        return this.f49893a.toArray();
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream unordered() {
        return C17250e.m56463f(this.f49893a.unordered());
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: x */
    public final /* synthetic */ IntStream mo56344x() {
        return IntStream.VivifiedWrapper.convert(this.f49893a.mapToInt(null));
    }

    @Override // p315j$.util.stream.DoubleStream
    public final C17088h summaryStatistics() {
        this.f49893a.summaryStatistics();
        throw new Error("Java 8+ API desugaring (library desugaring) cannot convert from java.util.DoubleSummaryStatistics");
    }

    @Override // p315j$.util.stream.DoubleStream
    /* renamed from: d */
    public final DoubleStream mo56339d(C17086g c17086g) {
        DoubleStream doubleStream = this.f49893a;
        C17086g c17086g2 = new C17086g(3);
        c17086g2.f49869b = c17086g;
        return m56334f(doubleStream.flatMap(c17086g2));
    }
}
