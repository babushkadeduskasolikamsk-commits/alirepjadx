package ae;

import com.aliexpress.aer.change.data.repositories.InterfaceC4634a;
import com.aliexpress.aer.change.data.repositories.InterfaceC4635b;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.InterfaceC4687a;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.InterfaceC6841l;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC14000f;
import de.InterfaceC14020h;
import ie.C15380b;
import ie.C15381c;
import ke.C17755b;
import p040bl.InterfaceC3416e;
import p040bl.InterfaceC3419h;
import p160dl.InterfaceC14061a;
import p160dl.InterfaceC14062b;
import uk.InterfaceC22258c;

/* renamed from: ae.r */
/* loaded from: classes4.dex */
public abstract class AbstractC0201r {

    /* renamed from: ae.r$a */
    public static final class a {

        /* renamed from: a */
        public C0185b f463a;

        /* renamed from: a */
        public InterfaceC0184a m650a() {
            AbstractC13999e.m49565a(this.f463a, C0185b.class);
            return new b(this.f463a);
        }

        /* renamed from: b */
        public a m651b(C0185b c0185b) {
            this.f463a = (C0185b) AbstractC13999e.m49566b(c0185b);
            return this;
        }

        public a() {
        }
    }

    /* renamed from: ae.r$b */
    public static final class b implements InterfaceC0184a {

        /* renamed from: a */
        public final C0185b f464a;

        /* renamed from: b */
        public final b f465b = this;

        /* renamed from: c */
        public InterfaceC14000f f466c;

        /* renamed from: d */
        public InterfaceC14000f f467d;

        /* renamed from: e */
        public InterfaceC14000f f468e;

        /* renamed from: f */
        public InterfaceC14000f f469f;

        /* renamed from: g */
        public InterfaceC14000f f470g;

        /* renamed from: h */
        public InterfaceC14000f f471h;

        /* renamed from: i */
        public InterfaceC14000f f472i;

        /* renamed from: j */
        public C15380b f473j;

        /* renamed from: k */
        public InterfaceC14000f f474k;

        public b(C0185b c0185b) {
            this.f464a = c0185b;
            m662k(c0185b);
        }

        @Override // p748xk.InterfaceC23014e
        /* renamed from: a */
        public InterfaceC22258c mo652a() {
            C0185b c0185b = this.f464a;
            return AbstractC0196m.m638a(c0185b, C0188e.m625c(c0185b));
        }

        @Override // p748xk.InterfaceC23014e
        /* renamed from: b */
        public InterfaceC14062b mo653b() {
            return AbstractC0192i.m634a(this.f464a);
        }

        @Override // p057ce.InterfaceC3668c
        /* renamed from: c */
        public InterfaceC14020h mo654c() {
            return AbstractC0187d.m623a(this.f464a);
        }

        @Override // p712wk.InterfaceC22777e
        /* renamed from: d */
        public InterfaceC6841l mo655d() {
            return (InterfaceC6841l) this.f474k.get();
        }

        @Override // p712wk.InterfaceC22777e
        /* renamed from: e */
        public InterfaceC14061a mo656e() {
            return AbstractC0197n.m639a(this.f464a);
        }

        @Override // p748xk.InterfaceC23014e
        /* renamed from: f */
        public InterfaceC3419h mo657f() {
            return AbstractC0193j.m635a(this.f464a);
        }

        @Override // p057ce.InterfaceC3668c
        /* renamed from: g */
        public InterfaceC4687a mo658g() {
            return AbstractC0186c.m622a(this.f464a);
        }

        @Override // p057ce.InterfaceC3668c
        /* renamed from: h */
        public InterfaceC4635b mo659h() {
            C0185b c0185b = this.f464a;
            return AbstractC0195l.m637a(c0185b, C0188e.m625c(c0185b));
        }

        @Override // p712wk.InterfaceC22777e
        /* renamed from: i */
        public InterfaceC3416e mo660i() {
            return AbstractC0191h.m633a(this.f464a);
        }

        @Override // p057ce.InterfaceC3668c
        /* renamed from: j */
        public InterfaceC4634a mo661j() {
            C0185b c0185b = this.f464a;
            return AbstractC0194k.m636a(c0185b, C0188e.m625c(c0185b));
        }

        /* renamed from: k */
        public final void m662k(C0185b c0185b) {
            C0188e c0188eM624a = C0188e.m624a(c0185b);
            this.f466c = c0188eM624a;
            this.f467d = C0200q.m646a(c0185b, c0188eM624a);
            C0199p c0199pM643a = C0199p.m643a(c0185b, this.f466c);
            this.f468e = c0199pM643a;
            this.f469f = C17755b.m57780a(this.f467d, c0199pM643a);
            this.f470g = C0198o.m640a(c0185b, this.f466c);
            this.f471h = C0190g.m630a(c0185b);
            C0189f c0189fM627a = C0189f.m627a(c0185b);
            this.f472i = c0189fM627a;
            C15380b c15380bM53420a = C15380b.m53420a(this.f469f, this.f470g, this.f471h, c0189fM627a);
            this.f473j = c15380bM53420a;
            this.f474k = C15381c.m53423c(c15380bM53420a);
        }
    }

    /* renamed from: a */
    public static a m649a() {
        return new a();
    }
}
