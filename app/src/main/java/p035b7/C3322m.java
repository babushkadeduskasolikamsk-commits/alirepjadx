package p035b7;

import anet.channel.AbstractC3021h;
import anet.channel.InterfaceC3020g;
import anet.channel.SessionCenter;
import anet.channel.statist.RequestStatistic;
import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.gundam.netengine.Method;
import com.alibaba.aliexpress.gundam.netengine.NameValuePair;
import com.alibaba.aliexpress.gundam.netengine.config.GdmEngineMode;
import com.aliexpress.service.utils.AbstractC8190i;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p033b5.C3288a;
import p035b7.C3317h;
import p178e5.AbstractC14154d;
import p383l5.C18868c;
import p601s5.C21434g;

/* renamed from: b7.m */
/* loaded from: classes3.dex */
public class C3322m extends AbstractC3320k {

    /* renamed from: b */
    public static C3322m f11815b;

    /* renamed from: b7.m$a */
    public class a implements InterfaceC3020g {

        /* renamed from: a */
        public final /* synthetic */ C3316g f11816a;

        /* renamed from: b */
        public final /* synthetic */ CountDownLatch f11817b;

        public a(C3316g c3316g, CountDownLatch countDownLatch) {
            this.f11816a = c3316g;
            this.f11817b = countDownLatch;
        }

        @Override // anet.channel.InterfaceC3020g
        public void onDataReceive(C3288a c3288a, boolean z11) {
            C3316g c3316g = this.f11816a;
            if (c3316g.f11773f == null) {
                c3316g.f11773f = new ByteArrayOutputStream();
            }
            this.f11816a.f11773f.write(c3288a.m14934c(), 0, c3288a.m14935e());
            this.f11816a.f11770c.f11800i++;
        }

        @Override // anet.channel.InterfaceC3020g
        public void onFinish(int i11, String str, RequestStatistic requestStatistic) {
            AbstractC8190i.m30867e("Network.TnetEngine", "onFinish:code:" + i11, new Object[0]);
            C3316g c3316g = this.f11816a;
            c3316g.f11772e = i11;
            c3316g.f11770c.f11801j = requestStatistic.firstDataTime;
            this.f11816a.f11770c.f11803l = requestStatistic.recDataSize;
            this.f11816a.f11770c.f11802k = requestStatistic.sendDataSize;
            this.f11816a.f11774g = str;
            this.f11817b.countDown();
        }

        @Override // anet.channel.InterfaceC3020g
        public void onResponseCode(int i11, Map map) {
            this.f11816a.f11771d = i11;
        }
    }

    /* renamed from: c */
    public static C3322m m15046c() {
        if (f11815b == null) {
            synchronized (C3322m.class) {
                try {
                    if (f11815b == null) {
                        f11815b = new C3322m();
                    }
                } finally {
                }
            }
        }
        return f11815b;
    }

    @Override // p035b7.AbstractC3320k
    /* renamed from: a */
    public C3316g mo14991a(C3314e c3314e) throws InterruptedException {
        AbstractC3021h abstractC3021hM15047d;
        C3310a c3310aM14995a = c3314e.m14995a();
        ArrayList arrayListM15001g = c3314e.m15001g();
        String strM14992a = AbstractC3312c.m14992a(c3314e.m14998d(), c3310aM14995a, arrayListM15001g);
        c3314e.m15004j(strM14992a);
        AbstractC8190i.m30868f("Network.TnetEngine", strM14992a, new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C3316g c3316g = new C3316g(2, c3310aM14995a.f11745g);
        try {
            abstractC3021hM15047d = m15047d(c3310aM14995a.f11739a);
        } catch (Exception e11) {
            c3316g.f11774g = e11.toString();
            abstractC3021hM15047d = null;
        }
        if (abstractC3021hM15047d != null) {
            C3321l c3321l = new C3321l();
            c3316g.f11770c = c3321l;
            c3321l.f11796e = GdmEngineMode.TNetEngine;
            C18868c.b bVar = new C18868c.b();
            if (c3314e.m14998d() == Method.POST) {
                bVar.m60665P("POST");
            } else {
                bVar.m60665P("GET");
            }
            if (arrayListM15001g != null) {
                Iterator it = arrayListM15001g.iterator();
                while (it.hasNext()) {
                    NameValuePair nameValuePair = (NameValuePair) it.next();
                    bVar.m60657H(nameValuePair.getName(), nameValuePair.getValue());
                }
            }
            bVar.m60673X(c3310aM14995a.f11739a);
            c3310aM14995a.f11748j = false;
            if (c3310aM14995a.f11741c && c3310aM14995a.f11745g != null && AbstractC3313d.m14994b().m15763e()) {
                Iterator it2 = AbstractC3313d.m14994b().m15766h().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (c3310aM14995a.f11739a.contains((String) it2.next())) {
                        c3310aM14995a.f11748j = true;
                        break;
                    }
                }
            }
            if (c3314e.m14997c() != null) {
                C3317h c3317hM14997c = c3314e.m14997c();
                for (int i11 = 0; i11 < c3317hM14997c.m15031f(); i11++) {
                    bVar.m60656G(c3317hM14997c.m15029c(i11), c3317hM14997c.m15032g(i11));
                }
            }
            if (c3314e.m15000f() != null) {
                C3317h.a aVar = new C3317h.a();
                c3314e.m15000f().mo15022a(this, c3314e, aVar);
                C3317h c3317hM15036d = aVar.m15036d();
                for (int i12 = 0; i12 < c3317hM15036d.m15031f(); i12++) {
                    bVar.m60656G(c3317hM15036d.m15029c(i12), c3317hM15036d.m15032g(i12));
                }
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            C18868c c18868cM60658I = bVar.m60658I();
            AbstractC8190i.m30867e("Network.TnetEngine", "Headers begin:=====================", new Object[0]);
            AbstractC8190i.m30867e("Network.TnetEngine", c18868cM60658I.m60608g().toString(), new Object[0]);
            AbstractC8190i.m30867e("Network.TnetEngine", "Headers end:=====================", new Object[0]);
            abstractC3021hM15047d.request(c18868cM60658I, new a(c3316g, countDownLatch));
            try {
                countDownLatch.await(5L, TimeUnit.SECONDS);
                if (countDownLatch.getCount() == 1) {
                    c3316g.f11772e = -9999;
                    c3316g.f11771d = -9999;
                }
            } catch (Exception unused) {
            }
            if (c3316g.f11773f != null) {
                try {
                    if (c3314e.m15002h()) {
                        c3316g.f11776i = c3316g.f11773f.toByteArray();
                    } else {
                        c3316g.f11775h = c3316g.f11773f.toString(Constants.ENCODING);
                    }
                } catch (Exception unused2) {
                }
            }
            if (c3316g.m15023a()) {
                AbstractC8190i.m30867e("Network.TnetEngine", c3310aM14995a.f11740b + " response as below: ", new Object[0]);
                C3321l c3321l2 = c3316g.f11770c;
                c3321l2.f11795d = "accs";
                c3321l2.f11796e = GdmEngineMode.TNetEngine;
                c3321l2.f11792a = c3310aM14995a.m14989b("0");
                c3316g.f11770c.f11797f = System.currentTimeMillis() - jCurrentTimeMillis;
            }
        } else {
            AbstractC8190i.m30867e("Network.TnetEngine", "No Session ----------", new Object[0]);
            c3316g.f11772e = -9998;
        }
        return c3316g;
    }

    /* renamed from: d */
    public final AbstractC3021h m15047d(String str) {
        return m15048e(str, AbstractC14154d.f41843a, AbstractC3313d.m14994b().m15759a());
    }

    /* renamed from: e */
    public final AbstractC3021h m15048e(String str, int i11, long j11) {
        return SessionCenter.getInstance().get(C21434g.m68817g(str), i11, j11);
    }
}
