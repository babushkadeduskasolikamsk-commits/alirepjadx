package p315j$.util.stream;

import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* renamed from: j$.util.stream.i */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17270i implements Collector {

    /* renamed from: a */
    public final /* synthetic */ Collector f50170a;

    public /* synthetic */ C17270i(Collector collector) {
        this.f50170a = collector;
    }

    @Override // java.util.stream.Collector
    public final /* synthetic */ BiConsumer accumulator() {
        return this.f50170a.accumulator();
    }

    @Override // java.util.stream.Collector
    public final /* synthetic */ Set characteristics() {
        return AbstractC17327t1.m56528q0(this.f50170a.characteristics());
    }

    @Override // java.util.stream.Collector
    public final /* synthetic */ BinaryOperator combiner() {
        return this.f50170a.combiner();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Collector collector = this.f50170a;
        if (obj instanceof C17270i) {
            obj = ((C17270i) obj).f50170a;
        }
        return collector.equals(obj);
    }

    @Override // java.util.stream.Collector
    public final /* synthetic */ Function finisher() {
        return this.f50170a.finisher();
    }

    public final /* synthetic */ int hashCode() {
        return this.f50170a.hashCode();
    }

    @Override // java.util.stream.Collector
    public final /* synthetic */ Supplier supplier() {
        return this.f50170a.supplier();
    }
}
