package hk;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import p815zg.InterfaceC23407a;

/* renamed from: hk.g */
/* loaded from: classes4.dex */
public final class C15157g implements InterfaceC13997c {

    /* renamed from: a */
    public final C15154d f44846a;

    public C15157g(C15154d c15154d) {
        this.f44846a = c15154d;
    }

    /* renamed from: a */
    public static C15157g m52948a(C15154d c15154d) {
        return new C15157g(c15154d);
    }

    /* renamed from: c */
    public static InterfaceC23407a m52949c(C15154d c15154d) {
        return (InterfaceC23407a) AbstractC13999e.m49569e(c15154d.m52936c());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC23407a get() {
        return m52949c(this.f44846a);
    }
}
