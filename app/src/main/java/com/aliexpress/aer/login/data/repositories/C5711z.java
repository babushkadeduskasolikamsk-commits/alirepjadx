package com.aliexpress.aer.login.data.repositories;

import android.content.Context;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.data.repositories.z */
/* loaded from: classes4.dex */
public final class C5711z implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19536a;

    /* renamed from: b */
    public final InterfaceC14000f f19537b;

    public C5711z(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2) {
        this.f19536a = interfaceC14000f;
        this.f19537b = interfaceC14000f2;
    }

    /* renamed from: a */
    public static C5711z m23030a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2) {
        return new C5711z(interfaceC14000f, interfaceC14000f2);
    }

    /* renamed from: c */
    public static LoginBySocialRepositoryImpl m23031c(Context context, InterfaceC23407a interfaceC23407a) {
        return new LoginBySocialRepositoryImpl(context, interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginBySocialRepositoryImpl get() {
        return m23031c((Context) this.f19536a.get(), (InterfaceC23407a) this.f19537b.get());
    }
}
