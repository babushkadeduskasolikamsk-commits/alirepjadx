package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.Ym */
/* loaded from: classes6.dex */
public final class C16091Ym extends AbstractC15905R4 {

    /* renamed from: b */
    public final C15616F6 f47155b;

    public C16091Ym(@NonNull C15834O4 c15834o4, @NonNull C15616F6 c15616f6) {
        super(c15834o4);
        this.f47155b = c15616f6;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC15905R4
    /* renamed from: a */
    public final boolean mo54186a(@NonNull C15954T5 c15954t5, @NonNull C15762L4 c15762l4) {
        C15614F4 c15614f4 = c15762l4.f46426b.f46618d.f47395a;
        this.f47155b.m53797a(c15614f4.f46092i);
        Boolean bool = c15614f4.f46085b;
        if (Boolean.TRUE.equals(bool)) {
            C16278ga.f47728C.m54865j().mo55501a(true);
        } else if (Boolean.FALSE.equals(bool)) {
            C16278ga.f47728C.m54865j().mo55501a(false);
        }
        return false;
    }
}
