package com.alibaba.appmonitor.event;

import android.content.Context;
import android.support.v4.media.AbstractC0272a;
import android.text.TextUtils;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.appmonitor.model.Metric;
import com.alibaba.appmonitor.model.MetricRepo;
import com.alibaba.appmonitor.model.MetricValueSet;
import com.alibaba.appmonitor.model.UTDimensionValueSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p212f9.AbstractC14458c;
import p315j$.util.concurrent.ConcurrentHashMap;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17472v;
import p326j9.C17475y;
import p453o9.C19606a;
import p512q9.AbstractC20402a;
import p773y8.C23156d;

/* renamed from: com.alibaba.appmonitor.event.e */
/* loaded from: classes4.dex */
public class C4262e {

    /* renamed from: g */
    public static C4262e f14481g;

    /* renamed from: c */
    public AtomicInteger f14484c = new AtomicInteger(0);

    /* renamed from: d */
    public AtomicInteger f14485d = new AtomicInteger(0);

    /* renamed from: e */
    public AtomicInteger f14486e = new AtomicInteger(0);

    /* renamed from: f */
    public SimpleDateFormat f14487f = new SimpleDateFormat("yyyy-MM-dd");

    /* renamed from: b */
    public Map f14483b = new ConcurrentHashMap();

    /* renamed from: a */
    public Map f14482a = new ConcurrentHashMap();

    /* renamed from: com.alibaba.appmonitor.event.e$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Map f14488a;

        public a(Map map) {
            this.f14488a = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC20402a.m65310a(this.f14488a);
        }
    }

    /* renamed from: s */
    public static synchronized C4262e m17964s() {
        try {
            if (f14481g == null) {
                f14481g = new C4262e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f14481g;
    }

    /* renamed from: a */
    public void m17965a(int i11, String str, String str2, String str3, String str4, String str5) {
        m17966b(i11, str, str2, str3, str4, str5, null, null, null);
    }

    /* renamed from: b */
    public void m17966b(int i11, String str, String str2, String str3, String str4, String str5, Long l11, String str6, String str7) {
        m17982r(m17980p(i11, l11, str6, str7), str, str2, str3, AbstractC4258a.class);
        if (C23156d.m73331o().m73337F()) {
            AbstractC0272a.m854a(C19606a.m62617a().m62620d(AbstractC4258a.class, Integer.valueOf(i11), str, str2, str3));
            throw null;
        }
        m17971g(EventType.getEventType(i11), this.f14484c);
    }

    /* renamed from: c */
    public void m17967c(int i11, String str, String str2, String str3) {
        m17968d(i11, str, str2, str3, null, null, null);
    }

    /* renamed from: d */
    public void m17968d(int i11, String str, String str2, String str3, Long l11, String str4, String str5) {
        m17982r(m17980p(i11, l11, str4, str5), str, str2, str3, AbstractC4258a.class);
        if (C23156d.m73331o().m73337F()) {
            AbstractC0272a.m854a(C19606a.m62617a().m62620d(AbstractC4258a.class, Integer.valueOf(i11), str, str2, str3));
            throw null;
        }
        m17971g(EventType.getEventType(i11), this.f14484c);
    }

    /* renamed from: e */
    public void m17969e(Integer num, String str, String str2, String str3) {
        String strM17983t = m17983t(str, str2);
        if (strM17983t != null) {
            m17970f(strM17983t, num, str, str2, str3);
        }
    }

    /* renamed from: f */
    public void m17970f(String str, Integer num, String str2, String str3, String str4) {
        Metric metric = MetricRepo.getRepo().getMetric(str2, str3);
        if (metric == null || metric.getMeasureSet() == null) {
            AbstractC17461k.m57052i("log discard!,metric is null,please call AppMonitor.register() once before Transaction.begin(measure)", new Object[0]);
        } else {
            if (metric.getMeasureSet().getMeasure(str4) == null) {
                return;
            }
            synchronized (AbstractC4260c.class) {
                AbstractC0272a.m854a(this.f14482a.get(str));
                AbstractC0272a.m854a(C19606a.m62617a().m62620d(AbstractC4260c.class, num, str2, str3));
                this.f14482a.put(str, null);
            }
            throw null;
        }
    }

    /* renamed from: g */
    public final void m17971g(EventType eventType, AtomicInteger atomicInteger) {
        if (atomicInteger.incrementAndGet() >= eventType.getTriggerCount()) {
            AbstractC17461k.m57049f("EventRepo", eventType.toString(), " event size exceed trigger count.");
            m17985v(eventType.getEventId());
        }
    }

    /* renamed from: h */
    public void m17972h() {
        ArrayList arrayList = new ArrayList(this.f14482a.keySet());
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC0272a.m854a(this.f14482a.get((String) arrayList.get(i11)));
        }
    }

    /* renamed from: i */
    public void m17973i(String str, Integer num, String str2, String str3, DimensionValueSet dimensionValueSet) {
        synchronized (AbstractC4260c.class) {
            AbstractC0272a.m854a(this.f14482a.get(str));
            AbstractC0272a.m854a(C19606a.m62617a().m62620d(AbstractC4260c.class, num, str2, str3));
            this.f14482a.put(str, null);
        }
        throw null;
    }

    /* renamed from: j */
    public void m17974j(int i11, String str, String str2, MeasureValueSet measureValueSet, DimensionValueSet dimensionValueSet) {
        m17975k(i11, str, str2, measureValueSet, dimensionValueSet, null, null, null);
    }

    /* renamed from: k */
    public void m17975k(int i11, String str, String str2, MeasureValueSet measureValueSet, DimensionValueSet dimensionValueSet, Long l11, String str3, String str4) {
        Metric metric = MetricRepo.getRepo().getMetric(str, str2);
        if (metric == null) {
            AbstractC17461k.m57052i("metric is null,stat commit failed,please call AppMonitor.register() once before AppMonitor.STAT.commit()", new Object[0]);
            return;
        }
        if (metric.getDimensionSet() != null) {
            metric.getDimensionSet().setConstantValue(dimensionValueSet);
        }
        if (metric.getMeasureSet() != null) {
            metric.getMeasureSet().setConstantValue(measureValueSet);
        }
        m17982r(m17980p(i11, l11, str3, str4), str, str2, null, AbstractC4263f.class);
        if (C23156d.m73331o().m73337F()) {
            AbstractC0272a.m854a(C19606a.m62617a().m62620d(AbstractC4263f.class, Integer.valueOf(i11), str, str2));
            throw null;
        }
        m17971g(EventType.getEventType(i11), this.f14486e);
    }

    /* renamed from: l */
    public void m17976l(int i11, String str, String str2, String str3, double d11) {
        m17977m(i11, str, str2, str3, d11, null, null, null);
    }

    /* renamed from: m */
    public void m17977m(int i11, String str, String str2, String str3, double d11, Long l11, String str4, String str5) {
        m17982r(m17980p(i11, l11, str4, str5), str, str2, str3, AbstractC4259b.class);
        if (C23156d.m73331o().m73337F()) {
            AbstractC0272a.m854a(C19606a.m62617a().m62620d(AbstractC4259b.class, Integer.valueOf(i11), str, str2, str3));
            throw null;
        }
        m17971g(EventType.getEventType(i11), this.f14485d);
    }

    /* renamed from: n */
    public void m17978n(String str, String str2, String str3) {
        String strM17983t = m17983t(str, str2);
        if (strM17983t != null) {
            m17979o(strM17983t, str3, true);
        }
    }

    /* renamed from: o */
    public void m17979o(String str, String str2, boolean z11) {
        AbstractC0272a.m854a(this.f14482a.get(str));
    }

    /* renamed from: p */
    public final UTDimensionValueSet m17980p(int i11, Long l11, String str, String str2) {
        UTDimensionValueSet uTDimensionValueSet = (UTDimensionValueSet) C19606a.m62617a().m62620d(UTDimensionValueSet.class, new Object[0]);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            Context contextM73373k = C23156d.m73331o().m73373k();
            uTDimensionValueSet.setValue(LogField.ACCESS.toString(), AbstractC14458c.m50903c(contextM73373k));
            uTDimensionValueSet.setValue(LogField.ACCESS_SUBTYPE.toString(), AbstractC14458c.m50904d(contextM73373k));
        } else {
            uTDimensionValueSet.setValue(LogField.ACCESS.toString(), str);
            uTDimensionValueSet.setValue(LogField.ACCESS_SUBTYPE.toString(), str2);
        }
        uTDimensionValueSet.setValue(LogField.USERID.toString(), C23156d.m73331o().m73332A());
        uTDimensionValueSet.setValue(LogField.USERNICK.toString(), C23156d.m73331o().m73333B());
        uTDimensionValueSet.setValue(LogField.EVENTID.toString(), String.valueOf(i11));
        if (l11 == null) {
            l11 = Long.valueOf(System.currentTimeMillis() / 1000);
        }
        uTDimensionValueSet.setValue("commitDay", this.f14487f.format(new Date(l11.longValue() * 1000)));
        return uTDimensionValueSet;
    }

    /* renamed from: q */
    public final AtomicInteger m17981q(int i11) {
        if (65501 == i11) {
            return this.f14484c;
        }
        if (65502 == i11) {
            return this.f14485d;
        }
        if (65503 == i11) {
            return this.f14486e;
        }
        return null;
    }

    /* renamed from: r */
    public final AbstractC4261d m17982r(UTDimensionValueSet uTDimensionValueSet, String str, String str2, String str3, Class cls) {
        Integer eventId;
        MetricValueSet metricValueSet;
        if (!AbstractC17472v.m57099g(str) || !AbstractC17472v.m57099g(str2) || (eventId = uTDimensionValueSet.getEventId()) == null) {
            return null;
        }
        synchronized (this.f14483b) {
            try {
                metricValueSet = (MetricValueSet) this.f14483b.get(uTDimensionValueSet);
                if (metricValueSet == null) {
                    metricValueSet = (MetricValueSet) C19606a.m62617a().m62620d(MetricValueSet.class, new Object[0]);
                    this.f14483b.put(uTDimensionValueSet, metricValueSet);
                    AbstractC17461k.m57049f("EventRepo", "put in Map utDimensionValues", uTDimensionValueSet);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        metricValueSet.getEvent(eventId, str, str2, str3, cls);
        return null;
    }

    /* renamed from: t */
    public final String m17983t(String str, String str2) {
        Metric metric = MetricRepo.getRepo().getMetric(str, str2);
        if (metric != null) {
            return metric.getTransactionId();
        }
        return null;
    }

    /* renamed from: u */
    public Map m17984u(int i11) {
        HashMap map = new HashMap();
        synchronized (this.f14483b) {
            try {
                Iterator it = this.f14483b.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    UTDimensionValueSet uTDimensionValueSet = (UTDimensionValueSet) entry.getKey();
                    MetricValueSet metricValueSet = (MetricValueSet) entry.getValue();
                    if (uTDimensionValueSet.getEventId().intValue() == i11) {
                        if (metricValueSet != null) {
                            map.put(uTDimensionValueSet, metricValueSet.getEvents());
                        } else {
                            AbstractC17461k.m57049f("error", "utDimensionValues", uTDimensionValueSet);
                        }
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m17981q(i11).set(0);
        return map;
    }

    /* renamed from: v */
    public void m17985v(int i11) {
        C17475y.m57107c().m57110f(new a(m17984u(i11)));
    }
}
