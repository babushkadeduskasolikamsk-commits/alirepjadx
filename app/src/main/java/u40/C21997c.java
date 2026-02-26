package u40;

import com.google.firebase.C12096f;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;

/* renamed from: u40.c */
/* loaded from: classes.dex */
public final class C21997c implements InterfaceC13997c {

    /* renamed from: a */
    public final C21995a f65462a;

    public C21997c(C21995a c21995a) {
        this.f65462a = c21995a;
    }

    /* renamed from: a */
    public static C21997c m70174a(C21995a c21995a) {
        return new C21997c(c21995a);
    }

    /* renamed from: c */
    public static C12096f m70175c(C21995a c21995a) {
        return (C12096f) AbstractC13999e.m49569e(c21995a.m70165b());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C12096f get() {
        return m70175c(this.f65462a);
    }
}
