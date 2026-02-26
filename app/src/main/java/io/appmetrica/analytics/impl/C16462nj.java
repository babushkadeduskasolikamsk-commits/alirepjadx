package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* renamed from: io.appmetrica.analytics.impl.nj */
/* loaded from: classes6.dex */
public final class C16462nj extends AbstractC15701Ig {
    public C16462nj(@NonNull C15616F6 c15616f6) {
        super(c15616f6);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC15701Ig, io.appmetrica.analytics.impl.InterfaceC15726Jg
    /* renamed from: a */
    public final boolean mo53898a(@Nullable Boolean bool) {
        return !this.f46251a.isRestrictedForSdk() && ((Boolean) WrapUtils.getOrDefault(bool, Boolean.TRUE)).booleanValue();
    }
}
