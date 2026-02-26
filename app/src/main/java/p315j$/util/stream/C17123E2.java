package p315j$.util.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.IntFunction;
import p315j$.util.EnumC17078e;
import p315j$.util.Objects;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.E2 */
/* loaded from: classes2.dex */
public final class C17123E2 extends AbstractC17226Z1 {

    /* renamed from: t */
    public final boolean f49930t;

    /* renamed from: u */
    public final Comparator f49931u;

    public C17123E2(AbstractC17238b2 abstractC17238b2) {
        super(abstractC17238b2, EnumC17207V2.f50076q | EnumC17207V2.f50074o);
        this.f49930t = true;
        this.f49931u = EnumC17078e.INSTANCE;
    }

    public C17123E2(AbstractC17238b2 abstractC17238b2, Comparator comparator) {
        super(abstractC17238b2, EnumC17207V2.f50076q | EnumC17207V2.f50075p);
        this.f49930t = false;
        this.f49931u = (Comparator) Objects.requireNonNull(comparator);
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: Q0 */
    public final InterfaceC17278j2 mo56355Q0(int i11, InterfaceC17278j2 interfaceC17278j2) {
        Objects.requireNonNull(interfaceC17278j2);
        if (EnumC17207V2.SORTED.m56428m(i11) && this.f49930t) {
            return interfaceC17278j2;
        }
        if (EnumC17207V2.SIZED.m56428m(i11)) {
            return new C17148J2(interfaceC17278j2, this.f49931u);
        }
        return new C17128F2(interfaceC17278j2, this.f49931u);
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: N0 */
    public final InterfaceC17121E0 mo56353N0(AbstractC17327t1 abstractC17327t1, Spliterator spliterator, IntFunction intFunction) {
        if (EnumC17207V2.SORTED.m56428m(((AbstractC17229a) abstractC17327t1).f50123m) && this.f49930t) {
            return abstractC17327t1.mo56454j0(spliterator, false, intFunction);
        }
        Object[] objArrMo56370m = abstractC17327t1.mo56454j0(spliterator, true, intFunction).mo56370m(intFunction);
        Arrays.sort(objArrMo56370m, this.f49931u);
        return new C17136H0(objArrMo56370m);
    }
}
