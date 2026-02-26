package t40;

import com.google.firebase.perf.FirebasePerformance;
import dagger.internal.AbstractC13999e;
import dagger.internal.C13996b;
import ia0.InterfaceC15348a;
import r40.C20662f;
import u40.C21995a;
import u40.C21996b;
import u40.C21997c;
import u40.C21998d;
import u40.C21999e;
import u40.C22000f;
import u40.C22001g;
import u40.C22002h;

/* renamed from: t40.a */
/* loaded from: classes.dex */
public abstract class AbstractC21753a {

    /* renamed from: t40.a$b */
    public static final class b {

        /* renamed from: a */
        public C21995a f64179a;

        /* renamed from: a */
        public InterfaceC21754b m69593a() {
            AbstractC13999e.m49565a(this.f64179a, C21995a.class);
            return new c(this.f64179a);
        }

        /* renamed from: b */
        public b m69594b(C21995a c21995a) {
            this.f64179a = (C21995a) AbstractC13999e.m49566b(c21995a);
            return this;
        }

        public b() {
        }
    }

    /* renamed from: t40.a$c */
    /* loaded from: classes5.dex */
    public static final class c implements InterfaceC21754b {

        /* renamed from: a */
        public final c f64180a;

        /* renamed from: b */
        public InterfaceC15348a f64181b;

        /* renamed from: c */
        public InterfaceC15348a f64182c;

        /* renamed from: d */
        public InterfaceC15348a f64183d;

        /* renamed from: e */
        public InterfaceC15348a f64184e;

        /* renamed from: f */
        public InterfaceC15348a f64185f;

        /* renamed from: g */
        public InterfaceC15348a f64186g;

        /* renamed from: h */
        public InterfaceC15348a f64187h;

        /* renamed from: i */
        public InterfaceC15348a f64188i;

        @Override // t40.InterfaceC21754b
        /* renamed from: a */
        public FirebasePerformance mo69595a() {
            return (FirebasePerformance) this.f64188i.get();
        }

        /* renamed from: b */
        public final void m69596b(C21995a c21995a) {
            this.f64181b = C21997c.m70174a(c21995a);
            this.f64182c = C21999e.m70180a(c21995a);
            this.f64183d = C21998d.m70177a(c21995a);
            this.f64184e = C22002h.m70189a(c21995a);
            this.f64185f = C22000f.m70183a(c21995a);
            this.f64186g = C21996b.m70171a(c21995a);
            C22001g c22001gM70186a = C22001g.m70186a(c21995a);
            this.f64187h = c22001gM70186a;
            this.f64188i = C13996b.m49559e(C20662f.m66101a(this.f64181b, this.f64182c, this.f64183d, this.f64184e, this.f64185f, this.f64186g, c22001gM70186a));
        }

        public c(C21995a c21995a) {
            this.f64180a = this;
            m69596b(c21995a);
        }
    }

    /* renamed from: a */
    public static b m69592a() {
        return new b();
    }
}
