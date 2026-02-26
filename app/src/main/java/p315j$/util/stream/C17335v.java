package p315j$.util.stream;

import java.util.function.DoubleConsumer;

/* renamed from: j$.util.stream.v */
/* loaded from: classes2.dex */
public final class C17335v extends AbstractC17350y {

    /* renamed from: t */
    public final /* synthetic */ int f50272t;

    /* renamed from: u */
    public final /* synthetic */ Object f50273u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17335v(AbstractC17229a abstractC17229a, int i11, Object obj, int i12) {
        super(abstractC17229a, i11);
        this.f50272t = i12;
        this.f50273u = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17335v(AbstractC17355z abstractC17355z, DoubleConsumer doubleConsumer) {
        super(abstractC17355z, 0);
        this.f50272t = 1;
        this.f50273u = doubleConsumer;
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: Q0 */
    public final InterfaceC17278j2 mo56355Q0(int i11, InterfaceC17278j2 interfaceC17278j2) {
        switch (this.f50272t) {
            case 0:
                return new C17330u(this, interfaceC17278j2);
            case 1:
                return new C17305p(this, interfaceC17278j2, 5);
            case 2:
                return new C17285l(this, interfaceC17278j2, 6);
            default:
                return new C17211W1(this, interfaceC17278j2);
        }
    }
}
