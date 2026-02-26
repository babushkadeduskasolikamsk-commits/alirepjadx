package u40;

import com.google.firebase.C12096f;
import com.google.firebase.perf.config.C12159a;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import k40.InterfaceC17676b;
import l40.InterfaceC18858g;

/* renamed from: u40.a */
/* loaded from: classes.dex */
public class C21995a {

    /* renamed from: a */
    public final C12096f f65457a;

    /* renamed from: b */
    public final InterfaceC18858g f65458b;

    /* renamed from: c */
    public final InterfaceC17676b f65459c;

    /* renamed from: d */
    public final InterfaceC17676b f65460d;

    public C21995a(C12096f c12096f, InterfaceC18858g interfaceC18858g, InterfaceC17676b interfaceC17676b, InterfaceC17676b interfaceC17676b2) {
        this.f65457a = c12096f;
        this.f65458b = interfaceC18858g;
        this.f65459c = interfaceC17676b;
        this.f65460d = interfaceC17676b2;
    }

    /* renamed from: a */
    public C12159a m70164a() {
        return C12159a.m43689g();
    }

    /* renamed from: b */
    public C12096f m70165b() {
        return this.f65457a;
    }

    /* renamed from: c */
    public InterfaceC18858g m70166c() {
        return this.f65458b;
    }

    /* renamed from: d */
    public InterfaceC17676b m70167d() {
        return this.f65459c;
    }

    /* renamed from: e */
    public RemoteConfigManager m70168e() {
        return RemoteConfigManager.getInstance();
    }

    /* renamed from: f */
    public SessionManager m70169f() {
        return SessionManager.getInstance();
    }

    /* renamed from: g */
    public InterfaceC17676b m70170g() {
        return this.f65460d;
    }
}
