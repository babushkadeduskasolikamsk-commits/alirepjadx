package b00;

import com.google.android.gms.common.api.C8907a;
import java.util.ArrayList;
import p315j$.util.Objects;

/* renamed from: b00.i0 */
/* loaded from: classes5.dex */
public final class C3163i0 extends AbstractRunnableC3179m0 {

    /* renamed from: b */
    public final ArrayList f11447b;

    /* renamed from: c */
    public final /* synthetic */ C3183n0 f11448c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3163i0(C3183n0 c3183n0, ArrayList arrayList) {
        super(c3183n0, null);
        Objects.requireNonNull(c3183n0);
        this.f11448c = c3183n0;
        this.f11447b = arrayList;
    }

    @Override // b00.AbstractRunnableC3179m0
    /* renamed from: a */
    public final void mo14719a() {
        C3183n0 c3183n0 = this.f11448c;
        c3183n0.m14771A().f11605s.f11549p = c3183n0.m14796y();
        ArrayList arrayList = this.f11447b;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((C8907a.f) arrayList.get(i11)).m34032m(c3183n0.m14777G(), c3183n0.m14771A().f11605s.f11549p);
        }
    }
}
