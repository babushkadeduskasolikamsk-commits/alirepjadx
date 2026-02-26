package io.appmetrica.analytics.impl;

import android.os.Bundle;
import androidx.annotation.WorkerThread;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.K1 */
/* loaded from: classes6.dex */
public final class C15735K1 implements InterfaceC16662vj {

    /* renamed from: b */
    @NotNull
    public static final C15711J1 f46372b = new C15711J1();

    /* renamed from: c */
    public static final int f46373c = 1;

    /* renamed from: a */
    public final InterfaceC16393l0 f46374a;

    public C15735K1(@NotNull InterfaceC16393l0 interfaceC16393l0) {
        this.f46374a = interfaceC16393l0;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16662vj
    @WorkerThread
    public final void reportData(int i11, @NotNull Bundle bundle) {
        ((C15661H1) this.f46374a).m53839a(bundle);
    }
}
