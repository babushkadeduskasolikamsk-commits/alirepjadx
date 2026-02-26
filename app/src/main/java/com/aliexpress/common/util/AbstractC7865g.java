package com.aliexpress.common.util;

import android.os.Handler;
import android.os.Looper;
import com.aliexpress.common.api.pojo.TraceRouteReportResult;
import com.aliexpress.common.p085io.net.akita.net.PingFinishCallback;
import com.aliexpress.common.p085io.net.akita.net.PingRule;
import com.aliexpress.common.p085io.net.akita.net.PingTask;
import com.aliexpress.service.utils.AbstractC8185d;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.accs.common.Constants;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p315j$.util.concurrent.ConcurrentHashMap;
import p426n7.AbstractC19397a;
import p496pp.C20260a;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;

/* renamed from: com.aliexpress.common.util.g */
/* loaded from: classes.dex */
public abstract class AbstractC7865g {

    /* renamed from: a */
    public static final String f24002a = "com.aliexpress.common.util.g";

    /* renamed from: b */
    public static ScheduledThreadPoolExecutor f24003b = new ScheduledThreadPoolExecutor(6);

    /* renamed from: c */
    public static PingFinishCallback f24004c = new c();

    /* renamed from: d */
    public static Map f24005d = new ConcurrentHashMap();

    /* renamed from: com.aliexpress.common.util.g$a */
    /* loaded from: classes4.dex */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f24006a;

        /* renamed from: b */
        public final /* synthetic */ PingRule f24007b;

        public a(String str, PingRule pingRule) {
            this.f24006a = str;
            this.f24007b = pingRule;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC8190i.m30867e(AbstractC7865g.f24002a, "request second time host " + this.f24006a, new Object[0]);
            try {
                new PingTask(this.f24007b.getTimeoutSec(), this.f24007b.getTtlMax(), this.f24006a, this.f24007b.getUri(), this.f24007b.getType(), AbstractC7865g.f24004c).sendNetworkRequest();
            } catch (Error unused) {
            }
        }
    }

    /* renamed from: com.aliexpress.common.util.g$b */
    /* loaded from: classes4.dex */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f24008a;

        /* renamed from: b */
        public final /* synthetic */ PingRule f24009b;

        /* renamed from: c */
        public final /* synthetic */ String f24010c;

        public b(String str, PingRule pingRule, String str2) {
            this.f24008a = str;
            this.f24009b = pingRule;
            this.f24010c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC8190i.m30867e(AbstractC7865g.f24002a, "request second time host " + this.f24008a, new Object[0]);
            try {
                new PingTask(this.f24009b.getTimeoutSec(), this.f24009b.getTtlMax(), this.f24008a, this.f24010c, this.f24009b.getType(), AbstractC7865g.f24004c).sendNetworkRequest();
            } catch (Error unused) {
            }
        }
    }

    /* renamed from: com.aliexpress.common.util.g$c */
    public static class c implements PingFinishCallback {

        /* renamed from: com.aliexpress.common.util.g$c$a */
        /* loaded from: classes4.dex */
        public class a implements AbstractC20524f.a {

            /* renamed from: a */
            public final /* synthetic */ String f24011a;

            public a(String str) {
                this.f24011a = str;
            }

            @Override // p532qu.AbstractC20524f.a
            /* renamed from: a */
            public Object mo552a(AbstractC20524f.b bVar) {
                try {
                    TraceRouteReportResult traceRouteReportResultRequest = new C20260a(this.f24011a).request();
                    AbstractC8190i.m30868f(AbstractC7865g.f24002a, traceRouteReportResultRequest == null ? "result null" : traceRouteReportResultRequest.result, new Object[0]);
                    return null;
                } catch (Exception e11) {
                    AbstractC8190i.m30866d(AbstractC7865g.f24002a, e11, new Object[0]);
                    return null;
                }
            }
        }

        @Override // com.aliexpress.common.p085io.net.akita.net.PingFinishCallback
        public void callback(String str) {
            AbstractC20523e.m65574b().m65568c(new a(str));
        }
    }

    /* renamed from: c */
    public static void m29449c() {
        if (f24005d.isEmpty()) {
            return;
        }
        Iterator it = f24005d.values().iterator();
        while (it.hasNext()) {
            ((ScheduledFuture) it.next()).cancel(true);
        }
        f24005d.clear();
    }

    /* renamed from: d */
    public static void m29450d(String str) {
        m29449c();
        if (AbstractC8194m.m30883d(str)) {
            return;
        }
        try {
            PingRule pingRule = (PingRule) AbstractC19397a.m62158b(str, PingRule.class);
            String str2 = f24002a;
            AbstractC8190i.m30868f(str2, "start new rule " + str, new Object[0]);
            if (AbstractC8185d.m30852a(pingRule.getEnable())) {
                AbstractC8190i.m30863a(str2, "Ping stopped by server", new Object[0]);
                return;
            }
            if (!AbstractC8194m.m30880a(pingRule.getType(), "amdc")) {
                AbstractC8190i.m30867e(str2, "pingRule host " + pingRule.getHosts(), new Object[0]);
                for (String str3 : pingRule.getHosts()) {
                    AbstractC8190i.m30867e(f24002a, "pingRule host " + str3, new Object[0]);
                    f24005d.put(str3, f24003b.scheduleAtFixedRate(new PingTask(pingRule.getTimeoutSec(), pingRule.getTtlMax(), str3, pingRule.getUri(), pingRule.getType(), f24004c), 5L, (long) pingRule.getIntervalSec(), TimeUnit.SECONDS));
                }
                return;
            }
            if (pingRule.getHosts() != null) {
                for (String str4 : pingRule.getHosts()) {
                    if (str4 != null) {
                        boolean zContains = str4.contains("aliexpress.com");
                        boolean zContains2 = str4.contains("alicdn.com");
                        if (zContains || zContains2) {
                        }
                    }
                    AbstractC8190i.m30867e(f24002a, "pingRule host " + str4, new Object[0]);
                    new PingTask(pingRule.getTimeoutSec(), pingRule.getTtlMax(), str4, pingRule.getUri(), pingRule.getType(), f24004c).sendNetworkRequest();
                    if (Looper.myLooper() == null) {
                        Looper.prepare();
                    }
                    new Handler(Looper.getMainLooper()).postDelayed(new a(str4, pingRule), 15000L);
                }
            }
            if (pingRule.getDests() != null) {
                for (Map<String, String> map : pingRule.getDests()) {
                    String str5 = map.get(Constants.KEY_HOST);
                    String str6 = map.get("uri");
                    if (AbstractC8194m.m30886g(str5) && AbstractC8194m.m30886g(str6)) {
                        boolean zContains3 = str5.contains("aliexpress.com");
                        boolean zContains4 = str5.contains("alicdn.com");
                        if (zContains3 || zContains4) {
                            AbstractC8190i.m30867e(f24002a, "pingRule host " + str5, new Object[0]);
                            new PingTask(pingRule.getTimeoutSec(), pingRule.getTtlMax(), str5, str6, pingRule.getType(), f24004c).sendNetworkRequest();
                            if (Looper.myLooper() == null) {
                                Looper.prepare();
                            }
                            new Handler(Looper.getMainLooper()).postDelayed(new b(str5, pingRule, str6), 15000L);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            AbstractC8190i.m30866d(f24002a, th2, new Object[0]);
        }
    }
}
