package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.C9386k6;
import com.google.android.gms.internal.measurement.C9588w6;
import d00.AbstractC13910m;
import java.util.ArrayList;
import java.util.List;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.ce */
/* loaded from: classes5.dex */
public final class C10408ce {

    /* renamed from: a */
    public C9588w6 f31540a;

    /* renamed from: b */
    public List f31541b;

    /* renamed from: c */
    public List f31542c;

    /* renamed from: d */
    public long f31543d;

    /* renamed from: e */
    public final /* synthetic */ C10472ge f31544e;

    public /* synthetic */ C10408ce(C10472ge c10472ge, byte[] bArr) {
        Objects.requireNonNull(c10472ge);
        this.f31544e = c10472ge;
    }

    /* renamed from: b */
    public static final long m36849b(C9386k6 c9386k6) {
        return ((c9386k6.m35092H() / 1000) / 60) / 60;
    }

    /* renamed from: a */
    public final boolean m36850a(long j11, C9386k6 c9386k6) {
        AbstractC13910m.m49335l(c9386k6);
        if (this.f31542c == null) {
            this.f31542c = new ArrayList();
        }
        if (this.f31541b == null) {
            this.f31541b = new ArrayList();
        }
        if (!this.f31542c.isEmpty() && m36849b((C9386k6) this.f31542c.get(0)) != m36849b(c9386k6)) {
            return false;
        }
        long jMo35147a = this.f31543d + c9386k6.mo35147a();
        C10472ge c10472ge = this.f31544e;
        if (!c10472ge.m36977B0().m37142H(null, AbstractC10734x4.f32389f1)) {
            c10472ge.m36977B0();
            if (jMo35147a >= C10521k.m37131o()) {
                return false;
            }
        } else if (!this.f31542c.isEmpty()) {
            c10472ge.m36977B0();
            if (jMo35147a >= C10521k.m37131o()) {
                return false;
            }
        }
        this.f31543d = jMo35147a;
        this.f31542c.add(c9386k6);
        this.f31541b.add(Long.valueOf(j11));
        int size = this.f31542c.size();
        c10472ge.m36977B0();
        return size < Math.max(1, ((Integer) AbstractC10734x4.f32402k.m37656b(null)).intValue());
    }
}
