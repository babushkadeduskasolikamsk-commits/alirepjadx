package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.si */
/* loaded from: classes6.dex */
public final class C16586si extends AbstractC16534qg {
    public C16586si(@NonNull C16348j5 c16348j5) {
        super(c16348j5);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16534qg
    /* renamed from: a */
    public final boolean mo53706a(@NonNull C15954T5 c15954t5) {
        String str = c15954t5.f46874h;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        this.f48404a.f47954c.m55391j(str).m55441b();
        return false;
    }
}
