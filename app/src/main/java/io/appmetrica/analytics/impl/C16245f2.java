package io.appmetrica.analytics.impl;

import androidx.annotation.MainThread;
import io.appmetrica.analytics.appsetid.internal.AppSetIdListener;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetId;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetIdScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.f2 */
/* loaded from: classes6.dex */
public final class C16245f2 implements AppSetIdListener {

    /* renamed from: a */
    public final /* synthetic */ C16270g2 f47640a;

    public C16245f2(C16270g2 c16270g2) {
        this.f47640a = c16270g2;
    }

    @Override // io.appmetrica.analytics.appsetid.internal.AppSetIdListener
    @MainThread
    public final void onAppSetIdRetrieved(@Nullable String str, @NotNull AppSetIdScope appSetIdScope) {
        this.f47640a.f47709c = new AppSetId(str, appSetIdScope);
        this.f47640a.f47710d.countDown();
    }

    @Override // io.appmetrica.analytics.appsetid.internal.AppSetIdListener
    @MainThread
    public final void onFailure(@Nullable Throwable th2) {
        this.f47640a.f47710d.countDown();
    }
}
