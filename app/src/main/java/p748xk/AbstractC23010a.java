package p748xk;

import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2.AbstractC6961f;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2.C6963h;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2.C6964i;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2.C6965j;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2.EnterEmailV2Fragment;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC14000f;
import p040bl.InterfaceC3419h;
import p160dl.InterfaceC14062b;
import p748xk.InterfaceC23012c;
import uk.InterfaceC22258c;

/* renamed from: xk.a */
/* loaded from: classes4.dex */
public abstract class AbstractC23010a {

    /* renamed from: xk.a$a */
    public static final class a implements InterfaceC23012c.a {

        /* renamed from: a */
        public InterfaceC23014e f68303a;

        @Override // p748xk.InterfaceC23012c.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a mo72892a(InterfaceC23014e interfaceC23014e) {
            this.f68303a = (InterfaceC23014e) AbstractC13999e.m49566b(interfaceC23014e);
            return this;
        }

        @Override // p748xk.InterfaceC23012c.a
        public InterfaceC23012c build() {
            AbstractC13999e.m49565a(this.f68303a, InterfaceC23014e.class);
            return new b(this.f68303a);
        }

        public a() {
        }
    }

    /* renamed from: xk.a$b */
    public static final class b implements InterfaceC23012c {

        /* renamed from: a */
        public final b f68304a = this;

        /* renamed from: b */
        public InterfaceC14000f f68305b;

        /* renamed from: c */
        public InterfaceC14000f f68306c;

        /* renamed from: d */
        public InterfaceC14000f f68307d;

        /* renamed from: e */
        public C6964i f68308e;

        /* renamed from: f */
        public InterfaceC14000f f68309f;

        /* renamed from: xk.a$b$a */
        public static final class a implements InterfaceC14000f {

            /* renamed from: a */
            public final InterfaceC23014e f68310a;

            public a(InterfaceC23014e interfaceC23014e) {
                this.f68310a = interfaceC23014e;
            }

            @Override // ia0.InterfaceC15348a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC14062b get() {
                return (InterfaceC14062b) AbstractC13999e.m49568d(this.f68310a.mo653b());
            }
        }

        /* renamed from: xk.a$b$b, reason: collision with other inner class name */
        public static final class C23855b implements InterfaceC14000f {

            /* renamed from: a */
            public final InterfaceC23014e f68311a;

            public C23855b(InterfaceC23014e interfaceC23014e) {
                this.f68311a = interfaceC23014e;
            }

            @Override // ia0.InterfaceC15348a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC3419h get() {
                return (InterfaceC3419h) AbstractC13999e.m49568d(this.f68311a.mo657f());
            }
        }

        /* renamed from: xk.a$b$c */
        public static final class c implements InterfaceC14000f {

            /* renamed from: a */
            public final InterfaceC23014e f68312a;

            public c(InterfaceC23014e interfaceC23014e) {
                this.f68312a = interfaceC23014e;
            }

            @Override // ia0.InterfaceC15348a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC22258c get() {
                return (InterfaceC22258c) AbstractC13999e.m49568d(this.f68312a.mo652a());
            }
        }

        public b(InterfaceC23014e interfaceC23014e) {
            m72895b(interfaceC23014e);
        }

        @Override // p748xk.InterfaceC23012c
        /* renamed from: a */
        public void mo72894a(EnterEmailV2Fragment enterEmailV2Fragment) {
            m72896c(enterEmailV2Fragment);
        }

        /* renamed from: b */
        public final void m72895b(InterfaceC23014e interfaceC23014e) {
            this.f68305b = new C23855b(interfaceC23014e);
            this.f68306c = new c(interfaceC23014e);
            a aVar = new a(interfaceC23014e);
            this.f68307d = aVar;
            C6964i c6964iM26575a = C6964i.m26575a(this.f68305b, this.f68306c, aVar);
            this.f68308e = c6964iM26575a;
            this.f68309f = C6965j.m26578b(c6964iM26575a);
        }

        /* renamed from: c */
        public final EnterEmailV2Fragment m72896c(EnterEmailV2Fragment enterEmailV2Fragment) {
            AbstractC6961f.m26570a(enterEmailV2Fragment, (C6963h.a) this.f68309f.get());
            return enterEmailV2Fragment;
        }
    }

    /* renamed from: a */
    public static InterfaceC23012c.a m72891a() {
        return new a();
    }
}
