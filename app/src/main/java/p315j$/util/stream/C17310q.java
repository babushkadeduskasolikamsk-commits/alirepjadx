package p315j$.util.stream;

import java.util.function.Consumer;

/* renamed from: j$.util.stream.q */
/* loaded from: classes2.dex */
public final class C17310q extends AbstractC17232a2 {

    /* renamed from: t */
    public final /* synthetic */ int f50232t;

    /* renamed from: u */
    public final /* synthetic */ Object f50233u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17310q(AbstractC17229a abstractC17229a, int i11, Object obj, int i12) {
        super(abstractC17229a, i11);
        this.f50232t = i12;
        this.f50233u = obj;
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: Q0 */
    public final InterfaceC17278j2 mo56355Q0(int i11, InterfaceC17278j2 interfaceC17278j2) {
        switch (this.f50232t) {
            case 0:
                return new C17305p(this, interfaceC17278j2, 0);
            case 1:
                return new C17189S(this, interfaceC17278j2, 0);
            case 2:
                return new C17236b0(this, interfaceC17278j2, 0);
            case 3:
                return new C17285l(this, interfaceC17278j2, 1);
            case 4:
                return new C17285l(this, interfaceC17278j2, 2);
            case 5:
                return new C17285l(this, interfaceC17278j2, 3);
            default:
                return new C17280k(this, interfaceC17278j2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17310q(AbstractC17238b2 abstractC17238b2, Consumer consumer) {
        super(abstractC17238b2, 0);
        this.f50232t = 3;
        this.f50233u = consumer;
    }
}
