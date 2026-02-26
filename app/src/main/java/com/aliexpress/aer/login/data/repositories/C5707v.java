package com.aliexpress.aer.login.data.repositories;

import android.content.Context;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.data.repositories.v */
/* loaded from: classes4.dex */
public final class C5707v implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19500a;

    /* renamed from: b */
    public final InterfaceC14000f f19501b;

    public C5707v(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2) {
        this.f19500a = interfaceC14000f;
        this.f19501b = interfaceC14000f2;
    }

    /* renamed from: a */
    public static C5707v m23006a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2) {
        return new C5707v(interfaceC14000f, interfaceC14000f2);
    }

    /* renamed from: c */
    public static LoginByEmailRepositoryImpl m23007c(Context context, InterfaceC23407a interfaceC23407a) {
        return new LoginByEmailRepositoryImpl(context, interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginByEmailRepositoryImpl get() {
        return m23007c((Context) this.f19500a.get(), (InterfaceC23407a) this.f19501b.get());
    }
}
