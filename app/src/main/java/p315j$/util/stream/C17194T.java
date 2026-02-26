package p315j$.util.stream;

import java.util.function.IntConsumer;

/* renamed from: j$.util.stream.T */
/* loaded from: classes2.dex */
public final class C17194T extends AbstractC17219Y {

    /* renamed from: t */
    public final /* synthetic */ int f50042t;

    /* renamed from: u */
    public final /* synthetic */ Object f50043u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17194T(AbstractC17229a abstractC17229a, int i11, Object obj, int i12) {
        super(abstractC17229a, i11);
        this.f50042t = i12;
        this.f50043u = obj;
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: Q0 */
    public final InterfaceC17278j2 mo56355Q0(int i11, InterfaceC17278j2 interfaceC17278j2) {
        switch (this.f50042t) {
            case 0:
                return new C17189S(this, interfaceC17278j2, 1);
            case 1:
                return new C17204V(this, interfaceC17278j2);
            case 2:
                return new C17285l(this, interfaceC17278j2, 4);
            default:
                return new C17211W1(this, interfaceC17278j2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17194T(AbstractC17224Z abstractC17224Z, IntConsumer intConsumer) {
        super(abstractC17224Z, 0);
        this.f50042t = 0;
        this.f50043u = intConsumer;
    }
}
