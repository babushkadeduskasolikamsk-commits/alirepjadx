package p315j$.util.stream;

import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.A1 */
/* loaded from: classes2.dex */
public final class C17102A1 extends AbstractC17327t1 {

    /* renamed from: h */
    public final /* synthetic */ int f49894h;

    public /* synthetic */ C17102A1(int i11) {
        this.f49894h = i11;
    }

    @Override // p315j$.util.stream.AbstractC17327t1
    /* renamed from: D0 */
    public final InterfaceC17172O1 mo56345D0() {
        switch (this.f49894h) {
            case 0:
                return new C17191S1();
            case 1:
                return new C17182Q1();
            case 2:
                return new C17196T1();
            default:
                return new C17186R1();
        }
    }

    @Override // p315j$.util.stream.AbstractC17327t1, p315j$.util.stream.InterfaceC17134G3
    /* renamed from: f */
    public final Object mo56319f(AbstractC17229a abstractC17229a, Spliterator spliterator) {
        switch (this.f49894h) {
            case 0:
                if (!EnumC17207V2.SIZED.m56428m(abstractC17229a.f50123m)) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!EnumC17207V2.SIZED.m56428m(abstractC17229a.f50123m)) {
                    break;
                } else {
                    break;
                }
            case 2:
                if (!EnumC17207V2.SIZED.m56428m(abstractC17229a.f50123m)) {
                    break;
                } else {
                    break;
                }
            default:
                if (!EnumC17207V2.SIZED.m56428m(abstractC17229a.f50123m)) {
                    break;
                } else {
                    break;
                }
        }
        return (Long) super.mo56319f(abstractC17229a, spliterator);
    }

    @Override // p315j$.util.stream.AbstractC17327t1, p315j$.util.stream.InterfaceC17134G3
    /* renamed from: i */
    public final Object mo56320i(AbstractC17327t1 abstractC17327t1, Spliterator spliterator) {
        switch (this.f49894h) {
            case 0:
                if (!EnumC17207V2.SIZED.m56428m(((AbstractC17229a) abstractC17327t1).f50123m)) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!EnumC17207V2.SIZED.m56428m(((AbstractC17229a) abstractC17327t1).f50123m)) {
                    break;
                } else {
                    break;
                }
            case 2:
                if (!EnumC17207V2.SIZED.m56428m(((AbstractC17229a) abstractC17327t1).f50123m)) {
                    break;
                } else {
                    break;
                }
            default:
                if (!EnumC17207V2.SIZED.m56428m(((AbstractC17229a) abstractC17327t1).f50123m)) {
                    break;
                } else {
                    break;
                }
        }
        return (Long) super.mo56320i(abstractC17327t1, spliterator);
    }

    @Override // p315j$.util.stream.AbstractC17327t1, p315j$.util.stream.InterfaceC17134G3
    /* renamed from: u */
    public final int mo56321u() {
        switch (this.f49894h) {
        }
        return EnumC17207V2.f50077r;
    }
}
