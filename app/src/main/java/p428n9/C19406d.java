package p428n9;

import com.adjust.sdk.Constants;
import com.alibaba.appmonitor.event.C4262e;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.appmonitor.model.Metric;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import p037b9.C3330a;
import p244g9.C14784b;
import p244g9.InterfaceC14785c;
import p326j9.AbstractC17461k;
import p326j9.C17475y;
import p413m9.RunnableC19058b;
import p773y8.C23156d;
import p808z8.C23353d;

/* renamed from: n9.d */
/* loaded from: classes4.dex */
public class C19406d implements RunnableC19058b.a, InterfaceC14785c, C23353d.a {

    /* renamed from: j */
    public static C19406d f56917j = new C19406d();

    /* renamed from: a */
    public List f56918a = Collections.synchronizedList(new ArrayList());

    /* renamed from: b */
    public List f56919b = Collections.synchronizedList(new ArrayList());

    /* renamed from: c */
    public List f56920c = Collections.synchronizedList(new ArrayList());

    /* renamed from: d */
    public List f56921d = Collections.synchronizedList(new ArrayList());

    /* renamed from: e */
    public long f56922e = -2;

    /* renamed from: f */
    public ScheduledFuture f56923f = null;

    /* renamed from: g */
    public ScheduledFuture f56924g = null;

    /* renamed from: h */
    public Runnable f56925h = new a();

    /* renamed from: i */
    public Runnable f56926i = new b();

    /* renamed from: n9.d$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C19406d.this.m62175A();
        }
    }

    /* renamed from: n9.d$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C19406d.this.m62186s();
        }
    }

    /* renamed from: n9.d$c */
    public static /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f56929a;

        static {
            int[] iArr = new int[EventType.values().length];
            f56929a = iArr;
            try {
                iArr[EventType.ALARM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56929a[EventType.COUNTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56929a[EventType.STAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: n9.d$d */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C19406d.this.m62183p();
            C19406d.this.m62184q();
            C19406d.this.m62185r();
        }

        public /* synthetic */ d(C19406d c19406d, a aVar) {
            this();
        }
    }

    public C19406d() {
        RunnableC19058b.m61141b(this);
        C14784b.m51949b().m51950a(this);
        C23353d.m73898h().m73905k("offline_duration", this);
        C17475y.m57107c().m57110f(new d(this, null));
        m62192z();
    }

    /* renamed from: x */
    public static C19406d m62174x() {
        return f56917j;
    }

    /* renamed from: A */
    public void m62175A() {
        AbstractC17461k.m57047d();
        m62178k(this.f56918a);
        m62178k(this.f56919b);
        m62178k(this.f56920c);
        m62179l(this.f56921d);
    }

    @Override // p808z8.C23353d.a
    /* renamed from: a */
    public void mo49524a(String str, String str2) {
        if ("offline_duration".equalsIgnoreCase(str)) {
            m62192z();
        }
    }

    @Override // p244g9.InterfaceC14785c
    /* renamed from: b */
    public void mo51952b(Thread thread, Throwable th2) {
        AbstractC17461k.m57047d();
        m62175A();
    }

    @Override // p413m9.RunnableC19058b.a
    /* renamed from: d */
    public void mo17902d() {
        AbstractC17461k.m57047d();
        this.f56923f = C17475y.m57107c().m57108d(null, this.f56925h, 0L);
    }

    /* renamed from: i */
    public void m62176i(EventType eventType, AbstractC19405c abstractC19405c) {
        AbstractC17461k.m57047d();
        if (EventType.ALARM == eventType) {
            this.f56918a.add(abstractC19405c);
        } else if (EventType.COUNTER == eventType) {
            this.f56919b.add(abstractC19405c);
        } else if (EventType.STAT == eventType) {
            this.f56920c.add(abstractC19405c);
        }
        if (this.f56918a.size() >= 100 || this.f56919b.size() >= 100 || this.f56920c.size() >= 100) {
            this.f56923f = C17475y.m57107c().m57108d(null, this.f56925h, 0L);
            return;
        }
        ScheduledFuture scheduledFuture = this.f56923f;
        if (scheduledFuture == null || (scheduledFuture != null && scheduledFuture.isDone())) {
            this.f56923f = C17475y.m57107c().m57108d(this.f56923f, this.f56925h, 30000L);
        }
    }

    /* renamed from: j */
    public void m62177j(Metric metric) {
        AbstractC17461k.m57047d();
        if (metric != null) {
            this.f56921d.add(metric);
        }
        if (this.f56921d.size() >= 100) {
            this.f56923f = C17475y.m57107c().m57108d(null, this.f56925h, 0L);
        } else {
            this.f56923f = C17475y.m57107c().m57108d(this.f56923f, this.f56925h, 30000L);
        }
    }

    /* renamed from: k */
    public final void m62178k(List list) {
        ArrayList arrayList;
        if (list != null && list.size() > 0) {
            synchronized (list) {
                arrayList = new ArrayList(list);
                list.clear();
            }
            C23156d.m73331o().m73375l().m15078q(arrayList);
        }
    }

    /* renamed from: l */
    public final void m62179l(List list) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        synchronized (list) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                try {
                    Metric metric = (Metric) list.get(i11);
                    Metric metricM62191y = m62191y(metric.getModule(), metric.getMonitorPoint());
                    if (metricM62191y != null) {
                        metric._id = metricM62191y._id;
                        arrayList.add(metric);
                    } else {
                        arrayList2.add(metric);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            list.clear();
        }
        if (arrayList.size() > 0) {
            C23156d.m73331o().m73375l().m15079r(arrayList);
        }
        if (arrayList2.size() > 0) {
            C23156d.m73331o().m73375l().m15078q(arrayList2);
        }
    }

    /* renamed from: m */
    public final void m62180m(Class cls) {
        m62182o(cls);
        if (C23156d.m73331o().m73375l().m15065d(cls) > 50000) {
            m62181n(cls, 10000);
        }
    }

    /* renamed from: n */
    public final long m62181n(Class cls, int i11) {
        String strM15076o = C23156d.m73331o().m73375l().m15076o(cls);
        C3330a c3330aM73375l = C23156d.m73331o().m73375l();
        return c3330aM73375l.m15068g(cls, " _id in ( select _id from " + strM15076o + "  ORDER BY  _id ASC LIMIT " + i11 + " )", null);
    }

    /* renamed from: o */
    public final int m62182o(Class cls) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -7);
        long timeInMillis = calendar.getTimeInMillis() / 1000;
        return C23156d.m73331o().m73375l().m15068g(cls, "commit_time< " + timeInMillis, null);
    }

    /* renamed from: p */
    public final void m62183p() {
        m62180m(C19403a.class);
    }

    /* renamed from: q */
    public final void m62184q() {
        m62180m(C19404b.class);
    }

    /* renamed from: r */
    public final void m62185r() {
        m62180m(C19407e.class);
    }

    /* renamed from: s */
    public final void m62186s() {
        AbstractC17461k.m57047d();
        char c11 = 0;
        for (EventType eventType : EventType.values()) {
            while (true) {
                List listM62190w = m62190w(eventType, 500);
                Integer numValueOf = Integer.valueOf(listM62190w.size());
                Object[] objArr = new Object[4];
                objArr[c11] = "type";
                int i11 = 1;
                objArr[1] = eventType;
                int i12 = 2;
                objArr[2] = "events.size()";
                int i13 = 3;
                objArr[3] = numValueOf;
                AbstractC17461k.m57049f(null, objArr);
                if (listM62190w.size() == 0) {
                    break;
                }
                int i14 = 0;
                while (i14 < listM62190w.size()) {
                    int i15 = c.f56929a[eventType.ordinal()];
                    if (i15 == i11) {
                        C19403a c19403a = (C19403a) listM62190w.get(i14);
                        if (c19403a.m62169a()) {
                            C4262e.m17964s().m17968d(eventType.getEventId(), c19403a.f56912a, c19403a.f56913b, c19403a.f56908h, Long.valueOf(c19403a.f56914c), c19403a.f56915d, c19403a.f56916e);
                        } else {
                            C4262e.m17964s().m17966b(eventType.getEventId(), c19403a.f56912a, c19403a.f56913b, c19403a.f56908h, c19403a.f56906f, c19403a.f56907g, Long.valueOf(c19403a.f56914c), c19403a.f56915d, c19403a.f56916e);
                        }
                    } else if (i15 == i12) {
                        C19404b c19404b = (C19404b) listM62190w.get(i14);
                        C4262e.m17964s().m17977m(eventType.getEventId(), c19404b.f56912a, c19404b.f56913b, c19404b.f56910f, c19404b.f56911g, Long.valueOf(c19404b.f56914c), c19404b.f56915d, c19404b.f56916e);
                    } else if (i15 == i13) {
                        C19407e c19407e = (C19407e) listM62190w.get(i14);
                        C4262e.m17964s().m17974j(eventType.getEventId(), c19407e.f56912a, c19407e.f56913b, c19407e.m62194c(), c19407e.m62193a());
                    }
                    i14++;
                    i11 = 1;
                    i13 = 3;
                    i12 = 2;
                }
                m62187t(listM62190w);
                c11 = 0;
            }
        }
    }

    /* renamed from: t */
    public final void m62187t(List list) {
        C23156d.m73331o().m73375l().m15069h(list);
    }

    /* renamed from: u */
    public final Class m62188u(EventType eventType) {
        return EventType.ALARM == eventType ? C19403a.class : EventType.COUNTER == eventType ? C19404b.class : EventType.STAT == eventType ? C19407e.class : AbstractC19405c.class;
    }

    /* renamed from: v */
    public final long m62189v() {
        int iM73903i = C23353d.m73898h().m73903i("offline_duration");
        return iM73903i <= 0 ? 21600000 : iM73903i <= 3600 ? Constants.ONE_HOUR : iM73903i * 1000;
    }

    /* renamed from: w */
    public List m62190w(EventType eventType, int i11) {
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - (m62189v() / 1000);
        return C23156d.m73331o().m73375l().m15070i(m62188u(eventType), "commit_time<" + jCurrentTimeMillis, "access,sub_access,module,monitor_point", i11);
    }

    /* renamed from: y */
    public Metric m62191y(String str, String str2) {
        List listM15070i = C23156d.m73331o().m73375l().m15070i(Metric.class, "module=\"" + str + "\" and monitor_point=\"" + str2 + "\"", null, 1);
        if (listM15070i == null || listM15070i.size() <= 0) {
            return null;
        }
        return (Metric) listM15070i.get(0);
    }

    /* renamed from: z */
    public final void m62192z() {
        long jM62189v = m62189v();
        if (this.f56922e != jM62189v) {
            this.f56922e = jM62189v;
            this.f56924g = C17475y.m57107c().m57109e(this.f56924g, this.f56926i, this.f56922e);
        }
    }

    @Override // p413m9.RunnableC19058b.a
    /* renamed from: c */
    public void mo17901c() {
    }
}
