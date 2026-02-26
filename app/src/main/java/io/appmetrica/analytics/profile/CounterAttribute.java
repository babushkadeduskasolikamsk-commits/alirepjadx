package io.appmetrica.analytics.profile;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.C15978U5;
import io.appmetrica.analytics.impl.C16254fb;
import io.appmetrica.analytics.impl.C16579sb;
import io.appmetrica.analytics.impl.C16624u6;
import io.appmetrica.analytics.impl.InterfaceC16216dn;

/* loaded from: classes6.dex */
public final class CounterAttribute {

    /* renamed from: a */
    private final C16624u6 f49155a;

    public CounterAttribute(String str, C16254fb c16254fb, C16579sb c16579sb) {
        this.f49155a = new C16624u6(str, c16254fb, c16579sb);
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC16216dn> withDelta(double d11) {
        return new UserProfileUpdate<>(new C15978U5(this.f49155a.f48690c, d11));
    }
}
