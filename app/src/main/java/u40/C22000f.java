package u40;

import com.google.firebase.perf.config.RemoteConfigManager;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;

/* renamed from: u40.f */
/* loaded from: classes.dex */
public final class C22000f implements InterfaceC13997c {

    /* renamed from: a */
    public final C21995a f65465a;

    public C22000f(C21995a c21995a) {
        this.f65465a = c21995a;
    }

    /* renamed from: a */
    public static C22000f m70183a(C21995a c21995a) {
        return new C22000f(c21995a);
    }

    /* renamed from: c */
    public static RemoteConfigManager m70184c(C21995a c21995a) {
        return (RemoteConfigManager) AbstractC13999e.m49569e(c21995a.m70168e());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteConfigManager get() {
        return m70184c(this.f65465a);
    }
}
