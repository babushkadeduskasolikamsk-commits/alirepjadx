package io.appmetrica.analytics.location.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.location.impl.x */
/* loaded from: classes6.dex */
public class C16794x implements LastKnownLocationExtractor {

    /* renamed from: a */
    public final Context f49003a;

    /* renamed from: b */
    public final PermissionResolutionStrategy f49004b;

    /* renamed from: c */
    public final LocationListener f49005c;

    /* renamed from: d */
    public final String f49006d;

    public C16794x(@NotNull Context context, @NotNull PermissionResolutionStrategy permissionResolutionStrategy, @NotNull LocationListener locationListener, @NotNull String str) {
        this.f49003a = context;
        this.f49004b = permissionResolutionStrategy;
        this.f49005c = locationListener;
        this.f49006d = str;
    }

    @NotNull
    /* renamed from: a */
    public final Context m55663a() {
        return this.f49003a;
    }

    @NotNull
    /* renamed from: b */
    public final LocationListener m55664b() {
        return this.f49005c;
    }

    @NotNull
    /* renamed from: c */
    public final PermissionResolutionStrategy m55665c() {
        return this.f49004b;
    }

    @NotNull
    /* renamed from: d */
    public final String m55666d() {
        return this.f49006d;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor
    @SuppressLint({"MissingPermission"})
    public final void updateLastKnownLocation() {
        if (this.f49004b.hasNecessaryPermissions(this.f49003a)) {
            Location location = (Location) SystemServiceUtils.accessSystemServiceByNameSafely(this.f49003a, "location", "getting last known location for provider " + this.f49006d, "location manager", new C16793w(this));
            if (location != null) {
                this.f49005c.onLocationChanged(location);
            }
        }
    }
}
