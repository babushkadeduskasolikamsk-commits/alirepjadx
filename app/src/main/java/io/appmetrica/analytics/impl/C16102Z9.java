package io.appmetrica.analytics.impl;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.Z9 */
/* loaded from: classes6.dex */
public final class C16102Z9 extends AbstractC15905R4 {
    public C16102Z9(C15834O4 c15834o4) {
        super(c15834o4);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC15905R4
    /* renamed from: a */
    public final boolean mo54186a(@NonNull C15954T5 c15954t5, @NonNull C15762L4 c15762l4) {
        Bundle bundle = c15954t5.f46879m;
        this.f46762a.m54114a(bundle != null ? (C15888Qa) bundle.getParcelable("io.appmetrica.analytics.impl.IdentifiersData") : null);
        return false;
    }
}
