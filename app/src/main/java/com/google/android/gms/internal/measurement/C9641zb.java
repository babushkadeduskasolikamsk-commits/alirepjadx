package com.google.android.gms.internal.measurement;

import android.support.v4.media.AbstractC0272a;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.zb */
/* loaded from: classes5.dex */
public final class C9641zb extends AbstractC9291ec {
    public C9641zb() {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9291ec
    /* renamed from: a */
    public final void mo34895a() {
        if (!m34896b()) {
            if (m34897c() > 0) {
                AbstractC0272a.m854a(((C9240bc) m34898d(0)).m34788a());
                throw null;
            }
            Iterator it = m34899e().iterator();
            if (it.hasNext()) {
                AbstractC0272a.m854a(((Map.Entry) it.next()).getKey());
                throw null;
            }
        }
        super.mo34895a();
    }
}
