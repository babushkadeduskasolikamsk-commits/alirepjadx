package io.appmetrica.analytics.impl;

import androidx.annotation.Nullable;

/* renamed from: io.appmetrica.analytics.impl.dc */
/* loaded from: classes6.dex */
public final class C16205dc implements InterfaceC15725Jf {

    /* renamed from: a */
    public final /* synthetic */ C16230ec f47531a;

    public C16205dc(C16230ec c16230ec) {
        this.f47531a = c16230ec;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15725Jf
    /* renamed from: a */
    public final void mo53931a(@Nullable C15797Mf c15797Mf) {
        if (c15797Mf == null) {
            return;
        }
        C15954T5 c15954t5 = new C15954T5("", "", 0);
        c15954t5.setValueBytes(c15797Mf.m54019a());
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        c15954t5.f46870d = 4097;
        this.f47531a.mo53886a(c15954t5);
    }
}
