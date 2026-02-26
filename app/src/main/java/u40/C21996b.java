package u40;

import com.google.firebase.perf.config.C12159a;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;

/* renamed from: u40.b */
/* loaded from: classes.dex */
public final class C21996b implements InterfaceC13997c {

    /* renamed from: a */
    public final C21995a f65461a;

    public C21996b(C21995a c21995a) {
        this.f65461a = c21995a;
    }

    /* renamed from: a */
    public static C21996b m70171a(C21995a c21995a) {
        return new C21996b(c21995a);
    }

    /* renamed from: c */
    public static C12159a m70172c(C21995a c21995a) {
        return (C12159a) AbstractC13999e.m49569e(c21995a.m70164a());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C12159a get() {
        return m70172c(this.f65461a);
    }
}
