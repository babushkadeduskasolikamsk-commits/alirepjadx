package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import androidx.core.content.PermissionChecker;
import java.util.Calendar;

/* renamed from: androidx.appcompat.app.u */
/* loaded from: classes3.dex */
public class C0534u {

    /* renamed from: d */
    public static C0534u f1549d;

    /* renamed from: a */
    public final Context f1550a;

    /* renamed from: b */
    public final LocationManager f1551b;

    /* renamed from: c */
    public final a f1552c = new a();

    /* renamed from: androidx.appcompat.app.u$a */
    public static class a {

        /* renamed from: a */
        public boolean f1553a;

        /* renamed from: b */
        public long f1554b;
    }

    public C0534u(Context context, LocationManager locationManager) {
        this.f1550a = context;
        this.f1551b = locationManager;
    }

    /* renamed from: a */
    public static C0534u m1587a(Context context) {
        if (f1549d == null) {
            Context applicationContext = context.getApplicationContext();
            f1549d = new C0534u(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f1549d;
    }

    /* renamed from: b */
    public final Location m1588b() {
        Location locationM1589c = PermissionChecker.m6944b(this.f1550a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? m1589c("network") : null;
        Location locationM1589c2 = PermissionChecker.m6944b(this.f1550a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? m1589c("gps") : null;
        return (locationM1589c2 == null || locationM1589c == null) ? locationM1589c2 != null ? locationM1589c2 : locationM1589c : locationM1589c2.getTime() > locationM1589c.getTime() ? locationM1589c2 : locationM1589c;
    }

    /* renamed from: c */
    public final Location m1589c(String str) {
        try {
            if (this.f1551b.isProviderEnabled(str)) {
                return this.f1551b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public boolean m1590d() {
        a aVar = this.f1552c;
        if (m1591e()) {
            return aVar.f1553a;
        }
        Location locationM1588b = m1588b();
        if (locationM1588b != null) {
            m1592f(locationM1588b);
            return aVar.f1553a;
        }
        int i11 = Calendar.getInstance().get(11);
        return i11 < 6 || i11 >= 22;
    }

    /* renamed from: e */
    public final boolean m1591e() {
        return this.f1552c.f1554b > System.currentTimeMillis();
    }

    /* renamed from: f */
    public final void m1592f(Location location) {
        long j11;
        a aVar = this.f1552c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0533t c0533tM1585b = C0533t.m1585b();
        c0533tM1585b.m1586a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        c0533tM1585b.m1586a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z11 = c0533tM1585b.f1548c == 1;
        long j12 = c0533tM1585b.f1547b;
        long j13 = c0533tM1585b.f1546a;
        c0533tM1585b.m1586a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j14 = c0533tM1585b.f1547b;
        if (j12 == -1 || j13 == -1) {
            j11 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j13) {
                j12 = j14;
            } else if (jCurrentTimeMillis > j12) {
                j12 = j13;
            }
            j11 = j12 + 60000;
        }
        aVar.f1553a = z11;
        aVar.f1554b = j11;
    }
}
