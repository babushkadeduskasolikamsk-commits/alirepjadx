package io.appmetrica.analytics.location.impl;

import android.location.LocationManager;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import kotlin.Unit;

/* renamed from: io.appmetrica.analytics.location.impl.s */
/* loaded from: classes6.dex */
public final class C16789s implements FunctionWithThrowable {

    /* renamed from: a */
    public final /* synthetic */ C16790t f48994a;

    public C16789s(C16790t c16790t) {
        this.f48994a = c16790t;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
    public final Object apply(Object obj) {
        ((LocationManager) obj).removeUpdates(this.f48994a.f49005c);
        return Unit.INSTANCE;
    }
}
