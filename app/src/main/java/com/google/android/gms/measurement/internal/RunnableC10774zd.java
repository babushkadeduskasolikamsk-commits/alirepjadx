package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.zd */
/* loaded from: classes5.dex */
public final class RunnableC10774zd implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f32532a;

    /* renamed from: b */
    public final /* synthetic */ String f32533b;

    /* renamed from: c */
    public final /* synthetic */ Bundle f32534c;

    /* renamed from: d */
    public final /* synthetic */ C10392be f32535d;

    public RunnableC10774zd(C10392be c10392be, String str, String str2, Bundle bundle) {
        this.f32532a = str;
        this.f32533b = str2;
        this.f32534c = bundle;
        Objects.requireNonNull(c10392be);
        this.f32535d = c10392be;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10472ge c10472ge = this.f32535d.f31514a;
        C10616pe c10616peM36999N0 = c10472ge.m36999N0();
        long jCurrentTimeMillis = c10472ge.mo36891e().currentTimeMillis();
        String str = this.f32532a;
        c10472ge.m37023i((zzbg) AbstractC13910m.m49335l(c10616peM36999N0.m37419R(str, this.f32533b, this.f32534c, "auto", jCurrentTimeMillis, false, true)), str);
    }
}
