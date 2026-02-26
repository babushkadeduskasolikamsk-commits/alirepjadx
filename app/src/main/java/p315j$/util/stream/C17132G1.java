package p315j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Supplier;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.G1 */
/* loaded from: classes2.dex */
public final class C17132G1 extends AbstractC17177P1 implements InterfaceC17172O1 {

    /* renamed from: b */
    public final /* synthetic */ Supplier f49947b;

    /* renamed from: c */
    public final /* synthetic */ BiConsumer f49948c;

    /* renamed from: d */
    public final /* synthetic */ BinaryOperator f49949d;

    @Override // p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d11) {
        AbstractC17327t1.m56491C();
        throw null;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final /* synthetic */ void accept(int i11) {
        AbstractC17327t1.m56499J();
        throw null;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j11) {
        AbstractC17327t1.m56500K();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final /* synthetic */ boolean mo56350e() {
        return false;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final /* synthetic */ void end() {
    }

    @Override // p315j$.util.stream.InterfaceC17172O1
    /* renamed from: j */
    public final void mo56351j(InterfaceC17172O1 interfaceC17172O1) {
        this.f50021a = this.f49949d.apply(this.f50021a, ((C17132G1) interfaceC17172O1).f50021a);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f50021a = this.f49947b.get();
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m56376n(Object obj) {
        this.f49948c.accept(this.f50021a, obj);
    }

    public C17132G1(Supplier supplier, BiConsumer biConsumer, BinaryOperator binaryOperator) {
        this.f49947b = supplier;
        this.f49948c = biConsumer;
        this.f49949d = binaryOperator;
    }
}
