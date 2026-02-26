package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.network.NetworkClientWithCacheControl;
import io.appmetrica.analytics.modulesapi.internal.network.SimpleNetworkApi;
import io.appmetrica.analytics.networktasks.internal.CacheControlHttpsConnectionPerformer;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.Bk */
/* loaded from: classes6.dex */
public final class C15530Bk implements SimpleNetworkApi {

    /* renamed from: a */
    public final CacheControlHttpsConnectionPerformer f45934a = new CacheControlHttpsConnectionPerformer(((C15730Jk) C16278ga.m54855h().m54879x()).getSslSocketFactory());

    @Override // io.appmetrica.analytics.modulesapi.internal.network.SimpleNetworkApi
    public final void performRequestWithCacheControl(@NotNull String str, @NotNull NetworkClientWithCacheControl networkClientWithCacheControl) {
        this.f45934a.performConnection(str, new C15588E3(networkClientWithCacheControl));
    }
}
