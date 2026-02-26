package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.ValidationException;

/* renamed from: io.appmetrica.analytics.impl.Dm */
/* loaded from: classes6.dex */
public class C15582Dm implements InterfaceC16566rn {

    /* renamed from: a */
    public final InterfaceC16566rn f46034a;

    public C15582Dm(@NonNull InterfaceC16566rn interfaceC16566rn) {
        this.f46034a = interfaceC16566rn;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16566rn
    /* renamed from: a */
    public final C16516pn mo53754a(@Nullable Object obj) {
        C16516pn c16516pnMo53754a = this.f46034a.mo53754a(obj);
        if (c16516pnMo53754a.f48365a) {
            return c16516pnMo53754a;
        }
        throw new ValidationException(c16516pnMo53754a.f48366b);
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public final InterfaceC16566rn m53755a() {
        return this.f46034a;
    }
}
