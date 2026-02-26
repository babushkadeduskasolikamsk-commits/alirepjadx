package p383l5;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import anet.channel.request.BodyEntry;
import anet.channel.request.ByteArrayEntry;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import com.adjust.sdk.Constants;
import com.taobao.orange.OConstant;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.text.Typography;
import org.json.JSONException;
import p508q5.AbstractC20367b;
import p601s5.C21434g;

/* renamed from: l5.c */
/* loaded from: classes.dex */
public class C18868c {

    /* renamed from: a */
    public C21434g f55010a;

    /* renamed from: b */
    public C21434g f55011b;

    /* renamed from: c */
    public C21434g f55012c;

    /* renamed from: d */
    public URL f55013d;

    /* renamed from: e */
    public String f55014e;

    /* renamed from: f */
    public Map f55015f;

    /* renamed from: g */
    public Map f55016g;

    /* renamed from: h */
    public String f55017h;

    /* renamed from: i */
    public BodyEntry f55018i;

    /* renamed from: j */
    public boolean f55019j;

    /* renamed from: k */
    public String f55020k;

    /* renamed from: l */
    public String f55021l;

    /* renamed from: m */
    public int f55022m;

    /* renamed from: n */
    public int f55023n;

    /* renamed from: o */
    public int f55024o;

    /* renamed from: p */
    public HostnameVerifier f55025p;

    /* renamed from: q */
    public SSLSocketFactory f55026q;

    /* renamed from: r */
    public final RequestStatistic f55027r;

    /* renamed from: l5.c$b */
    /* loaded from: classes3.dex */
    public static class b {

        /* renamed from: a */
        public C21434g f55028a;

        /* renamed from: b */
        public C21434g f55029b;

        /* renamed from: e */
        public Map f55032e;

        /* renamed from: f */
        public String f55033f;

        /* renamed from: g */
        public BodyEntry f55034g;

        /* renamed from: j */
        public HostnameVerifier f55037j;

        /* renamed from: k */
        public SSLSocketFactory f55038k;

        /* renamed from: l */
        public String f55039l;

        /* renamed from: m */
        public String f55040m;

        /* renamed from: c */
        public String f55030c = "GET";

        /* renamed from: d */
        public Map f55031d = new HashMap();

        /* renamed from: h */
        public boolean f55035h = true;

        /* renamed from: i */
        public int f55036i = 0;

        /* renamed from: n */
        public int f55041n = 10000;

        /* renamed from: o */
        public int f55042o = 10000;

        /* renamed from: p */
        public RequestStatistic f55043p = null;

        /* renamed from: G */
        public b m60656G(String str, String str2) {
            this.f55031d.put(str, str2);
            return this;
        }

        /* renamed from: H */
        public b m60657H(String str, String str2) {
            if (this.f55032e == null) {
                this.f55032e = new HashMap();
            }
            this.f55032e.put(str, str2);
            this.f55029b = null;
            return this;
        }

        /* renamed from: I */
        public C18868c m60658I() {
            if (this.f55034g == null && this.f55032e == null && c.m60676b(this.f55030c)) {
                ALog.m14359e("awcn.Request", "method " + this.f55030c + " must have a request body", null, new Object[0]);
            }
            if (this.f55034g != null && !c.m60675a(this.f55030c)) {
                ALog.m14359e("awcn.Request", "method " + this.f55030c + " should not have a request body", null, new Object[0]);
                this.f55034g = null;
            }
            BodyEntry bodyEntry = this.f55034g;
            if (bodyEntry != null && bodyEntry.getContentType() != null) {
                m60656G("Content-Type", this.f55034g.getContentType());
            }
            return new C18868c(this);
        }

        /* renamed from: J */
        public b m60659J(String str) {
            this.f55039l = str;
            return this;
        }

        /* renamed from: K */
        public b m60660K(BodyEntry bodyEntry) {
            this.f55034g = bodyEntry;
            return this;
        }

        /* renamed from: L */
        public b m60661L(String str) {
            this.f55033f = str;
            this.f55029b = null;
            return this;
        }

        /* renamed from: M */
        public b m60662M(int i11) {
            if (i11 > 0) {
                this.f55041n = i11;
            }
            return this;
        }

        /* renamed from: N */
        public b m60663N(Map map) {
            this.f55031d.clear();
            if (map != null) {
                this.f55031d.putAll(map);
            }
            return this;
        }

        /* renamed from: O */
        public b m60664O(HostnameVerifier hostnameVerifier) {
            this.f55037j = hostnameVerifier;
            return this;
        }

        /* renamed from: P */
        public b m60665P(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("method is null or empty");
            }
            if ("GET".equalsIgnoreCase(str)) {
                this.f55030c = "GET";
                return this;
            }
            if ("POST".equalsIgnoreCase(str)) {
                this.f55030c = "POST";
                return this;
            }
            if ("OPTIONS".equalsIgnoreCase(str)) {
                this.f55030c = "OPTIONS";
                return this;
            }
            if ("HEAD".equalsIgnoreCase(str)) {
                this.f55030c = "HEAD";
                return this;
            }
            if ("PUT".equalsIgnoreCase(str)) {
                this.f55030c = "PUT";
                return this;
            }
            if ("DELETE".equalsIgnoreCase(str)) {
                this.f55030c = "DELETE";
                return this;
            }
            this.f55030c = "GET";
            return this;
        }

        /* renamed from: Q */
        public b m60666Q(Map map) {
            this.f55032e = map;
            this.f55029b = null;
            return this;
        }

        /* renamed from: R */
        public b m60667R(int i11) {
            if (i11 > 0) {
                this.f55042o = i11;
            }
            return this;
        }

        /* renamed from: S */
        public b m60668S(boolean z11) {
            this.f55035h = z11;
            return this;
        }

        /* renamed from: T */
        public b m60669T(int i11) {
            this.f55036i = i11;
            return this;
        }

        /* renamed from: U */
        public b m60670U(RequestStatistic requestStatistic) {
            this.f55043p = requestStatistic;
            return this;
        }

        /* renamed from: V */
        public b m60671V(String str) {
            this.f55040m = str;
            return this;
        }

        /* renamed from: W */
        public b m60672W(SSLSocketFactory sSLSocketFactory) {
            this.f55038k = sSLSocketFactory;
            return this;
        }

        /* renamed from: X */
        public b m60673X(String str) {
            C21434g c21434gM68817g = C21434g.m68817g(str);
            this.f55028a = c21434gM68817g;
            this.f55029b = null;
            if (c21434gM68817g != null) {
                return this;
            }
            throw new IllegalArgumentException("toURL is invalid! toURL = " + str);
        }

        /* renamed from: Y */
        public b m60674Y(C21434g c21434g) {
            this.f55028a = c21434g;
            this.f55029b = null;
            return this;
        }
    }

    /* renamed from: l5.c$c */
    /* loaded from: classes3.dex */
    public static final class c {
        /* renamed from: a */
        public static boolean m60675a(String str) {
            return m60676b(str) || str.equals("DELETE") || str.equals("OPTIONS");
        }

        /* renamed from: b */
        public static boolean m60676b(String str) {
            return str.equals("POST") || str.equals("PUT");
        }
    }

    /* renamed from: a */
    public boolean m60602a() {
        return this.f55018i != null;
    }

    /* renamed from: b */
    public final void m60603b() {
        String strM65194b = AbstractC20367b.m65194b(this.f55016g, m60607f());
        if (!TextUtils.isEmpty(strM65194b)) {
            if (c.m60676b(this.f55014e) && this.f55018i == null) {
                try {
                    this.f55018i = new ByteArrayEntry(strM65194b.getBytes(m60607f()));
                    this.f55015f.put("Content-Type", "application/x-www-form-urlencoded; charset=" + m60607f());
                } catch (UnsupportedEncodingException unused) {
                }
            } else {
                String strM68830n = this.f55010a.m68830n();
                StringBuilder sb2 = new StringBuilder(strM68830n);
                if (sb2.indexOf(WVUtils.URL_DATA_CHAR) == -1) {
                    sb2.append('?');
                } else if (strM68830n.charAt(strM68830n.length() - 1) != '&') {
                    sb2.append(Typography.amp);
                }
                sb2.append(strM65194b);
                C21434g c21434gM68817g = C21434g.m68817g(sb2.toString());
                if (c21434gM68817g != null) {
                    this.f55011b = c21434gM68817g;
                }
            }
        }
        if (this.f55011b == null) {
            this.f55011b = this.f55010a;
        }
    }

    /* renamed from: c */
    public String m60604c() {
        return this.f55020k;
    }

    /* renamed from: d */
    public byte[] m60605d() {
        if (this.f55018i == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(128);
        try {
            m60621t(byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: e */
    public int m60606e() {
        return this.f55023n;
    }

    /* renamed from: f */
    public String m60607f() {
        String str = this.f55017h;
        return str != null ? str : Constants.ENCODING;
    }

    /* renamed from: g */
    public Map m60608g() {
        return Collections.unmodifiableMap(this.f55015f);
    }

    /* renamed from: h */
    public String m60609h() {
        return this.f55011b.m68821d();
    }

    /* renamed from: i */
    public HostnameVerifier m60610i() {
        return this.f55025p;
    }

    /* renamed from: j */
    public C21434g m60611j() {
        return this.f55011b;
    }

    /* renamed from: k */
    public String m60612k() {
        return this.f55014e;
    }

    /* renamed from: l */
    public int m60613l() {
        return this.f55024o;
    }

    /* renamed from: m */
    public int m60614m() {
        return this.f55022m;
    }

    /* renamed from: n */
    public String m60615n() {
        return this.f55021l;
    }

    /* renamed from: o */
    public SSLSocketFactory m60616o() {
        return this.f55026q;
    }

    /* renamed from: p */
    public URL m60617p() {
        if (this.f55013d == null) {
            C21434g c21434g = this.f55012c;
            if (c21434g == null) {
                c21434g = this.f55011b;
            }
            this.f55013d = c21434g.m68829m();
        }
        return this.f55013d;
    }

    /* renamed from: q */
    public String m60618q() {
        return this.f55011b.m68830n();
    }

    /* renamed from: r */
    public boolean m60619r() {
        return this.f55019j;
    }

    /* renamed from: s */
    public b m60620s() {
        b bVar = new b();
        bVar.f55030c = this.f55014e;
        bVar.f55031d = this.f55015f;
        bVar.f55032e = this.f55016g;
        bVar.f55034g = this.f55018i;
        bVar.f55033f = this.f55017h;
        bVar.f55035h = this.f55019j;
        bVar.f55036i = this.f55022m;
        bVar.f55037j = this.f55025p;
        bVar.f55038k = this.f55026q;
        bVar.f55028a = this.f55010a;
        bVar.f55029b = this.f55011b;
        bVar.f55039l = this.f55020k;
        bVar.f55040m = this.f55021l;
        bVar.f55041n = this.f55023n;
        bVar.f55042o = this.f55024o;
        bVar.f55043p = this.f55027r;
        return bVar;
    }

    /* renamed from: t */
    public int m60621t(OutputStream outputStream) {
        BodyEntry bodyEntry = this.f55018i;
        if (bodyEntry != null) {
            return bodyEntry.writeTo(outputStream);
        }
        return 0;
    }

    /* renamed from: u */
    public void m60622u(String str, int i11) throws JSONException {
        if (str != null) {
            if (this.f55012c == null) {
                this.f55012c = new C21434g(this.f55011b);
            }
            this.f55012c.m68825i(str, i11);
        } else {
            this.f55012c = null;
        }
        this.f55013d = null;
        this.f55027r.setIPAndPort(str, i11);
    }

    /* renamed from: v */
    public void m60623v(boolean z11) {
        if (this.f55012c == null) {
            this.f55012c = new C21434g(this.f55011b);
        }
        this.f55012c.m68827k(z11 ? "https" : OConstant.HTTP);
        this.f55013d = null;
    }

    public C18868c(b bVar) {
        this.f55014e = "GET";
        this.f55019j = true;
        this.f55022m = 0;
        this.f55023n = 10000;
        this.f55024o = 10000;
        this.f55014e = bVar.f55030c;
        this.f55015f = bVar.f55031d;
        this.f55016g = bVar.f55032e;
        this.f55018i = bVar.f55034g;
        this.f55017h = bVar.f55033f;
        this.f55019j = bVar.f55035h;
        this.f55022m = bVar.f55036i;
        this.f55025p = bVar.f55037j;
        this.f55026q = bVar.f55038k;
        this.f55020k = bVar.f55039l;
        this.f55021l = bVar.f55040m;
        this.f55023n = bVar.f55041n;
        this.f55024o = bVar.f55042o;
        this.f55010a = bVar.f55028a;
        C21434g c21434g = bVar.f55029b;
        this.f55011b = c21434g;
        if (c21434g == null) {
            m60603b();
        }
        this.f55027r = bVar.f55043p != null ? bVar.f55043p : new RequestStatistic(m60609h(), this.f55020k);
    }
}
