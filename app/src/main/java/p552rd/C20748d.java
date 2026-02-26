package p552rd;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import p815zg.InterfaceC23407a;

/* renamed from: rd.d */
/* loaded from: classes4.dex */
public final class C20748d implements InterfaceC13997c {

    /* renamed from: a */
    public final C20746b f61325a;

    public C20748d(C20746b c20746b) {
        this.f61325a = c20746b;
    }

    /* renamed from: a */
    public static C20748d m66449a(C20746b c20746b) {
        return new C20748d(c20746b);
    }

    /* renamed from: c */
    public static InterfaceC23407a m66450c(C20746b c20746b) {
        return (InterfaceC23407a) AbstractC13999e.m49569e(c20746b.m66435b());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC23407a get() {
        return m66450c(this.f61325a);
    }
}
