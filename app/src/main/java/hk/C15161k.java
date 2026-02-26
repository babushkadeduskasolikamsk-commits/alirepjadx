package hk;

import com.aliexpress.aer.login.tools.usecase.C5786a;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;

/* renamed from: hk.k */
/* loaded from: classes4.dex */
public final class C15161k implements InterfaceC13997c {

    /* renamed from: a */
    public final C15154d f44853a;

    public C15161k(C15154d c15154d) {
        this.f44853a = c15154d;
    }

    /* renamed from: a */
    public static C15161k m52960a(C15154d c15154d) {
        return new C15161k(c15154d);
    }

    /* renamed from: c */
    public static C5786a m52961c(C15154d c15154d) {
        return (C5786a) AbstractC13999e.m49569e(c15154d.m52940g());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5786a get() {
        return m52961c(this.f44853a);
    }
}
