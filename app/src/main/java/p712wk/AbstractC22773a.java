package p712wk;

import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.AbstractC6839j;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.ConfirmCodeFreshFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.InterfaceC6841l;
import com.aliexpress.aer.login.p077ui.tools.p079ui.credentialsSuccessChange.AbstractC6923e;
import com.aliexpress.aer.login.p077ui.tools.p079ui.credentialsSuccessChange.C6925g;
import com.aliexpress.aer.login.p077ui.tools.p079ui.credentialsSuccessChange.CredentialsSuccessChangeFragment;
import dagger.internal.AbstractC13999e;
import dagger.internal.C13996b;
import dagger.internal.InterfaceC14000f;
import p040bl.InterfaceC3416e;
import p160dl.InterfaceC14061a;
import p712wk.InterfaceC22775c;

/* renamed from: wk.a */
/* loaded from: classes4.dex */
public abstract class AbstractC22773a {

    /* renamed from: wk.a$a */
    public static final class a implements InterfaceC22775c.a {

        /* renamed from: a */
        public InterfaceC22777e f67625a;

        @Override // p712wk.InterfaceC22775c.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a mo72422a(InterfaceC22777e interfaceC22777e) {
            this.f67625a = (InterfaceC22777e) AbstractC13999e.m49566b(interfaceC22777e);
            return this;
        }

        @Override // p712wk.InterfaceC22775c.a
        public InterfaceC22775c build() {
            AbstractC13999e.m49565a(this.f67625a, InterfaceC22777e.class);
            return new b(this.f67625a);
        }

        public a() {
        }
    }

    /* renamed from: wk.a$b */
    public static final class b implements InterfaceC22775c {

        /* renamed from: a */
        public final InterfaceC22777e f67626a;

        /* renamed from: b */
        public final b f67627b = this;

        /* renamed from: c */
        public InterfaceC14000f f67628c;

        /* renamed from: d */
        public InterfaceC14000f f67629d;

        /* renamed from: e */
        public InterfaceC14000f f67630e;

        /* renamed from: wk.a$b$a */
        public static final class a implements InterfaceC14000f {

            /* renamed from: a */
            public final InterfaceC22777e f67631a;

            public a(InterfaceC22777e interfaceC22777e) {
                this.f67631a = interfaceC22777e;
            }

            @Override // ia0.InterfaceC15348a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC14061a get() {
                return (InterfaceC14061a) AbstractC13999e.m49568d(this.f67631a.mo656e());
            }
        }

        /* renamed from: wk.a$b$b, reason: collision with other inner class name */
        public static final class C23852b implements InterfaceC14000f {

            /* renamed from: a */
            public final InterfaceC22777e f67632a;

            public C23852b(InterfaceC22777e interfaceC22777e) {
                this.f67632a = interfaceC22777e;
            }

            @Override // ia0.InterfaceC15348a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC3416e get() {
                return (InterfaceC3416e) AbstractC13999e.m49568d(this.f67632a.mo660i());
            }
        }

        public b(InterfaceC22777e interfaceC22777e) {
            this.f67626a = interfaceC22777e;
            m72426c(interfaceC22777e);
        }

        @Override // p712wk.InterfaceC22775c
        /* renamed from: a */
        public void mo72424a(CredentialsSuccessChangeFragment credentialsSuccessChangeFragment) {
            m72428e(credentialsSuccessChangeFragment);
        }

        @Override // p712wk.InterfaceC22775c
        /* renamed from: b */
        public void mo72425b(ConfirmCodeFreshFragment confirmCodeFreshFragment) {
            m72427d(confirmCodeFreshFragment);
        }

        /* renamed from: c */
        public final void m72426c(InterfaceC22777e interfaceC22777e) {
            this.f67628c = new C23852b(interfaceC22777e);
            a aVar = new a(interfaceC22777e);
            this.f67629d = aVar;
            this.f67630e = C6925g.m26457a(this.f67628c, aVar);
        }

        /* renamed from: d */
        public final ConfirmCodeFreshFragment m72427d(ConfirmCodeFreshFragment confirmCodeFreshFragment) {
            AbstractC6839j.m26221a(confirmCodeFreshFragment, (InterfaceC6841l) AbstractC13999e.m49568d(this.f67626a.mo655d()));
            return confirmCodeFreshFragment;
        }

        /* renamed from: e */
        public final CredentialsSuccessChangeFragment m72428e(CredentialsSuccessChangeFragment credentialsSuccessChangeFragment) {
            AbstractC6923e.m26454a(credentialsSuccessChangeFragment, C13996b.m49556b(this.f67630e));
            return credentialsSuccessChangeFragment;
        }
    }

    /* renamed from: a */
    public static InterfaceC22775c.a m72421a() {
        return new a();
    }
}
