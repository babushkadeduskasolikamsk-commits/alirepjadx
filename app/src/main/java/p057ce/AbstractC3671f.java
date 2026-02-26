package p057ce;

import com.aliexpress.aer.change.data.repositories.InterfaceC4634a;
import com.aliexpress.aer.change.data.repositories.InterfaceC4635b;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.AbstractC4695i;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.C4698l;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Fragment;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.InterfaceC4687a;
import dagger.internal.AbstractC13999e;
import dagger.internal.C13996b;
import dagger.internal.InterfaceC14000f;
import de.InterfaceC14020h;
import p057ce.InterfaceC3666a;

/* renamed from: ce.f */
/* loaded from: classes4.dex */
public abstract class AbstractC3671f {

    /* renamed from: ce.f$a */
    public static final class a implements InterfaceC3666a.a {

        /* renamed from: a */
        public InterfaceC3668c f12529a;

        @Override // p057ce.InterfaceC3666a.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a mo15879a(InterfaceC3668c interfaceC3668c) {
            this.f12529a = (InterfaceC3668c) AbstractC13999e.m49566b(interfaceC3668c);
            return this;
        }

        @Override // p057ce.InterfaceC3666a.a
        public InterfaceC3666a build() {
            AbstractC13999e.m49565a(this.f12529a, InterfaceC3668c.class);
            return new b(this.f12529a);
        }

        public a() {
        }
    }

    /* renamed from: ce.f$b */
    public static final class b implements InterfaceC3666a {

        /* renamed from: a */
        public final b f12530a = this;

        /* renamed from: b */
        public InterfaceC14000f f12531b;

        /* renamed from: c */
        public InterfaceC14000f f12532c;

        /* renamed from: d */
        public InterfaceC14000f f12533d;

        /* renamed from: e */
        public InterfaceC14000f f12534e;

        /* renamed from: f */
        public InterfaceC14000f f12535f;

        /* renamed from: ce.f$b$a */
        public static final class a implements InterfaceC14000f {

            /* renamed from: a */
            public final InterfaceC3668c f12536a;

            public a(InterfaceC3668c interfaceC3668c) {
                this.f12536a = interfaceC3668c;
            }

            @Override // ia0.InterfaceC15348a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC4687a get() {
                return (InterfaceC4687a) AbstractC13999e.m49568d(this.f12536a.mo658g());
            }
        }

        /* renamed from: ce.f$b$b, reason: collision with other inner class name */
        public static final class C23531b implements InterfaceC14000f {

            /* renamed from: a */
            public final InterfaceC3668c f12537a;

            public C23531b(InterfaceC3668c interfaceC3668c) {
                this.f12537a = interfaceC3668c;
            }

            @Override // ia0.InterfaceC15348a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC4634a get() {
                return (InterfaceC4634a) AbstractC13999e.m49568d(this.f12537a.mo661j());
            }
        }

        /* renamed from: ce.f$b$c */
        public static final class c implements InterfaceC14000f {

            /* renamed from: a */
            public final InterfaceC3668c f12538a;

            public c(InterfaceC3668c interfaceC3668c) {
                this.f12538a = interfaceC3668c;
            }

            @Override // ia0.InterfaceC15348a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC4635b get() {
                return (InterfaceC4635b) AbstractC13999e.m49568d(this.f12538a.mo659h());
            }
        }

        /* renamed from: ce.f$b$d */
        public static final class d implements InterfaceC14000f {

            /* renamed from: a */
            public final InterfaceC3668c f12539a;

            public d(InterfaceC3668c interfaceC3668c) {
                this.f12539a = interfaceC3668c;
            }

            @Override // ia0.InterfaceC15348a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC14020h get() {
                return (InterfaceC14020h) AbstractC13999e.m49568d(this.f12539a.mo654c());
            }
        }

        public b(InterfaceC3668c interfaceC3668c) {
            m15886b(interfaceC3668c);
        }

        @Override // p057ce.InterfaceC3666a
        /* renamed from: a */
        public void mo15878a(ChooseVerificationMethodV2Fragment chooseVerificationMethodV2Fragment) {
            m15887c(chooseVerificationMethodV2Fragment);
        }

        /* renamed from: b */
        public final void m15886b(InterfaceC3668c interfaceC3668c) {
            this.f12531b = new d(interfaceC3668c);
            this.f12532c = new C23531b(interfaceC3668c);
            this.f12533d = new c(interfaceC3668c);
            a aVar = new a(interfaceC3668c);
            this.f12534e = aVar;
            this.f12535f = C4698l.m19633a(this.f12531b, this.f12532c, this.f12533d, aVar);
        }

        /* renamed from: c */
        public final ChooseVerificationMethodV2Fragment m15887c(ChooseVerificationMethodV2Fragment chooseVerificationMethodV2Fragment) {
            AbstractC4695i.m19630a(chooseVerificationMethodV2Fragment, C13996b.m49556b(this.f12535f));
            return chooseVerificationMethodV2Fragment;
        }
    }

    /* renamed from: a */
    public static InterfaceC3666a.a m15884a() {
        return new a();
    }
}
