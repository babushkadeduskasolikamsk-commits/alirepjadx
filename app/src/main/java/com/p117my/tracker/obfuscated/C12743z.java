package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;

/* renamed from: com.my.tracker.obfuscated.z */
/* loaded from: classes5.dex */
public final class C12743z {

    /* renamed from: a */
    Location f38427a;

    /* renamed from: b */
    int f38428b = -1;

    /* renamed from: c */
    private volatile boolean f38429c = true;

    /* renamed from: a */
    public void m46498a(Context context) {
        LocationManager locationManager;
        int i11;
        Location location = null;
        this.f38427a = null;
        this.f38428b = -1;
        if (this.f38429c && C12676i0.m46057a("android.permission.ACCESS_FINE_LOCATION", context) && C12676i0.m46057a("android.permission.ACCESS_COARSE_LOCATION", context) && !C12676i0.m46056a() && (locationManager = (LocationManager) context.getSystemService("location")) != null) {
            String str = null;
            long j11 = 0;
            float f11 = Float.MAX_VALUE;
            for (String str2 : locationManager.getAllProviders()) {
                try {
                    Location lastKnownLocation = locationManager.getLastKnownLocation(str2);
                    if (lastKnownLocation != null) {
                        float accuracy = lastKnownLocation.getAccuracy();
                        long time = lastKnownLocation.getTime();
                        if (location == null || (time > j11 && accuracy < f11)) {
                            str = str2;
                            location = lastKnownLocation;
                            f11 = accuracy;
                            j11 = time;
                        }
                    }
                } catch (SecurityException unused) {
                    C12728v0.m46439a("Permission android.permission.ACCESS_COARSE_LOCATION or android.permission.ACCESS_FINE_LOCATION check was positive, but still got security exception on the location provider");
                }
            }
            if (location != null) {
                this.f38427a = location;
                str.getClass();
                switch (str) {
                    case "passive":
                        i11 = 4;
                        break;
                    case "gps":
                        this.f38428b = 2;
                        return;
                    case "network":
                        i11 = 3;
                        break;
                    default:
                        this.f38428b = 1;
                        return;
                }
                this.f38428b = i11;
            }
        }
    }

    /* renamed from: b */
    public void m46501b(Context context) {
    }

    /* renamed from: a */
    public void m46499a(C12696n0 c12696n0, Context context) {
        Location location = this.f38427a;
        if (location != null) {
            c12696n0.m46258a(location, this.f38428b);
        }
    }

    /* renamed from: a */
    public void m46500a(boolean z11) {
        this.f38429c = z11;
    }
}
