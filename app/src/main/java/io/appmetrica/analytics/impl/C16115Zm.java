package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.Zm */
/* loaded from: classes6.dex */
public final class C16115Zm extends AbstractC16534qg {
    public C16115Zm(C16348j5 c16348j5) {
        super(c16348j5);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16534qg
    /* renamed from: a */
    public final boolean mo53706a(@NonNull C15954T5 c15954t5) {
        String strM55390i = this.f48404a.f47954c.m55390i();
        String str = c15954t5.f46874h;
        this.f48404a.f47954c.m55391j(str).m55441b();
        if (TextUtils.equals(strM55390i, str)) {
            return false;
        }
        this.f48404a.mo53886a(C16347j4.m54978o());
        return false;
    }
}
