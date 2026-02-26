package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* renamed from: io.appmetrica.analytics.impl.hm */
/* loaded from: classes6.dex */
public final class C16315hm extends AbstractC15738K4 {

    /* renamed from: g */
    public final InterfaceC15756Km f47854g;

    public C16315hm(@NonNull String str, @NonNull String str2, @NonNull InterfaceC15756Km interfaceC15756Km, @NonNull InterfaceC16566rn interfaceC16566rn, @NonNull AbstractC16120a3 abstractC16120a3) {
        super(0, str, str2, interfaceC16566rn, abstractC16120a3);
        this.f47854g = interfaceC15756Km;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC15738K4
    /* renamed from: a */
    public final void mo53710a(@NonNull C16241en c16241en) {
        String str = (String) this.f47854g.mo53957a(this.f46380f);
        c16241en.f47628d.f47784a = str == null ? new byte[0] : str.getBytes();
    }

    @VisibleForTesting
    /* renamed from: h */
    public final InterfaceC15756Km m54937h() {
        return this.f47854g;
    }
}
