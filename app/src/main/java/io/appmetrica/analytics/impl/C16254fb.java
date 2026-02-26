package io.appmetrica.analytics.impl;

import androidx.annotation.Nullable;

/* renamed from: io.appmetrica.analytics.impl.fb */
/* loaded from: classes6.dex */
public final class C16254fb implements InterfaceC16566rn {
    @Override // io.appmetrica.analytics.impl.InterfaceC16566rn
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16516pn mo53754a(@Nullable String str) {
        return str == null ? new C16516pn(this, false, "key is null") : str.startsWith("appmetrica") ? new C16516pn(this, false, "key starts with appmetrica") : str.length() > 200 ? new C16516pn(this, false, "key length more then 200 characters") : new C16516pn(this, true, "");
    }
}
