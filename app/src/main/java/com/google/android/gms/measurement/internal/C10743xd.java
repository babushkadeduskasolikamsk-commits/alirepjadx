package com.google.android.gms.measurement.internal;

import android.content.Intent;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.xd */
/* loaded from: classes5.dex */
public final class C10743xd extends AbstractC10697v {

    /* renamed from: e */
    public final /* synthetic */ C10472ge f32464e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10743xd(C10472ge c10472ge, InterfaceC10514j8 interfaceC10514j8) {
        super(interfaceC10514j8);
        Objects.requireNonNull(c10472ge);
        this.f32464e = c10472ge;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10697v
    /* renamed from: a */
    public final void mo36848a() {
        C10472ge c10472ge = this.f32464e;
        c10472ge.mo36888b().mo36698h();
        String str = (String) c10472ge.m37053x0().pollFirst();
        if (str != null) {
            c10472ge.m37055y0(c10472ge.mo36891e().elapsedRealtime());
            c10472ge.mo36887a().m37588w().m37557b("Sending trigger URI notification to app", str);
            Intent intent = new Intent();
            intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            intent.setPackage(str);
            C10472ge.m36967V(c10472ge.mo36890d(), intent);
        }
        c10472ge.m37048u0();
    }
}
