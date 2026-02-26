package com.alibaba.appmonitor.model;

import android.support.v4.media.AbstractC0272a;
import com.alibaba.appmonitor.event.AbstractC4261d;
import com.alibaba.appmonitor.event.EventType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p315j$.util.DesugarCollections;
import p453o9.C19606a;
import p453o9.InterfaceC19607b;

/* loaded from: classes4.dex */
public class MetricValueSet implements InterfaceC19607b {
    private Map<Metric, AbstractC4261d> events = DesugarCollections.synchronizedMap(new HashMap());

    @Override // p453o9.InterfaceC19607b
    public void clean() {
        Iterator<AbstractC4261d> it = this.events.values().iterator();
        while (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            C19606a.m62617a().m62619c(null);
        }
        this.events.clear();
    }

    @Override // p453o9.InterfaceC19607b
    public void fill(Object... objArr) {
        if (this.events == null) {
            this.events = DesugarCollections.synchronizedMap(new HashMap());
        }
    }

    public AbstractC4261d getEvent(Integer num, String str, String str2, String str3, Class<? extends AbstractC4261d> cls) {
        Metric metric;
        boolean z11;
        boolean z12 = false;
        if (num.intValue() == EventType.STAT.getEventId()) {
            metric = MetricRepo.getRepo().getMetric(str, str2);
            z11 = false;
        } else {
            metric = (Metric) C19606a.m62617a().m62620d(Metric.class, str, str2, str3);
            z11 = true;
        }
        if (metric != null) {
            if (this.events.containsKey(metric)) {
                AbstractC0272a.m854a(this.events.get(metric));
                z12 = z11;
            } else {
                synchronized (MetricValueSet.class) {
                    AbstractC0272a.m854a(C19606a.m62617a().m62620d(cls, num, str, str2, str3));
                    this.events.put(metric, null);
                }
            }
            if (z12) {
                C19606a.m62617a().m62619c(metric);
                return null;
            }
        }
        return null;
    }

    public List<AbstractC4261d> getEvents() {
        return new ArrayList(this.events.values());
    }
}
