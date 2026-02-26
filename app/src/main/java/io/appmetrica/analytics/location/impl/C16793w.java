package io.appmetrica.analytics.location.impl;

import android.location.LocationManager;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;

/* renamed from: io.appmetrica.analytics.location.impl.w */
/* loaded from: classes6.dex */
public final class C16793w implements FunctionWithThrowable {

    /* renamed from: a */
    public final /* synthetic */ C16794x f49002a;

    public C16793w(C16794x c16794x) {
        this.f49002a = c16794x;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
    public final Object apply(Object obj) {
        return ((LocationManager) obj).getLastKnownLocation(this.f49002a.f49006d);
    }
}
