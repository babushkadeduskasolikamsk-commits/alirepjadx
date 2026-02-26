package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.L1 */
/* loaded from: classes2.dex */
public final class C17157L1 extends AbstractC17177P1 implements InterfaceC17172O1, InterfaceC17268h2 {

    /* renamed from: b */
    public final /* synthetic */ Supplier f49998b;

    /* renamed from: c */
    public final /* synthetic */ ObjIntConsumer f49999c;

    /* renamed from: d */
    public final /* synthetic */ C17300o f50000d;

    @Override // p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d11) {
        AbstractC17327t1.m56491C();
        throw null;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j11) {
        AbstractC17327t1.m56500K();
        throw null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m56376n(Object obj) {
        mo56380d((Integer) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC16906a.m55949f(this, intConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17268h2
    /* renamed from: d */
    public final /* synthetic */ void mo56380d(Integer num) {
        AbstractC17327t1.m56495F(this, num);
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
        this.f50021a = this.f50000d.apply(this.f50021a, ((C17157L1) interfaceC17172O1).f50021a);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f50021a = this.f49998b.get();
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final void accept(int i11) {
        this.f49999c.accept(this.f50021a, i11);
    }

    public C17157L1(Supplier supplier, ObjIntConsumer objIntConsumer, C17300o c17300o) {
        this.f49998b = supplier;
        this.f49999c = objIntConsumer;
        this.f50000d = c17300o;
    }
}
