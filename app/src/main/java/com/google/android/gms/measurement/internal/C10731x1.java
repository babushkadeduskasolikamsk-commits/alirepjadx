package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.collection.C1377a;
import d00.AbstractC13910m;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.measurement.internal.x1 */
/* loaded from: classes.dex */
public final class C10731x1 extends AbstractC10764z3 {

    /* renamed from: b */
    public final Map f32315b;

    /* renamed from: c */
    public final Map f32316c;

    /* renamed from: d */
    public long f32317d;

    public C10731x1(C10433e7 c10433e7) {
        super(c10433e7);
        this.f32316c = new C1377a();
        this.f32315b = new C1377a();
    }

    /* renamed from: i */
    public final void m37680i(String str, long j11) {
        if (str == null || str.length() == 0) {
            this.f31753a.mo36887a().m37580o().m37556a("Ad unit id must be a non-empty string");
        } else {
            this.f31753a.mo36888b().m36705t(new RunnableC10361a(this, str, j11));
        }
    }

    /* renamed from: j */
    public final void m37681j(String str, long j11) {
        if (str == null || str.length() == 0) {
            this.f31753a.mo36887a().m37580o().m37556a("Ad unit id must be a non-empty string");
        } else {
            this.f31753a.mo36888b().m36705t(new RunnableC10729x(this, str, j11));
        }
    }

    /* renamed from: k */
    public final void m37682k(long j11) {
        C10724wa c10724waM36917q = this.f31753a.m36880I().m36917q(false);
        Map map = this.f32315b;
        for (String str : map.keySet()) {
            m37687p(str, j11 - ((Long) map.get(str)).longValue(), c10724waM36917q);
        }
        if (!map.isEmpty()) {
            m37686o(j11 - this.f32317d, c10724waM36917q);
        }
        m37685n(j11);
    }

    /* renamed from: l */
    public final /* synthetic */ void m37683l(String str, long j11) {
        mo36698h();
        AbstractC13910m.m49329f(str);
        Map map = this.f32316c;
        if (map.isEmpty()) {
            this.f32317d = j11;
        }
        Integer num = (Integer) map.get(str);
        if (num != null) {
            map.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (map.size() >= 100) {
            this.f31753a.mo36887a().m37583r().m37556a("Too many ads visible");
        } else {
            map.put(str, 1);
            this.f32315b.put(str, Long.valueOf(j11));
        }
    }

    /* renamed from: m */
    public final /* synthetic */ void m37684m(String str, long j11) {
        mo36698h();
        AbstractC13910m.m49329f(str);
        Map map = this.f32316c;
        Integer num = (Integer) map.get(str);
        if (num == null) {
            this.f31753a.mo36887a().m37580o().m37557b("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        C10724wa c10724waM36917q = this.f31753a.m36880I().m36917q(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            map.put(str, Integer.valueOf(iIntValue));
            return;
        }
        map.remove(str);
        Map map2 = this.f32315b;
        Long l11 = (Long) map2.get(str);
        if (l11 == null) {
            this.f31753a.mo36887a().m37580o().m37556a("First ad unit exposure time was never set");
        } else {
            long jLongValue = j11 - l11.longValue();
            map2.remove(str);
            m37687p(str, jLongValue, c10724waM36917q);
        }
        if (map.isEmpty()) {
            long j12 = this.f32317d;
            if (j12 == 0) {
                this.f31753a.mo36887a().m37580o().m37556a("First ad exposure time was never set");
            } else {
                m37686o(j11 - j12, c10724waM36917q);
                this.f32317d = 0L;
            }
        }
    }

    /* renamed from: o */
    public final void m37686o(long j11, C10724wa c10724wa) {
        if (c10724wa == null) {
            this.f31753a.mo36887a().m37588w().m37556a("Not logging ad exposure. No active activity");
            return;
        }
        if (j11 < 1000) {
            this.f31753a.mo36887a().m37588w().m37557b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j11));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j11);
        C10616pe.m37401k0(c10724wa, bundle, true);
        this.f31753a.m36873B().m37318t("am", "_xa", bundle);
    }

    /* renamed from: p */
    public final void m37687p(String str, long j11, C10724wa c10724wa) {
        if (c10724wa == null) {
            this.f31753a.mo36887a().m37588w().m37556a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j11 < 1000) {
            this.f31753a.mo36887a().m37588w().m37557b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j11));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j11);
        C10616pe.m37401k0(c10724wa, bundle, true);
        this.f31753a.m36873B().m37318t("am", "_xu", bundle);
    }

    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void m37685n(long j11) {
        Map map = this.f32315b;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            map.put((String) it.next(), Long.valueOf(j11));
        }
        if (map.isEmpty()) {
            return;
        }
        this.f32317d = j11;
    }
}
