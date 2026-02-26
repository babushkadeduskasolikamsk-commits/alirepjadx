package io.appmetrica.analytics.location.impl;

import android.location.LocationManager;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import kotlin.Unit;

/* renamed from: io.appmetrica.analytics.location.impl.r */
/* loaded from: classes6.dex */
public final class C16788r implements FunctionWithThrowable {

    /* renamed from: a */
    public final /* synthetic */ C16790t f48993a;

    public C16788r(C16790t c16790t) {
        this.f48993a = c16790t;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
    public final Object apply(Object obj) {
        LocationManager locationManager = (LocationManager) obj;
        C16790t c16790t = this.f48993a;
        locationManager.requestLocationUpdates(c16790t.f49006d, c16790t.f48996f, 0.0f, c16790t.f49005c, c16790t.f48995e);
        return Unit.INSTANCE;
    }
}
