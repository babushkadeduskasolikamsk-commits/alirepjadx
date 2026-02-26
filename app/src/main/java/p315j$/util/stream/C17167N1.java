package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17094n;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.N1 */
/* loaded from: classes2.dex */
public final class C17167N1 implements InterfaceC17172O1, InterfaceC17273i2 {

    /* renamed from: a */
    public boolean f50008a;

    /* renamed from: b */
    public long f50009b;

    /* renamed from: c */
    public final /* synthetic */ LongBinaryOperator f50010c;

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

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m56376n(Object obj) {
        mo56407l((Long) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC16906a.m55950g(this, longConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final /* synthetic */ boolean mo56350e() {
        return false;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final /* synthetic */ void end() {
    }

    @Override // p315j$.util.stream.InterfaceC17273i2
    /* renamed from: l */
    public final /* synthetic */ void mo56407l(Long l11) {
        AbstractC17327t1.m56497H(this, l11);
    }

    public C17167N1(LongBinaryOperator longBinaryOperator) {
        this.f50010c = longBinaryOperator;
    }

    @Override // p315j$.util.stream.InterfaceC17172O1
    /* renamed from: j */
    public final void mo56351j(InterfaceC17172O1 interfaceC17172O1) {
        C17167N1 c17167n1 = (C17167N1) interfaceC17172O1;
        if (c17167n1.f50008a) {
            return;
        }
        accept(c17167n1.f50009b);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f50008a = true;
        this.f50009b = 0L;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final void accept(long j11) {
        if (this.f50008a) {
            this.f50008a = false;
            this.f50009b = j11;
        } else {
            this.f50009b = this.f50010c.applyAsLong(this.f50009b, j11);
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f50008a ? C17094n.f49883c : new C17094n(this.f50009b);
    }
}
