package u40;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import k40.InterfaceC17676b;

/* renamed from: u40.e */
/* loaded from: classes.dex */
public final class C21999e implements InterfaceC13997c {

    /* renamed from: a */
    public final C21995a f65464a;

    public C21999e(C21995a c21995a) {
        this.f65464a = c21995a;
    }

    /* renamed from: a */
    public static C21999e m70180a(C21995a c21995a) {
        return new C21999e(c21995a);
    }

    /* renamed from: c */
    public static InterfaceC17676b m70181c(C21995a c21995a) {
        return (InterfaceC17676b) AbstractC13999e.m49569e(c21995a.m70167d());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC17676b get() {
        return m70181c(this.f65464a);
    }
}
