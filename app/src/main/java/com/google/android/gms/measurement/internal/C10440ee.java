package com.google.android.gms.measurement.internal;

import d00.AbstractC13910m;

/* renamed from: com.google.android.gms.measurement.internal.ee */
/* loaded from: classes5.dex */
public final class C10440ee {

    /* renamed from: a */
    public final C10472ge f31651a;

    /* renamed from: b */
    public int f31652b = 1;

    /* renamed from: c */
    public long f31653c = m36930d();

    public C10440ee(C10472ge c10472ge) {
        this.f31651a = c10472ge;
    }

    /* renamed from: a */
    public final void m36927a() {
        this.f31652b++;
        this.f31653c = m36930d();
    }

    /* renamed from: b */
    public final boolean m36928b() {
        return this.f31651a.mo36891e().currentTimeMillis() >= this.f31653c;
    }

    /* renamed from: c */
    public final /* synthetic */ long m36929c() {
        return this.f31653c;
    }

    /* renamed from: d */
    public final long m36930d() {
        C10472ge c10472ge = this.f31651a;
        AbstractC13910m.m49335l(c10472ge);
        long jLongValue = ((Long) AbstractC10734x4.f32425v.m37656b(null)).longValue();
        long jLongValue2 = ((Long) AbstractC10734x4.f32427w.m37656b(null)).longValue();
        for (int i11 = 1; i11 < this.f31652b; i11++) {
            jLongValue += jLongValue;
            if (jLongValue >= jLongValue2) {
                break;
            }
        }
        return c10472ge.mo36891e().currentTimeMillis() + Math.min(jLongValue, jLongValue2);
    }
}
