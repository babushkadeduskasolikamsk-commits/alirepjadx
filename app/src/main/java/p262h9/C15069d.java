package p262h9;

import com.alibaba.analytics.core.model.Log;
import com.alibaba.fastjson.JSON;
import com.p125uc.webview.export.cyclone.StatAction;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledFuture;
import p244g9.C14788f;
import p244g9.C14789g;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17474x;
import p326j9.C17475y;
import p413m9.RunnableC19058b;
import p773y8.C23156d;

/* renamed from: h9.d */
/* loaded from: classes4.dex */
public class C15069d implements RunnableC19058b.a {

    /* renamed from: h */
    public static C15069d f44596h = new C15069d();

    /* renamed from: i */
    public static C14789g f44597i = new C14789g();

    /* renamed from: j */
    public static int f44598j = 0;

    /* renamed from: k */
    public static final Object f44599k = new Object();

    /* renamed from: b */
    public List f44601b = new CopyOnWriteArrayList();

    /* renamed from: c */
    public List f44602c = Collections.synchronizedList(new ArrayList());

    /* renamed from: d */
    public ScheduledFuture f44603d = null;

    /* renamed from: e */
    public ScheduledFuture f44604e = null;

    /* renamed from: f */
    public ScheduledFuture f44605f = null;

    /* renamed from: g */
    public Runnable f44606g = new a();

    /* renamed from: a */
    public InterfaceC15067b f44600a = new C15068c(C23156d.m73331o().m73373k());

    /* renamed from: h9.d$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C15069d.this.m52646q();
        }
    }

    /* renamed from: h9.d$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int iM52638h;
            AbstractC17461k.m57047d();
            int iM52639i = C15069d.this.m52639i();
            if (iM52639i > 0) {
                C15069d.f44597i.onEvent(C14788f.m51964a(C14788f.f43719i, "time_ex", Double.valueOf(iM52639i)));
            }
            int iCount = C15069d.this.f44600a.count();
            if (iCount <= 9000 || (iM52638h = C15069d.this.m52638h(iCount)) <= 0) {
                return;
            }
            C15069d.f44597i.onEvent(C14788f.m51964a(C14788f.f43719i, "count_ex", Double.valueOf(iM52638h)));
        }
    }

    /* renamed from: h9.d$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC17461k.m57049f("LogStoreMgr", "CleanLogTask");
            int iCount = C15069d.this.f44600a.count();
            if (iCount > 9000) {
                C15069d.this.m52638h(iCount);
            }
        }
    }

    /* renamed from: h9.d$d */
    public class d implements Runnable {

        /* renamed from: a */
        public int f44610a = 0;

        public d() {
        }

        /* renamed from: a */
        public d m52649a(int i11) {
            this.f44610a = i11;
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int iCount = C15069d.this.f44600a.count();
                double dMo52629d = C15069d.this.f44600a.mo52629d();
                double dM57104b = AbstractC17474x.m57104b();
                HashMap map = new HashMap();
                map.put(StatAction.KEY_MIN, Integer.valueOf(this.f44610a));
                map.put("dbLeft", Integer.valueOf(iCount));
                map.put("dbFileSize", Double.valueOf(dMo52629d));
                map.put("freeSize", Double.valueOf(dM57104b));
                C15069d.f44597i.onEvent(C14788f.m51964a(C14788f.f43722l, JSON.toJSONString(map), Double.valueOf(1.0d)));
            } catch (Throwable unused) {
            }
        }
    }

    public C15069d() {
        C17475y.m57107c().m57110f(new b());
        RunnableC19058b.m61141b(this);
    }

    /* renamed from: o */
    public static C15069d m52635o() {
        return f44596h;
    }

    @Override // p413m9.RunnableC19058b.a
    /* renamed from: d */
    public void mo17902d() {
        this.f44603d = C17475y.m57107c().m57108d(null, this.f44606g, 0L);
        this.f44604e = C17475y.m57107c().m57108d(this.f44604e, new d().m52649a(1), 60000L);
        this.f44605f = C17475y.m57107c().m57108d(this.f44605f, new d().m52649a(30), 1800000L);
    }

    /* renamed from: f */
    public void m52636f(Log log) {
        if (AbstractC17461k.m57057n()) {
            AbstractC17461k.m57056m("LogStoreMgr", "Log", log.getContent());
        }
        this.f44601b.add(log);
        if (this.f44601b.size() >= 45 || C23156d.m73331o().m73342L()) {
            this.f44603d = C17475y.m57107c().m57108d(null, this.f44606g, 0L);
        } else {
            ScheduledFuture scheduledFuture = this.f44603d;
            if (scheduledFuture == null || scheduledFuture.isDone()) {
                this.f44603d = C17475y.m57107c().m57108d(this.f44603d, this.f44606g, 5000L);
            }
        }
        synchronized (f44599k) {
            try {
                int i11 = f44598j + 1;
                f44598j = i11;
                if (i11 > 5000) {
                    f44598j = 0;
                    C17475y.m57107c().m57110f(new c());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public void m52637g(Log log) {
        m52636f(log);
        m52646q();
    }

    /* renamed from: h */
    public final int m52638h(int i11) {
        AbstractC17461k.m57049f("LogStoreMgr", "clearOldLogByCount", Integer.valueOf(i11 > 9000 ? this.f44600a.mo52631f(i11 - 8000) : 0));
        return i11;
    }

    /* renamed from: i */
    public final int m52639i() {
        AbstractC17461k.m57047d();
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -3);
        return this.f44600a.mo52626a("time", String.valueOf(calendar.getTimeInMillis()));
    }

    /* renamed from: j */
    public long m52640j() {
        AbstractC17461k.m57049f("LogStoreMgr", "[count] memory count:", Integer.valueOf(this.f44601b.size()), " db count:", Integer.valueOf(this.f44600a.count()));
        return this.f44600a.count() + this.f44601b.size();
    }

    /* renamed from: k */
    public long m52641k() {
        return this.f44600a.count();
    }

    /* renamed from: l */
    public int m52642l(List list) {
        return this.f44600a.mo52628c(list);
    }

    /* renamed from: m */
    public final void m52643m(int i11, int i12) {
        for (int i13 = 0; i13 < this.f44602c.size(); i13++) {
            InterfaceC15066a interfaceC15066a = (InterfaceC15066a) this.f44602c.get(i13);
            if (interfaceC15066a != null) {
                if (i11 == 1) {
                    interfaceC15066a.mo17916b(i12, m52641k());
                } else if (i11 == 2) {
                    interfaceC15066a.mo17915a(i12, m52641k());
                }
            }
        }
    }

    /* renamed from: n */
    public List m52644n(int i11) {
        return this.f44600a.get(i11);
    }

    /* renamed from: p */
    public void m52645p(InterfaceC15066a interfaceC15066a) {
        this.f44602c.add(interfaceC15066a);
    }

    /* renamed from: q */
    public synchronized void m52646q() {
        ArrayList arrayList;
        try {
            synchronized (this.f44601b) {
                try {
                    if (this.f44601b.size() > 0) {
                        arrayList = new ArrayList(this.f44601b);
                        this.f44601b.clear();
                    } else {
                        arrayList = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (arrayList != null && arrayList.size() > 0) {
                this.f44600a.mo52630e(arrayList);
                m52643m(1, arrayList.size());
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: r */
    public void m52647r(InterfaceC15066a interfaceC15066a) {
        this.f44602c.remove(interfaceC15066a);
    }

    /* renamed from: s */
    public void m52648s(List list) {
        this.f44600a.mo52627b(list);
    }

    @Override // p413m9.RunnableC19058b.a
    /* renamed from: c */
    public void mo17901c() {
    }
}
