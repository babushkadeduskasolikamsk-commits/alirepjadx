package p315j$.util.stream;

import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import java.util.stream.LongStream;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17028F;
import p315j$.util.C17034L;
import p315j$.util.C17091k;
import p315j$.util.C17092l;
import p315j$.util.C17094n;
import p315j$.util.C17362v;
import p315j$.util.C17363w;
import p315j$.util.InterfaceC17030H;
import p315j$.util.Spliterator;
import p315j$.util.function.C17086g;
import p315j$.util.stream.IntStream;
import p315j$.util.stream.Stream;

/* renamed from: j$.util.stream.j0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17276j0 implements LongStream {

    /* renamed from: a */
    public final /* synthetic */ LongStream f50180a;

    public /* synthetic */ C17276j0(LongStream longStream) {
        this.f50180a = longStream;
    }

    /* renamed from: f */
    public static /* synthetic */ LongStream m56470f(LongStream longStream) {
        if (longStream == null) {
            return null;
        }
        return longStream instanceof C17281k0 ? ((C17281k0) longStream).f50188a : new C17276j0(longStream);
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: a */
    public final /* synthetic */ LongStream mo56397a() {
        return m56470f(this.f50180a.takeWhile(null));
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ DoubleStream asDoubleStream() {
        return C17100A.m56334f(this.f50180a.asDoubleStream());
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ C17092l average() {
        return AbstractC16906a.m55923F(this.f50180a.average());
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: b */
    public final /* synthetic */ LongStream mo56398b() {
        return m56470f(this.f50180a.filter(null));
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ Stream boxed() {
        return Stream.VivifiedWrapper.convert(this.f50180a.boxed());
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: c */
    public final /* synthetic */ LongStream mo56399c() {
        return m56470f(this.f50180a.dropWhile(null));
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.f50180a.close();
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ Object collect(Supplier supplier, ObjLongConsumer objLongConsumer, BiConsumer biConsumer) {
        return this.f50180a.collect(supplier, objLongConsumer, biConsumer);
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ long count() {
        return this.f50180a.count();
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ LongStream distinct() {
        return m56470f(this.f50180a.distinct());
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: e */
    public final /* synthetic */ LongStream mo56401e() {
        return m56470f(this.f50180a.map(null));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        LongStream longStream = this.f50180a;
        if (obj instanceof C17276j0) {
            obj = ((C17276j0) obj).f50180a;
        }
        return longStream.equals(obj);
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ C17094n findAny() {
        return AbstractC16906a.m55925H(this.f50180a.findAny());
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ C17094n findFirst() {
        return AbstractC16906a.m55925H(this.f50180a.findFirst());
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ void forEach(LongConsumer longConsumer) {
        this.f50180a.forEach(longConsumer);
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ void forEachOrdered(LongConsumer longConsumer) {
        this.f50180a.forEachOrdered(longConsumer);
    }

    public final /* synthetic */ int hashCode() {
        return this.f50180a.hashCode();
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ boolean isParallel() {
        return this.f50180a.isParallel();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.PrimitiveIterator$OfLong] */
    @Override // p315j$.util.stream.LongStream, p315j$.util.stream.BaseStream
    /* renamed from: iterator */
    public final /* synthetic */ Iterator<Long> iterator2() {
        ?? it = this.f50180a.iterator();
        if (it == 0) {
            return null;
        }
        return it instanceof C17363w ? ((C17363w) it).f50309a : new C17362v(it);
    }

    @Override // p315j$.util.stream.BaseStream
    /* renamed from: iterator, reason: avoid collision after fix types in other method */
    public final /* synthetic */ Iterator<Long> iterator2() {
        return this.f50180a.iterator();
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: j */
    public final /* synthetic */ DoubleStream mo56402j() {
        return C17100A.m56334f(this.f50180a.mapToDouble(null));
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: l */
    public final /* synthetic */ boolean mo56403l() {
        return this.f50180a.noneMatch(null);
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ LongStream limit(long j11) {
        return m56470f(this.f50180a.limit(j11));
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ Stream mapToObj(LongFunction longFunction) {
        return Stream.VivifiedWrapper.convert(this.f50180a.mapToObj(longFunction));
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ C17094n max() {
        return AbstractC16906a.m55925H(this.f50180a.max());
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ C17094n min() {
        return AbstractC16906a.m55925H(this.f50180a.min());
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: o */
    public final /* synthetic */ boolean mo56404o() {
        return this.f50180a.anyMatch(null);
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream onClose(Runnable runnable) {
        return C17250e.m56463f(this.f50180a.onClose(runnable));
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream parallel() {
        return C17250e.m56463f(this.f50180a.parallel());
    }

    @Override // p315j$.util.stream.LongStream, p315j$.util.stream.BaseStream
    public final /* synthetic */ LongStream parallel() {
        return m56470f(this.f50180a.parallel());
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ LongStream peek(LongConsumer longConsumer) {
        return m56470f(this.f50180a.peek(longConsumer));
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ long reduce(long j11, LongBinaryOperator longBinaryOperator) {
        return this.f50180a.reduce(j11, longBinaryOperator);
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ C17094n reduce(LongBinaryOperator longBinaryOperator) {
        return AbstractC16906a.m55925H(this.f50180a.reduce(longBinaryOperator));
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream sequential() {
        return C17250e.m56463f(this.f50180a.sequential());
    }

    @Override // p315j$.util.stream.LongStream, p315j$.util.stream.BaseStream
    public final /* synthetic */ LongStream sequential() {
        return m56470f(this.f50180a.sequential());
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ LongStream skip(long j11) {
        return m56470f(this.f50180a.skip(j11));
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ LongStream sorted() {
        return m56470f(this.f50180a.sorted());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Spliterator$OfLong] */
    @Override // p315j$.util.stream.LongStream, p315j$.util.stream.BaseStream
    public final /* synthetic */ InterfaceC17030H spliterator() {
        return C17028F.m56276a(this.f50180a.spliterator());
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ Spliterator spliterator() {
        return C17034L.m56280a(this.f50180a.spliterator());
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ long sum() {
        return this.f50180a.sum();
    }

    @Override // p315j$.util.stream.LongStream
    public final /* synthetic */ long[] toArray() {
        return this.f50180a.toArray();
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream unordered() {
        return C17250e.m56463f(this.f50180a.unordered());
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: v */
    public final /* synthetic */ boolean mo56405v() {
        return this.f50180a.allMatch(null);
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: z */
    public final /* synthetic */ IntStream mo56406z() {
        return IntStream.VivifiedWrapper.convert(this.f50180a.mapToInt(null));
    }

    @Override // p315j$.util.stream.LongStream
    public final C17091k summaryStatistics() {
        this.f50180a.summaryStatistics();
        throw new Error("Java 8+ API desugaring (library desugaring) cannot convert from java.util.LongSummaryStatistics");
    }

    @Override // p315j$.util.stream.LongStream
    /* renamed from: d */
    public final LongStream mo56400d(C17086g c17086g) {
        LongStream longStream = this.f50180a;
        C17086g c17086g2 = new C17086g(5);
        c17086g2.f49869b = c17086g;
        return m56470f(longStream.flatMap(c17086g2));
    }
}
