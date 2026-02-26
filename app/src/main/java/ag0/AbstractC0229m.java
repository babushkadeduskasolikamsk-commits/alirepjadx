package ag0;

import ag0.C0227k;
import android.content.Context;
import android.net.Network;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import bg0.C3386g;
import bg0.C3388i;
import cg0.AbstractC3686a;
import com.adjust.sdk.Constants;
import gh0.C14855c;
import hh0.AbstractC15131a;
import java.net.URLEncoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import p315j$.util.DesugarTimeZone;
import ru.mail.libverify.p575j0.C21145g;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.verify.core.utils.C21282a;
import ru.mail.verify.core.utils.ClientException;
import ru.mail.verify.core.utils.json.JsonParseException;
import uf0.InterfaceC22236o;
import ug0.HandlerC22240a;

/* renamed from: ag0.m */
/* loaded from: classes6.dex */
public abstract class AbstractC0229m {

    /* renamed from: h */
    public static SimpleDateFormat f572h;

    /* renamed from: a */
    public Network f573a = null;

    /* renamed from: b */
    public String f574b = null;

    /* renamed from: c */
    public Long f575c;

    /* renamed from: d */
    public String f576d;

    /* renamed from: e */
    public final Context f577e;

    /* renamed from: f */
    public final InterfaceC22236o f578f;

    /* renamed from: g */
    public final C14855c.d f579g;

    /* renamed from: ag0.m$a */
    public class a implements Callable {

        /* renamed from: a */
        public final /* synthetic */ C21282a f580a;

        /* renamed from: b */
        public final /* synthetic */ C3386g f581b;

        public a(C3386g c3386g, C21282a c21282a) {
            this.f581b = c3386g;
            this.f580a = c21282a;
        }

        @Override // java.util.concurrent.Callable
        public final Object call() {
            return this.f581b.m744c(this.f580a);
        }
    }

    /* renamed from: ag0.m$b */
    public class b {

        /* renamed from: a */
        public final /* synthetic */ C21282a f582a;

        public b(C21282a c21282a) {
            this.f582a = c21282a;
        }
    }

    public AbstractC0229m(Context context, InterfaceC22236o interfaceC22236o, C14855c.d dVar) {
        this.f577e = context;
        this.f578f = interfaceC22236o;
        this.f579g = dVar;
    }

    /* renamed from: g */
    public static void m736g(StringBuilder sb2, Map.Entry entry) {
        if (TextUtils.isEmpty((CharSequence) entry.getValue())) {
            AbstractC15131a.m52857f("ApiRequest", String.format(Locale.US, "Url argument %s can't be empty", entry.getKey()));
            throw new IllegalArgumentException("Url argument can't be empty");
        }
        if (!TextUtils.isEmpty(sb2)) {
            sb2.append("&");
        }
        sb2.append((String) entry.getKey());
        sb2.append("=");
        sb2.append(URLEncoder.encode((String) entry.getValue(), Constants.ENCODING));
    }

    /* renamed from: q */
    public static SimpleDateFormat m737q() {
        if (f572h == null) {
            synchronized (AbstractC0229m.class) {
                try {
                    if (f572h == null) {
                        f572h = new SimpleDateFormat("EEE, dd MMM y HH:mm:ss 'GMT'", Locale.US);
                        f572h.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
                    }
                } finally {
                }
            }
        }
        return f572h;
    }

    /* renamed from: A */
    public abstract InterfaceC0230n mo738A();

    /* renamed from: B */
    public String mo739B() {
        String str;
        String str2 = this.f574b;
        if (str2 == null || !str2.contains(mo752l())) {
            if (mo741D()) {
                AbstractC15131a.m52861j("ApiRequest", "buildRequestUrlSigned start");
                C21145g c21145gMo764y = mo764y();
                StringBuilder sb2 = new StringBuilder(c21145gMo764y.m67992a());
                HashSet hashSet = new HashSet();
                for (Map.Entry<String, String> entry : c21145gMo764y.entrySet()) {
                    if (entry.getValue() == null || entry.getValue().length() >= 196) {
                        hashSet.add(entry);
                    } else {
                        m736g(sb2, entry);
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    m736g(sb2, (Map.Entry) it.next());
                }
                String string = sb2.toString();
                Locale locale = Locale.US;
                String str3 = mo752l() + mo754n() + WVUtils.URL_DATA_CHAR + string + "&signature=" + mo745d(c21145gMo764y);
                sb2.setLength(0);
                AbstractC15131a.m52861j("ApiRequest", "buildRequestUrlSigned end");
                this.f574b = str3;
            } else {
                AbstractC15131a.m52861j("ApiRequest", "buildRequestUrl start");
                C21145g c21145gMo764y2 = mo764y();
                if (c21145gMo764y2.isEmpty()) {
                    AbstractC15131a.m52861j("ApiRequest", "buildRequestUrl end without params");
                    Locale locale2 = Locale.US;
                    str = mo752l() + mo754n();
                } else {
                    StringBuilder sb3 = new StringBuilder(c21145gMo764y2.m67992a());
                    Iterator<Map.Entry<String, String>> it2 = c21145gMo764y2.entrySet().iterator();
                    while (it2.hasNext()) {
                        m736g(sb3, it2.next());
                    }
                    Locale locale3 = Locale.US;
                    str = mo752l() + mo754n() + WVUtils.URL_DATA_CHAR + ((Object) sb3);
                    sb3.setLength(0);
                    AbstractC15131a.m52861j("ApiRequest", "buildRequestUrl end");
                }
                this.f574b = str;
            }
        }
        return this.f574b;
    }

    /* renamed from: C */
    public abstract C0231o mo740C();

    /* renamed from: D */
    public boolean mo741D() {
        return false;
    }

    /* renamed from: E */
    public boolean mo742E() {
        return this instanceof C3388i;
    }

    /* renamed from: b */
    public abstract AbstractC3686a mo743b(String str);

    /* renamed from: c */
    public final AbstractC3686a m744c(C21282a c21282a) throws ClientException {
        try {
            m750j(c21282a);
            if (this instanceof C3386g) {
                String strM68384a = c21282a.m68384a("ETag", false);
                if (!TextUtils.isEmpty(strM68384a)) {
                    this.f576d = strM68384a;
                    AbstractC15131a.m52863l("ApiRequest", "header %s value %s", "ETag", strM68384a);
                }
            }
            AbstractC3686a abstractC3686aMo751k = mo751k(c21282a);
            if (abstractC3686aMo751k == null) {
                throw new JsonParseException("Response can't be null");
            }
            abstractC3686aMo751k.m15937e(c21282a.m68392k());
            abstractC3686aMo751k.m15934b(c21282a.m68389h());
            AbstractC15131a.m52855d("ApiRequest", "Response received; Sent timestamp: %d; Receive timestamp: %d", Long.valueOf(abstractC3686aMo751k.m15938f()), Long.valueOf(abstractC3686aMo751k.m15936d()));
            abstractC3686aMo751k.m15935c(this);
            return abstractC3686aMo751k;
        } catch (SecurityException e11) {
            if (AbstractC21229m.m68283m(this.f577e, "android.permission.INTERNET")) {
                throw e11;
            }
            throw new ClientException(e11);
        }
    }

    /* renamed from: d */
    public String mo745d(C21145g c21145g) {
        return "";
    }

    /* renamed from: e */
    public final Future m746e(ExecutorService executorService) throws ClientException {
        C21282a c21282aM757r = m757r();
        return new C0227k(executorService, null, new a((C3386g) this, c21282aM757r), new b(c21282aM757r), null).m734f();
    }

    /* renamed from: f */
    public Future mo747f(ExecutorService executorService, HandlerC22240a handlerC22240a, C0227k.c cVar) {
        return new C0227k(executorService, handlerC22240a, new CallableC0228l(this), null, cVar).m734f();
    }

    /* renamed from: h */
    public boolean mo748h() {
        return true;
    }

    /* renamed from: i */
    public AbstractC3686a mo749i() {
        return m744c(m757r());
    }

    /* renamed from: j */
    public final void m750j(C21282a c21282a) {
        if (this instanceof C3386g) {
            String strM68384a = c21282a.m68384a("Last-Modified", false);
            if (TextUtils.isEmpty(strM68384a)) {
                return;
            }
            try {
                Long lValueOf = Long.valueOf(m737q().parse(strM68384a).getTime());
                this.f575c = lValueOf;
                AbstractC15131a.m52863l("ApiRequest", "header %s value %s (%d)", "Last-Modified", strM68384a, lValueOf);
            } catch (ParseException e11) {
                AbstractC21222f.m68250c("ApiRequest", "failed to parse last modified timestamp from the response", e11);
            }
        }
    }

    /* renamed from: k */
    public AbstractC3686a mo751k(C21282a c21282a) {
        return mo743b(c21282a.m68390i());
    }

    /* renamed from: l */
    public abstract String mo752l();

    /* renamed from: m */
    public String m753m() {
        return mo763x();
    }

    /* renamed from: n */
    public String mo754n() {
        return "";
    }

    /* renamed from: o */
    public Integer mo755o() {
        return null;
    }

    /* renamed from: p */
    public final String m756p() {
        return this.f576d;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ru.mail.verify.core.utils.C21282a m757r() throws ru.mail.verify.core.utils.ClientException {
        /*
            r7 = this;
            java.lang.String r0 = r7.mo739B()
            boolean r1 = r7.mo742E()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1b
            java.lang.String r1 = "\\?"
            java.lang.String[] r1 = r0.split(r1)
            int r4 = r1.length
            r5 = 2
            if (r4 != r5) goto L1b
            r0 = r1[r3]
            r1 = r1[r2]
            goto L1c
        L1b:
            r1 = 0
        L1c:
            uf0.o r4 = r7.f578f
            android.net.Network r5 = r7.f573a
            boolean r6 = r7.mo748h()
            ru.mail.libverify.o0.c r0 = r4.mo67729b(r0, r5, r6)
            ru.mail.libverify.o0.c r0 = r0.mo68246c()
            java.lang.String r4 = r7.mo759t()
            java.lang.String r5 = "If-None-Match"
            if (r4 == 0) goto L3b
            java.lang.String r4 = r7.mo759t()
            r0.mo68241a(r5, r4)
        L3b:
            uf0.o r4 = r7.f578f
            boolean r4 = r4.mo52154f()
            if (r4 == 0) goto L4e
            java.lang.String r2 = "ApiRequest"
            java.lang.String r4 = "keep-alive disabled because of proxy config"
            hh0.AbstractC15131a.m52861j(r2, r4)
            r0.mo68243a(r3)
            goto L51
        L4e:
            r0.mo68243a(r2)
        L51:
            gh0.c$d r2 = r7.f579g
            boolean r2 = r2.m52127c()
            if (r2 == 0) goto L5c
            r0.mo68239a()
        L5c:
            boolean r2 = r7.mo742E()
            if (r2 == 0) goto L65
            ru.mail.libverify.o0.e r2 = ru.mail.libverify.p582o0.EnumC21221e.POST
            goto L67
        L65:
            ru.mail.libverify.o0.e r2 = ru.mail.libverify.p582o0.EnumC21221e.GET
        L67:
            r0.mo68242a(r2)
            boolean r2 = r7.mo742E()
            if (r2 == 0) goto L92
            boolean r2 = r7.mo742E()
            if (r2 == 0) goto L8a
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L80
            r0.mo68240a(r1)
            goto L92
        L80:
            ru.mail.verify.core.utils.ClientException r0 = new ru.mail.verify.core.utils.ClientException
            ru.mail.verify.core.utils.ClientException$a r1 = ru.mail.verify.core.utils.ClientException.EnumC21280a.DEFAULT
            java.lang.String r2 = "Post url data must be provided"
            r0.<init>(r2, r1)
            throw r0
        L8a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Request must declare any available post data method"
            r0.<init>(r1)
            throw r0
        L92:
            java.lang.Integer r1 = r7.mo765z()
            if (r1 == 0) goto La3
            java.lang.Integer r1 = r7.mo765z()
            int r1 = r1.intValue()
            r0.mo68247c(r1)
        La3:
            java.lang.Integer r1 = r7.mo755o()
            if (r1 == 0) goto Lb4
            java.lang.Integer r1 = r7.mo755o()
            int r1 = r1.intValue()
            r0.mo68244b(r1)
        Lb4:
            java.lang.Long r1 = r7.mo762w()
            if (r1 == 0) goto Ld4
            java.text.SimpleDateFormat r1 = m737q()
            java.util.Date r2 = new java.util.Date
            java.lang.Long r3 = r7.mo762w()
            long r3 = r3.longValue()
            r2.<init>(r3)
            java.lang.String r1 = r1.format(r2)
            java.lang.String r2 = "If-Modified-Since"
            r0.mo68241a(r2, r1)
        Ld4:
            java.lang.String r1 = r7.mo760u()
            if (r1 == 0) goto Le1
            java.lang.String r1 = r7.mo760u()
            r0.mo68241a(r5, r1)
        Le1:
            ru.mail.verify.core.utils.a r0 = r0.mo68245b()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ag0.AbstractC0229m.m757r():ru.mail.verify.core.utils.a");
    }

    /* renamed from: s */
    public String mo758s() {
        InterfaceC0230n interfaceC0230nMo738A = mo738A();
        if (interfaceC0230nMo738A == null || TextUtils.isEmpty(interfaceC0230nMo738A.getId())) {
            throw new IllegalArgumentException("Request id can't be empty");
        }
        Locale locale = Locale.US;
        return mo763x() + "_" + interfaceC0230nMo738A.getId();
    }

    /* renamed from: t */
    public String mo759t() {
        return null;
    }

    /* renamed from: u */
    public String mo760u() {
        return null;
    }

    /* renamed from: v */
    public final Long m761v() {
        if (this instanceof C3386g) {
            return this.f575c;
        }
        return null;
    }

    /* renamed from: w */
    public Long mo762w() {
        return null;
    }

    /* renamed from: x */
    public abstract String mo763x();

    /* renamed from: y */
    public C21145g mo764y() {
        return new C21145g();
    }

    /* renamed from: z */
    public Integer mo765z() {
        return null;
    }
}
