package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.Kh */
/* loaded from: classes6.dex */
public final class C15751Kh implements InterfaceC16566rn {

    /* renamed from: a */
    public final Map f46405a;

    public C15751Kh(@NonNull Map<String, ?> map) {
        this.f46405a = map;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16566rn
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16516pn mo53754a(@Nullable String str) {
        return this.f46405a.containsKey(str) ? new C16516pn(this, false, String.format("Failed to activate AppMetrica with provided apiKey ApiKey %s has already been used by another reporter.", str)) : new C16516pn(this, true, "");
    }
}
