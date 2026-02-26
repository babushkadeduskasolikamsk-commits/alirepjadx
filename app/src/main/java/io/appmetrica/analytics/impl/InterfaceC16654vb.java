package io.appmetrica.analytics.impl;

import android.location.Location;
import io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.vb */
/* loaded from: classes6.dex */
public interface InterfaceC16654vb extends LocationServiceApi {
    /* renamed from: a */
    void mo55500a(@NotNull Object obj);

    /* renamed from: a */
    void mo55501a(boolean z11);

    /* renamed from: b */
    void mo55502b(@NotNull Object obj);

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    @Nullable
    Location getLocation();

    void init();
}
