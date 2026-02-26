package com.aliexpress.aer.login.tools;

import android.content.Context;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.tools.i */
/* loaded from: classes4.dex */
public final class C5778i implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19833a;

    public C5778i(InterfaceC14000f interfaceC14000f) {
        this.f19833a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5778i m23295a(InterfaceC14000f interfaceC14000f) {
        return new C5778i(interfaceC14000f);
    }

    /* renamed from: c */
    public static C5777h m23296c(Context context) {
        return new C5777h(context);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5777h get() {
        return m23296c((Context) this.f19833a.get());
    }
}
