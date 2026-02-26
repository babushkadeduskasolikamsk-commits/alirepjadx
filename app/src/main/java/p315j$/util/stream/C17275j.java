package p315j$.util.stream;

import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import p315j$.time.C16944d;

/* renamed from: j$.util.stream.j */
/* loaded from: classes2.dex */
public final class C17275j implements Collector {

    /* renamed from: a */
    public final C16944d f50175a;

    /* renamed from: b */
    public final C16944d f50176b;

    /* renamed from: c */
    public final C16944d f50177c;

    /* renamed from: d */
    public final C16944d f50178d;

    /* renamed from: e */
    public final Set f50179e;

    public C17275j(C16944d c16944d, C16944d c16944d2, C16944d c16944d3, Set set) {
        Set set2 = Collectors.f49916a;
        C16944d c16944d4 = new C16944d(19);
        this.f50175a = c16944d;
        this.f50176b = c16944d2;
        this.f50177c = c16944d3;
        this.f50178d = c16944d4;
        this.f50179e = set;
    }

    @Override // p315j$.util.stream.Collector
    public final BiConsumer accumulator() {
        return this.f50176b;
    }

    @Override // p315j$.util.stream.Collector
    public final Supplier supplier() {
        return this.f50175a;
    }

    @Override // p315j$.util.stream.Collector
    public final BinaryOperator combiner() {
        return this.f50177c;
    }

    @Override // p315j$.util.stream.Collector
    public final Function finisher() {
        return this.f50178d;
    }

    @Override // p315j$.util.stream.Collector
    public final Set characteristics() {
        return this.f50179e;
    }
}
