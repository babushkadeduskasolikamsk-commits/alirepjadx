package com.google.android.gms.measurement.internal;

import android.util.Log;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.r8 */
/* loaded from: classes5.dex */
public final class C10642r8 implements InterfaceC10559m5 {

    /* renamed from: a */
    public final /* synthetic */ C10433e7 f32109a;

    public C10642r8(C10658s8 c10658s8, C10433e7 c10433e7) {
        this.f32109a = c10433e7;
        Objects.requireNonNull(c10658s8);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10559m5
    public final boolean zza() {
        return Log.isLoggable(this.f32109a.mo36887a().m37590z(), 3);
    }
}
