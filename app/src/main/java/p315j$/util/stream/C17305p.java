package p315j$.util.stream;

import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.DoublePredicate;
import java.util.function.DoubleToIntFunction;
import java.util.function.DoubleToLongFunction;
import java.util.function.DoubleUnaryOperator;

/* renamed from: j$.util.stream.p */
/* loaded from: classes2.dex */
public final class C17305p extends AbstractC17243c2 {

    /* renamed from: b */
    public final /* synthetic */ int f50221b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC17229a f50222c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17305p(AbstractC17229a abstractC17229a, InterfaceC17278j2 interfaceC17278j2, int i11) {
        super(interfaceC17278j2);
        this.f50221b = i11;
        this.f50222c = abstractC17229a;
    }

    @Override // p315j$.util.stream.AbstractC17243c2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public void mo56346c(long j11) {
        switch (this.f50221b) {
            case 4:
                this.f50143a.mo56346c(-1L);
                break;
            default:
                super.mo56346c(j11);
                break;
        }
    }

    @Override // p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final void accept(double d11) {
        switch (this.f50221b) {
            case 0:
                this.f50143a.accept((InterfaceC17278j2) ((DoubleFunction) ((C17310q) this.f50222c).f50233u).apply(d11));
                return;
            case 1:
                ((C17315r) this.f50222c).getClass();
                DoubleUnaryOperator doubleUnaryOperator = null;
                doubleUnaryOperator.applyAsDouble(d11);
                throw null;
            case 2:
                ((C17320s) this.f50222c).getClass();
                DoubleToIntFunction doubleToIntFunction = null;
                doubleToIntFunction.applyAsInt(d11);
                throw null;
            case 3:
                ((C17325t) this.f50222c).getClass();
                DoubleToLongFunction doubleToLongFunction = null;
                doubleToLongFunction.applyAsLong(d11);
                throw null;
            case 4:
                ((C17315r) this.f50222c).getClass();
                DoublePredicate doublePredicate = null;
                doublePredicate.test(d11);
                throw null;
            default:
                ((DoubleConsumer) ((C17335v) this.f50222c).f50273u).accept(d11);
                this.f50143a.accept(d11);
                return;
        }
    }
}
