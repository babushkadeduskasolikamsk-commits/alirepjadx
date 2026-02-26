package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.ze */
/* loaded from: classes6.dex */
public final class C16757ze implements InterfaceC15813N7 {

    /* renamed from: a */
    @NonNull
    public final C15796Me f48926a;

    /* renamed from: b */
    @NonNull
    public final List<C16732ye> f48927b;

    public C16757ze(@NonNull C15796Me c15796Me, @NonNull List<C16732ye> list) {
        this.f48926a = c15796Me;
        this.f48927b = list;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15813N7
    @NonNull
    /* renamed from: a */
    public final List<C16732ye> mo54074a() {
        return this.f48927b;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15813N7
    @Nullable
    /* renamed from: b */
    public final Object mo54075b() {
        return this.f48926a;
    }

    @Nullable
    /* renamed from: c */
    public final C15796Me m55615c() {
        return this.f48926a;
    }

    public final String toString() {
        return "PreloadInfoData{chosenPreloadInfo=" + this.f48926a + ", candidates=" + this.f48927b + '}';
    }
}
