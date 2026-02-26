package b00;

import b00.C3186o;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.C8907a;
import i10.C15270j;
import p315j$.util.Objects;

/* renamed from: b00.t1 */
/* loaded from: classes5.dex */
public final class C3208t1 extends AbstractC3182n {

    /* renamed from: e */
    public final /* synthetic */ C3186o.a f11563e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3208t1(C3186o.a aVar, C3170k c3170k, Feature[] featureArr, boolean z11, int i11) {
        super(c3170k, featureArr, z11, i11);
        Objects.requireNonNull(aVar);
        this.f11563e = aVar;
    }

    @Override // b00.AbstractC3182n
    /* renamed from: d */
    public final void mo14767d(C8907a.b bVar, C15270j c15270j) {
        this.f11563e.m14804f().accept(bVar, c15270j);
    }
}
