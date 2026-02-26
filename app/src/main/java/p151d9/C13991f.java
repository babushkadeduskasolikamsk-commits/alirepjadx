package p151d9;

import p151d9.C13990e;
import p808z8.C23353d;

/* renamed from: d9.f */
/* loaded from: classes4.dex */
public class C13991f {

    /* renamed from: f */
    public static C13991f f41494f;

    /* renamed from: d */
    public boolean f41498d = false;

    /* renamed from: e */
    public boolean f41499e = false;

    /* renamed from: a */
    public C13986a f41495a = new C13986a();

    /* renamed from: b */
    public C13989d f41496b = new C13989d();

    /* renamed from: c */
    public C13990e f41497c = new C13990e();

    /* renamed from: b */
    public static synchronized C13991f m49541b() {
        try {
            if (f41494f == null) {
                f41494f = new C13991f();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f41494f;
    }

    /* renamed from: a */
    public C13990e.a m49542a() {
        return this.f41497c.m49535a();
    }

    /* renamed from: c */
    public boolean m49543c() {
        if (this.f41498d || this.f41495a.m49525b() || m49542a() == null) {
            return false;
        }
        int iM49526a = AbstractC13987b.m49526a();
        if (iM49526a == 2) {
            return true;
        }
        if (iM49526a == 3) {
            return this.f41496b.m49534b();
        }
        return false;
    }

    /* renamed from: d */
    public boolean m49544d() {
        return this.f41499e;
    }

    /* renamed from: e */
    public void m49545e() {
        C23353d.m73898h().m73905k("close_detect_ipv6", this.f41495a);
        C23353d.m73898h().m73905k("sample_ipv6", this.f41496b);
    }

    /* renamed from: f */
    public void m49546f(boolean z11, int i11, long j11) {
        AbstractC13988c.m49531c(z11, i11, j11);
        if (z11 || !this.f41499e) {
            return;
        }
        this.f41498d = true;
        m49547g(false);
        AbstractC13988c.m49530b(i11, j11);
    }

    /* renamed from: g */
    public void m49547g(boolean z11) {
        this.f41499e = z11;
    }
}
