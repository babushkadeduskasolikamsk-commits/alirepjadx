package io.appmetrica.analytics.profile;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.AbstractC16206dd;
import io.appmetrica.analytics.impl.InterfaceC16216dn;

/* loaded from: classes6.dex */
public class UserProfileUpdate<T extends InterfaceC16216dn> {

    /* renamed from: a */
    private final InterfaceC16216dn f49164a;

    public UserProfileUpdate(AbstractC16206dd abstractC16206dd) {
        this.f49164a = abstractC16206dd;
    }

    @NonNull
    public T getUserProfileUpdatePatcher() {
        return (T) this.f49164a;
    }
}
