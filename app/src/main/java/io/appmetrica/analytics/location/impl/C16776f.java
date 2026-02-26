package io.appmetrica.analytics.location.impl;

import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.permission.SinglePermissionStrategy;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.location.impl.f */
/* loaded from: classes6.dex */
public final class C16776f implements InterfaceC16791u {
    @Override // io.appmetrica.analytics.location.impl.InterfaceC16791u
    @NotNull
    /* renamed from: a */
    public final PermissionResolutionStrategy mo55643a(@NotNull PermissionExtractor permissionExtractor) {
        return new SinglePermissionStrategy(permissionExtractor, "android.permission.ACCESS_COARSE_LOCATION");
    }
}
