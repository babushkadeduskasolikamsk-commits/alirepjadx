package p315j$.util.stream;

import java.util.function.LongConsumer;

/* renamed from: j$.util.stream.e0 */
/* loaded from: classes2.dex */
public final class C17251e0 extends AbstractC17266h0 {

    /* renamed from: t */
    public final /* synthetic */ int f50158t;

    /* renamed from: u */
    public final /* synthetic */ Object f50159u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17251e0(AbstractC17229a abstractC17229a, int i11, Object obj, int i12) {
        super(abstractC17229a, i11);
        this.f50158t = i12;
        this.f50159u = obj;
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: Q0 */
    public final InterfaceC17278j2 mo56355Q0(int i11, InterfaceC17278j2 interfaceC17278j2) {
        switch (this.f50158t) {
            case 0:
                return new C17246d0(this, interfaceC17278j2);
            case 1:
                return new C17236b0(this, interfaceC17278j2, 5);
            case 2:
                return new C17211W1(this, interfaceC17278j2);
            default:
                return new C17285l(this, interfaceC17278j2, 5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17251e0(AbstractC17271i0 abstractC17271i0, LongConsumer longConsumer) {
        super(abstractC17271i0, 0);
        this.f50158t = 1;
        this.f50159u = longConsumer;
    }
}
