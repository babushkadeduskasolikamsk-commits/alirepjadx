package com.aliexpress.aer.login.data.repositories;

import android.content.Context;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.data.repositories.l0 */
/* loaded from: classes4.dex */
public final class C5692l0 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19453a;

    public C5692l0(InterfaceC14000f interfaceC14000f) {
        this.f19453a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5692l0 m22957a(InterfaceC14000f interfaceC14000f) {
        return new C5692l0(interfaceC14000f);
    }

    /* renamed from: c */
    public static C5690k0 m22958c(Context context) {
        return new C5690k0(context);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5690k0 get() {
        return m22958c((Context) this.f19453a.get());
    }
}
