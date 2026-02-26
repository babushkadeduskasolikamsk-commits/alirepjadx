package be;

import com.aliexpress.aer.change.data.repositories.InterfaceC4634a;
import com.aliexpress.aer.change.data.repositories.InterfaceC4635b;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.InterfaceC4687a;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.InterfaceC6841l;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC14000f;
import de.InterfaceC14020h;
import ie.C15380b;
import ie.C15381c;
import ke.C17755b;
import lk.AbstractC18942b;
import lk.C18941a;
import p040bl.InterfaceC3416e;
import p040bl.InterfaceC3422k;
import p160dl.InterfaceC14061a;
import p160dl.InterfaceC14063c;
import uk.InterfaceC22258c;

/* renamed from: be.r */
/* loaded from: classes4.dex */
public abstract class AbstractC3373r {

    /* renamed from: be.r$a */
    public static final class a {

        /* renamed from: a */
        public C3357b f11891a;

        /* renamed from: b */
        public C18941a f11892b;

        /* renamed from: a */
        public InterfaceC3356a m15175a() {
            AbstractC13999e.m49565a(this.f11891a, C3357b.class);
            if (this.f11892b == null) {
                this.f11892b = new C18941a();
            }
            return new b(this.f11891a, this.f11892b);
        }

        /* renamed from: b */
        public a m15176b(C3357b c3357b) {
            this.f11891a = (C3357b) AbstractC13999e.m49566b(c3357b);
            return this;
        }

        public a() {
        }
    }

    /* renamed from: be.r$b */
    public static final class b implements InterfaceC3356a {

        /* renamed from: a */
        public final C3357b f11893a;

        /* renamed from: b */
        public final C18941a f11894b;

        /* renamed from: c */
        public final b f11895c = this;

        /* renamed from: d */
        public InterfaceC14000f f11896d;

        /* renamed from: e */
        public InterfaceC14000f f11897e;

        /* renamed from: f */
        public InterfaceC14000f f11898f;

        /* renamed from: g */
        public InterfaceC14000f f11899g;

        /* renamed from: h */
        public InterfaceC14000f f11900h;

        /* renamed from: i */
        public InterfaceC14000f f11901i;

        /* renamed from: j */
        public InterfaceC14000f f11902j;

        /* renamed from: k */
        public C15380b f11903k;

        /* renamed from: l */
        public InterfaceC14000f f11904l;

        public b(C3357b c3357b, C18941a c18941a) {
            this.f11893a = c3357b;
            this.f11894b = c18941a;
            m15181l(c3357b, c18941a);
        }

        @Override // p784yk.InterfaceC23238e
        /* renamed from: a */
        public InterfaceC22258c mo15177a() {
            C3357b c3357b = this.f11893a;
            return AbstractC3369n.m15164a(c3357b, C3360e.m15150c(c3357b));
        }

        @Override // p784yk.InterfaceC23238e
        /* renamed from: b */
        public InterfaceC5757b mo15178b() {
            return AbstractC18942b.m60838a(this.f11894b);
        }

        @Override // p057ce.InterfaceC3668c
        /* renamed from: c */
        public InterfaceC14020h mo654c() {
            return AbstractC3359d.m15148a(this.f11893a);
        }

        @Override // p712wk.InterfaceC22777e
        /* renamed from: d */
        public InterfaceC6841l mo655d() {
            return (InterfaceC6841l) this.f11904l.get();
        }

        @Override // p712wk.InterfaceC22777e
        /* renamed from: e */
        public InterfaceC14061a mo656e() {
            return AbstractC3363h.m15158a(this.f11893a);
        }

        @Override // p784yk.InterfaceC23238e
        /* renamed from: f */
        public InterfaceC3422k mo15179f() {
            return AbstractC3366k.m15161a(this.f11893a);
        }

        @Override // p057ce.InterfaceC3668c
        /* renamed from: g */
        public InterfaceC4687a mo658g() {
            return AbstractC3358c.m15147a(this.f11893a);
        }

        @Override // p057ce.InterfaceC3668c
        /* renamed from: h */
        public InterfaceC4635b mo659h() {
            C3357b c3357b = this.f11893a;
            return AbstractC3368m.m15163a(c3357b, C3360e.m15150c(c3357b));
        }

        @Override // p712wk.InterfaceC22777e
        /* renamed from: i */
        public InterfaceC3416e mo660i() {
            return AbstractC3364i.m15159a(this.f11893a);
        }

        @Override // p057ce.InterfaceC3668c
        /* renamed from: j */
        public InterfaceC4634a mo661j() {
            C3357b c3357b = this.f11893a;
            return AbstractC3367l.m15162a(c3357b, C3360e.m15150c(c3357b));
        }

        @Override // p784yk.InterfaceC23238e
        /* renamed from: k */
        public InterfaceC14063c mo15180k() {
            return AbstractC3365j.m15160a(this.f11893a);
        }

        /* renamed from: l */
        public final void m15181l(C3357b c3357b, C18941a c18941a) {
            C3360e c3360eM15149a = C3360e.m15149a(c3357b);
            this.f11896d = c3360eM15149a;
            this.f11897e = C3372q.m15171a(c3357b, c3360eM15149a);
            C3371p c3371pM15168a = C3371p.m15168a(c3357b, this.f11896d);
            this.f11898f = c3371pM15168a;
            this.f11899g = C17755b.m57780a(this.f11897e, c3371pM15168a);
            this.f11900h = C3370o.m15165a(c3357b, this.f11896d);
            this.f11901i = C3362g.m15155a(c3357b);
            C3361f c3361fM15152a = C3361f.m15152a(c3357b);
            this.f11902j = c3361fM15152a;
            C15380b c15380bM53420a = C15380b.m53420a(this.f11899g, this.f11900h, this.f11901i, c3361fM15152a);
            this.f11903k = c15380bM53420a;
            this.f11904l = C15381c.m53423c(c15380bM53420a);
        }
    }

    /* renamed from: a */
    public static a m15174a() {
        return new a();
    }
}
