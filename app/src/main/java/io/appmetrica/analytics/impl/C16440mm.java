package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: io.appmetrica.analytics.impl.mm */
/* loaded from: classes6.dex */
public final class C16440mm implements InterfaceC15756Km {

    /* renamed from: a */
    public final InterfaceC15756Km f48190a;

    /* renamed from: b */
    public final Object f48191b;

    public C16440mm(@NonNull InterfaceC15756Km interfaceC15756Km, @Nullable Object obj) {
        this.f48190a = interfaceC15756Km;
        this.f48191b = obj;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15756Km
    @Nullable
    /* renamed from: a */
    public final Object mo53957a(@Nullable Object obj) {
        return obj != this.f48190a.mo53957a(obj) ? this.f48191b : obj;
    }
}
