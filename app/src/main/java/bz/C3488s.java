package bz;

import p797yy.AbstractC23272d;
import p797yy.C23271c;
import p797yy.InterfaceC23275g;
import p797yy.InterfaceC23276h;
import p797yy.InterfaceC23278j;

/* renamed from: bz.s */
/* loaded from: classes.dex */
public final class C3488s implements InterfaceC23276h {

    /* renamed from: a */
    public final AbstractC3485p f12147a;

    /* renamed from: b */
    public final String f12148b;

    /* renamed from: c */
    public final C23271c f12149c;

    /* renamed from: d */
    public final InterfaceC23275g f12150d;

    /* renamed from: e */
    public final InterfaceC3489t f12151e;

    public C3488s(AbstractC3485p abstractC3485p, String str, C23271c c23271c, InterfaceC23275g interfaceC23275g, InterfaceC3489t interfaceC3489t) {
        this.f12147a = abstractC3485p;
        this.f12148b = str;
        this.f12149c = c23271c;
        this.f12150d = interfaceC23275g;
        this.f12151e = interfaceC3489t;
    }

    /* renamed from: c */
    public static /* synthetic */ void m15445c(Exception exc) {
    }

    @Override // p797yy.InterfaceC23276h
    /* renamed from: a */
    public void mo15446a(AbstractC23272d abstractC23272d) {
        mo15447b(abstractC23272d, new InterfaceC23278j() { // from class: bz.r
            @Override // p797yy.InterfaceC23278j
            /* renamed from: a */
            public final void mo15444a(Exception exc) {
                C3488s.m15445c(exc);
            }
        });
    }

    @Override // p797yy.InterfaceC23276h
    /* renamed from: b */
    public void mo15447b(AbstractC23272d abstractC23272d, InterfaceC23278j interfaceC23278j) {
        this.f12151e.mo15449a(AbstractC3484o.m15438a().mo15404e(this.f12147a).mo15402c(abstractC23272d).mo15405f(this.f12148b).mo15403d(this.f12150d).mo15401b(this.f12149c).mo15400a(), interfaceC23278j);
    }

    /* renamed from: d */
    public AbstractC3485p m15448d() {
        return this.f12147a;
    }
}
