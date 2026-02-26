package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC9628ye;
import java.util.List;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.p6 */
/* loaded from: classes.dex */
public final class C10608p6 implements InterfaceC9628ye {

    /* renamed from: a */
    public final /* synthetic */ C10704v6 f32038a;

    public C10608p6(C10704v6 c10704v6) {
        Objects.requireNonNull(c10704v6);
        this.f32038a = c10704v6;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9628ye
    /* renamed from: a */
    public final void mo36228a(int i11, String str, List list, boolean z11, boolean z12) {
        int i12 = i11 - 1;
        C10655s5 c10655s5M37586u = i12 != 0 ? i12 != 1 ? i12 != 3 ? i12 != 4 ? this.f32038a.f31753a.mo36887a().m37586u() : z11 ? this.f32038a.f31753a.mo36887a().m37584s() : !z12 ? this.f32038a.f31753a.mo36887a().m37585t() : this.f32038a.f31753a.mo36887a().m37583r() : this.f32038a.f31753a.mo36887a().m37588w() : z11 ? this.f32038a.f31753a.mo36887a().m37581p() : !z12 ? this.f32038a.f31753a.mo36887a().m37582q() : this.f32038a.f31753a.mo36887a().m37580o() : this.f32038a.f31753a.mo36887a().m37587v();
        int size = list.size();
        if (size == 1) {
            c10655s5M37586u.m37557b(str, list.get(0));
            return;
        }
        if (size == 2) {
            c10655s5M37586u.m37558c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            c10655s5M37586u.m37556a(str);
        } else {
            c10655s5M37586u.m37559d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
