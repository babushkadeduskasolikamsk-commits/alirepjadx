package c50;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.firebase.C12096f;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.config.C12159a;
import com.google.firebase.perf.p116v1.ApplicationProcessState;
import com.google.firebase.perf.p116v1.C12228a;
import com.google.firebase.perf.p116v1.C12230c;
import com.google.firebase.perf.p116v1.C12233f;
import com.google.firebase.perf.p116v1.C12234g;
import com.google.firebase.perf.p116v1.C12236i;
import com.google.firebase.perf.p116v1.NetworkRequestMetric;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.C12204g;
import com.google.firebase.perf.util.Constants$CounterNames;
import d50.InterfaceC13969a;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import k40.InterfaceC17676b;
import l40.InterfaceC18858g;
import p315j$.util.concurrent.ConcurrentHashMap;
import r40.AbstractC20657a;
import s40.C21424a;
import w40.AbstractC22674b;
import w40.C22673a;
import y40.AbstractC23141e;

/* renamed from: c50.k */
/* loaded from: classes.dex */
public class C3613k implements C21424a.b {

    /* renamed from: r */
    public static final C22673a f12410r = C22673a.m72213e();

    /* renamed from: s */
    public static final C3613k f12411s = new C3613k();

    /* renamed from: a */
    public final Map f12412a;

    /* renamed from: d */
    public C12096f f12415d;

    /* renamed from: e */
    public FirebasePerformance f12416e;

    /* renamed from: f */
    public InterfaceC18858g f12417f;

    /* renamed from: g */
    public InterfaceC17676b f12418g;

    /* renamed from: h */
    public C3604b f12419h;

    /* renamed from: j */
    public Context f12421j;

    /* renamed from: k */
    public C12159a f12422k;

    /* renamed from: l */
    public C3606d f12423l;

    /* renamed from: m */
    public C21424a f12424m;

    /* renamed from: n */
    public C12230c.b f12425n;

    /* renamed from: o */
    public String f12426o;

    /* renamed from: p */
    public String f12427p;

    /* renamed from: b */
    public final ConcurrentLinkedQueue f12413b = new ConcurrentLinkedQueue();

    /* renamed from: c */
    public final AtomicBoolean f12414c = new AtomicBoolean(false);

    /* renamed from: q */
    public boolean f12428q = false;

    /* renamed from: i */
    public ExecutorService f12420i = new ThreadPoolExecutor(0, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public C3613k() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f12412a = concurrentHashMap;
        concurrentHashMap.put("KEY_AVAILABLE_TRACES_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", 50);
    }

    /* renamed from: b */
    public static /* synthetic */ void m15719b(C3613k c3613k, C3605c c3605c) {
        c3613k.getClass();
        c3613k.m15730A(c3605c.f12377a, c3605c.f12378b);
    }

    /* renamed from: c */
    public static /* synthetic */ void m15720c(C3613k c3613k, C12236i c12236i, ApplicationProcessState applicationProcessState) {
        c3613k.getClass();
        c3613k.m15730A(C12234g.m44058Y().m44074F(c12236i), applicationProcessState);
    }

    /* renamed from: d */
    public static /* synthetic */ void m15721d(C3613k c3613k, NetworkRequestMetric networkRequestMetric, ApplicationProcessState applicationProcessState) {
        c3613k.getClass();
        c3613k.m15730A(C12234g.m44058Y().m44073E(networkRequestMetric), applicationProcessState);
    }

    /* renamed from: f */
    public static /* synthetic */ void m15723f(C3613k c3613k, C12233f c12233f, ApplicationProcessState applicationProcessState) {
        c3613k.getClass();
        c3613k.m15730A(C12234g.m44058Y().m44072D(c12233f), applicationProcessState);
    }

    /* renamed from: k */
    public static C3613k m15724k() {
        return f12411s;
    }

    /* renamed from: l */
    public static String m15725l(C12233f c12233f) {
        return String.format(Locale.ENGLISH, "gauges (hasMetadata: %b, cpuGaugeCount: %d, memoryGaugeCount: %d)", Boolean.valueOf(c12233f.m44045e0()), Integer.valueOf(c12233f.m44043b0()), Integer.valueOf(c12233f.m44042a0()));
    }

    /* renamed from: m */
    public static String m15726m(NetworkRequestMetric networkRequestMetric) {
        return String.format(Locale.ENGLISH, "network request trace: %s (responseCode: %s, responseTime: %sms)", networkRequestMetric.m43934t0(), networkRequestMetric.m43938w0() ? String.valueOf(networkRequestMetric.m43926l0()) : "UNKNOWN", new DecimalFormat("#.####").format((networkRequestMetric.m43908A0() ? networkRequestMetric.m43932r0() : 0L) / 1000.0d));
    }

    /* renamed from: n */
    public static String m15727n(C12236i c12236i) {
        return String.format(Locale.ENGLISH, "trace metric: %s (duration: %sms)", c12236i.m44114p0(), new DecimalFormat("#.####").format(c12236i.m44112m0() / 1000.0d));
    }

    /* renamed from: o */
    public static String m15728o(InterfaceC13969a interfaceC13969a) {
        return interfaceC13969a.mo44068h() ? m15727n(interfaceC13969a.mo44069j()) : interfaceC13969a.mo44066d() ? m15726m(interfaceC13969a.mo44067e()) : interfaceC13969a.mo44064c() ? m15725l(interfaceC13969a.mo44070l()) : "log";
    }

    /* renamed from: p */
    public static String m15729p(Context context) {
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return str == null ? "" : str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    /* renamed from: A */
    public final void m15730A(C12234g.b bVar, ApplicationProcessState applicationProcessState) {
        if (!m15741u()) {
            if (m15739s(bVar)) {
                f12410r.m72215b("Transport is not initialized yet, %s will be queued for to be dispatched later", m15728o(bVar));
                this.f12413b.add(new C3605c(bVar, applicationProcessState));
                return;
            }
            return;
        }
        C12234g c12234gM15745y = m15745y(bVar, applicationProcessState);
        if (m15740t(c12234gM15745y)) {
            m15733g(c12234gM15745y);
            SessionManager.getInstance().stopGaugeCollectionIfSessionRunningTooLong();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m15731B() {
        /*
            r6 = this;
            com.google.firebase.perf.config.a r0 = r6.f12422k
            boolean r0 = r0.m43700K()
            if (r0 == 0) goto L72
            com.google.firebase.perf.v1.c$b r0 = r6.f12425n
            boolean r0 = r0.m44001C()
            if (r0 == 0) goto L15
            boolean r0 = r6.f12428q
            if (r0 != 0) goto L15
            goto L72
        L15:
            r0 = 0
            r1 = 1
            l40.g r2 = r6.f12417f     // Catch: java.util.concurrent.TimeoutException -> L29 java.lang.InterruptedException -> L2b java.util.concurrent.ExecutionException -> L2d
            com.google.android.gms.tasks.Task r2 = r2.getId()     // Catch: java.util.concurrent.TimeoutException -> L29 java.lang.InterruptedException -> L2b java.util.concurrent.ExecutionException -> L2d
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.util.concurrent.TimeoutException -> L29 java.lang.InterruptedException -> L2b java.util.concurrent.ExecutionException -> L2d
            r4 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r2 = i10.AbstractC15274l.m53183b(r2, r4, r3)     // Catch: java.util.concurrent.TimeoutException -> L29 java.lang.InterruptedException -> L2b java.util.concurrent.ExecutionException -> L2d
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.util.concurrent.TimeoutException -> L29 java.lang.InterruptedException -> L2b java.util.concurrent.ExecutionException -> L2d
            goto L5f
        L29:
            r2 = move-exception
            goto L2f
        L2b:
            r2 = move-exception
            goto L3f
        L2d:
            r2 = move-exception
            goto L4f
        L2f:
            w40.a r3 = c50.C3613k.f12410r
            java.lang.String r2 = r2.getMessage()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r2
            java.lang.String r0 = "Task to retrieve Installation Id is timed out: %s"
            r3.m72217d(r0, r1)
            goto L5e
        L3f:
            w40.a r3 = c50.C3613k.f12410r
            java.lang.String r2 = r2.getMessage()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r2
            java.lang.String r0 = "Task to retrieve Installation Id is interrupted: %s"
            r3.m72217d(r0, r1)
            goto L5e
        L4f:
            w40.a r3 = c50.C3613k.f12410r
            java.lang.String r2 = r2.getMessage()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r2
            java.lang.String r0 = "Unable to retrieve Installation Id: %s"
            r3.m72217d(r0, r1)
        L5e:
            r2 = 0
        L5f:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L6b
            com.google.firebase.perf.v1.c$b r0 = r6.f12425n
            r0.m44004F(r2)
            goto L72
        L6b:
            w40.a r0 = c50.C3613k.f12410r
            java.lang.String r1 = "Firebase Installation Id is empty, contact Firebase Support for debugging."
            r0.m72222j(r1)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c50.C3613k.m15731B():void");
    }

    /* renamed from: C */
    public final void m15732C() {
        if (this.f12416e == null && m15741u()) {
            this.f12416e = FirebasePerformance.m43676c();
        }
    }

    /* renamed from: g */
    public final void m15733g(C12234g c12234g) {
        if (c12234g.mo44068h()) {
            f12410r.m72219g("Logging %s. In a minute, visit the Firebase console to view your data: %s", m15728o(c12234g), m15735i(c12234g.mo44069j()));
        } else {
            f12410r.m72219g("Logging %s", m15728o(c12234g));
        }
        this.f12419h.m15700b(c12234g);
    }

    /* renamed from: h */
    public final void m15734h() {
        this.f12424m.m68777k(new WeakReference(f12411s));
        C12230c.b bVarM43989f0 = C12230c.m43989f0();
        this.f12425n = bVarM43989f0;
        bVarM43989f0.m44006H(this.f12415d.m43500p().m43628c()).m44003E(C12228a.m43965Y().m43971C(this.f12426o).m43972D(AbstractC20657a.f60820b).m43973E(m15729p(this.f12421j)));
        this.f12414c.set(true);
        while (!this.f12413b.isEmpty()) {
            final C3605c c3605c = (C3605c) this.f12413b.poll();
            if (c3605c != null) {
                this.f12420i.execute(new Runnable() { // from class: c50.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3613k.m15719b(this.f12408a, c3605c);
                    }
                });
            }
        }
    }

    /* renamed from: i */
    public final String m15735i(C12236i c12236i) {
        String strM44114p0 = c12236i.m44114p0();
        return strM44114p0.startsWith("_st_") ? AbstractC22674b.m72226c(this.f12427p, this.f12426o, strM44114p0) : AbstractC22674b.m72224a(this.f12427p, this.f12426o, strM44114p0);
    }

    /* renamed from: j */
    public final Map m15736j() {
        m15732C();
        FirebasePerformance firebasePerformance = this.f12416e;
        return firebasePerformance != null ? firebasePerformance.m43678b() : Collections.EMPTY_MAP;
    }

    @Override // s40.C21424a.b
    public void onUpdateAppState(ApplicationProcessState applicationProcessState) {
        this.f12428q = applicationProcessState == ApplicationProcessState.FOREGROUND;
        if (m15741u()) {
            this.f12420i.execute(new Runnable() { // from class: c50.e
                @Override // java.lang.Runnable
                public final void run() {
                    C3613k c3613k = this.f12397a;
                    c3613k.f12423l.m15702a(c3613k.f12428q);
                }
            });
        }
    }

    /* renamed from: q */
    public final void m15737q(C12234g c12234g) {
        if (c12234g.mo44068h()) {
            this.f12424m.m68771d(Constants$CounterNames.TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        } else if (c12234g.mo44066d()) {
            this.f12424m.m68771d(Constants$CounterNames.NETWORK_TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        }
    }

    /* renamed from: r */
    public void m15738r(C12096f c12096f, InterfaceC18858g interfaceC18858g, InterfaceC17676b interfaceC17676b) {
        this.f12415d = c12096f;
        this.f12427p = c12096f.m43500p().m43630e();
        this.f12417f = interfaceC18858g;
        this.f12418g = interfaceC17676b;
        this.f12420i.execute(new Runnable() { // from class: c50.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f12407a.m15746z();
            }
        });
    }

    /* renamed from: s */
    public final boolean m15739s(InterfaceC13969a interfaceC13969a) {
        Integer num = (Integer) this.f12412a.get("KEY_AVAILABLE_TRACES_FOR_CACHING");
        int iIntValue = num.intValue();
        Integer num2 = (Integer) this.f12412a.get("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING");
        int iIntValue2 = num2.intValue();
        Integer num3 = (Integer) this.f12412a.get("KEY_AVAILABLE_GAUGES_FOR_CACHING");
        int iIntValue3 = num3.intValue();
        if (interfaceC13969a.mo44068h() && iIntValue > 0) {
            this.f12412a.put("KEY_AVAILABLE_TRACES_FOR_CACHING", Integer.valueOf(iIntValue - 1));
            return true;
        }
        if (interfaceC13969a.mo44066d() && iIntValue2 > 0) {
            this.f12412a.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", Integer.valueOf(iIntValue2 - 1));
            return true;
        }
        if (!interfaceC13969a.mo44064c() || iIntValue3 <= 0) {
            f12410r.m72215b("%s is not allowed to cache. Cache exhausted the limit (availableTracesForCaching: %d, availableNetworkRequestsForCaching: %d, availableGaugesForCaching: %d).", m15728o(interfaceC13969a), num, num2, num3);
            return false;
        }
        this.f12412a.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", Integer.valueOf(iIntValue3 - 1));
        return true;
    }

    /* renamed from: t */
    public final boolean m15740t(C12234g c12234g) {
        if (!this.f12422k.m43700K()) {
            f12410r.m72219g("Performance collection is not enabled, dropping %s", m15728o(c12234g));
            return false;
        }
        if (!c12234g.m44059W().m43993b0()) {
            f12410r.m72223k("App Instance ID is null or empty, dropping %s", m15728o(c12234g));
            return false;
        }
        if (!AbstractC23141e.m73291b(c12234g, this.f12421j)) {
            f12410r.m72223k("Unable to process the PerfMetric (%s) due to missing or invalid values. See earlier log statements for additional information on the specific missing/invalid values.", m15728o(c12234g));
            return false;
        }
        if (!this.f12423l.m15708h(c12234g)) {
            m15737q(c12234g);
            f12410r.m72219g("Event dropped due to device sampling - %s", m15728o(c12234g));
            return false;
        }
        if (!this.f12423l.m15707g(c12234g)) {
            return true;
        }
        m15737q(c12234g);
        f12410r.m72219g("Rate limited (per device) - %s", m15728o(c12234g));
        return false;
    }

    /* renamed from: u */
    public boolean m15741u() {
        return this.f12414c.get();
    }

    /* renamed from: v */
    public void m15742v(final C12233f c12233f, final ApplicationProcessState applicationProcessState) {
        this.f12420i.execute(new Runnable() { // from class: c50.f
            @Override // java.lang.Runnable
            public final void run() {
                C3613k.m15723f(this.f12398a, c12233f, applicationProcessState);
            }
        });
    }

    /* renamed from: w */
    public void m15743w(final NetworkRequestMetric networkRequestMetric, final ApplicationProcessState applicationProcessState) {
        this.f12420i.execute(new Runnable() { // from class: c50.h
            @Override // java.lang.Runnable
            public final void run() {
                C3613k.m15721d(this.f12404a, networkRequestMetric, applicationProcessState);
            }
        });
    }

    /* renamed from: x */
    public void m15744x(final C12236i c12236i, final ApplicationProcessState applicationProcessState) {
        this.f12420i.execute(new Runnable() { // from class: c50.g
            @Override // java.lang.Runnable
            public final void run() {
                C3613k.m15720c(this.f12401a, c12236i, applicationProcessState);
            }
        });
    }

    /* renamed from: y */
    public final C12234g m15745y(C12234g.b bVar, ApplicationProcessState applicationProcessState) {
        m15731B();
        C12230c.b bVarM44005G = this.f12425n.m44005G(applicationProcessState);
        if (bVar.mo44068h() || bVar.mo44066d()) {
            bVarM44005G = ((C12230c.b) bVarM44005G.clone()).m44002D(m15736j());
        }
        return (C12234g) bVar.m44071C(bVarM44005G).m45068r();
    }

    /* renamed from: z */
    public final void m15746z() {
        Context contextM43498l = this.f12415d.m43498l();
        this.f12421j = contextM43498l;
        this.f12426o = contextM43498l.getPackageName();
        this.f12422k = C12159a.m43689g();
        this.f12423l = new C3606d(this.f12421j, new C12204g(100L, 1L, TimeUnit.MINUTES), 500L);
        this.f12424m = C21424a.m68767b();
        this.f12419h = new C3604b(this.f12418g, this.f12422k.m43706a());
        m15734h();
    }
}
