package ru.mail.libverify.p580n;

import android.content.Context;
import gg0.C14841d;
import gg0.C14842e;
import hg0.C15125d;
import java.util.ArrayList;
import ru.mail.libverify.p588t.InterfaceC21267y;
import uf0.InterfaceC22225d;
import xf0.InterfaceC22983a;

/* renamed from: ru.mail.libverify.n.g */
/* loaded from: classes6.dex */
public final class C21181g implements InterfaceC21179e {

    /* renamed from: a */
    public final InterfaceC21267y f62936a;

    /* renamed from: b */
    public final C15125d f62937b;

    /* renamed from: c */
    public final InterfaceC22983a f62938c;

    /* renamed from: d */
    public final InterfaceC22225d f62939d;

    /* renamed from: e */
    public final C14841d f62940e = C14841d.m52046a();

    public C21181g(InterfaceC21267y interfaceC21267y, C15125d c15125d, InterfaceC22983a interfaceC22983a, InterfaceC22225d interfaceC22225d) {
        this.f62936a = interfaceC21267y;
        this.f62937b = c15125d;
        this.f62938c = interfaceC22983a;
        this.f62939d = interfaceC22225d;
    }

    @Override // ru.mail.libverify.p580n.InterfaceC21179e
    /* renamed from: a */
    public final void mo68152a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f62937b);
        C14841d c14841d = this.f62940e;
        Context context = this.f62936a.getContext();
        int i11 = C14842e.f43874j;
        c14841d.m52047b(context, new C14842e.a().m52064n(this.f62936a).m52060j().m52067q().m52061k(this.f62936a.getId()).m52068r().m52062l(arrayList).m52065o(this.f62938c).m52063m(this.f62939d.mo52135d()).m52066p());
    }

    @Override // ru.mail.libverify.p580n.InterfaceC21179e
    /* renamed from: b */
    public final boolean mo68153b() {
        return this.f62940e.m52048c();
    }

    @Override // ru.mail.libverify.p580n.InterfaceC21179e
    /* renamed from: c */
    public final void mo68154c() {
        this.f62940e.m52049d();
    }
}
