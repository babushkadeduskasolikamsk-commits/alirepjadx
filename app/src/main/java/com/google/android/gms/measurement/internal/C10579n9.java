package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.n9 */
/* loaded from: classes.dex */
public final class C10579n9 implements InterfaceC10600oe {

    /* renamed from: a */
    public final /* synthetic */ C10580na f31966a;

    public C10579n9(C10580na c10580na) {
        Objects.requireNonNull(c10580na);
        this.f31966a = c10580na;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10600oe
    /* renamed from: c */
    public final void mo36836c(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.f31966a.m37310p("auto", "_err", bundle);
        } else {
            this.f31966a.m37324w("auto", "_err", bundle, str);
        }
    }
}
