package io.appmetrica.analytics.location.impl;

import android.content.Context;
import android.location.LocationListener;
import android.os.Looper;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import io.appmetrica.analytics.locationapi.internal.LocationReceiver;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.location.impl.t */
/* loaded from: classes6.dex */
public final class C16790t extends C16794x implements LocationReceiver {

    /* renamed from: e */
    public final Looper f48995e;

    /* renamed from: f */
    public final long f48996f;

    public C16790t(@NotNull Context context, @NotNull Looper looper, @NotNull PermissionResolutionStrategy permissionResolutionStrategy, @NotNull LocationListener locationListener) {
        super(context, permissionResolutionStrategy, locationListener, "passive");
        this.f48995e = looper;
        this.f48996f = TimeUnit.SECONDS.toMillis(1L);
    }

    /* renamed from: b */
    public static final /* synthetic */ float m55661b(C16790t c16790t) {
        c16790t.getClass();
        return 0.0f;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationReceiver
    public final void startLocationUpdates() {
        if (this.f49004b.hasNecessaryPermissions(this.f49003a)) {
            SystemServiceUtils.accessSystemServiceByNameSafely(this.f49003a, "location", "request location updates for " + this.f49006d + " provider", "location manager", new C16788r(this));
        }
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationReceiver
    public final void stopLocationUpdates() {
        SystemServiceUtils.accessSystemServiceByNameSafely(this.f49003a, "location", "stop location updates for passive provider", "location manager", new C16789s(this));
    }
}
