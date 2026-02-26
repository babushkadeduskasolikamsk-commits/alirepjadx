package coil.network;

import coil.util.AbstractC3826j;
import coil.util.Time;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.C19687a0;
import okhttp3.C19692d;
import okhttp3.C19729s;
import okhttp3.C19770y;

/* renamed from: coil.network.a */
/* loaded from: classes3.dex */
public final class C3784a {

    /* renamed from: c */
    public static final a f12906c = new a(null);

    /* renamed from: a */
    public final C19770y f12907a;

    /* renamed from: b */
    public final CacheResponse f12908b;

    /* renamed from: coil.network.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C19729s m16329a(C19729s c19729s, C19729s c19729s2) {
            C19729s.a aVar = new C19729s.a();
            int size = c19729s.size();
            for (int i11 = 0; i11 < size; i11++) {
                String strM63264f = c19729s.m63264f(i11);
                String strM63268p = c19729s.m63268p(i11);
                if ((!StringsKt.equals("Warning", strM63264f, true) || !StringsKt.startsWith$default(strM63268p, "1", false, 2, (Object) null)) && (m16332d(strM63264f) || !m16333e(strM63264f) || c19729s2.m63262b(strM63264f) == null)) {
                    aVar.m63271b(strM63264f, strM63268p);
                }
            }
            int size2 = c19729s2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                String strM63264f2 = c19729s2.m63264f(i12);
                if (!m16332d(strM63264f2) && m16333e(strM63264f2)) {
                    aVar.m63271b(strM63264f2, c19729s2.m63268p(i12));
                }
            }
            return aVar.m63276g();
        }

        /* renamed from: b */
        public final boolean m16330b(C19770y c19770y, CacheResponse cacheResponse) {
            return (c19770y.m63656b().m62941h() || cacheResponse.m16320a().m62941h() || Intrinsics.areEqual(cacheResponse.m16323d().m63262b("Vary"), "*")) ? false : true;
        }

        /* renamed from: c */
        public final boolean m16331c(C19770y c19770y, C19687a0 c19687a0) {
            return (c19770y.m63656b().m62941h() || c19687a0.m62860b().m62941h() || Intrinsics.areEqual(c19687a0.m62868n().m63262b("Vary"), "*")) ? false : true;
        }

        /* renamed from: d */
        public final boolean m16332d(String str) {
            return StringsKt.equals("Content-Length", str, true) || StringsKt.equals("Content-Encoding", str, true) || StringsKt.equals("Content-Type", str, true);
        }

        /* renamed from: e */
        public final boolean m16333e(String str) {
            return (StringsKt.equals("Connection", str, true) || StringsKt.equals("Keep-Alive", str, true) || StringsKt.equals("Proxy-Authenticate", str, true) || StringsKt.equals("Proxy-Authorization", str, true) || StringsKt.equals("TE", str, true) || StringsKt.equals("Trailers", str, true) || StringsKt.equals("Transfer-Encoding", str, true) || StringsKt.equals("Upgrade", str, true)) ? false : true;
        }

        public a() {
        }
    }

    /* renamed from: coil.network.a$b */
    public static final class b {

        /* renamed from: a */
        public final C19770y f12909a;

        /* renamed from: b */
        public final CacheResponse f12910b;

        /* renamed from: c */
        public Date f12911c;

        /* renamed from: d */
        public String f12912d;

        /* renamed from: e */
        public Date f12913e;

        /* renamed from: f */
        public String f12914f;

        /* renamed from: g */
        public Date f12915g;

        /* renamed from: h */
        public long f12916h;

        /* renamed from: i */
        public long f12917i;

        /* renamed from: j */
        public String f12918j;

        /* renamed from: k */
        public int f12919k;

        public b(C19770y c19770y, CacheResponse cacheResponse) {
            this.f12909a = c19770y;
            this.f12910b = cacheResponse;
            this.f12919k = -1;
            if (cacheResponse != null) {
                this.f12916h = cacheResponse.m16324e();
                this.f12917i = cacheResponse.m16322c();
                C19729s c19729sM16323d = cacheResponse.m16323d();
                int size = c19729sM16323d.size();
                for (int i11 = 0; i11 < size; i11++) {
                    String strM63264f = c19729sM16323d.m63264f(i11);
                    if (StringsKt.equals(strM63264f, "Date", true)) {
                        this.f12911c = c19729sM16323d.m63263d("Date");
                        this.f12912d = c19729sM16323d.m63268p(i11);
                    } else if (StringsKt.equals(strM63264f, "Expires", true)) {
                        this.f12915g = c19729sM16323d.m63263d("Expires");
                    } else if (StringsKt.equals(strM63264f, "Last-Modified", true)) {
                        this.f12913e = c19729sM16323d.m63263d("Last-Modified");
                        this.f12914f = c19729sM16323d.m63268p(i11);
                    } else if (StringsKt.equals(strM63264f, "ETag", true)) {
                        this.f12918j = c19729sM16323d.m63268p(i11);
                    } else if (StringsKt.equals(strM63264f, "Age", true)) {
                        this.f12919k = AbstractC3826j.m16553x(c19729sM16323d.m63268p(i11), -1);
                    }
                }
            }
        }

        /* renamed from: a */
        public final long m16334a() {
            Date date = this.f12911c;
            long jMax = date != null ? Math.max(0L, this.f12917i - date.getTime()) : 0L;
            int i11 = this.f12919k;
            if (i11 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i11));
            }
            return jMax + (this.f12917i - this.f12916h) + (Time.f13104a.m16505a() - this.f12917i);
        }

        /* renamed from: b */
        public final C3784a m16335b() {
            String str;
            CacheResponse cacheResponse = null;
            byte b11 = 0;
            byte b12 = 0;
            byte b13 = 0;
            byte b14 = 0;
            byte b15 = 0;
            byte b16 = 0;
            byte b17 = 0;
            byte b18 = 0;
            byte b19 = 0;
            byte b21 = 0;
            byte b22 = 0;
            byte b23 = 0;
            if (this.f12910b == null) {
                return new C3784a(this.f12909a, cacheResponse, b23 == true ? 1 : 0);
            }
            if (this.f12909a.m63661g() && !this.f12910b.m16325f()) {
                return new C3784a(this.f12909a, b22 == true ? 1 : 0, b21 == true ? 1 : 0);
            }
            C19692d c19692dM16320a = this.f12910b.m16320a();
            if (!C3784a.f12906c.m16330b(this.f12909a, this.f12910b)) {
                return new C3784a(this.f12909a, b19 == true ? 1 : 0, b18 == true ? 1 : 0);
            }
            C19692d c19692dM63656b = this.f12909a.m63656b();
            if (c19692dM63656b.m62940g() || m16337d(this.f12909a)) {
                return new C3784a(this.f12909a, b12 == true ? 1 : 0, b11 == true ? 1 : 0);
            }
            long jM16334a = m16334a();
            long jM16336c = m16336c();
            if (c19692dM63656b.m62936c() != -1) {
                jM16336c = Math.min(jM16336c, TimeUnit.SECONDS.toMillis(c19692dM63656b.m62936c()));
            }
            long millis = 0;
            long millis2 = c19692dM63656b.m62938e() != -1 ? TimeUnit.SECONDS.toMillis(c19692dM63656b.m62938e()) : 0L;
            if (!c19692dM16320a.m62939f() && c19692dM63656b.m62937d() != -1) {
                millis = TimeUnit.SECONDS.toMillis(c19692dM63656b.m62937d());
            }
            if (!c19692dM16320a.m62940g() && jM16334a + millis2 < jM16336c + millis) {
                return new C3784a(b17 == true ? 1 : 0, this.f12910b, b16 == true ? 1 : 0);
            }
            String str2 = this.f12918j;
            if (str2 != null) {
                Intrinsics.checkNotNull(str2);
                str = "If-None-Match";
            } else {
                str = "If-Modified-Since";
                if (this.f12913e != null) {
                    str2 = this.f12914f;
                    Intrinsics.checkNotNull(str2);
                } else {
                    if (this.f12911c == null) {
                        return new C3784a(this.f12909a, b14 == true ? 1 : 0, b13 == true ? 1 : 0);
                    }
                    str2 = this.f12912d;
                    Intrinsics.checkNotNull(str2);
                }
            }
            return new C3784a(this.f12909a.m63663i().m63667a(str, str2).m63668b(), this.f12910b, b15 == true ? 1 : 0);
        }

        /* renamed from: c */
        public final long m16336c() {
            CacheResponse cacheResponse = this.f12910b;
            Intrinsics.checkNotNull(cacheResponse);
            if (cacheResponse.m16320a().m62936c() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.m62936c());
            }
            Date date = this.f12915g;
            if (date != null) {
                Date date2 = this.f12911c;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.f12917i);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f12913e != null && this.f12909a.m63666l().m63304p() == null) {
                Date date3 = this.f12911c;
                long time2 = date3 != null ? date3.getTime() : this.f12916h;
                Date date4 = this.f12913e;
                Intrinsics.checkNotNull(date4);
                long time3 = time2 - date4.getTime();
                if (time3 > 0) {
                    return time3 / 10;
                }
            }
            return 0L;
        }

        /* renamed from: d */
        public final boolean m16337d(C19770y c19770y) {
            return (c19770y.m63658d("If-Modified-Since") == null && c19770y.m63658d("If-None-Match") == null) ? false : true;
        }
    }

    public /* synthetic */ C3784a(C19770y c19770y, CacheResponse cacheResponse, DefaultConstructorMarker defaultConstructorMarker) {
        this(c19770y, cacheResponse);
    }

    /* renamed from: a */
    public final CacheResponse m16327a() {
        return this.f12908b;
    }

    /* renamed from: b */
    public final C19770y m16328b() {
        return this.f12907a;
    }

    public C3784a(C19770y c19770y, CacheResponse cacheResponse) {
        this.f12907a = c19770y;
        this.f12908b = cacheResponse;
    }
}
