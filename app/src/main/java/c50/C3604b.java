package c50;

import com.google.firebase.perf.p116v1.C12234g;
import k40.InterfaceC17676b;
import p797yy.AbstractC23272d;
import p797yy.C23271c;
import p797yy.InterfaceC23275g;
import p797yy.InterfaceC23276h;
import p797yy.InterfaceC23277i;
import w40.C22673a;

/* renamed from: c50.b */
/* loaded from: classes.dex */
public final class C3604b {

    /* renamed from: d */
    public static final C22673a f12373d = C22673a.m72213e();

    /* renamed from: a */
    public final String f12374a;

    /* renamed from: b */
    public final InterfaceC17676b f12375b;

    /* renamed from: c */
    public InterfaceC23276h f12376c;

    public C3604b(InterfaceC17676b interfaceC17676b, String str) {
        this.f12374a = str;
        this.f12375b = interfaceC17676b;
    }

    /* renamed from: a */
    public final boolean m15699a() {
        if (this.f12376c == null) {
            InterfaceC23277i interfaceC23277i = (InterfaceC23277i) this.f12375b.get();
            if (interfaceC23277i != null) {
                this.f12376c = interfaceC23277i.mo15443a(this.f12374a, C12234g.class, C23271c.m73650b("proto"), new InterfaceC23275g() { // from class: c50.a
                    @Override // p797yy.InterfaceC23275g
                    public final Object apply(Object obj) {
                        return ((C12234g) obj).mo45195a();
                    }
                });
            } else {
                f12373d.m72222j("Flg TransportFactory is not available at the moment");
            }
        }
        return this.f12376c != null;
    }

    /* renamed from: b */
    public void m15700b(C12234g c12234g) {
        if (m15699a()) {
            this.f12376c.mo15446a(AbstractC23272d.m73652f(c12234g));
        } else {
            f12373d.m72222j("Unable to dispatch event because Flg Transport is not available");
        }
    }
}
