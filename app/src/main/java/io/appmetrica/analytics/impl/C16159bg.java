package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* renamed from: io.appmetrica.analytics.impl.bg */
/* loaded from: classes6.dex */
public final class C16159bg implements InterfaceC15765L7 {

    /* renamed from: a */
    public final InterfaceC16373k5 f47394a;

    public C16159bg(@NonNull InterfaceC16373k5 interfaceC16373k5) {
        this.f47394a = interfaceC16373k5;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15765L7
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C16133ag mo53984a(@NonNull Context context, @NonNull C16173c5 c16173c5, @NonNull C15639G4 c15639g4) {
        return new C16133ag(context, c16173c5, c15639g4, this.f47394a, new C16198d5(), C15898Qk.m54157a());
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public final InterfaceC16373k5 m54641a() {
        return this.f47394a;
    }
}
