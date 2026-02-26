package u40;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import l40.InterfaceC18858g;

/* renamed from: u40.d */
/* loaded from: classes.dex */
public final class C21998d implements InterfaceC13997c {

    /* renamed from: a */
    public final C21995a f65463a;

    public C21998d(C21995a c21995a) {
        this.f65463a = c21995a;
    }

    /* renamed from: a */
    public static C21998d m70177a(C21995a c21995a) {
        return new C21998d(c21995a);
    }

    /* renamed from: c */
    public static InterfaceC18858g m70178c(C21995a c21995a) {
        return (InterfaceC18858g) AbstractC13999e.m49569e(c21995a.m70166c());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC18858g get() {
        return m70178c(this.f65463a);
    }
}
