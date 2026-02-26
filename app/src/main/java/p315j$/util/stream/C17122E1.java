package p315j$.util.stream;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import p315j$.util.Optional;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.E1 */
/* loaded from: classes2.dex */
public final class C17122E1 implements InterfaceC17172O1 {

    /* renamed from: a */
    public boolean f49927a;

    /* renamed from: b */
    public Object f49928b;

    /* renamed from: c */
    public final /* synthetic */ BinaryOperator f49929c;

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

    public C17122E1(BinaryOperator binaryOperator) {
        this.f49929c = binaryOperator;
    }

    @Override // p315j$.util.stream.InterfaceC17172O1
    /* renamed from: j */
    public final void mo56351j(InterfaceC17172O1 interfaceC17172O1) {
        C17122E1 c17122e1 = (C17122E1) interfaceC17172O1;
        if (c17122e1.f49927a) {
            return;
        }
        m56376n(c17122e1.f49928b);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f49927a = true;
        this.f49928b = null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m56376n(Object obj) {
        if (this.f49927a) {
            this.f49927a = false;
            this.f49928b = obj;
        } else {
            this.f49928b = this.f49929c.apply(this.f49928b, obj);
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f49927a ? Optional.f49731b : new Optional(this.f49928b);
    }
}
