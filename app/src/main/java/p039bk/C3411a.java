package p039bk;

import ii0.C15403c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import summer.android.SummerViewModelNotProvidedException;

/* renamed from: bk.a */
/* loaded from: classes4.dex */
public final class C3411a {

    /* renamed from: a */
    public C15403c f11984a;

    /* renamed from: b */
    public boolean f11985b;

    /* renamed from: c */
    public boolean f11986c;

    /* renamed from: a */
    public final C15403c m15254a(Object obj, Function0 createViewModel) {
        Intrinsics.checkNotNullParameter(createViewModel, "createViewModel");
        C15403c c15403c = new C15403c(createViewModel, obj);
        this.f11984a = c15403c;
        return c15403c;
    }

    /* renamed from: b */
    public final void m15255b() {
        m15260g().m53472c();
        this.f11985b = true;
    }

    /* renamed from: c */
    public final void m15256c() {
        C15403c c15403c = this.f11984a;
        if (c15403c != null) {
            c15403c.m53476h();
        }
        this.f11985b = false;
        this.f11986c = false;
    }

    /* renamed from: d */
    public final void m15257d() {
        C15403c c15403c = this.f11984a;
        if (c15403c != null) {
            c15403c.m53477i();
        }
    }

    /* renamed from: e */
    public final void m15258e() {
        C15403c c15403cM15260g = m15260g();
        if (this.f11985b) {
            c15403cM15260g.m53475f();
            this.f11985b = false;
            this.f11986c = true;
        }
        if (this.f11986c) {
            c15403cM15260g.m53474e();
        }
    }

    /* renamed from: f */
    public final void m15259f() {
        C15403c c15403c = this.f11984a;
        if (c15403c != null) {
            c15403c.m53477i();
        }
    }

    /* renamed from: g */
    public final C15403c m15260g() {
        C15403c c15403c = this.f11984a;
        if (c15403c != null) {
            return c15403c;
        }
        throw new SummerViewModelNotProvidedException();
    }
}
