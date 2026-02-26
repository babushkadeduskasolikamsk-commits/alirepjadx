package p315j$.util.stream;

import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.LongPredicate;
import java.util.function.LongToDoubleFunction;
import java.util.function.LongToIntFunction;
import java.util.function.LongUnaryOperator;

/* renamed from: j$.util.stream.b0 */
/* loaded from: classes2.dex */
public final class C17236b0 extends AbstractC17253e2 {

    /* renamed from: b */
    public final /* synthetic */ int f50136b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC17229a f50137c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17236b0(AbstractC17229a abstractC17229a, InterfaceC17278j2 interfaceC17278j2, int i11) {
        super(interfaceC17278j2);
        this.f50136b = i11;
        this.f50137c = abstractC17229a;
    }

    @Override // p315j$.util.stream.AbstractC17253e2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public void mo56346c(long j11) {
        switch (this.f50136b) {
            case 4:
                this.f50160a.mo56346c(-1L);
                break;
            default:
                super.mo56346c(j11);
                break;
        }
    }

    @Override // p315j$.util.stream.InterfaceC17273i2, p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final void accept(long j11) {
        switch (this.f50136b) {
            case 0:
                this.f50160a.accept((InterfaceC17278j2) ((LongFunction) ((C17310q) this.f50137c).f50233u).apply(j11));
                return;
            case 1:
                ((C17325t) this.f50137c).getClass();
                LongUnaryOperator longUnaryOperator = null;
                longUnaryOperator.applyAsLong(j11);
                throw null;
            case 2:
                ((C17320s) this.f50137c).getClass();
                LongToIntFunction longToIntFunction = null;
                longToIntFunction.applyAsInt(j11);
                throw null;
            case 3:
                ((C17315r) this.f50137c).getClass();
                LongToDoubleFunction longToDoubleFunction = null;
                longToDoubleFunction.applyAsDouble(j11);
                throw null;
            case 4:
                ((C17325t) this.f50137c).getClass();
                LongPredicate longPredicate = null;
                longPredicate.test(j11);
                throw null;
            default:
                ((LongConsumer) ((C17251e0) this.f50137c).f50159u).accept(j11);
                this.f50160a.accept(j11);
                return;
        }
    }
}
