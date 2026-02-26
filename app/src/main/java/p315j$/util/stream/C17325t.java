package p315j$.util.stream;

/* renamed from: j$.util.stream.t */
/* loaded from: classes2.dex */
public final class C17325t extends AbstractC17266h0 {

    /* renamed from: t */
    public final /* synthetic */ int f50252t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17325t(AbstractC17229a abstractC17229a, int i11, int i12) {
        super(abstractC17229a, i11);
        this.f50252t = i12;
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: Q0 */
    public final InterfaceC17278j2 mo56355Q0(int i11, InterfaceC17278j2 interfaceC17278j2) {
        switch (this.f50252t) {
            case 0:
                return new C17305p(this, interfaceC17278j2, 3);
            case 1:
                return new C17199U(0, interfaceC17278j2);
            case 2:
                return new C17189S(this, interfaceC17278j2, 3);
            case 3:
                return new C17236b0(this, interfaceC17278j2, 1);
            case 4:
                return interfaceC17278j2;
            default:
                return new C17236b0(this, interfaceC17278j2, 4);
        }
    }
}
