package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.Wh */
/* loaded from: classes6.dex */
public final class C16038Wh extends AbstractC15905R4 {
    public C16038Wh(C15834O4 c15834o4) {
        super(c15834o4);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC15905R4
    /* renamed from: a */
    public final boolean mo54186a(@NonNull C15954T5 c15954t5, @NonNull C15762L4 c15762l4) {
        Bundle bundle = c15954t5.f46879m;
        this.f46762a.f46626l.m54138a(new C15810N4(bundle != null ? (ResultReceiver) bundle.getParcelable("io.appmetrica.analytics.impl.referrer.common.ReferrerResultReceiver") : null));
        return false;
    }
}
