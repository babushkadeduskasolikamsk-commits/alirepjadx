package io.appmetrica.analytics.location.impl;

import android.content.Context;
import android.location.LocationListener;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.permission.SinglePermissionStrategy;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider;
import io.appmetrica.analytics.locationapi.internal.LocationReceiver;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProvider;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.location.impl.q */
/* loaded from: classes6.dex */
public final class C16787q implements LastKnownLocationExtractorProvider, LocationReceiverProvider {

    /* renamed from: a */
    public final String f48991a = "location-passive-provider";

    /* renamed from: b */
    public C16790t f48992b;

    @NotNull
    /* renamed from: a */
    public final C16790t m55657a(@NotNull Context context, @NotNull PermissionExtractor permissionExtractor, @NotNull IHandlerExecutor iHandlerExecutor, @NotNull LocationListener locationListener) {
        return m55659c(context, permissionExtractor, iHandlerExecutor, locationListener);
    }

    @NotNull
    /* renamed from: b */
    public final C16790t m55658b(@NotNull Context context, @NotNull PermissionExtractor permissionExtractor, @NotNull IHandlerExecutor iHandlerExecutor, @NotNull LocationListener locationListener) {
        return m55659c(context, permissionExtractor, iHandlerExecutor, locationListener);
    }

    /* renamed from: c */
    public final synchronized C16790t m55659c(Context context, PermissionExtractor permissionExtractor, IHandlerExecutor iHandlerExecutor, LocationListener locationListener) {
        C16790t c16790t;
        try {
            if (this.f48992b == null) {
                this.f48992b = new C16790t(context, iHandlerExecutor.getLooper(), new SinglePermissionStrategy(permissionExtractor, "android.permission.ACCESS_FINE_LOCATION"), locationListener);
            }
            c16790t = this.f48992b;
            if (c16790t == null) {
                Intrinsics.throwUninitializedPropertyAccessException("passiveProviderLocationReceiver");
                c16790t = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return c16790t;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider
    public final LastKnownLocationExtractor getExtractor(Context context, PermissionExtractor permissionExtractor, IHandlerExecutor iHandlerExecutor, LocationListener locationListener) {
        return m55659c(context, permissionExtractor, iHandlerExecutor, locationListener);
    }

    @Override // io.appmetrica.analytics.locationapi.internal.Identifiable
    @NotNull
    public final String getIdentifier() {
        return this.f48991a;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationReceiverProvider
    public final LocationReceiver getLocationReceiver(Context context, PermissionExtractor permissionExtractor, IHandlerExecutor iHandlerExecutor, LocationListener locationListener) {
        return m55659c(context, permissionExtractor, iHandlerExecutor, locationListener);
    }
}
