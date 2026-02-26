package be;

import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;

/* renamed from: be.f */
/* loaded from: classes4.dex */
public final class C3361f implements InterfaceC13997c {

    /* renamed from: a */
    public final C3357b f11883a;

    public C3361f(C3357b c3357b) {
        this.f11883a = c3357b;
    }

    /* renamed from: a */
    public static C3361f m15152a(C3357b c3357b) {
        return new C3361f(c3357b);
    }

    /* renamed from: c */
    public static ConfirmCodeAnalytics m15153c(C3357b c3357b) {
        return (ConfirmCodeAnalytics) AbstractC13999e.m49569e(c3357b.m15135d());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConfirmCodeAnalytics get() {
        return m15153c(this.f11883a);
    }
}
