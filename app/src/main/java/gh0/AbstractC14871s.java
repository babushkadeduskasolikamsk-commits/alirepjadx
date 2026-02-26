package gh0;

import dagger.internal.AbstractC13999e;
import dagger.internal.C13995a;
import dagger.internal.C13996b;
import eg0.C14246f;
import eg0.C14249i;
import eg0.InterfaceC14244d;
import eg0.InterfaceC14247g;
import ia0.InterfaceC15348a;
import ih0.InterfaceC15398a;
import ru.mail.libverify.p582o0.C21228l;
import sf0.C21533e;
import sf0.InterfaceC21531c;
import uf0.InterfaceC22222a;
import uf0.InterfaceC22223b;
import uf0.InterfaceC22225d;
import ug0.C22242c;

/* renamed from: gh0.s */
/* loaded from: classes6.dex */
public abstract class AbstractC14871s {

    /* renamed from: gh0.s$a */
    public static final class a implements InterfaceC22223b {

        /* renamed from: a */
        public C13995a f43968a;

        /* renamed from: b */
        public InterfaceC15348a f43969b;

        /* renamed from: c */
        public C14870r f43970c;

        /* renamed from: d */
        public C14869q f43971d;

        /* renamed from: e */
        public C14866n f43972e;

        /* renamed from: f */
        public C14867o f43973f;

        /* renamed from: g */
        public C14865m f43974g;

        /* renamed from: h */
        public InterfaceC15348a f43975h;

        /* renamed from: i */
        public InterfaceC15348a f43976i;

        /* renamed from: j */
        public InterfaceC15348a f43977j;

        /* renamed from: k */
        public InterfaceC15348a f43978k;

        @Override // uf0.InterfaceC22223b
        /* renamed from: a */
        public final InterfaceC14244d mo52142a() {
            return (InterfaceC14244d) this.f43977j.get();
        }

        @Override // uf0.InterfaceC22223b
        /* renamed from: b */
        public final InterfaceC15398a mo52143b() {
            return (InterfaceC15398a) this.f43969b.get();
        }

        @Override // uf0.InterfaceC22223b
        /* renamed from: c */
        public final InterfaceC21531c mo52144c() {
            return (InterfaceC21531c) this.f43978k.get();
        }

        @Override // uf0.InterfaceC22223b
        /* renamed from: d */
        public final InterfaceC22222a mo52145d() {
            return (InterfaceC22222a) this.f43976i.get();
        }

        @Override // uf0.InterfaceC22223b
        /* renamed from: e */
        public final InterfaceC14247g mo52146e() {
            return (InterfaceC14247g) this.f43975h.get();
        }

        @Override // uf0.InterfaceC22223b
        public final InterfaceC22225d get() {
            return (InterfaceC22225d) this.f43968a.get();
        }

        public a(C14855c c14855c) {
            C13995a c13995a = new C13995a();
            this.f43968a = c13995a;
            this.f43969b = C13996b.m49559e(new C22242c(c13995a));
            this.f43970c = new C14870r(c14855c);
            this.f43971d = new C14869q(c14855c);
            this.f43972e = new C14866n(c14855c);
            this.f43973f = new C14867o(c14855c);
            C14865m c14865m = new C14865m(c14855c);
            this.f43974g = c14865m;
            InterfaceC15348a interfaceC15348aM49559e = C13996b.m49559e(new C14249i(c14865m));
            this.f43975h = interfaceC15348aM49559e;
            C13995a.m49554a(this.f43968a, C13996b.m49559e(new C14862j(this.f43969b, this.f43970c, this.f43971d, this.f43972e, this.f43973f, interfaceC15348aM49559e)));
            this.f43976i = C13996b.m49559e(new C14859g(this.f43974g, this.f43972e));
            this.f43977j = C13996b.m49559e(new C14246f(this.f43974g));
            C13996b.m49559e(C21228l.m68269a());
            this.f43978k = C13996b.m49559e(new C21533e(this.f43974g));
        }
    }

    /* renamed from: gh0.s$b */
    public static final class b {

        /* renamed from: a */
        public C14855c f43979a;

        /* renamed from: a */
        public final b m52147a(C14855c c14855c) {
            this.f43979a = (C14855c) AbstractC13999e.m49566b(c14855c);
            return this;
        }

        /* renamed from: b */
        public final InterfaceC22223b m52148b() {
            if (this.f43979a == null) {
                this.f43979a = new C14855c();
            }
            return new a(this.f43979a);
        }

        public b() {
        }
    }

    /* renamed from: a */
    public static b m52141a() {
        return new b();
    }
}
