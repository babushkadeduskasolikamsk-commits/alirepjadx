package p315j$.util.stream;

import java.util.Arrays;
import java.util.function.IntFunction;
import p315j$.util.InterfaceC17024B;
import p315j$.util.Objects;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.B2 */
/* loaded from: classes2.dex */
public final class C17108B2 extends AbstractC17345x implements InterfaceC17188R3 {

    /* renamed from: t */
    public final /* synthetic */ int f49902t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17108B2(AbstractC17229a abstractC17229a, int i11, int i12) {
        super(abstractC17229a, i11);
        this.f49902t = i12;
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: O0 */
    public Spliterator mo56354O0(AbstractC17229a abstractC17229a, Spliterator spliterator) {
        switch (this.f49902t) {
            case 1:
                return EnumC17207V2.ORDERED.m56428m(abstractC17229a.f50123m) ? mo56353N0(abstractC17229a, spliterator, new C17230a0(26)).spliterator() : new C17208V3((InterfaceC17024B) abstractC17229a.mo56447G0(spliterator), 1);
            case 2:
                return EnumC17207V2.ORDERED.m56428m(abstractC17229a.f50123m) ? mo56353N0(abstractC17229a, spliterator, new C17230a0(27)).spliterator() : new C17208V3((InterfaceC17024B) abstractC17229a.mo56447G0(spliterator), 0);
            default:
                return super.mo56354O0(abstractC17229a, spliterator);
        }
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: N0 */
    public final InterfaceC17121E0 mo56353N0(AbstractC17327t1 abstractC17327t1, Spliterator spliterator, IntFunction intFunction) {
        switch (this.f49902t) {
            case 0:
                if (EnumC17207V2.SORTED.m56428m(((AbstractC17229a) abstractC17327t1).f50123m)) {
                    return abstractC17327t1.mo56454j0(spliterator, false, intFunction);
                }
                double[] dArr = (double[]) ((InterfaceC17351y0) abstractC17327t1.mo56454j0(spliterator, true, intFunction)).mo56361b();
                Arrays.sort(dArr);
                return new C17181Q0(dArr);
            case 1:
                return (InterfaceC17121E0) new C17203U3(this, abstractC17327t1, spliterator, intFunction).invoke();
            default:
                return (InterfaceC17121E0) new C17198T3(this, abstractC17327t1, spliterator, intFunction).invoke();
        }
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: Q0 */
    public final InterfaceC17278j2 mo56355Q0(int i11, InterfaceC17278j2 interfaceC17278j2) {
        switch (this.f49902t) {
            case 0:
                Objects.requireNonNull(interfaceC17278j2);
                if (EnumC17207V2.SORTED.m56428m(i11)) {
                    return interfaceC17278j2;
                }
                return EnumC17207V2.SIZED.m56428m(i11) ? new C17133G2(interfaceC17278j2) : new C17353y2(interfaceC17278j2);
            case 1:
                return new C17179P3(this, interfaceC17278j2);
            default:
                return new C17184Q3(this, interfaceC17278j2, false);
        }
    }

    @Override // p315j$.util.stream.InterfaceC17188R3
    /* renamed from: h */
    public InterfaceC17193S3 mo56356h(InterfaceC17341w0 interfaceC17341w0, boolean z11) {
        return new C17184Q3(this, interfaceC17341w0, z11);
    }
}
