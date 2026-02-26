package com.aliexpress.aer.login.domain;

import com.aliexpress.aer.login.data.repositories.InterfaceC5673c;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.domain.a */
/* loaded from: classes4.dex */
public final class C5723a {

    /* renamed from: a */
    public final InterfaceC5673c f19701a;

    public C5723a(InterfaceC5673c bindPhoneRepository) {
        Intrinsics.checkNotNullParameter(bindPhoneRepository, "bindPhoneRepository");
        this.f19701a = bindPhoneRepository;
    }

    /* renamed from: a */
    public final Object m23151a(String str, Continuation continuation) {
        return this.f19701a.mo22826a(str, continuation);
    }
}
