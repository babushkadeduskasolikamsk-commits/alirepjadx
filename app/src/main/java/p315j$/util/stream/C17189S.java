package p315j$.util.stream;

import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.IntToDoubleFunction;
import java.util.function.IntToLongFunction;
import java.util.function.IntUnaryOperator;

/* renamed from: j$.util.stream.S */
/* loaded from: classes2.dex */
public final class C17189S extends AbstractC17248d2 {

    /* renamed from: b */
    public final /* synthetic */ int f50036b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC17229a f50037c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17189S(AbstractC17229a abstractC17229a, InterfaceC17278j2 interfaceC17278j2, int i11) {
        super(interfaceC17278j2);
        this.f50036b = i11;
        this.f50037c = abstractC17229a;
    }

    @Override // p315j$.util.stream.AbstractC17248d2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public void mo56346c(long j11) {
        switch (this.f50036b) {
            case 5:
                this.f50155a.mo56346c(-1L);
                break;
            default:
                super.mo56346c(j11);
                break;
        }
    }

    @Override // p315j$.util.stream.InterfaceC17268h2, p315j$.util.stream.InterfaceC17278j2
    public final void accept(int i11) {
        switch (this.f50036b) {
            case 0:
                this.f50155a.accept((InterfaceC17278j2) ((IntFunction) ((C17310q) this.f50037c).f50233u).apply(i11));
                return;
            case 1:
                ((IntConsumer) ((C17194T) this.f50037c).f50043u).accept(i11);
                this.f50155a.accept(i11);
                return;
            case 2:
                ((C17320s) this.f50037c).getClass();
                IntUnaryOperator intUnaryOperator = null;
                intUnaryOperator.applyAsInt(i11);
                throw null;
            case 3:
                ((C17325t) this.f50037c).getClass();
                IntToLongFunction intToLongFunction = null;
                intToLongFunction.applyAsLong(i11);
                throw null;
            case 4:
                ((C17315r) this.f50037c).getClass();
                IntToDoubleFunction intToDoubleFunction = null;
                intToDoubleFunction.applyAsDouble(i11);
                throw null;
            default:
                ((C17320s) this.f50037c).getClass();
                IntPredicate intPredicate = null;
                intPredicate.test(i11);
                throw null;
        }
    }
}
