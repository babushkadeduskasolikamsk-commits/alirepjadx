package p552rd;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import p040bl.InterfaceC3416e;

/* renamed from: rd.h */
/* loaded from: classes4.dex */
public final class C20752h implements InterfaceC13997c {

    /* renamed from: a */
    public final C20746b f61329a;

    public C20752h(C20746b c20746b) {
        this.f61329a = c20746b;
    }

    /* renamed from: a */
    public static C20752h m66461a(C20746b c20746b) {
        return new C20752h(c20746b);
    }

    /* renamed from: c */
    public static InterfaceC3416e m66462c(C20746b c20746b) {
        return (InterfaceC3416e) AbstractC13999e.m49569e(c20746b.m66439f());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC3416e get() {
        return m66462c(this.f61329a);
    }
}
