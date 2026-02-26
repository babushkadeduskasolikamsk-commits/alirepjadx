package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.be */
/* loaded from: classes5.dex */
public final class C10392be implements InterfaceC10600oe {

    /* renamed from: a */
    public final /* synthetic */ C10472ge f31514a;

    public C10392be(C10472ge c10472ge) {
        Objects.requireNonNull(c10472ge);
        this.f31514a = c10472ge;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10600oe
    /* renamed from: c */
    public final void mo36836c(String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            this.f31514a.mo36888b().m36705t(new RunnableC10774zd(this, str, str2, bundle));
            return;
        }
        C10472ge c10472ge = this.f31514a;
        if (c10472ge.m37051w0() != null) {
            c10472ge.m37051w0().mo36887a().m37580o().m37557b("AppId not known when logging event", str2);
        }
    }
}
