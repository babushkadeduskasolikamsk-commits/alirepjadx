package io.appmetrica.analytics.gpllibrary.internal;

import android.location.Location;
import android.location.LocationListener;
import i10.InterfaceC15264g;

/* loaded from: classes5.dex */
class GplOnSuccessListener implements InterfaceC15264g {

    /* renamed from: a */
    private final LocationListener f45828a;

    public GplOnSuccessListener(LocationListener locationListener) {
        this.f45828a = locationListener;
    }

    @Override // i10.InterfaceC15264g
    public void onSuccess(Location location) {
        this.f45828a.onLocationChanged(location);
    }
}
