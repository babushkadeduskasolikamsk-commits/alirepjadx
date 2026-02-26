package p179e6;

import android.text.TextUtils;
import anet.channel.AbstractC3018e;
import anet.channel.AbstractC3021h;
import anet.channel.C3010c;
import anet.channel.InterfaceC3020g;
import anet.channel.InterfaceC3023j;
import anet.channel.NoAvailStrategyException;
import anet.channel.SessionCenter;
import anet.channel.entity.ENV;
import anet.channel.session.C3034c;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.AbstractC3071a;
import anetwork.channel.cache.Cache;
import anetwork.channel.http.NetworkSdkSetting;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;
import p009a5.AbstractC0115a;
import p010a6.C0123d;
import p033b5.C3288a;
import p052c6.InterfaceC3614a;
import p178e5.AbstractC14154d;
import p178e5.C14151a;
import p208f5.AbstractC14427c;
import p208f5.C14425a;
import p322j5.C17433b;
import p383l5.C18868c;
import p383l5.InterfaceC18866a;
import p544r5.AbstractC20664b;
import p601s5.AbstractC21428a;
import p601s5.AbstractC21430c;
import p601s5.AbstractC21432e;
import p601s5.AbstractC21441n;
import p601s5.C21434g;
import p733x5.AbstractC22916b;
import p770y5.AbstractC23142a;

/* renamed from: e6.e */
/* loaded from: classes3.dex */
public class C14168e implements InterfaceRunnableC14167d {

    /* renamed from: a */
    public C14169f f41866a;

    /* renamed from: b */
    public Cache f41867b;

    /* renamed from: c */
    public Cache.Entry f41868c;

    /* renamed from: e */
    public String f41870e;

    /* renamed from: h */
    public volatile AtomicBoolean f41873h;

    /* renamed from: d */
    public ByteArrayOutputStream f41869d = null;

    /* renamed from: f */
    public volatile InterfaceC18866a f41871f = null;

    /* renamed from: g */
    public volatile boolean f41872g = false;

    /* renamed from: i */
    public int f41874i = 0;

    /* renamed from: j */
    public int f41875j = 0;

    /* renamed from: k */
    public boolean f41876k = false;

    /* renamed from: l */
    public boolean f41877l = false;

    /* renamed from: m */
    public e f41878m = null;

    /* renamed from: e6.e$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC20664b.m66110f(C14168e.this, AbstractC20664b.c.f60845a);
        }
    }

    /* renamed from: e6.e$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ SessionCenter f41880a;

        /* renamed from: b */
        public final /* synthetic */ C21434g f41881b;

        /* renamed from: c */
        public final /* synthetic */ RequestStatistic f41882c;

        /* renamed from: d */
        public final /* synthetic */ C21434g f41883d;

        /* renamed from: e */
        public final /* synthetic */ boolean f41884e;

        public b(SessionCenter sessionCenter, C21434g c21434g, RequestStatistic requestStatistic, C21434g c21434g2, boolean z11) {
            this.f41880a = sessionCenter;
            this.f41881b = c21434g;
            this.f41882c = requestStatistic;
            this.f41883d = c21434g2;
            this.f41884e = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            AbstractC3021h abstractC3021h = this.f41880a.get(this.f41881b, AbstractC14154d.f41843a, DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS);
            this.f41882c.connWaitTime = System.currentTimeMillis() - jCurrentTimeMillis;
            this.f41882c.spdyRequestSend = abstractC3021h != null;
            AbstractC3021h abstractC3021hM50113h = C14168e.this.m50113h(abstractC3021h, this.f41880a, this.f41883d, this.f41884e);
            C14168e c14168e = C14168e.this;
            c14168e.m50112g(abstractC3021hM50113h, c14168e.f41866a.f41899a.m405b());
        }
    }

    /* renamed from: e6.e$c */
    public class c implements InterfaceC3023j {

        /* renamed from: a */
        public final /* synthetic */ RequestStatistic f41886a;

        /* renamed from: b */
        public final /* synthetic */ long f41887b;

        /* renamed from: c */
        public final /* synthetic */ C18868c f41888c;

        /* renamed from: d */
        public final /* synthetic */ SessionCenter f41889d;

        /* renamed from: e */
        public final /* synthetic */ C21434g f41890e;

        /* renamed from: f */
        public final /* synthetic */ boolean f41891f;

        public c(RequestStatistic requestStatistic, long j11, C18868c c18868c, SessionCenter sessionCenter, C21434g c21434g, boolean z11) {
            this.f41886a = requestStatistic;
            this.f41887b = j11;
            this.f41888c = c18868c;
            this.f41889d = sessionCenter;
            this.f41890e = c21434g;
            this.f41891f = z11;
        }

        @Override // anet.channel.InterfaceC3023j
        /* renamed from: a */
        public void mo14216a() {
            ALog.m14359e("anet.NetworkTask", "onSessionGetFail", C14168e.this.f41866a.f41901c, "url", this.f41886a.url);
            this.f41886a.connWaitTime = System.currentTimeMillis() - this.f41887b;
            C14168e c14168e = C14168e.this;
            c14168e.m50112g(c14168e.m50113h(null, this.f41889d, this.f41890e, this.f41891f), this.f41888c);
        }

        @Override // anet.channel.InterfaceC3023j
        /* renamed from: b */
        public void mo14217b(AbstractC3021h abstractC3021h) {
            ALog.m14360f("anet.NetworkTask", "onSessionGetSuccess", C14168e.this.f41866a.f41901c, "Session", abstractC3021h);
            this.f41886a.connWaitTime = System.currentTimeMillis() - this.f41887b;
            this.f41886a.spdyRequestSend = true;
            C14168e.this.m50112g(abstractC3021h, this.f41888c);
        }
    }

    /* renamed from: e6.e$d */
    public class d implements InterfaceC3020g {

        /* renamed from: a */
        public final /* synthetic */ C18868c f41893a;

        /* renamed from: b */
        public final /* synthetic */ RequestStatistic f41894b;

        public d(C18868c c18868c, RequestStatistic requestStatistic) {
            this.f41893a = c18868c;
            this.f41894b = requestStatistic;
        }

        @Override // anet.channel.InterfaceC3020g
        public void onDataReceive(C3288a c3288a, boolean z11) {
            if (C14168e.this.f41873h.get()) {
                return;
            }
            C14168e c14168e = C14168e.this;
            if (c14168e.f41875j == 0) {
                ALog.m14360f("anet.NetworkTask", "[onDataReceive] receive first data chunk!", c14168e.f41866a.f41901c, new Object[0]);
            }
            if (z11) {
                ALog.m14360f("anet.NetworkTask", "[onDataReceive] receive last data chunk!", C14168e.this.f41866a.f41901c, new Object[0]);
            }
            C14168e c14168e2 = C14168e.this;
            int i11 = c14168e2.f41875j + 1;
            c14168e2.f41875j = i11;
            try {
                e eVar = c14168e2.f41878m;
                if (eVar != null) {
                    eVar.f41898c.add(c3288a);
                    if (this.f41894b.recDataSize > 131072 || z11) {
                        C14168e c14168e3 = C14168e.this;
                        c14168e3.f41875j = c14168e3.f41878m.m50115a(c14168e3.f41866a.f41900b, c14168e3.f41874i);
                        C14168e c14168e4 = C14168e.this;
                        c14168e4.f41876k = true;
                        c14168e4.f41877l = c14168e4.f41875j > 1;
                        c14168e4.f41878m = null;
                    }
                } else {
                    c14168e2.f41866a.f41900b.onDataReceiveSize(i11, c14168e2.f41874i, c3288a);
                    C14168e.this.f41877l = true;
                }
                ByteArrayOutputStream byteArrayOutputStream = C14168e.this.f41869d;
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.write(c3288a.m14934c(), 0, c3288a.m14935e());
                    if (z11) {
                        String strM409f = C14168e.this.f41866a.f41899a.m409f();
                        C14168e c14168e5 = C14168e.this;
                        c14168e5.f41868c.data = c14168e5.f41869d.toByteArray();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C14168e c14168e6 = C14168e.this;
                        c14168e6.f41867b.mo14431a(strM409f, c14168e6.f41868c);
                        ALog.m14360f("anet.NetworkTask", "write cache", C14168e.this.f41866a.f41901c, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "size", Integer.valueOf(C14168e.this.f41868c.data.length), ExperimentGroupDO.COLUMN_KEY, strM409f);
                    }
                }
            } catch (Exception e11) {
                ALog.m14364j("anet.NetworkTask", "[onDataReceive] error.", C14168e.this.f41866a.f41901c, e11, new Object[0]);
            }
        }

        @Override // anet.channel.InterfaceC3020g
        public void onFinish(int i11, String str, RequestStatistic requestStatistic) {
            String strValueOf;
            DefaultFinishEvent defaultFinishEvent;
            if (C14168e.this.f41873h.getAndSet(true)) {
                return;
            }
            int i12 = 3;
            if (ALog.m14361g(2)) {
                ALog.m14360f("anet.NetworkTask", "[onFinish]", C14168e.this.f41866a.f41901c, "code", Integer.valueOf(i11), "msg", str);
            }
            if (i11 < 0) {
                try {
                    if (C14168e.this.f41866a.f41899a.m413j()) {
                        C14168e c14168e = C14168e.this;
                        if (!c14168e.f41876k && !c14168e.f41877l) {
                            ALog.m14359e("anet.NetworkTask", "clear response buffer and retry", c14168e.f41866a.f41901c, new Object[0]);
                            e eVar = C14168e.this.f41878m;
                            if (eVar != null) {
                                if (!eVar.f41898c.isEmpty()) {
                                    i12 = 4;
                                }
                                requestStatistic.roaming = i12;
                                C14168e.this.f41878m.m50116b();
                                C14168e.this.f41878m = null;
                            }
                            C14168e.this.f41866a.f41899a.m418o();
                            C14168e.this.f41866a.f41902d = new AtomicBoolean();
                            C14168e c14168e2 = C14168e.this;
                            C14169f c14169f = c14168e2.f41866a;
                            c14169f.f41903e = new C14168e(c14169f, c14168e2.f41867b, c14168e2.f41868c);
                            if (requestStatistic.tnetErrorCode != 0) {
                                strValueOf = i11 + "|" + requestStatistic.tnetErrorCode;
                                requestStatistic.tnetErrorCode = 0;
                            } else {
                                strValueOf = String.valueOf(i11);
                            }
                            requestStatistic.appendErrorTrace(strValueOf);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            requestStatistic.retryCostTime += jCurrentTimeMillis - requestStatistic.start;
                            requestStatistic.start = jCurrentTimeMillis;
                            AbstractC20664b.m66110f(C14168e.this.f41866a.f41903e, AbstractC20664b.c.f60845a);
                            return;
                        }
                        requestStatistic.msg += ":回调后触发重试";
                        C14168e c14168e3 = C14168e.this;
                        if (c14168e3.f41877l) {
                            requestStatistic.roaming = 2;
                        } else if (c14168e3.f41876k) {
                            requestStatistic.roaming = 1;
                        }
                        ALog.m14359e("anet.NetworkTask", "Cannot retry request after onHeader/onDataReceived callback!", c14168e3.f41866a.f41901c, new Object[0]);
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            C14168e c14168e4 = C14168e.this;
            e eVar2 = c14168e4.f41878m;
            if (eVar2 != null) {
                eVar2.m50115a(c14168e4.f41866a.f41900b, c14168e4.f41874i);
            }
            C14168e.this.f41866a.m50118b();
            requestStatistic.isDone.set(true);
            if (C14168e.this.f41866a.f41899a.m420q() && requestStatistic.contentLength != 0 && requestStatistic.contentLength != requestStatistic.rspBodyDeflateSize) {
                requestStatistic.ret = 0;
                i11 = -206;
                requestStatistic.statusCode = -206;
                str = AbstractC21430c.m68800b(-206);
                requestStatistic.msg = str;
                C14168e c14168e5 = C14168e.this;
                ALog.m14359e("anet.NetworkTask", "received data length not match with content-length", c14168e5.f41866a.f41901c, "content-length", Integer.valueOf(c14168e5.f41874i), "recDataLength", Long.valueOf(requestStatistic.rspBodyDeflateSize));
                ExceptionStatistic exceptionStatistic = new ExceptionStatistic(-206, str, "rt");
                exceptionStatistic.url = C14168e.this.f41866a.f41899a.m409f();
                AbstractC0115a.m388b().mo392c(exceptionStatistic);
            }
            if (i11 != 304 || C14168e.this.f41868c == null) {
                defaultFinishEvent = new DefaultFinishEvent(i11, str, this.f41893a);
            } else {
                requestStatistic.protocolType = "cache";
                defaultFinishEvent = new DefaultFinishEvent(200, str, this.f41893a);
            }
            C14168e.this.f41866a.f41900b.onFinish(defaultFinishEvent);
            if (i11 >= 0) {
                C17433b.m56968f().m56970h(requestStatistic.sendStart, requestStatistic.rspEnd, requestStatistic.rspHeadDeflateSize + requestStatistic.rspBodyDeflateSize);
            } else {
                requestStatistic.netType = NetworkStatusHelper.m14279d();
            }
            AbstractC14427c.m50827a().mo50826a(new C14425a(C14168e.this.f41870e, requestStatistic));
        }

        @Override // anet.channel.InterfaceC3020g
        public void onResponseCode(int i11, Map map) {
            String strM68806d;
            if (C14168e.this.f41873h.get()) {
                return;
            }
            if (ALog.m14361g(2)) {
                ALog.m14360f("anet.NetworkTask", "onResponseCode", this.f41893a.m60615n(), "code", Integer.valueOf(i11));
                ALog.m14360f("anet.NetworkTask", "onResponseCode", this.f41893a.m60615n(), "headers", map);
            }
            if (AbstractC21432e.m68803a(this.f41893a, i11) && (strM68806d = AbstractC21432e.m68806d(map, "Location")) != null) {
                C21434g c21434gM68817g = C21434g.m68817g(strM68806d);
                if (c21434gM68817g != null) {
                    if (C14168e.this.f41873h.compareAndSet(false, true)) {
                        c21434gM68817g.m68823f();
                        C14168e.this.f41866a.f41899a.m417n(c21434gM68817g);
                        C14168e.this.f41866a.f41902d = new AtomicBoolean();
                        C14169f c14169f = C14168e.this.f41866a;
                        c14169f.f41903e = new C14168e(c14169f, null, null);
                        this.f41894b.recordRedirect(i11, c21434gM68817g.m68828l());
                        AbstractC20664b.m66110f(C14168e.this.f41866a.f41903e, AbstractC20664b.c.f60845a);
                        return;
                    }
                    return;
                }
                ALog.m14359e("anet.NetworkTask", "redirect url is invalid!", this.f41893a.m60615n(), "redirect url", strM68806d);
            }
            try {
                C14168e.this.f41866a.m50118b();
                AbstractC23142a.m73298d(C14168e.this.f41866a.f41899a.m409f(), map);
                C14168e.this.f41874i = AbstractC21432e.m68807e(map);
                String strM409f = C14168e.this.f41866a.f41899a.m409f();
                C14168e c14168e = C14168e.this;
                Cache.Entry entry = c14168e.f41868c;
                if (entry != null && i11 == 304) {
                    entry.responseHeaders.putAll(map);
                    Cache.Entry entryM14432a = AbstractC3071a.m14432a(map);
                    if (entryM14432a != null) {
                        long j11 = entryM14432a.ttl;
                        Cache.Entry entry2 = C14168e.this.f41868c;
                        if (j11 > entry2.ttl) {
                            entry2.ttl = j11;
                        }
                    }
                    C14168e c14168e2 = C14168e.this;
                    c14168e2.f41866a.f41900b.onResponseCode(200, c14168e2.f41868c.responseHeaders);
                    C14168e c14168e3 = C14168e.this;
                    InterfaceC3614a interfaceC3614a = c14168e3.f41866a.f41900b;
                    byte[] bArr = c14168e3.f41868c.data;
                    interfaceC3614a.onDataReceiveSize(1, bArr.length, C3288a.m14931k(bArr));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C14168e c14168e4 = C14168e.this;
                    c14168e4.f41867b.mo14431a(strM409f, c14168e4.f41868c);
                    ALog.m14360f("anet.NetworkTask", "update cache", C14168e.this.f41866a.f41901c, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), ExperimentGroupDO.COLUMN_KEY, strM409f);
                    return;
                }
                if (c14168e.f41867b != null) {
                    if ("no-store".equals(AbstractC21432e.m68806d(map, "Cache-Control"))) {
                        C14168e.this.f41867b.remove(strM409f);
                    } else {
                        C14168e c14168e5 = C14168e.this;
                        Cache.Entry entryM14432a2 = AbstractC3071a.m14432a(map);
                        c14168e5.f41868c = entryM14432a2;
                        if (entryM14432a2 != null) {
                            AbstractC21432e.m68810h(map, "Cache-Control");
                            map.put("Cache-Control", Arrays.asList("no-store"));
                            C14168e c14168e6 = C14168e.this;
                            int i12 = C14168e.this.f41874i;
                            if (i12 == 0) {
                                i12 = 5120;
                            }
                            c14168e6.f41869d = new ByteArrayOutputStream(i12);
                        }
                    }
                }
                map.put("x-protocol", Arrays.asList(this.f41894b.protocolType));
                if (AbstractC22916b.m72616o()) {
                    C14168e c14168e7 = C14168e.this;
                    if (c14168e7.f41874i <= 131072) {
                        c14168e7.f41878m = new e(i11, map);
                        return;
                    }
                }
                C14168e.this.f41866a.f41900b.onResponseCode(i11, map);
                C14168e.this.f41876k = true;
            } catch (Exception e11) {
                ALog.m14364j("anet.NetworkTask", "[onResponseCode] error.", C14168e.this.f41866a.f41901c, e11, new Object[0]);
            }
        }
    }

    /* renamed from: e6.e$e */
    public static class e {

        /* renamed from: a */
        public int f41896a;

        /* renamed from: b */
        public Map f41897b;

        /* renamed from: c */
        public List f41898c = new ArrayList();

        public e(int i11, Map map) {
            this.f41896a = i11;
            this.f41897b = map;
        }

        /* renamed from: a */
        public int m50115a(InterfaceC3614a interfaceC3614a, int i11) {
            interfaceC3614a.onResponseCode(this.f41896a, this.f41897b);
            Iterator it = this.f41898c.iterator();
            int i12 = 1;
            while (it.hasNext()) {
                interfaceC3614a.onDataReceiveSize(i12, i11, (C3288a) it.next());
                i12++;
            }
            return i12;
        }

        /* renamed from: b */
        public void m50116b() {
            Iterator it = this.f41898c.iterator();
            while (it.hasNext()) {
                ((C3288a) it.next()).m14937j();
            }
        }
    }

    public C14168e(C14169f c14169f, Cache cache, Cache.Entry entry) {
        this.f41867b = null;
        this.f41868c = null;
        this.f41870e = "other";
        this.f41873h = null;
        this.f41866a = c14169f;
        this.f41873h = c14169f.f41902d;
        this.f41867b = cache;
        this.f41868c = entry;
        this.f41870e = (String) c14169f.f41899a.m406c().get("f-refer");
    }

    /* renamed from: c */
    public final C21434g m50108c(C21434g c21434g) {
        C21434g c21434gM68817g;
        String str = (String) this.f41866a.f41899a.m406c().get("x-host-cname");
        return (TextUtils.isEmpty(str) || (c21434gM68817g = C21434g.m68817g(c21434g.m68830n().replaceFirst(c21434g.m68821d(), str))) == null) ? c21434g : c21434gM68817g;
    }

    @Override // p383l5.InterfaceC18866a
    public void cancel() {
        this.f41872g = true;
        if (this.f41871f != null) {
            this.f41871f.cancel();
        }
    }

    /* renamed from: d */
    public final void m50109d() {
        SessionCenter sessionCenterM50110e = m50110e();
        C21434g c21434gM407d = this.f41866a.f41899a.m407d();
        boolean zM68818a = c21434gM407d.m68818a();
        C0123d c0123d = this.f41866a.f41899a;
        RequestStatistic requestStatistic = c0123d.f257f;
        C18868c c18868cM405b = c0123d.m405b();
        if (this.f41866a.f41899a.f261j != 1 || !AbstractC22916b.m72618q() || this.f41866a.f41899a.f256e != 0 || zM68818a) {
            m50112g(m50113h(null, sessionCenterM50110e, c21434gM407d, zM68818a), c18868cM405b);
            return;
        }
        sessionCenterM50110e.asyncGet(m50108c(c21434gM407d), AbstractC14154d.f41843a, DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS, new c(requestStatistic, System.currentTimeMillis(), c18868cM405b, sessionCenterM50110e, c21434gM407d, zM68818a));
    }

    /* renamed from: e */
    public final SessionCenter m50110e() {
        String strM408e = this.f41866a.f41899a.m408e("APPKEY");
        if (TextUtils.isEmpty(strM408e)) {
            return SessionCenter.getInstance();
        }
        ENV env = ENV.ONLINE;
        String strM408e2 = this.f41866a.f41899a.m408e("ENVIRONMENT");
        if ("pre".equalsIgnoreCase(strM408e2)) {
            env = ENV.PREPARE;
        } else if ("test".equalsIgnoreCase(strM408e2)) {
            env = ENV.TEST;
        }
        if (env != NetworkSdkSetting.CURRENT_ENV) {
            NetworkSdkSetting.CURRENT_ENV = env;
            SessionCenter.switchEnvironment(env);
        }
        C3010c c3010cM14134j = C3010c.m14134j(strM408e, env);
        if (c3010cM14134j == null) {
            c3010cM14134j = new C3010c.a().m14141c(strM408e).m14143e(env).m14142d(this.f41866a.f41899a.m408e("AuthCode")).m14139a();
        }
        return SessionCenter.getInstance(c3010cM14134j);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p383l5.C18868c m50111f(p383l5.C18868c r7) {
        /*
            r6 = this;
            e6.f r0 = r6.f41866a
            a6.d r0 = r0.f41899a
            boolean r0 = r0.m415l()
            if (r0 == 0) goto L3c
            e6.f r0 = r6.f41866a
            a6.d r0 = r0.f41899a
            java.lang.String r0 = r0.m409f()
            java.lang.String r0 = p770y5.AbstractC23142a.m73296b(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L3c
            l5.c$b r1 = r7.m60620s()
            java.util.Map r2 = r7.m60608g()
            java.lang.String r3 = "Cookie"
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r2 = (java.lang.String) r2
            boolean r4 = android.text.TextUtils.isEmpty(r2)
            if (r4 != 0) goto L38
            java.lang.String r4 = "; "
            java.lang.String r0 = p601s5.AbstractC21441n.m68856e(r2, r4, r0)
        L38:
            r1.m60656G(r3, r0)
            goto L3d
        L3c:
            r1 = 0
        L3d:
            anetwork.channel.cache.Cache$Entry r0 = r6.f41868c
            if (r0 == 0) goto L65
            if (r1 != 0) goto L47
            l5.c$b r1 = r7.m60620s()
        L47:
            anetwork.channel.cache.Cache$Entry r0 = r6.f41868c
            java.lang.String r0 = r0.etag
            if (r0 == 0) goto L52
            java.lang.String r2 = "If-None-Match"
            r1.m60656G(r2, r0)
        L52:
            anetwork.channel.cache.Cache$Entry r0 = r6.f41868c
            long r2 = r0.lastModified
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L65
            java.lang.String r0 = "If-Modified-Since"
            java.lang.String r2 = anetwork.channel.cache.AbstractC3071a.m14434c(r2)
            r1.m60656G(r0, r2)
        L65:
            e6.f r0 = r6.f41866a
            a6.d r0 = r0.f41899a
            int r0 = r0.f256e
            if (r0 != 0) goto L82
            java.lang.String r0 = "weex"
            java.lang.String r2 = r6.f41870e
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L82
            if (r1 != 0) goto L7d
            l5.c$b r1 = r7.m60620s()
        L7d:
            r0 = 3000(0xbb8, float:4.204E-42)
            r1.m60667R(r0)
        L82:
            if (r1 != 0) goto L85
            return r7
        L85:
            l5.c r7 = r1.m60658I()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p179e6.C14168e.m50111f(l5.c):l5.c");
    }

    /* renamed from: g */
    public final void m50112g(AbstractC3021h abstractC3021h, C18868c c18868c) {
        if (abstractC3021h == null || this.f41872g) {
            return;
        }
        C18868c c18868cM50111f = m50111f(c18868c);
        RequestStatistic requestStatistic = this.f41866a.f41899a.f257f;
        requestStatistic.reqStart = System.currentTimeMillis();
        this.f41871f = abstractC3021h.request(c18868cM50111f, new d(c18868cM50111f, requestStatistic));
    }

    /* renamed from: h */
    public final AbstractC3021h m50113h(AbstractC3021h abstractC3021h, SessionCenter sessionCenter, C21434g c21434g, boolean z11) {
        C0123d c0123d = this.f41866a.f41899a;
        RequestStatistic requestStatistic = c0123d.f257f;
        if (abstractC3021h == null && c0123d.m414k() && !z11 && !NetworkStatusHelper.m14289n()) {
            abstractC3021h = sessionCenter.get(c21434g, AbstractC14154d.f41844b, 0L);
        }
        if (abstractC3021h == null) {
            ALog.m14360f("anet.NetworkTask", "create HttpSession with local DNS", this.f41866a.f41901c, new Object[0]);
            abstractC3021h = new C3034c(AbstractC3018e.m14179c(), new C14151a(AbstractC21441n.m68856e(c21434g.m68826j(), "://", c21434g.m68821d()), this.f41866a.f41901c, null));
        }
        if (requestStatistic.spdyRequestSend) {
            requestStatistic.degraded = 1;
        }
        ALog.m14360f("anet.NetworkTask", "tryGetHttpSession", this.f41866a.f41901c, "Session", abstractC3021h);
        return abstractC3021h;
    }

    /* renamed from: i */
    public final AbstractC3021h m50114i() {
        AbstractC3021h throwsException;
        SessionCenter sessionCenterM50110e = m50110e();
        C21434g c21434gM407d = this.f41866a.f41899a.m407d();
        boolean zM68818a = c21434gM407d.m68818a();
        C0123d c0123d = this.f41866a.f41899a;
        RequestStatistic requestStatistic = c0123d.f257f;
        if (c0123d.f261j != 1 || !AbstractC22916b.m72618q() || this.f41866a.f41899a.f256e != 0 || zM68818a) {
            return m50113h(null, sessionCenterM50110e, c21434gM407d, zM68818a);
        }
        C21434g c21434gM50108c = m50108c(c21434gM407d);
        try {
            throwsException = sessionCenterM50110e.getThrowsException(c21434gM50108c, AbstractC14154d.f41843a, 0L);
        } catch (NoAvailStrategyException unused) {
            return m50113h(null, sessionCenterM50110e, c21434gM407d, zM68818a);
        } catch (Exception unused2) {
            throwsException = null;
        }
        if (throwsException == null) {
            AbstractC20664b.m66110f(new b(sessionCenterM50110e, c21434gM50108c, requestStatistic, c21434gM407d, zM68818a), AbstractC20664b.c.f60846b);
            return null;
        }
        ALog.m14360f("anet.NetworkTask", "tryGetSession", this.f41866a.f41901c, "Session", throwsException);
        requestStatistic.spdyRequestSend = true;
        return throwsException;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f41872g) {
            return;
        }
        RequestStatistic requestStatistic = this.f41866a.f41899a.f257f;
        requestStatistic.f_refer = this.f41870e;
        if (!NetworkStatusHelper.m14288m()) {
            if (AbstractC22916b.m72614m() && requestStatistic.statusCode != -200) {
                requestStatistic.statusCode = -200;
                AbstractC20664b.m66112h(new a(), 1000L, TimeUnit.MILLISECONDS);
                return;
            }
            if (ALog.m14361g(2)) {
                ALog.m14360f("anet.NetworkTask", "network unavailable", this.f41866a.f41901c, "NetworkStatus", NetworkStatusHelper.m14283h());
            }
            this.f41873h.set(true);
            this.f41866a.m50118b();
            requestStatistic.isDone.set(true);
            requestStatistic.statusCode = -200;
            requestStatistic.msg = AbstractC21430c.m68800b(-200);
            requestStatistic.rspEnd = System.currentTimeMillis();
            this.f41866a.f41900b.onFinish(new DefaultFinishEvent(-200, null, this.f41866a.f41899a.m405b()));
            return;
        }
        if (!AbstractC22916b.m72607f() || !AbstractC3018e.m14185i() || AbstractC21428a.f63445b <= 0 || AbstractC21428a.f63446c || System.currentTimeMillis() - AbstractC21428a.f63445b <= AbstractC22916b.m72602a() || AbstractC22916b.m72620s(this.f41866a.f41899a.m407d()) || AbstractC22916b.m72609h(this.f41866a.f41899a.m405b().m60604c())) {
            if (ALog.m14361g(2)) {
                C14169f c14169f = this.f41866a;
                ALog.m14360f("anet.NetworkTask", "exec request", c14169f.f41901c, "retryTimes", Integer.valueOf(c14169f.f41899a.f256e));
            }
            if (AbstractC22916b.m72610i()) {
                m50109d();
                return;
            }
            try {
                AbstractC3021h abstractC3021hM50114i = m50114i();
                if (abstractC3021hM50114i == null) {
                    return;
                }
                m50112g(abstractC3021hM50114i, this.f41866a.f41899a.m405b());
                return;
            } catch (Exception e11) {
                ALog.m14358d("anet.NetworkTask", "send request failed.", this.f41866a.f41901c, e11, new Object[0]);
                return;
            }
        }
        this.f41873h.set(true);
        this.f41866a.m50118b();
        if (ALog.m14361g(2)) {
            C14169f c14169f2 = this.f41866a;
            ALog.m14360f("anet.NetworkTask", "request forbidden in background", c14169f2.f41901c, "url", c14169f2.f41899a.m407d());
        }
        requestStatistic.isDone.set(true);
        requestStatistic.statusCode = -205;
        requestStatistic.msg = AbstractC21430c.m68800b(-205);
        requestStatistic.rspEnd = System.currentTimeMillis();
        this.f41866a.f41900b.onFinish(new DefaultFinishEvent(-205, null, this.f41866a.f41899a.m405b()));
        ExceptionStatistic exceptionStatistic = new ExceptionStatistic(-205, null, "rt");
        exceptionStatistic.host = this.f41866a.f41899a.m407d().m68821d();
        exceptionStatistic.url = this.f41866a.f41899a.m409f();
        AbstractC0115a.m388b().mo392c(exceptionStatistic);
    }
}
