package ru.mail.libverify.api;

import android.text.TextUtils;
import dg0.C14047l;
import ru.mail.libverify.api.AbstractC21106v;
import ru.mail.libverify.api.C21082m;
import ru.mail.libverify.p579m.InterfaceC21156c;

/* renamed from: ru.mail.libverify.api.t */
/* loaded from: classes6.dex */
public final class C21102t implements InterfaceC21156c.a {

    /* renamed from: a */
    public final /* synthetic */ AbstractC21106v.a f62668a;

    /* renamed from: b */
    public final /* synthetic */ C21082m.c f62669b;

    /* renamed from: c */
    public final /* synthetic */ C14047l f62670c;

    public C21102t(AbstractC21106v.a aVar, C21082m.c cVar, C14047l c14047l) {
        this.f62668a = aVar;
        this.f62669b = cVar;
        this.f62670c = c14047l;
    }

    @Override // ru.mail.libverify.p579m.InterfaceC21156c.a
    /* renamed from: a */
    public final String mo67735a(String str) throws InterruptedException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        String strM67747d = AbstractC21106v.m67747d(str, this.f62668a);
        if (!this.f62669b.f62527b && TextUtils.isEmpty(strM67747d) && !TextUtils.isEmpty(str)) {
            this.f62669b.f62527b = C21082m.f62515i.matcher(str).matches();
        }
        return strM67747d;
    }

    @Override // ru.mail.libverify.p579m.InterfaceC21156c.a
    /* renamed from: b */
    public final boolean mo67737b(String str) throws InterruptedException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        boolean zContains = this.f62670c.m49675e().contains(str);
        C21082m.c cVar = this.f62669b;
        if (!cVar.f62526a) {
            cVar.f62526a = zContains;
        }
        return zContains;
    }

    @Override // ru.mail.libverify.p579m.InterfaceC21156c.a
    /* renamed from: c */
    public final long mo67738c() {
        return this.f62670c.m49676f();
    }

    @Override // ru.mail.libverify.p579m.InterfaceC21156c.a
    /* renamed from: d */
    public final long mo67739d() {
        return this.f62670c.m49677g();
    }

    @Override // ru.mail.libverify.p579m.InterfaceC21156c.a
    /* renamed from: b */
    public final int mo67736b() {
        return this.f62670c.m49673c();
    }

    @Override // ru.mail.libverify.p579m.InterfaceC21156c.a
    /* renamed from: a */
    public final int mo67734a() {
        return this.f62670c.m49671a();
    }
}
