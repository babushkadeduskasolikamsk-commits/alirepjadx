package com.aliexpress.aer.login.data.repositories;

import android.content.Context;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.data.repositories.b0 */
/* loaded from: classes4.dex */
public final class C5672b0 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19365a;

    /* renamed from: b */
    public final InterfaceC14000f f19366b;

    public C5672b0(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2) {
        this.f19365a = interfaceC14000f;
        this.f19366b = interfaceC14000f2;
    }

    /* renamed from: a */
    public static C5672b0 m22885a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2) {
        return new C5672b0(interfaceC14000f, interfaceC14000f2);
    }

    /* renamed from: c */
    public static LoginByTokenRepositoryImpl m22886c(Context context, InterfaceC23407a interfaceC23407a) {
        return new LoginByTokenRepositoryImpl(context, interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginByTokenRepositoryImpl get() {
        return m22886c((Context) this.f19365a.get(), (InterfaceC23407a) this.f19366b.get());
    }
}
