package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.LocationManager;

/* renamed from: io.appmetrica.analytics.impl.F2 */
/* loaded from: classes6.dex */
public final class C15612F2 {

    /* renamed from: a */
    public final LocationManager f46083a;

    public C15612F2(Context context) {
        this((LocationManager) context.getSystemService("location"));
    }

    public C15612F2(LocationManager locationManager) {
        this.f46083a = locationManager;
    }
}
