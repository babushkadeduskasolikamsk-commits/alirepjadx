package p035b7;

import com.alibaba.aliexpress.gundam.netengine.Method;
import com.alibaba.aliexpress.gundam.netengine.NameValuePair;
import java.util.ArrayList;
import p035b7.C3317h;

/* renamed from: b7.e */
/* loaded from: classes3.dex */
public class C3314e {

    /* renamed from: a */
    public int f11752a;

    /* renamed from: b */
    public Method f11753b;

    /* renamed from: c */
    public C3310a f11754c;

    /* renamed from: d */
    public C3317h f11755d;

    /* renamed from: e */
    public ArrayList f11756e;

    /* renamed from: f */
    public String f11757f;

    /* renamed from: g */
    public b f11758g;

    /* renamed from: h */
    public String f11759h;

    /* renamed from: i */
    public boolean f11760i;

    /* renamed from: b7.e$a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: b */
        public C3310a f11762b;

        /* renamed from: c */
        public ArrayList f11763c;

        /* renamed from: d */
        public C3317h.a f11764d;

        /* renamed from: f */
        public b f11766f;

        /* renamed from: g */
        public boolean f11767g;

        /* renamed from: a */
        public int f11761a = 0;

        /* renamed from: e */
        public Method f11765e = Method.GET;

        /* renamed from: h */
        public a m15012h(String str, String str2) {
            if (this.f11764d == null) {
                this.f11764d = new C3317h.a();
            }
            this.f11764d.m15034b(str, str2);
            return this;
        }

        /* renamed from: i */
        public a m15013i(String str, String str2) {
            if (this.f11763c == null) {
                this.f11763c = new ArrayList();
            }
            this.f11763c.add(new NameValuePair(str, str2));
            return this;
        }

        /* renamed from: j */
        public C3314e m15014j() {
            return new C3314e(this);
        }

        /* renamed from: k */
        public C3310a m15015k() {
            return this.f11762b;
        }

        /* renamed from: l */
        public ArrayList m15016l() {
            return this.f11763c;
        }

        /* renamed from: m */
        public a m15017m(int i11) {
            this.f11761a = i11;
            return this;
        }

        /* renamed from: n */
        public a m15018n(C3317h.a aVar) {
            this.f11764d = aVar;
            return this;
        }

        /* renamed from: o */
        public a m15019o(Method method) {
            this.f11765e = method;
            return this;
        }

        /* renamed from: p */
        public a m15020p(b bVar) {
            this.f11766f = bVar;
            return this;
        }

        /* renamed from: q */
        public a m15021q(String str) {
            this.f11762b = C3310a.m14986a(str);
            return this;
        }
    }

    /* renamed from: b7.e$b */
    /* loaded from: classes.dex */
    public interface b {
        /* renamed from: a */
        void mo15022a(AbstractC3320k abstractC3320k, C3314e c3314e, C3317h.a aVar);
    }

    /* renamed from: a */
    public C3310a m14995a() {
        return this.f11754c;
    }

    /* renamed from: b */
    public int m14996b() {
        return this.f11752a;
    }

    /* renamed from: c */
    public C3317h m14997c() {
        return this.f11755d;
    }

    /* renamed from: d */
    public Method m14998d() {
        return this.f11753b;
    }

    /* renamed from: e */
    public String m14999e() {
        return this.f11757f;
    }

    /* renamed from: f */
    public b m15000f() {
        return this.f11758g;
    }

    /* renamed from: g */
    public ArrayList m15001g() {
        return this.f11756e;
    }

    /* renamed from: h */
    public boolean m15002h() {
        return this.f11760i;
    }

    /* renamed from: i */
    public void m15003i(String str) {
        this.f11757f = str;
    }

    /* renamed from: j */
    public void m15004j(String str) {
        this.f11759h = str;
    }

    public C3314e(a aVar) {
        this.f11754c = aVar.f11762b;
        if (aVar.f11764d != null) {
            this.f11755d = aVar.f11764d.m15036d();
        }
        this.f11756e = aVar.f11763c;
        this.f11753b = aVar.f11765e;
        this.f11752a = aVar.f11761a;
        this.f11758g = aVar.f11766f;
        this.f11760i = aVar.f11767g;
    }
}
