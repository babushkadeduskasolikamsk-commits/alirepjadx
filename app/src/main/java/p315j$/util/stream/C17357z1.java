package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17092l;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.z1 */
/* loaded from: classes2.dex */
public final class C17357z1 implements InterfaceC17172O1, InterfaceC17263g2 {

    /* renamed from: a */
    public boolean f50301a;

    /* renamed from: b */
    public double f50302b;

    /* renamed from: c */
    public final /* synthetic */ DoubleBinaryOperator f50303c;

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

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m56376n(Object obj) {
        mo56352n((Double) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC16906a.m55948e(this, doubleConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final /* synthetic */ boolean mo56350e() {
        return false;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final /* synthetic */ void end() {
    }

    @Override // p315j$.util.stream.InterfaceC17263g2
    /* renamed from: n */
    public final /* synthetic */ void mo56352n(Double d11) {
        AbstractC17327t1.m56493D(this, d11);
    }

    public C17357z1(DoubleBinaryOperator doubleBinaryOperator) {
        this.f50303c = doubleBinaryOperator;
    }

    @Override // p315j$.util.stream.InterfaceC17172O1
    /* renamed from: j */
    public final void mo56351j(InterfaceC17172O1 interfaceC17172O1) {
        C17357z1 c17357z1 = (C17357z1) interfaceC17172O1;
        if (c17357z1.f50301a) {
            return;
        }
        accept(c17357z1.f50302b);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f50301a = true;
        this.f50302b = 0.0d;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final void accept(double d11) {
        if (this.f50301a) {
            this.f50301a = false;
            this.f50302b = d11;
        } else {
            this.f50302b = this.f50303c.applyAsDouble(this.f50302b, d11);
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f50301a ? C17092l.f49877c : new C17092l(this.f50302b);
    }
}
