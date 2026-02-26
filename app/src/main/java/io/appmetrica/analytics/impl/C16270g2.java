package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import io.appmetrica.analytics.appsetid.internal.IAppSetIdRetriever;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetId;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetIdProvider;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetIdScope;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.g2 */
/* loaded from: classes6.dex */
public final class C16270g2 implements AppSetIdProvider {

    /* renamed from: a */
    public final Context f47707a;

    /* renamed from: b */
    public final IAppSetIdRetriever f47708b;

    /* renamed from: c */
    public volatile AppSetId f47709c;

    /* renamed from: d */
    public CountDownLatch f47710d;

    /* renamed from: e */
    public final long f47711e;

    /* renamed from: f */
    public final C16245f2 f47712f;

    @VisibleForTesting
    public C16270g2(@NotNull Context context, @NotNull IAppSetIdRetriever iAppSetIdRetriever) {
        this.f47707a = context;
        this.f47708b = iAppSetIdRetriever;
        this.f47710d = new CountDownLatch(1);
        this.f47711e = 20L;
        this.f47712f = new C16245f2(this);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.identifiers.AppSetIdProvider
    @WorkerThread
    @NotNull
    public final synchronized AppSetId getAppSetId() {
        AppSetId appSetId;
        if (this.f47709c == null) {
            try {
                this.f47710d = new CountDownLatch(1);
                this.f47708b.retrieveAppSetId(this.f47707a, this.f47712f);
                this.f47710d.await(this.f47711e, TimeUnit.SECONDS);
            } catch (Throwable unused) {
            }
        }
        appSetId = this.f47709c;
        if (appSetId == null) {
            appSetId = new AppSetId(null, AppSetIdScope.UNKNOWN);
            this.f47709c = appSetId;
        }
        return appSetId;
    }

    public C16270g2(@NotNull Context context) {
        this(context, AbstractC16295h2.m54909a());
    }
}
