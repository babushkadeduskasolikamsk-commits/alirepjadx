package u40;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import k40.InterfaceC17676b;

/* renamed from: u40.h */
/* loaded from: classes.dex */
public final class C22002h implements InterfaceC13997c {

    /* renamed from: a */
    public final C21995a f65467a;

    public C22002h(C21995a c21995a) {
        this.f65467a = c21995a;
    }

    /* renamed from: a */
    public static C22002h m70189a(C21995a c21995a) {
        return new C22002h(c21995a);
    }

    /* renamed from: c */
    public static InterfaceC17676b m70190c(C21995a c21995a) {
        return (InterfaceC17676b) AbstractC13999e.m49569e(c21995a.m70170g());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC17676b get() {
        return m70190c(this.f65467a);
    }
}
