package ru.mail.libverify.api;

import android.content.Context;
import android.support.v4.media.AbstractC0272a;
import dagger.internal.C13995a;
import dagger.internal.InterfaceC13997c;
import gh0.C14855c;
import gh0.C14865m;
import gh0.C14866n;
import gh0.C14868p;
import ia0.InterfaceC15348a;
import ih0.InterfaceC15398a;
import ru.mail.libverify.api.AbstractC21110x;
import ru.mail.libverify.p588t.InterfaceC21267y;

/* renamed from: ru.mail.libverify.api.s */
/* loaded from: classes6.dex */
public final class C21100s implements InterfaceC13997c {

    /* renamed from: a */
    public final C14865m f62662a;

    /* renamed from: b */
    public final C13995a f62663b;

    /* renamed from: c */
    public final InterfaceC15348a f62664c;

    /* renamed from: d */
    public final C14866n f62665d;

    /* renamed from: e */
    public final C14868p f62666e;

    public C21100s(C14865m c14865m, C13995a c13995a, InterfaceC15348a interfaceC15348a, C14866n c14866n, C14868p c14868p) {
        this.f62662a = c14865m;
        this.f62663b = c13995a;
        this.f62664c = interfaceC15348a;
        this.f62665d = c14866n;
        this.f62666e = c14868p;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        Context context = (Context) this.f62662a.get();
        InterfaceC21267y interfaceC21267y = (InterfaceC21267y) this.f62663b.get();
        InterfaceC15398a interfaceC15398a = (InterfaceC15398a) ((AbstractC21110x.b.C23823b) this.f62664c).get();
        C14855c.a aVar = (C14855c.a) this.f62665d.get();
        AbstractC0272a.m854a(this.f62666e.get());
        return new C21097r(context, interfaceC21267y, interfaceC15398a, aVar, null);
    }
}
