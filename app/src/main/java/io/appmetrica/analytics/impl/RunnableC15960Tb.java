package io.appmetrica.analytics.impl;

import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: io.appmetrica.analytics.impl.Tb */
/* loaded from: classes6.dex */
public final class RunnableC15960Tb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C16020W f46888a;

    /* renamed from: b */
    public final /* synthetic */ C15984Ub f46889b;

    public RunnableC15960Tb(C15984Ub c15984Ub, C16020W c16020w) {
        this.f46889b = c15984Ub;
        this.f46888a = c16020w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f46889b.f46929e.mo53807a(this.f46888a);
        C16529qb c16529qb = this.f46889b.f46926b;
        List list = this.f46888a.f46990a.f48878f;
        Pattern pattern = C16529qb.f48391a;
        c16529qb.getClass();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (pattern.matcher(((StackTraceElement) it.next()).getClassName()).find()) {
                this.f46889b.f46927c.mo54147a().mo53807a(this.f46888a);
                break;
            }
        }
        C16529qb c16529qb2 = this.f46889b.f46926b;
        List list2 = this.f46888a.f46990a.f48878f;
        Pattern pattern2 = C16529qb.f48392b;
        c16529qb2.getClass();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            if (pattern2.matcher(((StackTraceElement) it2.next()).getClassName()).find()) {
                this.f46889b.f46928d.mo54147a().mo53807a(this.f46888a);
                return;
            }
        }
    }
}
