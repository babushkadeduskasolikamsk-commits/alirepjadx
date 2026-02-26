package uf0;

import android.content.Context;
import dagger.internal.AbstractC13999e;
import dagger.internal.C13995a;
import dagger.internal.InterfaceC13997c;
import gh0.C14855c;
import gh0.C14865m;
import ru.mail.libverify.p588t.InterfaceC21267y;
import ru.p590ok.tracer.lite.TracerLite;

/* renamed from: uf0.l */
/* loaded from: classes6.dex */
public final class C22233l implements InterfaceC13997c {

    /* renamed from: a */
    public final C14855c f65931a;

    /* renamed from: b */
    public final C14865m f65932b;

    /* renamed from: c */
    public final C13995a f65933c;

    public C22233l(C14855c c14855c, C14865m c14865m, C13995a c13995a) {
        this.f65931a = c14855c;
        this.f65932b = c14865m;
        this.f65933c = c13995a;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        C14855c c14855c = this.f65931a;
        Context context = (Context) this.f65932b.get();
        InterfaceC21267y interfaceC21267y = (InterfaceC21267y) this.f65933c.get();
        c14855c.getClass();
        return (TracerLite) AbstractC13999e.m49569e(C14855c.m52105g(context, interfaceC21267y));
    }
}
