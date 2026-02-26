package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: io.appmetrica.analytics.impl.pk */
/* loaded from: classes6.dex */
public final class C16513pk implements InterfaceC16566rn {

    /* renamed from: a */
    public final C16568s0 f48362a;

    public C16513pk(@NonNull C16568s0 c16568s0) {
        this.f48362a = c16568s0;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16566rn
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16516pn mo53754a(@Nullable Void r32) {
        boolean z11;
        this.f48362a.getClass();
        synchronized (C16543r0.class) {
            z11 = C16543r0.f48450g;
        }
        return z11 ? new C16516pn(this, true, "") : new C16516pn(this, false, "AppMetrica isn't initialized. Use AppMetrica#activate(android.content.Context, String) method to activate.");
    }

    /* renamed from: a */
    public final C16516pn m55237a() {
        return mo53754a((Void) null);
    }
}
