package anet.channel.session;

import android.content.Context;
import anet.channel.AbstractC3009b;
import anet.channel.AbstractC3021h;
import anet.channel.InterfaceC3020g;
import anet.channel.entity.ConnType;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.InterfaceC3046b;
import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;
import p033b5.C3288a;
import p178e5.C14151a;
import p178e5.C14152b;
import p383l5.C18867b;
import p383l5.C18868c;
import p383l5.InterfaceC18866a;
import p508q5.AbstractC20367b;
import p544r5.AbstractC20664b;
import p601s5.AbstractC21430c;
import p601s5.AbstractC21432e;
import p601s5.AbstractC21435h;
import p601s5.AbstractC21438k;
import p601s5.AbstractC21443p;
import p601s5.C21442o;

/* renamed from: anet.channel.session.c */
/* loaded from: classes3.dex */
public class C3034c extends AbstractC3021h {

    /* renamed from: a */
    public SSLSocketFactory f11052a;

    /* renamed from: anet.channel.session.c$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C18868c f11053a;

        public a(C18868c c18868c) {
            this.f11053a = c18868c;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11 = AbstractC3033b.m14263a(this.f11053a).f11047a;
            if (i11 > 0) {
                C3034c.this.notifyStatus(4, new C14152b(1));
            } else {
                C3034c.this.handleCallbacks(256, new C14152b(256, i11, "Http connect fail"));
            }
        }
    }

    /* renamed from: anet.channel.session.c$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C18868c f11055a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC3020g f11056b;

        /* renamed from: c */
        public final /* synthetic */ RequestStatistic f11057c;

        /* renamed from: anet.channel.session.c$b$a */
        public class a implements InterfaceC3020g {
            public a() {
            }

            @Override // anet.channel.InterfaceC3020g
            public void onDataReceive(C3288a c3288a, boolean z11) {
                b.this.f11056b.onDataReceive(c3288a, z11);
            }

            @Override // anet.channel.InterfaceC3020g
            public void onFinish(int i11, String str, RequestStatistic requestStatistic) {
                if (i11 <= 0 && i11 != -204) {
                    C3034c.this.handleCallbacks(2, new C14152b(2, 0, "Http connect fail"));
                }
                b.this.f11056b.onFinish(i11, str, requestStatistic);
            }

            @Override // anet.channel.InterfaceC3020g
            public void onResponseCode(int i11, Map map) {
                ALog.m14360f("awcn.HttpSession", "", b.this.f11055a.m60615n(), "httpStatusCode", Integer.valueOf(i11));
                ALog.m14360f("awcn.HttpSession", "", b.this.f11055a.m60615n(), "response headers", map);
                b.this.f11056b.onResponseCode(i11, map);
                b.this.f11057c.serverRT = AbstractC21432e.m68808f(map);
                b bVar = b.this;
                C3034c.this.handleResponseCode(bVar.f11055a, i11);
                b bVar2 = b.this;
                C3034c.this.handleResponseHeaders(bVar2.f11055a, map);
            }
        }

        public b(C18868c c18868c, InterfaceC3020g interfaceC3020g, RequestStatistic requestStatistic) {
            this.f11055a = c18868c;
            this.f11056b = interfaceC3020g;
            this.f11057c = requestStatistic;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11055a.f55027r.sendBeforeTime = System.currentTimeMillis() - this.f11055a.f55027r.reqStart;
            AbstractC3033b.m14264b(this.f11055a, new a());
        }
    }

    public C3034c(Context context, C14151a c14151a) {
        super(context, c14151a);
        if (this.mConnStrategy == null) {
            String str = this.mHost;
            this.mConnType = (str == null || !str.startsWith("https")) ? ConnType.f10980d : ConnType.f10981e;
        } else if (AbstractC3009b.m14106g() && this.mConnType.equals(ConnType.f10981e)) {
            this.f11052a = new C21442o(this.mRealHost);
        }
    }

    @Override // anet.channel.AbstractC3021h
    public void close() {
        notifyStatus(6, null);
    }

    @Override // anet.channel.AbstractC3021h
    public void connect() {
        try {
            InterfaceC3046b interfaceC3046b = this.mConnStrategy;
            if (interfaceC3046b != null && interfaceC3046b.getIpSource() == 1) {
                notifyStatus(4, new C14152b(1));
                return;
            }
            C18868c.b bVarM60668S = new C18868c.b().m60673X(this.mHost).m60671V(this.mSeq).m60662M((int) (this.mConnTimeout * AbstractC21443p.m68864d())).m60667R((int) (this.mReadTimeout * AbstractC21443p.m68864d())).m60668S(false);
            SSLSocketFactory sSLSocketFactory = this.f11052a;
            if (sSLSocketFactory != null) {
                bVarM60668S.m60672W(sSLSocketFactory);
            }
            if (this.mIpToHost) {
                bVarM60668S.m60656G("Host", this.mIp);
            }
            if (AbstractC21435h.m68844n() && AbstractC20367b.m65195c(this.mIp)) {
                try {
                    this.mConnectIp = AbstractC21435h.m68835e(this.mIp);
                } catch (Exception unused) {
                }
            }
            ALog.m14360f("awcn.HttpSession", "HttpSession connect", null, Constants.KEY_HOST, this.mHost, "ip", this.mConnectIp, "port", Integer.valueOf(this.mPort));
            C18868c c18868cM60658I = bVarM60668S.m60658I();
            c18868cM60658I.m60622u(this.mConnectIp, this.mPort);
            AbstractC20664b.m66110f(new a(c18868cM60658I), AbstractC20664b.c.f60847c);
        } catch (Throwable th2) {
            ALog.m14358d("awcn.HttpSession", "HTTP connect fail.", null, th2, new Object[0]);
        }
    }

    @Override // anet.channel.AbstractC3021h
    public Runnable getRecvTimeOutRunnable() {
        return null;
    }

    @Override // anet.channel.AbstractC3021h
    public boolean isAvailable() {
        return this.mStatus == 4;
    }

    @Override // anet.channel.AbstractC3021h
    public InterfaceC18866a request(C18868c c18868c, InterfaceC3020g interfaceC3020g) {
        C18867b c18867b = C18867b.f55007c;
        C18868c.b bVarM60620s = null;
        RequestStatistic requestStatistic = c18868c != null ? c18868c.f55027r : new RequestStatistic(this.mRealHost, null);
        requestStatistic.setConnType(this.mConnType);
        if (requestStatistic.start == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            requestStatistic.reqStart = jCurrentTimeMillis;
            requestStatistic.start = jCurrentTimeMillis;
        }
        if (c18868c == null || interfaceC3020g == null) {
            if (interfaceC3020g != null) {
                interfaceC3020g.onFinish(-102, AbstractC21430c.m68800b(-102), requestStatistic);
            }
            return c18867b;
        }
        try {
            if (c18868c.m60616o() == null && this.f11052a != null) {
                bVarM60620s = c18868c.m60620s().m60672W(this.f11052a);
            }
            if (this.mIpToHost) {
                if (bVarM60620s == null) {
                    bVarM60620s = c18868c.m60620s();
                }
                bVarM60620s.m60656G("Host", this.mIp);
            }
            if (bVarM60620s != null) {
                c18868c = bVarM60620s.m60658I();
            }
            if (this.mConnectIp == null) {
                String strM68821d = c18868c.m60611j().m68821d();
                if (AbstractC21435h.m68844n() && AbstractC20367b.m65195c(strM68821d)) {
                    try {
                        this.mConnectIp = AbstractC21435h.m68835e(strM68821d);
                    } catch (Exception unused) {
                    }
                }
            }
            c18868c.m60622u(this.mConnectIp, this.mPort);
            c18868c.m60623v(this.mConnType.m14207k());
            InterfaceC3046b interfaceC3046b = this.mConnStrategy;
            if (interfaceC3046b != null) {
                c18868c.f55027r.setIpInfo(interfaceC3046b.getIpSource(), this.mConnStrategy.getIpType());
            } else {
                c18868c.f55027r.setIpInfo(1, 1);
            }
            c18868c.f55027r.unit = this.unit;
            return new C18867b(AbstractC20664b.m66110f(new b(c18868c, interfaceC3020g, requestStatistic), AbstractC21438k.m68847a(c18868c)), c18868c.m60615n());
        } catch (Throwable th2) {
            interfaceC3020g.onFinish(-101, AbstractC21430c.m68799a(-101, th2.toString()), requestStatistic);
            return c18867b;
        }
    }

    @Override // anet.channel.AbstractC3021h
    public void close(boolean z11) {
        this.autoReCreate = false;
        close();
    }
}
