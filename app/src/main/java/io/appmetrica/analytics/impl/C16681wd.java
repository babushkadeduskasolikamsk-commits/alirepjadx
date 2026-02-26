package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: io.appmetrica.analytics.impl.wd */
/* loaded from: classes6.dex */
public final class C16681wd implements InterfaceC16566rn {

    /* renamed from: a */
    public final String f48823a;

    public C16681wd(@NonNull String str) {
        this.f48823a = str;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16566rn
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16516pn mo53754a(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            return new C16516pn(this, true, "");
        }
        return new C16516pn(this, false, this.f48823a + " is empty.");
    }
}
