package io.appmetrica.analytics.location.impl;

import android.content.Context;
import android.location.LocationListener;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.gpllibrary.internal.GplLibraryWrapper;
import io.appmetrica.analytics.gpllibrary.internal.IGplLibraryWrapper;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.location.impl.b */
/* loaded from: classes6.dex */
public final class C16772b implements LastKnownLocationExtractor {

    /* renamed from: a */
    public final Context f48953a;

    /* renamed from: b */
    public final PermissionResolutionStrategy f48954b;

    /* renamed from: c */
    public final LocationListener f48955c;

    /* renamed from: d */
    public final IHandlerExecutor f48956d;

    /* renamed from: e */
    public final C16774d f48957e = new C16774d();

    public C16772b(@NotNull Context context, @NotNull PermissionResolutionStrategy permissionResolutionStrategy, @NotNull LocationListener locationListener, @NotNull IHandlerExecutor iHandlerExecutor) {
        this.f48953a = context;
        this.f48954b = permissionResolutionStrategy;
        this.f48955c = locationListener;
        this.f48956d = iHandlerExecutor;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor
    public final void updateLastKnownLocation() {
        IGplLibraryWrapper gplLibraryWrapper;
        if (this.f48954b.hasNecessaryPermissions(this.f48953a)) {
            try {
                C16774d c16774d = this.f48957e;
                Context context = this.f48953a;
                LocationListener locationListener = this.f48955c;
                IHandlerExecutor iHandlerExecutor = this.f48956d;
                c16774d.getClass();
                if (ReflectionUtils.detectClassExists("com.google.android.gms.location.LocationRequest")) {
                    try {
                        gplLibraryWrapper = new GplLibraryWrapper(context, locationListener, iHandlerExecutor.getLooper(), iHandlerExecutor, TimeUnit.SECONDS.toMillis(1L));
                    } catch (Throwable unused) {
                    }
                } else {
                    gplLibraryWrapper = new C16771a();
                }
                gplLibraryWrapper.updateLastKnownLocation();
            } catch (Throwable unused2) {
            }
        }
    }
}
