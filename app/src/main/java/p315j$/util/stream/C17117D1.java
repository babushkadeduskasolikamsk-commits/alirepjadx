package p315j$.util.stream;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.D1 */
/* loaded from: classes2.dex */
public final class C17117D1 extends AbstractC17177P1 implements InterfaceC17172O1 {

    /* renamed from: b */
    public final /* synthetic */ Object f49919b;

    /* renamed from: c */
    public final /* synthetic */ BiFunction f49920c;

    /* renamed from: d */
    public final /* synthetic */ BinaryOperator f49921d;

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
        this.f50021a = this.f49921d.apply(this.f50021a, ((C17117D1) interfaceC17172O1).f50021a);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f50021a = this.f49919b;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m56376n(Object obj) {
        this.f50021a = this.f49920c.apply(this.f50021a, obj);
    }

    public C17117D1(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
        this.f49919b = obj;
        this.f49920c = biFunction;
        this.f49921d = binaryOperator;
    }
}
