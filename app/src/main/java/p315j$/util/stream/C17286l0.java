package p315j$.util.stream;

import java.util.function.Supplier;

/* renamed from: j$.util.stream.l0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17286l0 implements Supplier {

    /* renamed from: a */
    public final /* synthetic */ int f50196a;

    /* renamed from: b */
    public final /* synthetic */ EnumC17316r0 f50197b;

    public /* synthetic */ C17286l0(EnumC17316r0 enumC17316r0, int i11) {
        this.f50196a = i11;
        this.f50197b = enumC17316r0;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f50196a) {
            case 0:
                return new C17301o0(this.f50197b);
            case 1:
                return new C17296n0(this.f50197b);
            default:
                return new C17306p0(this.f50197b);
        }
    }
}
