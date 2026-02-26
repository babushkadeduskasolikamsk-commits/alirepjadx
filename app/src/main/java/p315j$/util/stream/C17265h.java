package p315j$.util.stream;

import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* renamed from: j$.util.stream.h */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17265h implements Collector {

    /* renamed from: a */
    public final /* synthetic */ Collector f50164a;

    public /* synthetic */ C17265h(Collector collector) {
        this.f50164a = collector;
    }

    @Override // p315j$.util.stream.Collector
    public final /* synthetic */ BiConsumer accumulator() {
        return this.f50164a.accumulator();
    }

    @Override // p315j$.util.stream.Collector
    public final /* synthetic */ Set characteristics() {
        return AbstractC17327t1.m56528q0(this.f50164a.characteristics());
    }

    @Override // p315j$.util.stream.Collector
    public final /* synthetic */ BinaryOperator combiner() {
        return this.f50164a.combiner();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Collector collector = this.f50164a;
        if (obj instanceof C17265h) {
            obj = ((C17265h) obj).f50164a;
        }
        return collector.equals(obj);
    }

    @Override // p315j$.util.stream.Collector
    public final /* synthetic */ Function finisher() {
        return this.f50164a.finisher();
    }

    public final /* synthetic */ int hashCode() {
        return this.f50164a.hashCode();
    }

    @Override // p315j$.util.stream.Collector
    public final /* synthetic */ Supplier supplier() {
        return this.f50164a.supplier();
    }
}
