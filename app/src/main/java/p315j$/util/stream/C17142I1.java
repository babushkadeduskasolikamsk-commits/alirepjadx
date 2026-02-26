package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.I1 */
/* loaded from: classes2.dex */
public final class C17142I1 implements InterfaceC17172O1, InterfaceC17268h2 {

    /* renamed from: a */
    public int f49964a;

    /* renamed from: b */
    public final /* synthetic */ int f49965b;

    /* renamed from: c */
    public final /* synthetic */ IntBinaryOperator f49966c;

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

    public C17142I1(int i11, IntBinaryOperator intBinaryOperator) {
        this.f49965b = i11;
        this.f49966c = intBinaryOperator;
    }

    @Override // p315j$.util.stream.InterfaceC17172O1
    /* renamed from: j */
    public final void mo56351j(InterfaceC17172O1 interfaceC17172O1) {
        accept(((C17142I1) interfaceC17172O1).f49964a);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f49964a = this.f49965b;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final void accept(int i11) {
        this.f49964a = this.f49966c.applyAsInt(this.f49964a, i11);
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return Integer.valueOf(this.f49964a);
    }
}
