package p315j$.util.stream;

import java.util.function.IntFunction;
import java.util.function.Predicate;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.J3 */
/* loaded from: classes2.dex */
public final class C17149J3 extends AbstractC17226Z1 implements InterfaceC17188R3 {

    /* renamed from: t */
    public final /* synthetic */ int f49978t;

    /* renamed from: u */
    public final /* synthetic */ Predicate f49979u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17149J3(AbstractC17238b2 abstractC17238b2, int i11, Predicate predicate, int i12) {
        super(abstractC17238b2, i11);
        this.f49978t = i12;
        this.f49979u = predicate;
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: O0 */
    public final Spliterator mo56354O0(AbstractC17229a abstractC17229a, Spliterator spliterator) {
        switch (this.f49978t) {
            case 0:
                return EnumC17207V2.ORDERED.m56428m(abstractC17229a.f50123m) ? mo56353N0(abstractC17229a, spliterator, new C17230a0(8)).spliterator() : new C17223Y3(abstractC17229a.mo56447G0(spliterator), this.f49979u, 1);
            default:
                return EnumC17207V2.ORDERED.m56428m(abstractC17229a.f50123m) ? mo56353N0(abstractC17229a, spliterator, new C17230a0(8)).spliterator() : new C17223Y3(abstractC17229a.mo56447G0(spliterator), this.f49979u, 0);
        }
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: N0 */
    public final InterfaceC17121E0 mo56353N0(AbstractC17327t1 abstractC17327t1, Spliterator spliterator, IntFunction intFunction) {
        switch (this.f49978t) {
            case 0:
                return (InterfaceC17121E0) new C17203U3(this, abstractC17327t1, spliterator, intFunction).invoke();
            default:
                return (InterfaceC17121E0) new C17198T3(this, abstractC17327t1, spliterator, intFunction).invoke();
        }
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: Q0 */
    public final InterfaceC17278j2 mo56355Q0(int i11, InterfaceC17278j2 interfaceC17278j2) {
        switch (this.f49978t) {
            case 0:
                return new C17280k(this, interfaceC17278j2);
            default:
                return new C17154K3(this, interfaceC17278j2, false);
        }
    }

    @Override // p315j$.util.stream.InterfaceC17188R3
    /* renamed from: h */
    public InterfaceC17193S3 mo56356h(InterfaceC17341w0 interfaceC17341w0, boolean z11) {
        return new C17154K3(this, interfaceC17341w0, z11);
    }
}
