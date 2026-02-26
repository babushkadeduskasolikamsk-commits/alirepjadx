package io.appmetrica.analytics.location.impl;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.location.impl.n */
/* loaded from: classes6.dex */
public final class C16784n implements LocationListener {

    /* renamed from: a */
    public final C16786p f48984a;

    public C16784n(C16786p c16786p) {
        this.f48984a = c16786p;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        if (location != null) {
            C16786p c16786p = this.f48984a;
            c16786p.getClass();
            String provider = location.getProvider();
            C16792v c16792v = (C16792v) c16786p.f48990e.get(provider);
            if (c16792v == null) {
                C16792v c16792v2 = new C16792v(c16786p.f48986a.f48964a);
                c16792v2.f48999c.add(c16786p.f48988c);
                Iterator it = c16786p.f48989d.iterator();
                while (it.hasNext()) {
                    c16792v2.f48999c.add((Consumer) it.next());
                }
                c16786p.f48990e.put(provider, c16792v2);
                c16792v = c16792v2;
            } else {
                c16792v.f48997a = c16786p.f48986a.f48964a;
            }
            if (c16792v.f49000d != null) {
                boolean zDidTimePassMillis = c16792v.f48998b.didTimePassMillis(c16792v.f49001e, c16792v.f48997a.getUpdateTimeInterval(), "isSavedLocationOutdated");
                boolean z11 = location.distanceTo(c16792v.f49000d) > c16792v.f48997a.getUpdateDistanceInterval();
                boolean z12 = c16792v.f49000d == null || location.getTime() - c16792v.f49000d.getTime() >= 0;
                if ((!zDidTimePassMillis && !z11) || !z12) {
                    return;
                }
            }
            c16792v.f49000d = location;
            c16792v.f49001e = System.currentTimeMillis();
            Iterator it2 = c16792v.f48999c.iterator();
            while (it2.hasNext()) {
                ((Consumer) it2.next()).consume(location);
            }
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i11, Bundle bundle) {
    }
}
