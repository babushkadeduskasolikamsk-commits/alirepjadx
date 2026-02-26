package com.p117my.tracker.obfuscated;

import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import com.p117my.tracker.MyTracker;
import com.p117my.tracker.MyTrackerConfig;
import com.p117my.tracker.MyTrackerParams;
import com.p117my.tracker.config.AntiFraudConfig;
import java.net.URI;

/* renamed from: com.my.tracker.obfuscated.w0 */
/* loaded from: classes.dex */
public final class C12732w0 {

    /* renamed from: a */
    private final MyTrackerParams f38383a = new MyTrackerParams();

    /* renamed from: b */
    private String f38384b = "";

    /* renamed from: c */
    private AntiFraudConfig f38385c = AntiFraudConfig.newBuilder().build();

    /* renamed from: d */
    private volatile boolean f38386d = true;

    /* renamed from: e */
    private volatile boolean f38387e = false;

    /* renamed from: f */
    private volatile boolean f38388f = true;

    /* renamed from: g */
    private volatile boolean f38389g = true;

    /* renamed from: h */
    private volatile boolean f38390h = true;

    /* renamed from: i */
    private volatile boolean f38391i = true;

    /* renamed from: j */
    private volatile int f38392j = 30;

    /* renamed from: k */
    private volatile int f38393k = 0;

    /* renamed from: l */
    private volatile int f38394l = 900;

    /* renamed from: m */
    private volatile String f38395m = null;

    /* renamed from: n */
    private volatile String f38396n = null;

    /* renamed from: o */
    private volatile MyTrackerConfig.InstalledPackagesProvider f38397o = null;

    /* renamed from: p */
    private volatile MyTrackerConfig.OkHttpClientProvider f38398p = null;

    /* renamed from: q */
    private volatile String f38399q = m46449a("https", "tracker-api.my.com", null);

    /* renamed from: r */
    private volatile MyTracker.AttributionListener f38400r = null;

    /* renamed from: s */
    private volatile Handler f38401s = null;

    private C12732w0() {
    }

    /* renamed from: t */
    public static C12732w0 m46450t() {
        return new C12732w0();
    }

    /* renamed from: a */
    public AntiFraudConfig m46451a() {
        return this.f38385c;
    }

    /* renamed from: b */
    public String m46460b() {
        return this.f38395m;
    }

    /* renamed from: c */
    public Handler m46464c() {
        return this.f38401s;
    }

    /* renamed from: d */
    public MyTracker.AttributionListener m46468d() {
        return this.f38400r;
    }

    /* renamed from: e */
    public int m46472e() {
        return this.f38394l;
    }

    /* renamed from: f */
    public int m46474f() {
        return this.f38393k;
    }

    /* renamed from: g */
    public String m46476g() {
        return this.f38384b;
    }

    /* renamed from: h */
    public MyTrackerConfig.InstalledPackagesProvider m46477h() {
        return this.f38397o;
    }

    /* renamed from: i */
    public int m46478i() {
        return this.f38392j;
    }

    /* renamed from: j */
    public MyTrackerParams m46479j() {
        return this.f38383a;
    }

    /* renamed from: k */
    public MyTrackerConfig.OkHttpClientProvider m46480k() {
        return this.f38398p;
    }

    /* renamed from: l */
    public String m46481l() {
        return this.f38399q;
    }

    /* renamed from: m */
    public String m46482m() {
        return this.f38396n;
    }

    /* renamed from: n */
    public boolean m46483n() {
        return this.f38389g;
    }

    /* renamed from: o */
    public boolean m46484o() {
        return this.f38388f;
    }

    /* renamed from: p */
    public boolean m46485p() {
        return this.f38386d;
    }

    /* renamed from: q */
    public boolean m46486q() {
        return this.f38387e;
    }

    /* renamed from: r */
    public boolean m46487r() {
        return this.f38390h;
    }

    /* renamed from: s */
    public boolean m46488s() {
        return this.f38391i;
    }

    /* renamed from: u */
    public void m46489u() {
        this.f38396n = "com.my.games.vendorapp";
    }

    /* renamed from: a */
    private static String m46449a(String str, String str2, String str3) {
        Uri.Builder builder = new Uri.Builder();
        if (TextUtils.isEmpty(str)) {
            str = "https";
        }
        Uri.Builder builderEncodedAuthority = builder.scheme(str).encodedAuthority(str2);
        if (!TextUtils.isEmpty(str3)) {
            builderEncodedAuthority = builderEncodedAuthority.encodedPath(str3);
        }
        return builderEncodedAuthority.appendEncodedPath("v3/").toString();
    }

    /* renamed from: b */
    public void m46461b(int i11) {
        if (i11 > 432000) {
            C12728v0.m46439a("Invalid forcingPeriod value " + i11 + ", forcingPeriod set to max 432000");
            this.f38393k = 432000;
            return;
        }
        if (i11 >= 0) {
            this.f38393k = i11;
            return;
        }
        C12728v0.m46439a("Invalid forcingPeriod value " + i11 + ", forcingPeriod set to min 0");
        this.f38393k = 0;
    }

    /* renamed from: c */
    public void m46465c(int i11) {
        if (i11 > 7200) {
            C12728v0.m46439a("Invalid launchTimeout value " + i11 + ", timeout set to max 7200");
            i11 = 7200;
        } else if (i11 < 30) {
            C12728v0.m46439a("Invalid launchTimeout value " + i11 + ", timeout set to min 30");
            i11 = 30;
        }
        this.f38392j = i11;
    }

    /* renamed from: d */
    public void m46469d(int i11) {
        m46466c(i11 != 0 ? i11 != 1 ? null : "eu.tracker-api.my.com" : "ru.tracker-api.my.com");
    }

    /* renamed from: e */
    public void m46473e(boolean z11) {
        this.f38390h = z11;
    }

    /* renamed from: f */
    public void m46475f(boolean z11) {
        this.f38391i = z11;
    }

    /* renamed from: a */
    public void m46452a(int i11) {
        if (i11 > 86400) {
            C12728v0.m46439a("Invalid bufferingPeriod value " + i11 + ", bufferingPeriod set to max 86400");
            i11 = 86400;
        } else if (i11 < 1) {
            C12728v0.m46439a("Invalid bufferingPeriod value " + i11 + ", bufferingPeriod set to min 1");
            i11 = 1;
        }
        this.f38394l = i11;
    }

    /* renamed from: b */
    public void m46462b(String str) {
        this.f38384b = str;
    }

    /* renamed from: c */
    public void m46466c(String str) {
        URI uri;
        try {
            if (TextUtils.isEmpty(str)) {
                this.f38399q = m46449a("https", "tracker-api.my.com", null);
                return;
            }
            if (str.contains("://")) {
                uri = new URI(str);
            } else {
                uri = new URI("https://" + str);
            }
            this.f38399q = m46449a(uri.getScheme(), uri.getAuthority(), uri.getPath());
            C12728v0.m46439a("set tracker url to " + this.f38399q);
        } catch (Throwable unused) {
            this.f38399q = m46449a("https", "tracker-api.my.com", null);
            C12728v0.m46443b("unable to set invalid url " + this.f38399q + ", using default");
        }
    }

    /* renamed from: d */
    public void m46470d(String str) {
        this.f38396n = str;
    }

    /* renamed from: a */
    public void m46453a(MyTracker.AttributionListener attributionListener, Handler handler) {
        this.f38400r = attributionListener;
        this.f38401s = handler;
    }

    /* renamed from: b */
    public void m46463b(boolean z11) {
        this.f38388f = z11;
    }

    /* renamed from: c */
    public void m46467c(boolean z11) {
        this.f38386d = z11;
    }

    /* renamed from: d */
    public void m46471d(boolean z11) {
        this.f38387e = z11;
    }

    /* renamed from: a */
    public void m46454a(MyTrackerConfig.InstalledPackagesProvider installedPackagesProvider) {
        this.f38397o = installedPackagesProvider;
    }

    /* renamed from: a */
    public void m46455a(MyTrackerConfig.OkHttpClientProvider okHttpClientProvider) {
        this.f38398p = okHttpClientProvider;
    }

    /* renamed from: a */
    public void m46456a(AntiFraudConfig antiFraudConfig) {
        this.f38385c = antiFraudConfig;
    }

    /* renamed from: a */
    public void m46457a(C12696n0 c12696n0) {
        c12696n0.m46286c(this.f38384b);
        this.f38383a.putDataToBuilder(c12696n0);
        int i11 = this.f38392j;
        if (i11 != 30) {
            c12696n0.m46284c(i11);
        }
        int i12 = this.f38394l;
        if (i12 != 900) {
            c12696n0.m46254a(i12);
        }
        int i13 = this.f38393k;
        if (i13 != 0) {
            c12696n0.m46274b(i13);
        }
        if (!this.f38387e) {
            c12696n0.m46317l();
        }
        if (!this.f38386d) {
            c12696n0.m46314k();
        }
        if (!this.f38388f) {
            c12696n0.m46311j();
        }
        if (!this.f38389g) {
            c12696n0.m46272b();
        }
        if (!this.f38390h) {
            c12696n0.m46297f();
        }
        if (!this.f38391i) {
            c12696n0.m46301g();
        }
        if (!this.f38385c.useLightSensor) {
            c12696n0.m46288d();
        }
        if (!this.f38385c.useMagneticFieldSensor) {
            c12696n0.m46293e();
        }
        if (!this.f38385c.useGyroscope) {
            c12696n0.m46282c();
        }
        if (!this.f38385c.usePressureSensor) {
            c12696n0.m46305h();
        }
        if (this.f38385c.useProximitySensor) {
            return;
        }
        c12696n0.m46308i();
    }

    /* renamed from: a */
    public void m46458a(String str) {
        this.f38395m = str;
    }

    /* renamed from: a */
    public void m46459a(boolean z11) {
        this.f38389g = z11;
    }
}
