package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.t9 */
/* loaded from: classes5.dex */
public final class RunnableC10675t9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C10713w f32177a;

    /* renamed from: b */
    public final /* synthetic */ C10580na f32178b;

    public RunnableC10675t9(C10580na c10580na, C10713w c10713w) {
        this.f32177a = c10713w;
        Objects.requireNonNull(c10580na);
        this.f32178b = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10580na c10580na = this.f32178b;
        C10433e7 c10433e7 = c10580na.f31753a;
        C10496i6 c10496i6M36905x = c10433e7.m36905x();
        C10433e7 c10433e72 = c10496i6M36905x.f31753a;
        c10496i6M36905x.mo36698h();
        C10713w c10713wM37085u = c10496i6M36905x.m37085u();
        C10713w c10713w = this.f32177a;
        if (!C10546l8.m37197u(c10713w.m37647b(), c10713wM37085u.m37647b())) {
            c10433e7.mo36887a().m37586u().m37557b("Lower precedence consent source ignored, proposed source", Integer.valueOf(c10713w.m37647b()));
            return;
        }
        SharedPreferences.Editor editorEdit = c10496i6M36905x.m37080p().edit();
        editorEdit.putString("dma_consent_settings", c10713w.m37650e());
        editorEdit.apply();
        c10433e7.mo36887a().m37588w().m37557b("Setting DMA consent(FE)", c10713w);
        C10433e7 c10433e73 = c10580na.f31753a;
        if (c10433e73.m36881J().m37346D()) {
            c10433e73.m36881J().m37368a0();
        } else {
            c10433e73.m36881J().m37366Y(false);
        }
    }
}
