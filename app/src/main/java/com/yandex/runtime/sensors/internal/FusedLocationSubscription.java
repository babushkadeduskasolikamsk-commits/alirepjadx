package com.yandex.runtime.sensors.internal;

import a00.C0013d;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.core.content.ContextCompat;
import c10.AbstractC3539g;
import c10.InterfaceC3535e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC8910d;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.yandex.runtime.NativeObject;
import com.yandex.runtime.Runtime;

/* loaded from: classes4.dex */
public class FusedLocationSubscription extends LocationCallback implements AbstractC8910d.b, AbstractC8910d.c {
    private static final String LOG_TAG = "com.yandex.runtime.sensors.internal.FusedLocationSubscription";
    private InterfaceC3535e fusedLocationProviderClient = null;
    private AbstractC8910d googleApiClient = new AbstractC8910d.a(Runtime.getApplicationContext()).m34062a(AbstractC3539g.f12220a).m34063b(this).m34064c(this).m34065d();
    private LocationRequest locationRequest;
    NativeObject nativeObject;

    public FusedLocationSubscription(float f11, int i11, NativeObject nativeObject) {
        this.nativeObject = nativeObject;
        this.locationRequest = LocationRequest.m36628i().m36639i2(f11).m36637g2(i11).m36638h2(100);
        this.googleApiClient.mo14819d();
    }

    public static final boolean fusedLocationProviderAvailable() {
        return C0013d.m8p().mo12i(Runtime.getApplicationContext()) == 0 && getPlayServicesVersion() >= 11600000;
    }

    private static long getPlayServicesVersion() {
        try {
            return Runtime.getApplicationContext().getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0L;
        }
    }

    public static native void locationChanged(NativeObject nativeObject, Location location);

    public static native void statusChanged(NativeObject nativeObject, boolean z11);

    @Override // b00.InterfaceC3146e
    public void onConnected(Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 23 && ContextCompat.m6897a(Runtime.getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") != 0) {
            Log.e(LOG_TAG, "No ACCESS_FINE_LOCATION permission, can't start FusedProvider");
            return;
        }
        InterfaceC3535e interfaceC3535eM15515a = AbstractC3539g.m15515a(Runtime.getApplicationContext());
        this.fusedLocationProviderClient = interfaceC3535eM15515a;
        interfaceC3535eM15515a.mo15510d(this.locationRequest, this, Looper.getMainLooper());
    }

    @Override // b00.InterfaceC3178m
    public void onConnectionFailed(ConnectionResult connectionResult) {
        statusChanged(this.nativeObject, false);
    }

    @Override // b00.InterfaceC3146e
    public void onConnectionSuspended(int i11) {
        statusChanged(this.nativeObject, false);
    }

    @Override // com.google.android.gms.location.LocationCallback
    public void onLocationResult(LocationResult locationResult) {
        locationChanged(this.nativeObject, locationResult.m36657i());
    }

    public void stop() {
        statusChanged(this.nativeObject, false);
        InterfaceC3535e interfaceC3535e = this.fusedLocationProviderClient;
        if (interfaceC3535e != null) {
            interfaceC3535e.mo15511e(this);
        }
        this.googleApiClient.mo14820e();
    }
}
