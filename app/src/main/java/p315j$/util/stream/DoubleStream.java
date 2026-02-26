package p315j$.util.stream;

import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;
import p315j$.util.C17088h;
import p315j$.util.C17092l;
import p315j$.util.InterfaceC17024B;
import p315j$.util.function.C17086g;

/* loaded from: classes2.dex */
public interface DoubleStream extends BaseStream<Double, DoubleStream> {
    /* renamed from: A */
    boolean mo56335A();

    /* renamed from: a */
    DoubleStream mo56336a();

    C17092l average();

    /* renamed from: b */
    DoubleStream mo56337b();

    Stream boxed();

    /* renamed from: c */
    DoubleStream mo56338c();

    Object collect(Supplier supplier, ObjDoubleConsumer objDoubleConsumer, BiConsumer biConsumer);

    long count();

    /* renamed from: d */
    DoubleStream mo56339d(C17086g c17086g);

    DoubleStream distinct();

    /* renamed from: e */
    DoubleStream mo56340e();

    C17092l findAny();

    C17092l findFirst();

    void forEach(DoubleConsumer doubleConsumer);

    void forEachOrdered(DoubleConsumer doubleConsumer);

    @Override // p315j$.util.stream.BaseStream
    Iterator<Double> iterator();

    DoubleStream limit(long j11);

    /* renamed from: m */
    boolean mo56341m();

    Stream mapToObj(DoubleFunction doubleFunction);

    C17092l max();

    C17092l min();

    @Override // p315j$.util.stream.BaseStream
    DoubleStream parallel();

    DoubleStream peek(DoubleConsumer doubleConsumer);

    double reduce(double d11, DoubleBinaryOperator doubleBinaryOperator);

    C17092l reduce(DoubleBinaryOperator doubleBinaryOperator);

    /* renamed from: s */
    boolean mo56342s();

    @Override // p315j$.util.stream.BaseStream
    DoubleStream sequential();

    DoubleStream skip(long j11);

    DoubleStream sorted();

    @Override // p315j$.util.stream.BaseStream
    InterfaceC17024B spliterator();

    double sum();

    C17088h summaryStatistics();

    /* renamed from: t */
    LongStream mo56343t();

    double[] toArray();

    /* renamed from: x */
    IntStream mo56344x();
}
