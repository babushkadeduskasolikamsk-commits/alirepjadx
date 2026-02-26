package u40;

import com.google.firebase.perf.session.SessionManager;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;

/* renamed from: u40.g */
/* loaded from: classes.dex */
public final class C22001g implements InterfaceC13997c {

    /* renamed from: a */
    public final C21995a f65466a;

    public C22001g(C21995a c21995a) {
        this.f65466a = c21995a;
    }

    /* renamed from: a */
    public static C22001g m70186a(C21995a c21995a) {
        return new C22001g(c21995a);
    }

    /* renamed from: c */
    public static SessionManager m70187c(C21995a c21995a) {
        return (SessionManager) AbstractC13999e.m49569e(c21995a.m70169f());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public SessionManager get() {
        return m70187c(this.f65466a);
    }
}
