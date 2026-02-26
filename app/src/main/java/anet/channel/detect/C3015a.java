package anet.channel.detect;

import android.content.Context;
import anet.channel.AbstractC3009b;
import anet.channel.AbstractC3018e;
import anet.channel.AbstractC3021h;
import anet.channel.InterfaceC3020g;
import anet.channel.entity.ConnType;
import anet.channel.session.AbstractC3033b;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.HorseRaceStat;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.AbstractC3052h;
import anet.channel.strategy.AbstractC3054j;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.InterfaceC3046b;
import anet.channel.strategy.InterfaceC3049e;
import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import com.taobao.orange.OConstant;
import io.appmetrica.analytics.impl.C15856P2;
import java.io.IOException;
import java.net.Socket;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.netutil.PingResponse;
import org.android.netutil.PingTask;
import org.json.JSONException;
import p009a5.AbstractC0115a;
import p033b5.C3288a;
import p178e5.C14151a;
import p178e5.C14152b;
import p178e5.InterfaceC14153c;
import p383l5.C18868c;
import p508q5.AbstractC20367b;
import p544r5.AbstractC20664b;
import p601s5.AbstractC21428a;
import p601s5.C21434g;
import p601s5.C21442o;

/* renamed from: anet.channel.detect.a */
/* loaded from: classes.dex */
public class C3015a {

    /* renamed from: a */
    public TreeMap f10946a = new TreeMap();

    /* renamed from: b */
    public AtomicInteger f10947b = new AtomicInteger(1);

    /* renamed from: anet.channel.detect.a$a */
    public class a implements InterfaceC3049e {
        public a() {
        }

        @Override // anet.channel.strategy.InterfaceC3049e
        /* renamed from: c */
        public void mo14089c(AbstractC3054j.d dVar) {
            AbstractC3054j.c[] cVarArr;
            int i11 = 0;
            ALog.m14360f("anet.HorseRaceDetector", "onStrategyUpdated", null, new Object[0]);
            if (!AbstractC3009b.m14105f() || (cVarArr = dVar.f11154c) == null || cVarArr.length == 0) {
                return;
            }
            synchronized (C3015a.this.f10946a) {
                while (true) {
                    try {
                        AbstractC3054j.c[] cVarArr2 = dVar.f11154c;
                        if (i11 < cVarArr2.length) {
                            AbstractC3054j.c cVar = cVarArr2[i11];
                            C3015a.this.f10946a.put(cVar.f11150a, cVar);
                            i11++;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    /* renamed from: anet.channel.detect.a$b */
    public class b implements AbstractC21428a.d {

        /* renamed from: anet.channel.detect.a$b$a */
        /* loaded from: classes3.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3015a.this.m14164e();
            }
        }

        public b() {
        }

        @Override // p601s5.AbstractC21428a.d
        /* renamed from: a */
        public void mo14087a() {
            ALog.m14360f("anet.HorseRaceDetector", C15856P2.f46649g, null, new Object[0]);
            if (AbstractC3009b.m14105f()) {
                AbstractC20664b.m66109e(new a());
            }
        }

        @Override // p601s5.AbstractC21428a.d
        /* renamed from: b */
        public void mo14088b() {
        }
    }

    /* renamed from: anet.channel.detect.a$d */
    /* loaded from: classes3.dex */
    public static class d implements InterfaceC3046b {

        /* renamed from: a */
        public final /* synthetic */ AbstractC3054j.e f10958a;

        /* renamed from: b */
        public final /* synthetic */ ConnProtocol f10959b;

        public d(AbstractC3054j.e eVar, ConnProtocol connProtocol) {
            this.f10958a = eVar;
            this.f10959b = connProtocol;
        }

        @Override // anet.channel.strategy.InterfaceC3046b
        public int getConnectionTimeout() {
            return this.f10958a.f11161b.f11132c;
        }

        @Override // anet.channel.strategy.InterfaceC3046b
        public int getHeartbeat() {
            return 0;
        }

        @Override // anet.channel.strategy.InterfaceC3046b
        public String getIp() {
            return this.f10958a.f11160a;
        }

        @Override // anet.channel.strategy.InterfaceC3046b
        public int getIpSource() {
            return 2;
        }

        @Override // anet.channel.strategy.InterfaceC3046b
        public int getIpType() {
            return 1;
        }

        @Override // anet.channel.strategy.InterfaceC3046b
        public int getPort() {
            return this.f10958a.f11161b.f11130a;
        }

        @Override // anet.channel.strategy.InterfaceC3046b
        public ConnProtocol getProtocol() {
            return this.f10959b;
        }

        @Override // anet.channel.strategy.InterfaceC3046b
        public int getReadTimeout() {
            return this.f10958a.f11161b.f11133d;
        }

        @Override // anet.channel.strategy.InterfaceC3046b
        public int getRetryTimes() {
            return 0;
        }
    }

    /* renamed from: c */
    public static InterfaceC3046b m14162c(ConnProtocol connProtocol, AbstractC3054j.e eVar) {
        return new d(eVar, connProtocol);
    }

    /* renamed from: d */
    public void m14163d() {
        AbstractC3052h.m14339a().mo14327h(new a());
        AbstractC21428a.m68796f(new b());
    }

    /* renamed from: e */
    public final void m14164e() {
        ALog.m14359e("anet.HorseRaceDetector", "network detect thread start", null, new Object[0]);
        while (true) {
            synchronized (this.f10946a) {
                try {
                    if (!AbstractC3009b.m14105f()) {
                        this.f10946a.clear();
                        return;
                    }
                    Map.Entry entryPollFirstEntry = this.f10946a.pollFirstEntry();
                    if (entryPollFirstEntry == null) {
                        return;
                    }
                    try {
                        m14168i((AbstractC3054j.c) entryPollFirstEntry.getValue());
                    } catch (Exception e11) {
                        ALog.m14358d("anet.HorseRaceDetector", "start hr task failed", null, e11, new Object[0]);
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: f */
    public final void m14165f(String str, AbstractC3054j.e eVar) {
        ConnProtocol connProtocolValueOf = ConnProtocol.valueOf(eVar.f11161b);
        ConnType connTypeM14197l = ConnType.m14197l(connProtocolValueOf);
        if (connTypeM14197l == null) {
            return;
        }
        ALog.m14360f("anet.HorseRaceDetector", "startLongLinkTask", null, Constants.KEY_HOST, str, "ip", eVar.f11160a, "port", Integer.valueOf(eVar.f11161b.f11130a), "protocol", connProtocolValueOf);
        String str2 = "HR" + this.f10947b.getAndIncrement();
        Context contextM14179c = AbstractC3018e.m14179c();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(connTypeM14197l.m14207k() ? "https://" : "http://");
        sb2.append(str);
        TnetSpdySession tnetSpdySession = new TnetSpdySession(contextM14179c, new C14151a(sb2.toString(), str2, m14162c(connProtocolValueOf, eVar)));
        HorseRaceStat horseRaceStat = new HorseRaceStat(str, eVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        tnetSpdySession.registerEventcb(257, new c(horseRaceStat, jCurrentTimeMillis, str2, eVar, tnetSpdySession));
        tnetSpdySession.connect();
        synchronized (horseRaceStat) {
            try {
                try {
                    int i11 = eVar.f11161b.f11132c;
                    if (i11 == 0) {
                        i11 = 10000;
                    }
                    horseRaceStat.wait(i11);
                    if (horseRaceStat.connTime == 0) {
                        horseRaceStat.connTime = System.currentTimeMillis() - jCurrentTimeMillis;
                    }
                    m14166g(eVar.f11160a, horseRaceStat);
                    AbstractC0115a.m388b().mo392c(horseRaceStat);
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (InterruptedException unused) {
            }
        }
        tnetSpdySession.close(false);
    }

    /* renamed from: g */
    public final void m14166g(String str, HorseRaceStat horseRaceStat) {
        if (AbstractC3009b.m14111l() && AbstractC20367b.m65196d(str)) {
            try {
                PingResponse pingResponse = new PingTask(str, 1000, 3, 0, 0).launch().get();
                if (pingResponse == null) {
                    return;
                }
                horseRaceStat.pingSuccessCount = pingResponse.getSuccessCnt();
                horseRaceStat.pingTimeoutCount = 3 - horseRaceStat.pingSuccessCount;
                horseRaceStat.localIP = pingResponse.getLocalIPStr();
            } catch (Throwable th2) {
                ALog.m14358d("anet.HorseRaceDetector", "ping6 task fail.", null, th2, new Object[0]);
            }
        }
    }

    /* renamed from: h */
    public final void m14167h(String str, AbstractC3054j.e eVar) throws JSONException {
        C21434g c21434gM68817g = C21434g.m68817g(eVar.f11161b.f11131b + "://" + str + eVar.f11162c);
        if (c21434gM68817g == null) {
            return;
        }
        ALog.m14360f("anet.HorseRaceDetector", "startShortLinkTask", null, "url", c21434gM68817g);
        C18868c c18868cM60658I = new C18868c.b().m60674Y(c21434gM68817g).m60656G("Connection", "close").m60662M(eVar.f11161b.f11132c).m60667R(eVar.f11161b.f11133d).m60668S(false).m60672W(new C21442o(str)).m60671V("HR" + this.f10947b.getAndIncrement()).m60658I();
        c18868cM60658I.m60622u(eVar.f11160a, eVar.f11161b.f11130a);
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC3033b.b bVarM14263a = AbstractC3033b.m14263a(c18868cM60658I);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        HorseRaceStat horseRaceStat = new HorseRaceStat(str, eVar);
        horseRaceStat.connTime = jCurrentTimeMillis2;
        int i11 = bVarM14263a.f11047a;
        if (i11 <= 0) {
            horseRaceStat.connErrorCode = i11;
        } else {
            horseRaceStat.connRet = 1;
            horseRaceStat.reqRet = bVarM14263a.f11047a == 200 ? 1 : 0;
            horseRaceStat.reqErrorCode = bVarM14263a.f11047a;
            horseRaceStat.reqTime = horseRaceStat.connTime;
        }
        m14166g(eVar.f11160a, horseRaceStat);
        AbstractC0115a.m388b().mo392c(horseRaceStat);
    }

    /* renamed from: i */
    public final void m14168i(AbstractC3054j.c cVar) throws JSONException, IOException {
        AbstractC3054j.e[] eVarArr = cVar.f11151b;
        if (eVarArr == null || eVarArr.length == 0) {
            return;
        }
        String str = cVar.f11150a;
        int i11 = 0;
        while (true) {
            AbstractC3054j.e[] eVarArr2 = cVar.f11151b;
            if (i11 >= eVarArr2.length) {
                return;
            }
            AbstractC3054j.e eVar = eVarArr2[i11];
            String str2 = eVar.f11161b.f11131b;
            if (str2.equalsIgnoreCase(OConstant.HTTP) || str2.equalsIgnoreCase("https")) {
                m14167h(str, eVar);
            } else if (str2.equalsIgnoreCase("http2") || str2.equalsIgnoreCase("spdy") || str2.equalsIgnoreCase("quic")) {
                m14165f(str, eVar);
            } else if (str2.equalsIgnoreCase("tcp")) {
                m14169j(str, eVar);
            }
            i11++;
        }
    }

    /* renamed from: j */
    public final void m14169j(String str, AbstractC3054j.e eVar) throws IOException {
        String str2 = "HR" + this.f10947b.getAndIncrement();
        ALog.m14360f("anet.HorseRaceDetector", "startTcpTask", str2, "ip", eVar.f11160a, "port", Integer.valueOf(eVar.f11161b.f11130a));
        HorseRaceStat horseRaceStat = new HorseRaceStat(str, eVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Socket socket = new Socket(eVar.f11160a, eVar.f11161b.f11130a);
            int i11 = eVar.f11161b.f11132c;
            if (i11 == 0) {
                i11 = 10000;
            }
            socket.setSoTimeout(i11);
            ALog.m14360f("anet.HorseRaceDetector", "socket connect success", str2, new Object[0]);
            horseRaceStat.connRet = 1;
            horseRaceStat.connTime = System.currentTimeMillis() - jCurrentTimeMillis;
            socket.close();
        } catch (IOException unused) {
            horseRaceStat.connTime = System.currentTimeMillis() - jCurrentTimeMillis;
            horseRaceStat.connErrorCode = -404;
        }
        AbstractC0115a.m388b().mo392c(horseRaceStat);
    }

    /* renamed from: anet.channel.detect.a$c */
    /* loaded from: classes3.dex */
    public class c implements InterfaceC14153c {

        /* renamed from: a */
        public final /* synthetic */ HorseRaceStat f10951a;

        /* renamed from: b */
        public final /* synthetic */ long f10952b;

        /* renamed from: c */
        public final /* synthetic */ String f10953c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC3054j.e f10954d;

        /* renamed from: e */
        public final /* synthetic */ TnetSpdySession f10955e;

        public c(HorseRaceStat horseRaceStat, long j11, String str, AbstractC3054j.e eVar, TnetSpdySession tnetSpdySession) {
            this.f10951a = horseRaceStat;
            this.f10952b = j11;
            this.f10953c = str;
            this.f10954d = eVar;
            this.f10955e = tnetSpdySession;
        }

        @Override // p178e5.InterfaceC14153c
        /* renamed from: a */
        public void mo14170a(AbstractC3021h abstractC3021h, int i11, C14152b c14152b) throws JSONException {
            if (this.f10951a.connTime != 0) {
                return;
            }
            this.f10951a.connTime = System.currentTimeMillis() - this.f10952b;
            if (i11 != 1) {
                this.f10951a.connErrorCode = c14152b.f41841b;
                synchronized (this.f10951a) {
                    this.f10951a.notify();
                }
                return;
            }
            ALog.m14360f("anet.HorseRaceDetector", "tnetSpdySession connect success", this.f10953c, new Object[0]);
            this.f10951a.connRet = 1;
            C21434g c21434gM68817g = C21434g.m68817g(abstractC3021h.getHost() + this.f10954d.f11162c);
            if (c21434gM68817g == null) {
                return;
            }
            this.f10955e.request(new C18868c.b().m60674Y(c21434gM68817g).m60667R(this.f10954d.f11161b.f11133d).m60668S(false).m60671V(this.f10953c).m60658I(), new a());
        }

        /* renamed from: anet.channel.detect.a$c$a */
        public class a implements InterfaceC3020g {
            public a() {
            }

            @Override // anet.channel.InterfaceC3020g
            public void onFinish(int i11, String str, RequestStatistic requestStatistic) {
                ALog.m14360f("anet.HorseRaceDetector", "LongLinkTask request finish", c.this.f10953c, "statusCode", Integer.valueOf(i11), "msg", str);
                if (c.this.f10951a.reqErrorCode == 0) {
                    c.this.f10951a.reqErrorCode = i11;
                } else {
                    HorseRaceStat horseRaceStat = c.this.f10951a;
                    horseRaceStat.reqRet = horseRaceStat.reqErrorCode == 200 ? 1 : 0;
                }
                HorseRaceStat horseRaceStat2 = c.this.f10951a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c cVar = c.this;
                horseRaceStat2.reqTime = (jCurrentTimeMillis - cVar.f10952b) + cVar.f10951a.connTime;
                synchronized (c.this.f10951a) {
                    c.this.f10951a.notify();
                }
            }

            @Override // anet.channel.InterfaceC3020g
            public void onResponseCode(int i11, Map map) {
                c.this.f10951a.reqErrorCode = i11;
            }

            @Override // anet.channel.InterfaceC3020g
            public void onDataReceive(C3288a c3288a, boolean z11) {
            }
        }
    }
}
