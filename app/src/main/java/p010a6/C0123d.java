package p010a6;

import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.ParcelableRequest;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;
import java.util.Map;
import p209f6.AbstractC14446a;
import p383l5.C18868c;
import p508q5.AbstractC20367b;
import p601s5.AbstractC21443p;
import p601s5.C21434g;
import p733x5.AbstractC22916b;

/* renamed from: a6.d */
/* loaded from: classes3.dex */
public class C0123d {

    /* renamed from: a */
    public ParcelableRequest f252a;

    /* renamed from: b */
    public C18868c f253b;

    /* renamed from: d */
    public int f255d;

    /* renamed from: f */
    public RequestStatistic f257f;

    /* renamed from: g */
    public final int f258g;

    /* renamed from: h */
    public final int f259h;

    /* renamed from: i */
    public final String f260i;

    /* renamed from: j */
    public final int f261j;

    /* renamed from: k */
    public final boolean f262k;

    /* renamed from: c */
    public int f254c = 0;

    /* renamed from: e */
    public int f256e = 0;

    public C0123d(ParcelableRequest parcelableRequest, int i11, boolean z11) {
        this.f253b = null;
        this.f255d = 0;
        if (parcelableRequest == null) {
            throw new IllegalArgumentException("request is null");
        }
        this.f252a = parcelableRequest;
        this.f261j = i11;
        this.f262k = z11;
        this.f260i = AbstractC14446a.m50866a(parcelableRequest.f11211m, i11 == 0 ? "HTTP" : "DGRD");
        int i12 = parcelableRequest.f11208j;
        this.f258g = i12 <= 0 ? (int) (AbstractC21443p.m68864d() * 12000.0f) : i12;
        int i13 = parcelableRequest.f11209k;
        this.f259h = i13 <= 0 ? (int) (AbstractC21443p.m68864d() * 12000.0f) : i13;
        int i14 = parcelableRequest.f11201c;
        this.f255d = (i14 < 0 || i14 > 3) ? 2 : i14;
        C21434g c21434gM412i = m412i();
        RequestStatistic requestStatistic = new RequestStatistic(c21434gM412i.m68821d(), String.valueOf(parcelableRequest.f11210l));
        this.f257f = requestStatistic;
        requestStatistic.url = c21434gM412i.m68828l();
        this.f253b = m404a(c21434gM412i);
    }

    /* renamed from: a */
    public final C18868c m404a(C21434g c21434g) {
        C18868c.b bVarM60670U = new C18868c.b().m60674Y(c21434g).m60665P(this.f252a.f11205g).m60660K(this.f252a.f11200b).m60667R(this.f259h).m60662M(this.f258g).m60668S(this.f252a.f11204f).m60669T(this.f254c).m60659J(this.f252a.f11210l).m60671V(this.f260i).m60670U(this.f257f);
        bVarM60670U.m60666Q(this.f252a.f11207i);
        String str = this.f252a.f11203e;
        if (str != null) {
            bVarM60670U.m60661L(str);
        }
        bVarM60670U.m60663N(m411h(c21434g));
        return bVarM60670U.m60658I();
    }

    /* renamed from: b */
    public C18868c m405b() {
        return this.f253b;
    }

    /* renamed from: c */
    public Map m406c() {
        return this.f253b.m60608g();
    }

    /* renamed from: d */
    public C21434g m407d() {
        return this.f253b.m60611j();
    }

    /* renamed from: e */
    public String m408e(String str) {
        return this.f252a.m14407a(str);
    }

    /* renamed from: f */
    public String m409f() {
        return this.f253b.m60618q();
    }

    /* renamed from: g */
    public int m410g() {
        return this.f259h * (this.f255d + 1);
    }

    /* renamed from: h */
    public final Map m411h(C21434g c21434g) {
        String strM68821d = c21434g.m68821d();
        boolean z11 = !AbstractC20367b.m65195c(strM68821d);
        if (strM68821d.length() > 2 && strM68821d.charAt(0) == '[' && strM68821d.charAt(strM68821d.length() - 1) == ']' && AbstractC20367b.m65196d(strM68821d.substring(1, strM68821d.length() - 1))) {
            z11 = false;
        }
        HashMap map = new HashMap();
        Map map2 = this.f252a.f11206h;
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                String str = (String) entry.getKey();
                if (!"Host".equalsIgnoreCase(str) && !":host".equalsIgnoreCase(str)) {
                    boolean zEqualsIgnoreCase = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(this.f252a.m14407a("KeepCustomCookie"));
                    if (!"Cookie".equalsIgnoreCase(str) || zEqualsIgnoreCase) {
                        map.put(str, entry.getValue());
                    }
                } else if (!z11) {
                    map.put("Host", entry.getValue());
                }
            }
        }
        return map;
    }

    /* renamed from: i */
    public final C21434g m412i() {
        C21434g c21434gM68817g = C21434g.m68817g(this.f252a.f11202d);
        if (c21434gM68817g == null) {
            throw new IllegalArgumentException("url is invalid. url=" + this.f252a.f11202d);
        }
        if (AbstractC22916b.m72617p()) {
            if ("false".equalsIgnoreCase(this.f252a.m14407a("EnableSchemeReplace"))) {
                c21434gM68817g.m68823f();
            }
            return c21434gM68817g;
        }
        ALog.m14360f("anet.RequestConfig", "request ssl disabled.", this.f260i, new Object[0]);
        c21434gM68817g.m68819b();
        return c21434gM68817g;
    }

    /* renamed from: j */
    public boolean m413j() {
        return this.f256e < this.f255d;
    }

    /* renamed from: k */
    public boolean m414k() {
        if (!AbstractC22916b.m72612k() || "false".equalsIgnoreCase(this.f252a.m14407a("EnableHttpDns"))) {
            return false;
        }
        return AbstractC22916b.m72606e() || this.f256e == 0;
    }

    /* renamed from: l */
    public boolean m415l() {
        return !"false".equalsIgnoreCase(this.f252a.m14407a("EnableCookie"));
    }

    /* renamed from: m */
    public boolean m416m() {
        return this.f262k;
    }

    /* renamed from: n */
    public void m417n(C21434g c21434g) {
        ALog.m14360f("anet.RequestConfig", "redirect", this.f260i, "to url", c21434g.toString());
        this.f254c++;
        this.f257f.url = c21434g.m68828l();
        this.f253b = m404a(c21434g);
    }

    /* renamed from: o */
    public void m418o() {
        int i11 = this.f256e + 1;
        this.f256e = i11;
        this.f257f.retryTimes = i11;
    }

    /* renamed from: p */
    public void m419p(C18868c c18868c) {
        this.f253b = c18868c;
    }

    /* renamed from: q */
    public boolean m420q() {
        return MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(this.f252a.m14407a("CheckContentLength"));
    }
}
