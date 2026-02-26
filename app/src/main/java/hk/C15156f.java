package hk;

import com.aliexpress.aer.login.data.repositories.InterfaceC5673c;
import com.aliexpress.aer.login.domain.C5723a;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: hk.f */
/* loaded from: classes4.dex */
public final class C15156f implements InterfaceC13997c {

    /* renamed from: a */
    public final C15154d f44844a;

    /* renamed from: b */
    public final InterfaceC14000f f44845b;

    public C15156f(C15154d c15154d, InterfaceC14000f interfaceC14000f) {
        this.f44844a = c15154d;
        this.f44845b = interfaceC14000f;
    }

    /* renamed from: a */
    public static C15156f m52945a(C15154d c15154d, InterfaceC14000f interfaceC14000f) {
        return new C15156f(c15154d, interfaceC14000f);
    }

    /* renamed from: c */
    public static C5723a m52946c(C15154d c15154d, InterfaceC5673c interfaceC5673c) {
        return (C5723a) AbstractC13999e.m49569e(c15154d.m52935b(interfaceC5673c));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5723a get() {
        return m52946c(this.f44844a, (InterfaceC5673c) this.f44845b.get());
    }
}
