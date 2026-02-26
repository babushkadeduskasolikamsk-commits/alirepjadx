package p315j$.util.stream;

import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import p315j$.util.C17091k;
import p315j$.util.C17092l;
import p315j$.util.C17094n;
import p315j$.util.InterfaceC17030H;
import p315j$.util.function.C17086g;

/* loaded from: classes2.dex */
public interface LongStream extends BaseStream<Long, LongStream> {
    /* renamed from: a */
    LongStream mo56397a();

    DoubleStream asDoubleStream();

    C17092l average();

    /* renamed from: b */
    LongStream mo56398b();

    Stream boxed();

    /* renamed from: c */
    LongStream mo56399c();

    Object collect(Supplier supplier, ObjLongConsumer objLongConsumer, BiConsumer biConsumer);

    long count();

    /* renamed from: d */
    LongStream mo56400d(C17086g c17086g);

    LongStream distinct();

    /* renamed from: e */
    LongStream mo56401e();

    C17094n findAny();

    C17094n findFirst();

    void forEach(LongConsumer longConsumer);

    void forEachOrdered(LongConsumer longConsumer);

    @Override // p315j$.util.stream.BaseStream
    Iterator<Long> iterator();

    /* renamed from: j */
    DoubleStream mo56402j();

    /* renamed from: l */
    boolean mo56403l();

    LongStream limit(long j11);

    Stream mapToObj(LongFunction longFunction);

    C17094n max();

    C17094n min();

    /* renamed from: o */
    boolean mo56404o();

    @Override // p315j$.util.stream.BaseStream
    LongStream parallel();

    LongStream peek(LongConsumer longConsumer);

    long reduce(long j11, LongBinaryOperator longBinaryOperator);

    C17094n reduce(LongBinaryOperator longBinaryOperator);

    @Override // p315j$.util.stream.BaseStream
    LongStream sequential();

    LongStream skip(long j11);

    LongStream sorted();

    @Override // p315j$.util.stream.BaseStream
    InterfaceC17030H spliterator();

    long sum();

    C17091k summaryStatistics();

    long[] toArray();

    /* renamed from: v */
    boolean mo56405v();

    /* renamed from: z */
    IntStream mo56406z();
}
