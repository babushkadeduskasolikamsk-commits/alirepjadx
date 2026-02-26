package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.K4 */
/* loaded from: classes6.dex */
public abstract class AbstractC15738K4 extends AbstractC16206dd {

    /* renamed from: f */
    public final Object f46380f;

    public AbstractC15738K4(int i11, String str, Object obj, InterfaceC16566rn interfaceC16566rn, AbstractC16120a3 abstractC16120a3) {
        super(i11, str, interfaceC16566rn, abstractC16120a3);
        this.f46380f = obj;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16206dd, io.appmetrica.analytics.impl.InterfaceC16216dn
    /* renamed from: a */
    public final void mo53939a(@NonNull C16191cn c16191cn) {
        if (m54714f()) {
            AbstractC16120a3 abstractC16120a3 = this.f47535d;
            int i11 = this.f47533b;
            C16241en c16241enMo53918a = abstractC16120a3.mo53918a(c16191cn, (C16241en) ((HashMap) c16191cn.f47495a.get(i11)).get(this.f47532a), this);
            if (c16241enMo53918a != null) {
                mo53710a(c16241enMo53918a);
            }
        }
    }

    /* renamed from: a */
    public abstract void mo53710a(@NonNull C16241en c16241en);

    @NonNull
    /* renamed from: g */
    public final Object m53940g() {
        return this.f46380f;
    }
}
