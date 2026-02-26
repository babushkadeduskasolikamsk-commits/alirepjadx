package com.google.android.gms.measurement.internal;

import d00.AbstractC13910m;
import n00.InterfaceC19272f;

/* renamed from: com.google.android.gms.measurement.internal.jd */
/* loaded from: classes5.dex */
public final class C10519jd {

    /* renamed from: a */
    public final InterfaceC19272f f31854a;

    /* renamed from: b */
    public long f31855b;

    public C10519jd(InterfaceC19272f interfaceC19272f) {
        AbstractC13910m.m49335l(interfaceC19272f);
        this.f31854a = interfaceC19272f;
    }

    /* renamed from: a */
    public final void m37118a() {
        this.f31855b = this.f31854a.elapsedRealtime();
    }

    /* renamed from: b */
    public final void m37119b() {
        this.f31855b = 0L;
    }

    /* renamed from: c */
    public final boolean m37120c(long j11) {
        return this.f31855b == 0 || this.f31854a.elapsedRealtime() - this.f31855b >= 3600000;
    }
}
