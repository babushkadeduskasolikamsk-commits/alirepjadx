package r40;

import com.google.firebase.C12096f;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.config.C12159a;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;
import k40.InterfaceC17676b;
import l40.InterfaceC18858g;

/* renamed from: r40.f */
/* loaded from: classes.dex */
public final class C20662f implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f60824a;

    /* renamed from: b */
    public final InterfaceC15348a f60825b;

    /* renamed from: c */
    public final InterfaceC15348a f60826c;

    /* renamed from: d */
    public final InterfaceC15348a f60827d;

    /* renamed from: e */
    public final InterfaceC15348a f60828e;

    /* renamed from: f */
    public final InterfaceC15348a f60829f;

    /* renamed from: g */
    public final InterfaceC15348a f60830g;

    public C20662f(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5, InterfaceC15348a interfaceC15348a6, InterfaceC15348a interfaceC15348a7) {
        this.f60824a = interfaceC15348a;
        this.f60825b = interfaceC15348a2;
        this.f60826c = interfaceC15348a3;
        this.f60827d = interfaceC15348a4;
        this.f60828e = interfaceC15348a5;
        this.f60829f = interfaceC15348a6;
        this.f60830g = interfaceC15348a7;
    }

    /* renamed from: a */
    public static C20662f m66101a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5, InterfaceC15348a interfaceC15348a6, InterfaceC15348a interfaceC15348a7) {
        return new C20662f(interfaceC15348a, interfaceC15348a2, interfaceC15348a3, interfaceC15348a4, interfaceC15348a5, interfaceC15348a6, interfaceC15348a7);
    }

    /* renamed from: c */
    public static FirebasePerformance m66102c(C12096f c12096f, InterfaceC17676b interfaceC17676b, InterfaceC18858g interfaceC18858g, InterfaceC17676b interfaceC17676b2, RemoteConfigManager remoteConfigManager, C12159a c12159a, SessionManager sessionManager) {
        return new FirebasePerformance(c12096f, interfaceC17676b, interfaceC18858g, interfaceC17676b2, remoteConfigManager, c12159a, sessionManager);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FirebasePerformance get() {
        return m66102c((C12096f) this.f60824a.get(), (InterfaceC17676b) this.f60825b.get(), (InterfaceC18858g) this.f60826c.get(), (InterfaceC17676b) this.f60827d.get(), (RemoteConfigManager) this.f60828e.get(), (C12159a) this.f60829f.get(), (SessionManager) this.f60830g.get());
    }
}
