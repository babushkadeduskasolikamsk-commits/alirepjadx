package com.aliexpress.aer.login.data.repositories;

import android.content.Context;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.data.repositories.j */
/* loaded from: classes4.dex */
public final class C5687j implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19436a;

    /* renamed from: b */
    public final InterfaceC14000f f19437b;

    public C5687j(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2) {
        this.f19436a = interfaceC14000f;
        this.f19437b = interfaceC14000f2;
    }

    /* renamed from: a */
    public static C5687j m22941a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2) {
        return new C5687j(interfaceC14000f, interfaceC14000f2);
    }

    /* renamed from: c */
    public static EntryByPhoneInitRepositoryImpl m22942c(Context context, InterfaceC23407a interfaceC23407a) {
        return new EntryByPhoneInitRepositoryImpl(context, interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public EntryByPhoneInitRepositoryImpl get() {
        return m22942c((Context) this.f19436a.get(), (InterfaceC23407a) this.f19437b.get());
    }
}
