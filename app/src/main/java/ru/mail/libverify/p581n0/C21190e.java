package ru.mail.libverify.p581n0;

import android.content.Context;
import dagger.internal.InterfaceC13997c;
import gh0.C14865m;
import ia0.InterfaceC15348a;
import ih0.InterfaceC15398a;
import ru.mail.libverify.p589v.InterfaceC21275f;
import uf0.InterfaceC22225d;
import wf0.InterfaceC22748a;

/* renamed from: ru.mail.libverify.n0.e */
/* loaded from: classes6.dex */
public final class C21190e implements InterfaceC13997c {

    /* renamed from: a */
    public final C14865m f62962a;

    /* renamed from: b */
    public final InterfaceC15348a f62963b;

    /* renamed from: c */
    public final InterfaceC15348a f62964c;

    /* renamed from: d */
    public final InterfaceC15348a f62965d;

    /* renamed from: e */
    public final InterfaceC15348a f62966e;

    /* renamed from: f */
    public final InterfaceC15348a f62967f;

    public C21190e(C14865m c14865m, InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5) {
        this.f62962a = c14865m;
        this.f62963b = interfaceC15348a;
        this.f62964c = interfaceC15348a2;
        this.f62965d = interfaceC15348a3;
        this.f62966e = interfaceC15348a4;
        this.f62967f = interfaceC15348a5;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        return new C21187b((Context) this.f62962a.get(), (InterfaceC15398a) this.f62963b.get(), (InterfaceC22225d) this.f62964c.get(), (AbstractC21193h) this.f62965d.get(), (InterfaceC22748a) this.f62966e.get(), (InterfaceC21275f) this.f62967f.get());
    }
}
