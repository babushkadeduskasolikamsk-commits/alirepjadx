package sf0;

import android.text.TextUtils;

/* renamed from: sf0.b */
/* loaded from: classes6.dex */
public final class C21530b {

    /* renamed from: a */
    public String f63795a;

    /* renamed from: b */
    public String f63796b;

    /* renamed from: c */
    public String f63797c;

    /* renamed from: d */
    public String f63798d;

    /* renamed from: e */
    public String f63799e;

    /* renamed from: f */
    public boolean f63800f;

    /* renamed from: g */
    public boolean f63801g;

    /* renamed from: h */
    public boolean f63802h = false;

    /* renamed from: i */
    public String f63803i;

    /* renamed from: j */
    public String f63804j;

    /* renamed from: k */
    public String f63805k;

    /* renamed from: l */
    public String f63806l;

    /* renamed from: m */
    public String f63807m;

    /* renamed from: n */
    public Integer f63808n;

    /* renamed from: sf0.b$a */
    public static class a {

        /* renamed from: a */
        public String f63809a;

        /* renamed from: b */
        public String f63810b;

        /* renamed from: c */
        public String f63811c;

        /* renamed from: d */
        public String f63812d;

        /* renamed from: e */
        public String f63813e;

        /* renamed from: f */
        public boolean f63814f;

        /* renamed from: g */
        public boolean f63815g;

        /* renamed from: h */
        public boolean f63816h = false;

        /* renamed from: i */
        public String f63817i;

        /* renamed from: j */
        public String f63818j;

        /* renamed from: k */
        public String f63819k;

        /* renamed from: l */
        public String f63820l;

        /* renamed from: m */
        public String f63821m;

        /* renamed from: n */
        public Integer f63822n;

        /* renamed from: a */
        public final C21530b m69110a() {
            C21530b c21530b = new C21530b();
            c21530b.f63795a = this.f63809a;
            c21530b.f63796b = this.f63810b;
            c21530b.f63797c = this.f63811c;
            c21530b.f63798d = this.f63812d;
            c21530b.f63799e = this.f63813e;
            c21530b.f63800f = this.f63814f;
            c21530b.f63801g = this.f63815g;
            c21530b.f63802h = this.f63816h;
            c21530b.f63803i = this.f63817i;
            c21530b.f63804j = this.f63818j;
            c21530b.f63805k = this.f63819k;
            c21530b.f63806l = this.f63820l;
            c21530b.f63807m = this.f63821m;
            c21530b.f63808n = this.f63822n;
            return c21530b;
        }

        /* renamed from: b */
        public final void m69111b(Integer num) {
            this.f63822n = num;
        }

        /* renamed from: c */
        public final void m69112c(String str) {
            this.f63810b = str;
        }

        /* renamed from: d */
        public final void m69113d(boolean z11) {
            this.f63815g = z11;
        }

        /* renamed from: e */
        public final void m69114e(String str) {
            this.f63809a = str;
        }

        /* renamed from: f */
        public final void m69115f(boolean z11) {
            this.f63814f = z11;
        }

        /* renamed from: g */
        public final void m69116g(String str) {
            this.f63821m = str;
        }

        /* renamed from: h */
        public final void m69117h(boolean z11) {
            this.f63816h = z11;
        }

        /* renamed from: i */
        public final void m69118i(String str) {
            this.f63820l = str;
        }

        /* renamed from: j */
        public final void m69119j(String str) {
            this.f63819k = str;
        }

        /* renamed from: k */
        public final void m69120k(String str) {
            this.f63818j = str;
        }

        /* renamed from: l */
        public final void m69121l(String str) {
            this.f63817i = str;
        }

        /* renamed from: m */
        public final void m69122m(String str) {
            this.f63811c = str;
        }

        /* renamed from: n */
        public final void m69123n(String str) {
            this.f63812d = str;
        }

        /* renamed from: o */
        public final void m69124o(String str) {
            this.f63813e = str;
        }
    }

    /* renamed from: a */
    public final String m69097a() {
        return this.f63807m;
    }

    /* renamed from: b */
    public final String m69098b() {
        String str = this.f63806l;
        if (TextUtils.isEmpty(str) || str.length() < 3) {
            return null;
        }
        return str.substring(0, 3);
    }

    /* renamed from: c */
    public final String m69099c() {
        String str = this.f63806l;
        if (TextUtils.isEmpty(str) || str.length() < 5) {
            return null;
        }
        return str.substring(3);
    }

    /* renamed from: d */
    public final String m69100d() {
        return this.f63806l;
    }

    /* renamed from: e */
    public final String m69101e() {
        return this.f63805k;
    }

    /* renamed from: f */
    public final String m69102f() {
        return this.f63804j;
    }

    /* renamed from: g */
    public final String m69103g() {
        String str = this.f63804j;
        if (TextUtils.isEmpty(str) || str.length() < 3) {
            return null;
        }
        return str.substring(0, 3);
    }

    /* renamed from: h */
    public final String m69104h() {
        String str = this.f63804j;
        if (TextUtils.isEmpty(str) || str.length() < 5) {
            return null;
        }
        return str.substring(3);
    }

    /* renamed from: i */
    public final String m69105i() {
        return this.f63803i;
    }

    /* renamed from: j */
    public final String m69106j() {
        return this.f63797c;
    }

    /* renamed from: k */
    public final String m69107k() {
        return this.f63798d;
    }

    /* renamed from: l */
    public final Integer m69108l() {
        return this.f63808n;
    }

    /* renamed from: m */
    public final boolean m69109m() {
        return this.f63801g;
    }

    public final String toString() {
        return "SimCardItem{simCountryIso='" + this.f63797c + "', simPhoneNumber='" + this.f63798d + "', simState='" + this.f63799e + "', isNetworkRoaming=" + this.f63801g + ", isRoamingDataAllowed=" + this.f63802h + ", operatorName='" + this.f63803i + "', operator='" + this.f63804j + "', networkOperatorName='" + this.f63805k + "', networkOperator='" + this.f63806l + "', networkCountryIso='" + this.f63807m + "'}";
    }
}
