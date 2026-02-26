package ru.mail.libverify.api;

import ag0.C0220d;
import bg0.C3393n;
import dagger.internal.AbstractC13999e;
import dagger.internal.C13995a;
import dagger.internal.C13996b;
import dh0.C14051b;
import eg0.InterfaceC14244d;
import eg0.InterfaceC14247g;
import gh0.C14855c;
import gh0.C14865m;
import gh0.C14866n;
import gh0.C14867o;
import gh0.C14868p;
import gh0.C14870r;
import ia0.InterfaceC15348a;
import ih0.InterfaceC15398a;
import kf0.C17763b;
import of0.C19659d;
import ru.mail.libverify.p568c.C21120e;
import ru.mail.libverify.p568c.InterfaceC21118c;
import ru.mail.libverify.p580n.C21182h;
import ru.mail.libverify.p580n.C21185k;
import ru.mail.libverify.p581n0.C21190e;
import ru.mail.libverify.p588t.C21265w;
import ru.mail.libverify.p589v.C21274e;
import ru.mail.libverify.p589v.C21277h;
import sf0.InterfaceC21531c;
import uf0.C22227f;
import uf0.C22228g;
import uf0.C22229h;
import uf0.C22230i;
import uf0.C22231j;
import uf0.C22232k;
import uf0.C22233l;
import uf0.InterfaceC22222a;
import uf0.InterfaceC22223b;
import uf0.InterfaceC22225d;
import wf0.C22749b;
import wf0.C22751d;
import yg0.C23217f;

/* renamed from: ru.mail.libverify.api.x */
/* loaded from: classes6.dex */
public abstract class AbstractC21110x {

    /* renamed from: ru.mail.libverify.api.x$a */
    public static final class a {

        /* renamed from: a */
        public C14855c f62717a;

        /* renamed from: b */
        public InterfaceC22223b f62718b;

        /* renamed from: a */
        public final a m67750a(C14855c c14855c) {
            this.f62717a = (C14855c) AbstractC13999e.m49566b(c14855c);
            return this;
        }

        /* renamed from: b */
        public final a m67751b(InterfaceC22223b interfaceC22223b) {
            this.f62718b = (InterfaceC22223b) AbstractC13999e.m49566b(interfaceC22223b);
            return this;
        }

        /* renamed from: c */
        public final InterfaceC21118c m67752c() {
            if (this.f62717a == null) {
                this.f62717a = new C14855c();
            }
            AbstractC13999e.m49565a(this.f62718b, InterfaceC22223b.class);
            return new b(this.f62717a, this.f62718b);
        }

        public a() {
        }
    }

    /* renamed from: ru.mail.libverify.api.x$b */
    public static final class b implements InterfaceC21118c {

        /* renamed from: a */
        public InterfaceC15348a f62719a;

        /* renamed from: b */
        public C14865m f62720b;

        /* renamed from: c */
        public InterfaceC15348a f62721c;

        /* renamed from: d */
        public InterfaceC15348a f62722d;

        /* renamed from: e */
        public InterfaceC15348a f62723e;

        /* renamed from: f */
        public InterfaceC15348a f62724f;

        /* renamed from: g */
        public InterfaceC15348a f62725g;

        /* renamed from: h */
        public InterfaceC15348a f62726h;

        /* renamed from: i */
        public InterfaceC15348a f62727i;

        /* renamed from: j */
        public C13995a f62728j;

        /* renamed from: k */
        public InterfaceC15348a f62729k;

        /* renamed from: l */
        public InterfaceC15348a f62730l;

        /* renamed from: m */
        public C22229h f62731m;

        /* renamed from: n */
        public C22227f f62732n;

        /* renamed from: o */
        public InterfaceC15348a f62733o;

        /* renamed from: p */
        public InterfaceC15348a f62734p;

        /* renamed from: q */
        public InterfaceC15348a f62735q;

        /* renamed from: r */
        public InterfaceC15348a f62736r;

        /* renamed from: s */
        public InterfaceC15348a f62737s;

        /* renamed from: t */
        public InterfaceC15348a f62738t;

        /* renamed from: u */
        public InterfaceC15348a f62739u;

        /* renamed from: v */
        public C14870r f62740v;

        /* renamed from: w */
        public C14867o f62741w;

        /* renamed from: x */
        public C22231j f62742x;

        /* renamed from: y */
        public InterfaceC15348a f62743y;

        /* renamed from: ru.mail.libverify.api.x$b$a */
        public static final class a implements InterfaceC15348a {

            /* renamed from: a */
            public final InterfaceC22223b f62744a;

            public a(InterfaceC22223b interfaceC22223b) {
                this.f62744a = interfaceC22223b;
            }

            @Override // ia0.InterfaceC15348a
            public final Object get() {
                return (InterfaceC22222a) AbstractC13999e.m49568d(this.f62744a.mo52145d());
            }
        }

        /* renamed from: ru.mail.libverify.api.x$b$b, reason: collision with other inner class name */
        public static final class C23823b implements InterfaceC15348a {

            /* renamed from: a */
            public final InterfaceC22223b f62745a;

            public C23823b(InterfaceC22223b interfaceC22223b) {
                this.f62745a = interfaceC22223b;
            }

            @Override // ia0.InterfaceC15348a
            public final Object get() {
                return (InterfaceC15398a) AbstractC13999e.m49568d(this.f62745a.mo52143b());
            }
        }

        /* renamed from: ru.mail.libverify.api.x$b$c */
        public static final class c implements InterfaceC15348a {

            /* renamed from: a */
            public final InterfaceC22223b f62746a;

            public c(InterfaceC22223b interfaceC22223b) {
                this.f62746a = interfaceC22223b;
            }

            @Override // ia0.InterfaceC15348a
            public final Object get() {
                return (InterfaceC14244d) AbstractC13999e.m49568d(this.f62746a.mo52142a());
            }
        }

        /* renamed from: ru.mail.libverify.api.x$b$d */
        public static final class d implements InterfaceC15348a {

            /* renamed from: a */
            public final InterfaceC22223b f62747a;

            public d(InterfaceC22223b interfaceC22223b) {
                this.f62747a = interfaceC22223b;
            }

            @Override // ia0.InterfaceC15348a
            public final Object get() {
                return (InterfaceC14247g) AbstractC13999e.m49568d(this.f62747a.mo52146e());
            }
        }

        /* renamed from: ru.mail.libverify.api.x$b$e */
        public static final class e implements InterfaceC15348a {

            /* renamed from: a */
            public final InterfaceC22223b f62748a;

            public e(InterfaceC22223b interfaceC22223b) {
                this.f62748a = interfaceC22223b;
            }

            @Override // ia0.InterfaceC15348a
            public final Object get() {
                return (InterfaceC22225d) AbstractC13999e.m49568d(this.f62748a.get());
            }
        }

        /* renamed from: ru.mail.libverify.api.x$b$f */
        public static final class f implements InterfaceC15348a {

            /* renamed from: a */
            public final InterfaceC22223b f62749a;

            public f(InterfaceC22223b interfaceC22223b) {
                this.f62749a = interfaceC22223b;
            }

            @Override // ia0.InterfaceC15348a
            public final Object get() {
                return (InterfaceC21531c) AbstractC13999e.m49568d(this.f62749a.mo52144c());
            }
        }

        /* renamed from: a */
        public final VerificationApi m67753a() {
            return (VerificationApi) this.f62743y.get();
        }

        public b(C14855c c14855c, InterfaceC22223b interfaceC22223b) {
            this.f62719a = new e(interfaceC22223b);
            C14865m c14865m = new C14865m(c14855c);
            this.f62720b = c14865m;
            this.f62721c = C13996b.m49559e(new C21120e(c14865m));
            this.f62722d = new a(interfaceC22223b);
            this.f62723e = new d(interfaceC22223b);
            this.f62724f = new C23823b(interfaceC22223b);
            InterfaceC15348a interfaceC15348aM49559e = C13996b.m49559e(new C21265w(this.f62719a, this.f62720b));
            this.f62725g = interfaceC15348aM49559e;
            this.f62726h = C13996b.m49559e(new C19659d(this.f62720b, this.f62723e, this.f62719a, this.f62724f, this.f62721c, interfaceC15348aM49559e));
            this.f62727i = new c(interfaceC22223b);
            C13995a c13995a = new C13995a();
            this.f62728j = c13995a;
            this.f62729k = C13996b.m49559e(new C21100s(this.f62720b, c13995a, this.f62724f, new C14866n(c14855c), new C14868p(c14855c)));
            this.f62730l = new f(interfaceC22223b);
            this.f62731m = new C22229h(c14855c, this.f62720b);
            C13995a c13995a2 = this.f62728j;
            C22228g c22228g = new C22228g(c14855c, c13995a2);
            C22227f c22227f = new C22227f(c14855c, this.f62725g);
            this.f62732n = c22227f;
            InterfaceC15348a interfaceC15348aM49559e2 = C13996b.m49559e(new C21182h(c13995a2, c22228g, c22227f, this.f62719a));
            this.f62733o = interfaceC15348aM49559e2;
            C13995a.m49554a(this.f62728j, C13996b.m49559e(new C23217f(this.f62720b, this.f62721c, this.f62722d, this.f62726h, this.f62727i, this.f62729k, this.f62725g, this.f62730l, this.f62731m, interfaceC15348aM49559e2)));
            this.f62734p = C13996b.m49559e(new C0220d(this.f62719a, this.f62729k, this.f62725g, this.f62724f, this.f62723e, C13996b.m49559e(new C3393n(this.f62728j)), this.f62732n));
            InterfaceC15348a interfaceC15348aM49559e3 = C13996b.m49559e(new C22233l(c14855c, this.f62720b, this.f62728j));
            this.f62735q = interfaceC15348aM49559e3;
            this.f62736r = C13996b.m49559e(new C17763b(C13996b.m49559e(new C22232k(c14855c, interfaceC15348aM49559e3)), this.f62720b));
            this.f62737s = C13996b.m49559e(C22751d.m72397a());
            this.f62738t = C13996b.m49559e(new C22749b(this.f62720b, this.f62728j));
            this.f62739u = C13996b.m49559e(new C21190e(this.f62720b, this.f62724f, this.f62719a, this.f62737s, this.f62738t, C13996b.m49559e(new C21277h(C13996b.m49559e(new C21274e(this.f62728j)), this.f62728j))));
            this.f62740v = new C14870r(c14855c);
            this.f62741w = new C14867o(c14855c);
            this.f62742x = new C22231j(c14855c);
            InterfaceC15348a interfaceC15348aM49559e4 = C13996b.m49559e(new C21185k(this.f62735q, this.f62728j));
            C22227f c22227f2 = this.f62732n;
            this.f62743y = C13996b.m49559e(new C21105u0(this.f62719a, this.f62728j, this.f62724f, this.f62721c, this.f62722d, this.f62726h, this.f62734p, this.f62736r, this.f62739u, this.f62740v, this.f62741w, this.f62742x, new C14051b(c22227f2, interfaceC15348aM49559e4), c22227f2, new C22230i(c14855c, this.f62731m), this.f62733o));
        }
    }

    /* renamed from: a */
    public static a m67749a() {
        return new a();
    }
}
