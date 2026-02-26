package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.p303io.IExecutionPolicy;
import io.appmetrica.analytics.coreapi.internal.p303io.SslSocketFactoryProvider;
import io.appmetrica.analytics.modulesapi.internal.network.SimpleNetworkApi;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceNetworkContext;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.pd */
/* loaded from: classes6.dex */
public final class C16506pd implements ServiceNetworkContext {

    /* renamed from: a */
    public final C16627u9 f48357a;

    /* renamed from: b */
    public final String f48358b = new C16166bn().m54644a();

    /* renamed from: c */
    public final C15530Bk f48359c = new C15530Bk();

    public C16506pd(@NotNull Context context) {
        this.f48357a = new C16627u9(context);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceNetworkContext
    @NotNull
    public final IExecutionPolicy getExecutionPolicy() {
        return this.f48357a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceNetworkContext
    @NotNull
    public final SimpleNetworkApi getNetworkApi() {
        return this.f48359c;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceNetworkContext
    @NotNull
    public final SslSocketFactoryProvider getSslSocketFactoryProvider() {
        return C16278ga.f47728C.m54879x();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceNetworkContext
    @NotNull
    public final String getUserAgent() {
        return this.f48358b;
    }
}
