package yb0;

import ac0.AbstractC0179b;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: yb0.a */
/* loaded from: classes6.dex */
public final class C23175a {

    /* renamed from: a */
    public final String f68789a;

    /* renamed from: b */
    public final String f68790b;

    /* renamed from: c */
    public final Map f68791c;

    /* renamed from: d */
    public final AbstractC23176b f68792d;

    /* renamed from: e */
    public final String f68793e;

    /* renamed from: f */
    public final int f68794f;

    /* renamed from: g */
    public final int f68795g;

    /* renamed from: h */
    public final int f68796h;

    /* renamed from: i */
    public final int f68797i;

    /* renamed from: j */
    public final String f68798j;

    /* renamed from: k */
    public final String f68799k;

    /* renamed from: l */
    public final String f68800l;

    /* renamed from: m */
    public final String f68801m;

    /* renamed from: n */
    public final int f68802n;

    /* renamed from: o */
    public final Object f68803o;

    /* renamed from: p */
    public final String f68804p;

    /* renamed from: q */
    public String f68805q;

    /* renamed from: r */
    public Map f68806r;

    /* renamed from: s */
    public boolean f68807s;

    /* renamed from: yb0.a$b */
    public static class b {

        /* renamed from: a */
        public String f68808a;

        /* renamed from: d */
        public AbstractC23176b f68811d;

        /* renamed from: e */
        public String f68812e;

        /* renamed from: h */
        public int f68815h;

        /* renamed from: i */
        public int f68816i;

        /* renamed from: j */
        public String f68817j;

        /* renamed from: k */
        public String f68818k;

        /* renamed from: l */
        public String f68819l;

        /* renamed from: m */
        public String f68820m;

        /* renamed from: n */
        public int f68821n;

        /* renamed from: o */
        public Object f68822o;

        /* renamed from: p */
        public String f68823p;

        /* renamed from: f */
        public int f68813f = 0;

        /* renamed from: g */
        public int f68814g = 0;

        /* renamed from: q */
        public boolean f68824q = true;

        /* renamed from: b */
        public String f68809b = "GET";

        /* renamed from: c */
        public Map f68810c = new HashMap();

        /* renamed from: a */
        public b m73463a(String str) {
            this.f68823p = str;
            return this;
        }

        /* renamed from: b */
        public b m73464b(String str) {
            this.f68819l = str;
            return this;
        }

        /* renamed from: c */
        public b m73465c(String str) {
            this.f68820m = str;
            return this;
        }

        /* renamed from: d */
        public b m73466d(int i11) {
            this.f68816i = i11;
            return this;
        }

        /* renamed from: e */
        public b m73467e(String str) {
            this.f68817j = str;
            return this;
        }

        /* renamed from: f */
        public C23175a m73468f() {
            if (this.f68808a != null) {
                return new C23175a(this);
            }
            throw new IllegalStateException("url == null");
        }

        /* renamed from: g */
        public b m73469g(int i11) {
            if (i11 > 0) {
                this.f68813f = i11;
            }
            return this;
        }

        /* renamed from: h */
        public b m73470h(int i11) {
            this.f68821n = i11;
            return this;
        }

        /* renamed from: i */
        public b m73471i(Map map) {
            if (map != null) {
                this.f68810c = map;
            }
            return this;
        }

        /* renamed from: j */
        public b m73472j(String str, AbstractC23176b abstractC23176b) {
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("method == null || method.length() == 0");
            }
            if (abstractC23176b != null || !AbstractC0179b.m601b(str)) {
                this.f68809b = str;
                this.f68811d = abstractC23176b;
                return this;
            }
            throw new IllegalArgumentException("method " + str + " must have a request body.");
        }

        /* renamed from: k */
        public b m73473k(String str) {
            this.f68818k = str;
            return this;
        }

        /* renamed from: l */
        public b m73474l(int i11) {
            if (i11 > 0) {
                this.f68814g = i11;
            }
            return this;
        }

        /* renamed from: m */
        public b m73475m(Object obj) {
            this.f68822o = obj;
            return this;
        }

        /* renamed from: n */
        public b m73476n(int i11) {
            this.f68815h = i11;
            return this;
        }

        /* renamed from: o */
        public b m73477o(String str) {
            this.f68812e = str;
            return this;
        }

        /* renamed from: p */
        public b m73478p(String str) {
            if (str == null) {
                throw new IllegalArgumentException("url == null");
            }
            this.f68808a = str;
            return this;
        }
    }

    /* renamed from: a */
    public String m73461a(String str) {
        return (String) this.f68791c.get(str);
    }

    /* renamed from: b */
    public void m73462b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f68791c.put(str, str2);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("Request{ url=");
        sb2.append(this.f68789a);
        sb2.append(", method=");
        sb2.append(this.f68790b);
        sb2.append(", appKey=");
        sb2.append(this.f68799k);
        sb2.append(", authCode=");
        sb2.append(this.f68801m);
        sb2.append(", headers=");
        sb2.append(this.f68791c);
        sb2.append(", body=");
        sb2.append(this.f68792d);
        sb2.append(", seqNo=");
        sb2.append(this.f68793e);
        sb2.append(", connectTimeoutMills=");
        sb2.append(this.f68794f);
        sb2.append(", readTimeoutMills=");
        sb2.append(this.f68795g);
        sb2.append(", retryTimes=");
        sb2.append(this.f68796h);
        sb2.append(", bizId=");
        sb2.append(!TextUtils.isEmpty(this.f68798j) ? this.f68798j : String.valueOf(this.f68797i));
        sb2.append(", pTraceId=");
        sb2.append(this.f68800l);
        sb2.append(", env=");
        sb2.append(this.f68802n);
        sb2.append(", reqContext=");
        sb2.append(this.f68803o);
        sb2.append(", api=");
        sb2.append(this.f68804p);
        sb2.append("}");
        return sb2.toString();
    }

    public C23175a(b bVar) {
        this.f68789a = bVar.f68808a;
        this.f68790b = bVar.f68809b;
        this.f68791c = bVar.f68810c;
        this.f68792d = bVar.f68811d;
        this.f68793e = bVar.f68812e;
        this.f68794f = bVar.f68813f;
        this.f68795g = bVar.f68814g;
        this.f68796h = bVar.f68815h;
        this.f68797i = bVar.f68816i;
        this.f68798j = bVar.f68817j;
        this.f68800l = bVar.f68818k;
        this.f68799k = bVar.f68819l;
        this.f68801m = bVar.f68820m;
        this.f68802n = bVar.f68821n;
        this.f68803o = bVar.f68822o;
        this.f68804p = bVar.f68823p;
        this.f68807s = bVar.f68824q;
    }
}
