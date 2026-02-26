package io.appmetrica.analytics.impl;

import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.s4 */
/* loaded from: classes6.dex */
public final class C16572s4 extends AbstractC16605tc {

    /* renamed from: a */
    public final C16557re f48521a;

    public C16572s4(@NonNull Context context) {
        this(new C16557re(C16099Z6.m54513a(context).m54516b()));
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16605tc
    /* renamed from: a */
    public final void mo53713a(int i11) {
        this.f48521a.m55323c(i11);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16605tc
    /* renamed from: b */
    public final int mo53714b() {
        return (int) this.f48521a.m55313a(-1L);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16605tc
    /* renamed from: c */
    public final SparseArray<C15579Dj> mo53715c() {
        return new SparseArray<>();
    }

    public C16572s4(C16557re c16557re) {
        this.f48521a = c16557re;
    }
}
