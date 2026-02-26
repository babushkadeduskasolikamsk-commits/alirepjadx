package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.Hi */
/* loaded from: classes6.dex */
public abstract class AbstractC15678Hi implements InterfaceC16722y4 {
    @Override // io.appmetrica.analytics.impl.InterfaceC16722y4
    @NonNull
    /* renamed from: a */
    public abstract /* synthetic */ InterfaceC16697x4 mo53866a(@NonNull Context context, @NonNull C16498p5 c16498p5, @NonNull C16422m4 c16422m4, @NonNull C15639G4 c15639g4);

    @NonNull
    /* renamed from: a */
    public final InterfaceC16697x4 m53867a(@NonNull C16173c5 c16173c5, @NonNull C16498p5 c16498p5) {
        C16133ag c16133ag;
        synchronized (c16498p5) {
            c16133ag = (C16133ag) c16498p5.f48335a.get(c16173c5.toString());
        }
        return new C15653Gi(c16133ag);
    }
}
