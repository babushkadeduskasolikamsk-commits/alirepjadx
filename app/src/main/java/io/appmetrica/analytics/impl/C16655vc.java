package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.cache.CachedDataProvider;
import io.appmetrica.analytics.coreutils.internal.permission.AlwaysAllowPermissionStrategy;
import io.appmetrica.analytics.coreutils.internal.permission.SinglePermissionStrategy;
import io.appmetrica.analytics.coreutils.internal.services.telephony.CellularNetworkTypeExtractor;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.vc */
/* loaded from: classes6.dex */
public final class C16655vc implements InterfaceC16690wm {

    /* renamed from: a */
    public final Context f48761a;

    /* renamed from: b */
    public final PermissionResolutionStrategy f48762b;

    /* renamed from: c */
    public final CellularNetworkTypeExtractor f48763c;

    /* renamed from: d */
    public final CachedDataProvider.CachedData f48764d;

    public C16655vc(@NotNull Context context) {
        this.f48761a = context;
        this.f48762b = AndroidUtils.isApiAchieved(29) ? new SinglePermissionStrategy(C16278ga.m54855h().m54863g(), "android.permission.READ_PHONE_STATE") : new AlwaysAllowPermissionStrategy();
        this.f48763c = new CellularNetworkTypeExtractor(context);
        long millis = TimeUnit.SECONDS.toMillis(20L);
        this.f48764d = new CachedDataProvider.CachedData(millis, millis * 2, "mobile-connection");
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16690wm
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final synchronized C16630uc mo55503a() {
        C16630uc c16630uc;
        try {
            c16630uc = (C16630uc) this.f48764d.getData();
            if (c16630uc == null || this.f48764d.shouldUpdateData()) {
                c16630uc = new C16630uc(this.f48762b.hasNecessaryPermissions(this.f48761a) ? this.f48763c.getNetworkType() : "unknown");
                this.f48764d.setData(c16630uc);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return c16630uc;
    }
}
