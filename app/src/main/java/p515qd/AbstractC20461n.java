package p515qd;

import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.InterfaceC6841l;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC14000f;
import p040bl.InterfaceC3416e;
import p040bl.InterfaceC3419h;
import p160dl.InterfaceC14061a;
import p160dl.InterfaceC14062b;
import p706wd.C22731b;
import p706wd.C22732c;
import uk.InterfaceC22258c;

/* renamed from: qd.n */
/* loaded from: classes4.dex */
public abstract class AbstractC20461n {

    /* renamed from: qd.n$a */
    public static final class a implements InterfaceC20448a {

        /* renamed from: a */
        public final C20449b f60176a;

        /* renamed from: b */
        public final a f60177b = this;

        /* renamed from: c */
        public InterfaceC14000f f60178c;

        /* renamed from: d */
        public InterfaceC14000f f60179d;

        /* renamed from: e */
        public InterfaceC14000f f60180e;

        /* renamed from: f */
        public InterfaceC14000f f60181f;

        /* renamed from: g */
        public InterfaceC14000f f60182g;

        /* renamed from: h */
        public InterfaceC14000f f60183h;

        /* renamed from: i */
        public C22731b f60184i;

        /* renamed from: j */
        public InterfaceC14000f f60185j;

        public a(C20449b c20449b) {
            this.f60176a = c20449b;
            m65443c(c20449b);
        }

        @Override // p748xk.InterfaceC23014e
        /* renamed from: a */
        public InterfaceC22258c mo652a() {
            C20449b c20449b = this.f60176a;
            return AbstractC20458k.m65435a(c20449b, C20451d.m65423c(c20449b));
        }

        @Override // p748xk.InterfaceC23014e
        /* renamed from: b */
        public InterfaceC14062b mo653b() {
            return AbstractC20456i.m65433a(this.f60176a);
        }

        /* renamed from: c */
        public final void m65443c(C20449b c20449b) {
            C20451d c20451dM65422a = C20451d.m65422a(c20449b);
            this.f60178c = c20451dM65422a;
            this.f60179d = C20460m.m65439a(c20449b, c20451dM65422a);
            this.f60180e = C20450c.m65419a(c20449b, this.f60178c);
            this.f60181f = C20459l.m65436a(c20449b, this.f60178c);
            this.f60182g = C20453f.m65428a(c20449b);
            C20452e c20452eM65425a = C20452e.m65425a(c20449b);
            this.f60183h = c20452eM65425a;
            C22731b c22731bM72352a = C22731b.m72352a(this.f60179d, this.f60180e, this.f60181f, this.f60182g, c20452eM65425a);
            this.f60184i = c22731bM72352a;
            this.f60185j = C22732c.m72355c(c22731bM72352a);
        }

        @Override // p712wk.InterfaceC22777e
        /* renamed from: d */
        public InterfaceC6841l mo655d() {
            return (InterfaceC6841l) this.f60185j.get();
        }

        @Override // p712wk.InterfaceC22777e
        /* renamed from: e */
        public InterfaceC14061a mo656e() {
            return AbstractC20454g.m65431a(this.f60176a);
        }

        @Override // p748xk.InterfaceC23014e
        /* renamed from: f */
        public InterfaceC3419h mo657f() {
            return AbstractC20457j.m65434a(this.f60176a);
        }

        @Override // p712wk.InterfaceC22777e
        /* renamed from: i */
        public InterfaceC3416e mo660i() {
            return AbstractC20455h.m65432a(this.f60176a);
        }
    }

    /* renamed from: qd.n$b */
    public static final class b {

        /* renamed from: a */
        public C20449b f60186a;

        /* renamed from: a */
        public b m65444a(C20449b c20449b) {
            this.f60186a = (C20449b) AbstractC13999e.m49566b(c20449b);
            return this;
        }

        /* renamed from: b */
        public InterfaceC20448a m65445b() {
            AbstractC13999e.m49565a(this.f60186a, C20449b.class);
            return new a(this.f60186a);
        }

        public b() {
        }
    }

    /* renamed from: a */
    public static b m65442a() {
        return new b();
    }
}
