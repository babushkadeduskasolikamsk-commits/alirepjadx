package p053c7;

import java.util.HashSet;
import java.util.Set;

/* renamed from: c7.a */
/* loaded from: classes.dex */
public class C3621a {

    /* renamed from: a */
    public int f12434a = 2000;

    /* renamed from: b */
    public int f12435b = 8000;

    /* renamed from: c */
    public int f12436c = 15000;

    /* renamed from: d */
    public boolean f12437d = false;

    /* renamed from: e */
    public boolean f12438e = true;

    /* renamed from: f */
    public boolean f12439f = true;

    /* renamed from: g */
    public boolean f12440g = false;

    /* renamed from: h */
    public boolean f12441h = true;

    /* renamed from: i */
    public Set f12442i;

    /* renamed from: j */
    public String[] f12443j;

    /* renamed from: k */
    public String[] f12444k;

    public C3621a() {
        HashSet hashSet = new HashSet();
        this.f12442i = hashSet;
        this.f12443j = new String[]{"TLS_ECDHE_RSA_WITH_RC4_128_SHA", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA"};
        this.f12444k = new String[]{"ae2016.cer", "msu.aliexpress.cer", "aliexpress.cer"};
        hashSet.add("gw.api.alibaba.com");
        this.f12442i.add("api.aliexpress.com");
    }

    /* renamed from: a */
    public int m15759a() {
        return this.f12434a;
    }

    /* renamed from: b */
    public boolean m15760b() {
        return this.f12441h;
    }

    /* renamed from: c */
    public int m15761c() {
        return this.f12435b;
    }

    /* renamed from: d */
    public int m15762d() {
        return this.f12436c;
    }

    /* renamed from: e */
    public boolean m15763e() {
        return this.f12438e;
    }

    /* renamed from: f */
    public boolean m15764f() {
        return this.f12437d;
    }

    /* renamed from: g */
    public boolean m15765g() {
        return this.f12440g;
    }

    /* renamed from: h */
    public Set m15766h() {
        return this.f12442i;
    }

    /* renamed from: i */
    public boolean m15767i() {
        return this.f12439f;
    }

    /* renamed from: j */
    public void m15768j(boolean z11) {
        this.f12438e = z11;
    }

    /* renamed from: k */
    public C3621a m15769k(boolean z11) {
        this.f12437d = z11;
        return this;
    }

    /* renamed from: l */
    public void m15770l(boolean z11) {
        this.f12439f = z11;
    }
}
