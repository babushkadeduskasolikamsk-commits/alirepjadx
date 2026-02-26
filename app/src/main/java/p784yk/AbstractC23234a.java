package p784yk;

import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2.AbstractC7008h;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2.C7010j;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2.C7011k;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2.C7012l;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2.EnterPhoneV2Fragment;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC14000f;
import p040bl.InterfaceC3422k;
import p160dl.InterfaceC14063c;
import p784yk.InterfaceC23236c;
import uk.InterfaceC22258c;

/* renamed from: yk.a */
/* loaded from: classes4.dex */
public abstract class AbstractC23234a {

    /* renamed from: yk.a$a */
    public static final class a implements InterfaceC23236c.a {

        /* renamed from: a */
        public InterfaceC23238e f69212a;

        @Override // p784yk.InterfaceC23236c.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a mo73583a(InterfaceC23238e interfaceC23238e) {
            this.f69212a = (InterfaceC23238e) AbstractC13999e.m49566b(interfaceC23238e);
            return this;
        }

        @Override // p784yk.InterfaceC23236c.a
        public InterfaceC23236c build() {
            AbstractC13999e.m49565a(this.f69212a, InterfaceC23238e.class);
            return new b(this.f69212a);
        }

        public a() {
        }
    }

    /* renamed from: yk.a$b */
    public static final class b implements InterfaceC23236c {

        /* renamed from: a */
        public final b f69213a = this;

        /* renamed from: b */
        public InterfaceC14000f f69214b;

        /* renamed from: c */
        public InterfaceC14000f f69215c;

        /* renamed from: d */
        public InterfaceC14000f f69216d;

        /* renamed from: e */
        public InterfaceC14000f f69217e;

        /* renamed from: f */
        public C7011k f69218f;

        /* renamed from: g */
        public InterfaceC14000f f69219g;

        /* renamed from: yk.a$b$a */
        public static final class a implements InterfaceC14000f {

            /* renamed from: a */
            public final InterfaceC23238e f69220a;

            public a(InterfaceC23238e interfaceC23238e) {
                this.f69220a = interfaceC23238e;
            }

            @Override // ia0.InterfaceC15348a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC14063c get() {
                return (InterfaceC14063c) AbstractC13999e.m49568d(this.f69220a.mo15180k());
            }
        }

        /* renamed from: yk.a$b$b, reason: collision with other inner class name */
        public static final class C23870b implements InterfaceC14000f {

            /* renamed from: a */
            public final InterfaceC23238e f69221a;

            public C23870b(InterfaceC23238e interfaceC23238e) {
                this.f69221a = interfaceC23238e;
            }

            @Override // ia0.InterfaceC15348a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC3422k get() {
                return (InterfaceC3422k) AbstractC13999e.m49568d(this.f69221a.mo15179f());
            }
        }

        /* renamed from: yk.a$b$c */
        public static final class c implements InterfaceC14000f {

            /* renamed from: a */
            public final InterfaceC23238e f69222a;

            public c(InterfaceC23238e interfaceC23238e) {
                this.f69222a = interfaceC23238e;
            }

            @Override // ia0.InterfaceC15348a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC5757b get() {
                return (InterfaceC5757b) AbstractC13999e.m49568d(this.f69222a.mo15178b());
            }
        }

        /* renamed from: yk.a$b$d */
        public static final class d implements InterfaceC14000f {

            /* renamed from: a */
            public final InterfaceC23238e f69223a;

            public d(InterfaceC23238e interfaceC23238e) {
                this.f69223a = interfaceC23238e;
            }

            @Override // ia0.InterfaceC15348a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC22258c get() {
                return (InterfaceC22258c) AbstractC13999e.m49568d(this.f69223a.mo15177a());
            }
        }

        public b(InterfaceC23238e interfaceC23238e) {
            m73586b(interfaceC23238e);
        }

        @Override // p784yk.InterfaceC23236c
        /* renamed from: a */
        public void mo73585a(EnterPhoneV2Fragment enterPhoneV2Fragment) {
            m73587c(enterPhoneV2Fragment);
        }

        /* renamed from: b */
        public final void m73586b(InterfaceC23238e interfaceC23238e) {
            this.f69214b = new C23870b(interfaceC23238e);
            this.f69215c = new c(interfaceC23238e);
            this.f69216d = new d(interfaceC23238e);
            a aVar = new a(interfaceC23238e);
            this.f69217e = aVar;
            C7011k c7011kM26726a = C7011k.m26726a(this.f69214b, this.f69215c, this.f69216d, aVar);
            this.f69218f = c7011kM26726a;
            this.f69219g = C7012l.m26729b(c7011kM26726a);
        }

        /* renamed from: c */
        public final EnterPhoneV2Fragment m73587c(EnterPhoneV2Fragment enterPhoneV2Fragment) {
            AbstractC7008h.m26721a(enterPhoneV2Fragment, (C7010j.a) this.f69219g.get());
            return enterPhoneV2Fragment;
        }
    }

    /* renamed from: a */
    public static InterfaceC23236c.a m73582a() {
        return new a();
    }
}
