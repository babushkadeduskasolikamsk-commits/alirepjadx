package okhttp3.internal.cache;

import hc0.AbstractC15098b;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kc0.AbstractC17732c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.C19687a0;
import okhttp3.C19692d;
import okhttp3.C19729s;
import okhttp3.C19770y;

/* renamed from: okhttp3.internal.cache.c */
/* loaded from: classes3.dex */
public final class C19704c {

    /* renamed from: c */
    public static final a f57977c = new a(null);

    /* renamed from: a */
    public final C19770y f57978a;

    /* renamed from: b */
    public final C19687a0 f57979b;

    /* renamed from: okhttp3.internal.cache.c$a */
    public static final class a {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean m63036a(okhttp3.C19687a0 r5, okhttp3.C19770y r6) {
            /*
                r4 = this;
                java.lang.String r0 = "response"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                java.lang.String r0 = "request"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                int r0 = r5.m62863g()
                r1 = 200(0xc8, float:2.8E-43)
                r2 = 0
                if (r0 == r1) goto L65
                r1 = 410(0x19a, float:5.75E-43)
                if (r0 == r1) goto L65
                r1 = 414(0x19e, float:5.8E-43)
                if (r0 == r1) goto L65
                r1 = 501(0x1f5, float:7.02E-43)
                if (r0 == r1) goto L65
                r1 = 203(0xcb, float:2.84E-43)
                if (r0 == r1) goto L65
                r1 = 204(0xcc, float:2.86E-43)
                if (r0 == r1) goto L65
                r1 = 307(0x133, float:4.3E-43)
                if (r0 == r1) goto L3b
                r1 = 308(0x134, float:4.32E-43)
                if (r0 == r1) goto L65
                r1 = 404(0x194, float:5.66E-43)
                if (r0 == r1) goto L65
                r1 = 405(0x195, float:5.68E-43)
                if (r0 == r1) goto L65
                switch(r0) {
                    case 300: goto L65;
                    case 301: goto L65;
                    case 302: goto L3b;
                    default: goto L3a;
                }
            L3a:
                return r2
            L3b:
                java.lang.String r0 = "Expires"
                r1 = 2
                r3 = 0
                java.lang.String r0 = okhttp3.C19687a0.m62850k(r5, r0, r3, r1, r3)
                if (r0 != 0) goto L65
                okhttp3.d r0 = r5.m62860b()
                int r0 = r0.m62936c()
                r1 = -1
                if (r0 != r1) goto L65
                okhttp3.d r0 = r5.m62860b()
                boolean r0 = r0.m62935b()
                if (r0 != 0) goto L65
                okhttp3.d r0 = r5.m62860b()
                boolean r0 = r0.m62934a()
                if (r0 != 0) goto L65
                return r2
            L65:
                okhttp3.d r5 = r5.m62860b()
                boolean r5 = r5.m62941h()
                if (r5 != 0) goto L7b
                okhttp3.d r5 = r6.m63656b()
                boolean r5 = r5.m62941h()
                if (r5 != 0) goto L7b
                r5 = 1
                return r5
            L7b:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.C19704c.a.m63036a(okhttp3.a0, okhttp3.y):boolean");
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: okhttp3.internal.cache.c$b */
    public static final class b {

        /* renamed from: a */
        public Date f57980a;

        /* renamed from: b */
        public String f57981b;

        /* renamed from: c */
        public Date f57982c;

        /* renamed from: d */
        public String f57983d;

        /* renamed from: e */
        public Date f57984e;

        /* renamed from: f */
        public long f57985f;

        /* renamed from: g */
        public long f57986g;

        /* renamed from: h */
        public String f57987h;

        /* renamed from: i */
        public int f57988i;

        /* renamed from: j */
        public final long f57989j;

        /* renamed from: k */
        public final C19770y f57990k;

        /* renamed from: l */
        public final C19687a0 f57991l;

        public b(long j11, C19770y request, C19687a0 c19687a0) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.f57989j = j11;
            this.f57990k = request;
            this.f57991l = c19687a0;
            this.f57988i = -1;
            if (c19687a0 != null) {
                this.f57985f = c19687a0.m62858U();
                this.f57986g = c19687a0.m62856N();
                C19729s c19729sM62868n = c19687a0.m62868n();
                int size = c19729sM62868n.size();
                for (int i11 = 0; i11 < size; i11++) {
                    String strM63264f = c19729sM62868n.m63264f(i11);
                    String strM63268p = c19729sM62868n.m63268p(i11);
                    if (StringsKt.equals(strM63264f, "Date", true)) {
                        this.f57980a = AbstractC17732c.m57705a(strM63268p);
                        this.f57981b = strM63268p;
                    } else if (StringsKt.equals(strM63264f, "Expires", true)) {
                        this.f57984e = AbstractC17732c.m57705a(strM63268p);
                    } else if (StringsKt.equals(strM63264f, "Last-Modified", true)) {
                        this.f57982c = AbstractC17732c.m57705a(strM63268p);
                        this.f57983d = strM63268p;
                    } else if (StringsKt.equals(strM63264f, "ETag", true)) {
                        this.f57987h = strM63268p;
                    } else if (StringsKt.equals(strM63264f, "Age", true)) {
                        this.f57988i = AbstractC15098b.m52748T(strM63268p, -1);
                    }
                }
            }
        }

        /* renamed from: a */
        public final long m63037a() {
            Date date = this.f57980a;
            long jMax = date != null ? Math.max(0L, this.f57986g - date.getTime()) : 0L;
            int i11 = this.f57988i;
            if (i11 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i11));
            }
            long j11 = this.f57986g;
            return jMax + (j11 - this.f57985f) + (this.f57989j - j11);
        }

        /* renamed from: b */
        public final C19704c m63038b() {
            C19704c c19704cM63039c = m63039c();
            return (c19704cM63039c.m63035b() == null || !this.f57990k.m63656b().m62942i()) ? c19704cM63039c : new C19704c(null, null);
        }

        /* renamed from: c */
        public final C19704c m63039c() {
            String str;
            if (this.f57991l == null) {
                return new C19704c(this.f57990k, null);
            }
            if (this.f57990k.m63661g() && this.f57991l.m62865i() == null) {
                return new C19704c(this.f57990k, null);
            }
            if (!C19704c.f57977c.m63036a(this.f57991l, this.f57990k)) {
                return new C19704c(this.f57990k, null);
            }
            C19692d c19692dM63656b = this.f57990k.m63656b();
            if (c19692dM63656b.m62940g() || m63041e(this.f57990k)) {
                return new C19704c(this.f57990k, null);
            }
            C19692d c19692dM62860b = this.f57991l.m62860b();
            long jM63037a = m63037a();
            long jM63040d = m63040d();
            if (c19692dM63656b.m62936c() != -1) {
                jM63040d = Math.min(jM63040d, TimeUnit.SECONDS.toMillis(c19692dM63656b.m62936c()));
            }
            long millis = 0;
            long millis2 = c19692dM63656b.m62938e() != -1 ? TimeUnit.SECONDS.toMillis(c19692dM63656b.m62938e()) : 0L;
            if (!c19692dM62860b.m62939f() && c19692dM63656b.m62937d() != -1) {
                millis = TimeUnit.SECONDS.toMillis(c19692dM63656b.m62937d());
            }
            if (!c19692dM62860b.m62940g()) {
                long j11 = millis2 + jM63037a;
                if (j11 < millis + jM63040d) {
                    C19687a0.a aVarM62852E = this.f57991l.m62852E();
                    if (j11 >= jM63040d) {
                        aVarM62852E.m62871a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jM63037a > 86400000 && m63042f()) {
                        aVarM62852E.m62871a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new C19704c(null, aVarM62852E.m62873c());
                }
            }
            String str2 = this.f57987h;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.f57982c != null) {
                    str2 = this.f57983d;
                } else {
                    if (this.f57980a == null) {
                        return new C19704c(this.f57990k, null);
                    }
                    str2 = this.f57981b;
                }
                str = "If-Modified-Since";
            }
            C19729s.a aVarM63266k = this.f57990k.m63660f().m63266k();
            Intrinsics.checkNotNull(str2);
            aVarM63266k.m63274e(str, str2);
            return new C19704c(this.f57990k.m63663i().m63672f(aVarM63266k.m63276g()).m63668b(), this.f57991l);
        }

        /* renamed from: d */
        public final long m63040d() {
            C19687a0 c19687a0 = this.f57991l;
            Intrinsics.checkNotNull(c19687a0);
            if (c19687a0.m62860b().m62936c() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.m62936c());
            }
            Date date = this.f57984e;
            if (date != null) {
                Date date2 = this.f57980a;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.f57986g);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f57982c != null && this.f57991l.m62857S().m63666l().m63304p() == null) {
                Date date3 = this.f57980a;
                long time2 = date3 != null ? date3.getTime() : this.f57985f;
                Date date4 = this.f57982c;
                Intrinsics.checkNotNull(date4);
                long time3 = time2 - date4.getTime();
                if (time3 > 0) {
                    return time3 / 10;
                }
            }
            return 0L;
        }

        /* renamed from: e */
        public final boolean m63041e(C19770y c19770y) {
            return (c19770y.m63658d("If-Modified-Since") == null && c19770y.m63658d("If-None-Match") == null) ? false : true;
        }

        /* renamed from: f */
        public final boolean m63042f() {
            C19687a0 c19687a0 = this.f57991l;
            Intrinsics.checkNotNull(c19687a0);
            return c19687a0.m62860b().m62936c() == -1 && this.f57984e == null;
        }
    }

    public C19704c(C19770y c19770y, C19687a0 c19687a0) {
        this.f57978a = c19770y;
        this.f57979b = c19687a0;
    }

    /* renamed from: a */
    public final C19687a0 m63034a() {
        return this.f57979b;
    }

    /* renamed from: b */
    public final C19770y m63035b() {
        return this.f57978a;
    }
}
