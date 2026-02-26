package ru.mail.libverify.p588t;

import android.content.Context;
import dagger.internal.InterfaceC13997c;
import gh0.C14865m;
import ia0.InterfaceC15348a;
import uf0.InterfaceC22225d;

/* renamed from: ru.mail.libverify.t.w */
/* loaded from: classes6.dex */
public final class C21265w implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f63090a;

    /* renamed from: b */
    public final C14865m f63091b;

    public C21265w(InterfaceC15348a interfaceC15348a, C14865m c14865m) {
        this.f63090a = interfaceC15348a;
        this.f63091b = c14865m;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        return new C21264v((InterfaceC22225d) this.f63090a.get(), (Context) this.f63091b.get());
    }
}
