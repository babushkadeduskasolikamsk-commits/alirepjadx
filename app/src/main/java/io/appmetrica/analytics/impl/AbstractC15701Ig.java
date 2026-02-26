package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* renamed from: io.appmetrica.analytics.impl.Ig */
/* loaded from: classes6.dex */
public abstract class AbstractC15701Ig implements InterfaceC15726Jg {

    /* renamed from: a */
    @NonNull
    protected final DataSendingRestrictionController f46251a;

    public AbstractC15701Ig(@NonNull DataSendingRestrictionController dataSendingRestrictionController) {
        this.f46251a = dataSendingRestrictionController;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15726Jg
    /* renamed from: a */
    public boolean mo53898a(@Nullable Boolean bool) {
        return ((Boolean) WrapUtils.getOrDefault(bool, Boolean.TRUE)).booleanValue();
    }
}
