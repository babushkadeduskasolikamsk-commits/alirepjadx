package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: io.appmetrica.analytics.impl.yd */
/* loaded from: classes6.dex */
public final class C16731yd implements InterfaceC16566rn {

    /* renamed from: a */
    public final String f48895a;

    public C16731yd(@NonNull String str) {
        this.f48895a = str;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16566rn
    /* renamed from: a */
    public final C16516pn mo53754a(@Nullable Object obj) {
        if (obj != null) {
            return new C16516pn(this, true, "");
        }
        return new C16516pn(this, false, this.f48895a + " is null.");
    }

    @NonNull
    /* renamed from: a */
    public final String m55581a() {
        return this.f48895a;
    }
}
