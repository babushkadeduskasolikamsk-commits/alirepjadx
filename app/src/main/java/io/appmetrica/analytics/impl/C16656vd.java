package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;

/* renamed from: io.appmetrica.analytics.impl.vd */
/* loaded from: classes6.dex */
public final class C16656vd implements InterfaceC16566rn {

    /* renamed from: a */
    public final String f48765a;

    public C16656vd(@NonNull String str) {
        this.f48765a = str;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16566rn
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16516pn mo53754a(@Nullable Collection<Object> collection) {
        if (!AbstractC16391kn.m55074a((Collection) collection)) {
            return new C16516pn(this, true, "");
        }
        return new C16516pn(this, false, this.f48765a + " is null or empty.");
    }
}
