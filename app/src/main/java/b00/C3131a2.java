package b00;

import b00.AbstractC3210u;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.C8907a;
import i10.C15270j;
import p315j$.util.Objects;

/* renamed from: b00.a2 */
/* loaded from: classes5.dex */
public final class C3131a2 extends AbstractC3210u {

    /* renamed from: d */
    public final /* synthetic */ AbstractC3210u.a f11361d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3131a2(AbstractC3210u.a aVar, Feature[] featureArr, boolean z11, int i11) {
        super(featureArr, z11, i11);
        Objects.requireNonNull(aVar);
        this.f11361d = aVar;
    }

    @Override // b00.AbstractC3210u
    /* renamed from: b */
    public final void mo14585b(C8907a.b bVar, C15270j c15270j) {
        this.f11361d.m14843f().accept(bVar, c15270j);
    }
}
