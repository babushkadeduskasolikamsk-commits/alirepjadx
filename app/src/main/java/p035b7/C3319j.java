package p035b7;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.alibaba.aliexpress.gundam.netengine.Method;
import com.alibaba.aliexpress.gundam.netengine.NameValuePair;
import com.alibaba.aliexpress.gundam.netengine.config.GdmEngineMode;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.service.utils.AbstractC8190i;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLHandshakeException;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19728r;
import okhttp3.C19767v;
import okhttp3.C19769x;
import okhttp3.C19770y;
import okhttp3.InterfaceC19697i;
import okhttp3.InterfaceC19766u;
import okhttp3.Protocol;
import okio.AbstractC19818x;
import okio.C19810p;
import okio.InterfaceC19783f;
import p035b7.C3317h;
import p149d7.C13977a;
import p149d7.C13978b;

/* renamed from: b7.j */
/* loaded from: classes3.dex */
public class C3319j extends AbstractC3320k {

    /* renamed from: c */
    public static String f11783c = "Network.HttpEngine";

    /* renamed from: d */
    public static C3319j f11784d;

    /* renamed from: e */
    public static final C19767v f11785e = C19767v.m63548g("application/json; charset=utf-8");

    /* renamed from: b */
    public C19769x f11786b;

    /* renamed from: b7.j$a */
    public class a implements InterfaceC19766u {
        public a() {
        }

        @Override // okhttp3.InterfaceC19766u
        public C19687a0 intercept(InterfaceC19766u.a aVar) {
            C19770y c19770yMo57731b = aVar.mo57731b();
            InterfaceC19697i interfaceC19697iMo57732c = aVar.mo57732c();
            if (c19770yMo57731b.m63664j() != null && (c19770yMo57731b.m63664j() instanceof C3310a)) {
                ((C3310a) c19770yMo57731b.m63664j()).f11745g = interfaceC19697iMo57732c.mo62969b().m62933d().getAddress().getHostAddress();
            }
            return aVar.mo57730a(c19770yMo57731b);
        }
    }

    /* renamed from: b7.j$b */
    public final class b implements InterfaceC19766u {

        /* renamed from: b7.j$b$a */
        public class a extends AbstractC19771z {

            /* renamed from: a */
            public final /* synthetic */ AbstractC19771z f11789a;

            public a(AbstractC19771z abstractC19771z) {
                this.f11789a = abstractC19771z;
            }

            @Override // okhttp3.AbstractC19771z
            public long contentLength() {
                return -1L;
            }

            @Override // okhttp3.AbstractC19771z
            public C19767v contentType() {
                return this.f11789a.contentType();
            }

            @Override // okhttp3.AbstractC19771z
            public void writeTo(InterfaceC19783f interfaceC19783f) {
                InterfaceC19783f interfaceC19783fM64008c = AbstractC19818x.m64008c(new C19810p(interfaceC19783f));
                this.f11789a.writeTo(interfaceC19783fM64008c);
                interfaceC19783fM64008c.close();
            }
        }

        public b() {
        }

        /* renamed from: a */
        public final AbstractC19771z m15044a(AbstractC19771z abstractC19771z) {
            return new a(abstractC19771z);
        }

        @Override // okhttp3.InterfaceC19766u
        public C19687a0 intercept(InterfaceC19766u.a aVar) {
            C19770y c19770yMo57731b = aVar.mo57731b();
            return (c19770yMo57731b.m63655a() == null || c19770yMo57731b.m63658d("Content-Encoding") != null) ? aVar.mo57730a(c19770yMo57731b) : aVar.mo57730a(c19770yMo57731b.m63663i().m63671e("Content-Encoding", "gzip").m63673g(c19770yMo57731b.m63662h(), m15044a(c19770yMo57731b.m63655a())).m63668b());
        }
    }

    /* renamed from: d */
    public static String m15040d(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt <= 31 || cCharAt >= 127) {
                stringBuffer.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: f */
    public static C3319j m15041f() {
        if (f11784d == null) {
            synchronized (C3319j.class) {
                try {
                    if (f11784d == null) {
                        f11784d = new C3319j();
                    }
                } finally {
                }
            }
        }
        return f11784d;
    }

    @Override // p035b7.AbstractC3320k
    /* renamed from: a */
    public C3316g mo14991a(C3314e c3314e) {
        return m15042c(c3314e, "");
    }

    /* renamed from: c */
    public C3316g m15042c(C3314e c3314e, String str) {
        String host;
        C3310a c3310aM14995a = c3314e.m14995a();
        ArrayList arrayListM15001g = c3314e.m15001g();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C19770y.a aVar = new C19770y.a();
        String string = c3310aM14995a.f11739a;
        c3310aM14995a.f11748j = false;
        if (c3310aM14995a.f11741c && c3310aM14995a.f11745g != null && AbstractC3313d.m14994b().m15763e()) {
            Iterator it = AbstractC3313d.m14994b().m15766h().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str2 = (String) it.next();
                if (c3310aM14995a.f11739a.contains(str2)) {
                    string = c3310aM14995a.f11739a.replace(str2, c3310aM14995a.f11745g);
                    c3310aM14995a.f11748j = true;
                    if (c3310aM14995a.f11745g.contains(".com")) {
                        aVar.m63667a("Host", c3310aM14995a.f11745g);
                    } else {
                        aVar.m63667a("Host", str2);
                    }
                }
            }
        }
        if (c3314e.m14997c() != null) {
            C3317h c3317hM14997c = c3314e.m14997c();
            for (int i11 = 0; i11 < c3317hM14997c.m15031f(); i11++) {
                aVar.m63667a(c3317hM14997c.m15029c(i11), c3317hM14997c.m15032g(i11));
            }
        }
        if (c3314e.m15000f() != null) {
            C3317h.a aVar2 = new C3317h.a();
            c3314e.m15000f().mo15022a(this, c3314e, aVar2);
            C3317h c3317hM15036d = aVar2.m15036d();
            for (int i12 = 0; i12 < c3317hM15036d.m15031f(); i12++) {
                if (c3317hM15036d.m15032g(i12) != null) {
                    aVar.m63667a(c3317hM15036d.m15029c(i12), m15040d(c3317hM15036d.m15032g(i12)));
                }
            }
        }
        aVar.m63677k(c3310aM14995a);
        C19687a0 c19687a0Execute = null;
        try {
            if (c3314e.m14998d() == Method.POST) {
                C19728r.a aVar3 = new C19728r.a();
                if (arrayListM15001g != null) {
                    Iterator it2 = arrayListM15001g.iterator();
                    while (it2.hasNext()) {
                        NameValuePair nameValuePair = (NameValuePair) it2.next();
                        aVar3.m63258a(nameValuePair.getName(), nameValuePair.getValue());
                    }
                }
                try {
                    aVar.m63678l(string).m63674h(aVar3.m63260c()).m63671e("Content-Type", MimeType.JSON);
                } catch (IllegalArgumentException e11) {
                    AbstractC8190i.m30866d(f11783c, e11, new Object[0]);
                }
            } else {
                if (arrayListM15001g != null) {
                    StringBuilder sb2 = new StringBuilder(string);
                    if (!string.contains(WVUtils.URL_DATA_CHAR)) {
                        sb2.append(WVUtils.URL_DATA_CHAR);
                    } else if (!string.endsWith("&")) {
                        sb2.append("&");
                    }
                    Iterator it3 = arrayListM15001g.iterator();
                    while (it3.hasNext()) {
                        NameValuePair nameValuePair2 = (NameValuePair) it3.next();
                        sb2.append(nameValuePair2.getName());
                        sb2.append("=");
                        sb2.append(nameValuePair2.getValue());
                        sb2.append("&");
                    }
                    string = sb2.toString();
                }
                try {
                    aVar.m63678l(string).m63670d();
                } catch (IllegalArgumentException e12) {
                    AbstractC8190i.m30866d(f11783c, e12, new Object[0]);
                }
            }
            C19770y c19770yM63668b = aVar.m63668b();
            c3310aM14995a.f11741c = false;
            c19687a0Execute = FirebasePerfOkHttpClient.execute(m15043e().mo62955a(c19770yM63668b));
            C3316g c3316g = new C3316g(1, c3310aM14995a.f11748j ? c3310aM14995a.f11745g : c3310aM14995a.f11744f.getHost(), c19687a0Execute.m62863g(), 0);
            String strM14992a = AbstractC3312c.m14992a(c3314e.m14998d(), c3310aM14995a, arrayListM15001g);
            c3314e.m15004j(strM14992a);
            AbstractC8190i.m30868f(f11783c, strM14992a, new Object[0]);
            if (c19770yM63668b.m63660f() != null) {
                AbstractC8190i.m30867e(f11783c, "Headers begin:=====================", new Object[0]);
                AbstractC8190i.m30868f(f11783c, c19770yM63668b.m63660f().toString(), new Object[0]);
                AbstractC8190i.m30867e(f11783c, "Headers end:=====================", new Object[0]);
            }
            if (c19687a0Execute.m62851B0()) {
                AbstractC8190i.m30867e(f11783c, c3310aM14995a.f11740b + " response as below: ", new Object[0]);
                AbstractC8190i.m30867e(f11783c, "response protocol:" + c19687a0Execute.m62855K(), new Object[0]);
                C3321l c3321l = new C3321l();
                c3316g.f11770c = c3321l;
                c3321l.f11797f = System.currentTimeMillis() - jCurrentTimeMillis;
                c3316g.f11770c.f11792a = c3310aM14995a.m14989b("0");
                C3321l c3321l2 = c3316g.f11770c;
                c3321l2.f11793b = str;
                c3321l2.f11795d = c19687a0Execute.m62855K().getProtocol();
                c3316g.f11770c.f11796e = GdmEngineMode.HttpEngine;
                c3316g.f11777j = c19687a0Execute.m62868n();
                c3316g.f11778k = c19687a0Execute.m62857S().m63666l().toString();
                c3316g.f11770c.f11803l = c19687a0Execute.m62859a().mo29879g();
                c3316g.f11769b = c3310aM14995a.f11745g;
                if (c3314e.m15002h()) {
                    c3316g.f11776i = c19687a0Execute.m62859a().m62892b();
                } else {
                    c3316g.f11775h = c19687a0Execute.m62859a().m62895k();
                }
            } else {
                AbstractC8190i.m30865c(f11783c, "Server status Error==" + c19687a0Execute.toString(), new Object[0]);
                c3316g.f11777j = c19687a0Execute.m62868n();
                c3316g.f11774g = c19687a0Execute.toString();
            }
            c19687a0Execute.m62859a().close();
            return c3316g;
        } catch (IOException e13) {
            AbstractC8190i.m30865c(f11783c, "Server IO Error==" + e13.toString(), new Object[0]);
            if (c19687a0Execute != null && c19687a0Execute.m62859a() != null) {
                c19687a0Execute.m62859a().close();
            }
            C3316g c3316g2 = new C3316g(1, c3310aM14995a.f11748j ? c3310aM14995a.f11745g : c3310aM14995a.f11744f.getHost(), 0, e13 instanceof SSLHandshakeException ? -19999 : e13 instanceof ConnectException ? -20000 : e13 instanceof SocketTimeoutException ? -19998 : -20001);
            c3316g2.f11774g = e13.toString();
            return c3316g2;
        } catch (Exception e14) {
            AbstractC8190i.m30864b(f11783c, "Engine other error: ", e14, new Object[0]);
            if (c3310aM14995a.f11748j) {
                host = c3310aM14995a.f11745g;
            } else {
                URL url = c3310aM14995a.f11744f;
                host = url != null ? url.getHost() : c3310aM14995a.f11739a;
            }
            C3316g c3316g3 = new C3316g(1, host, 0, -20002);
            c3316g3.f11774g = e14.toString();
            return c3316g3;
        }
    }

    /* renamed from: e */
    public final C19769x m15043e() {
        C19769x c19769xM63630d;
        C19769x c19769x = this.f11786b;
        if (c19769x != null) {
            return c19769x;
        }
        synchronized (this) {
            try {
                C19769x.a aVar = new C19769x.a();
                if (AbstractC3313d.m14994b().m15764f()) {
                    aVar.m63625W(C13977a.m49505b().m49506a(), new C13978b());
                }
                if (AbstractC3313d.m14994b().m15765g()) {
                    aVar.m63621S(Arrays.asList(Protocol.HTTP_1_1));
                }
                if (AbstractC3313d.m14994b().m15760b()) {
                    aVar.m63627a(new b());
                }
                long jM15761c = AbstractC3313d.m14994b().m15761c();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                c19769xM63630d = aVar.m63633g(jM15761c, timeUnit).m63622T(AbstractC3313d.m14994b().m15762d(), timeUnit).m63628b(new a()).m63630d();
                this.f11786b = c19769xM63630d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c19769xM63630d;
    }
}
