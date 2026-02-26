package io.appmetrica.analytics.gpllibrary.internal;

import android.location.LocationListener;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;

/* loaded from: classes5.dex */
class GplLocationCallback extends LocationCallback {

    /* renamed from: a */
    private final LocationListener f45827a;

    public GplLocationCallback(LocationListener locationListener) {
        this.f45827a = locationListener;
    }

    @Override // com.google.android.gms.location.LocationCallback
    public void onLocationResult(LocationResult locationResult) {
        this.f45827a.onLocationChanged(locationResult.m36657i());
    }
}
