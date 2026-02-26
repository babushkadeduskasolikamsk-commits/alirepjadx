package ae;

import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;

/* renamed from: ae.f */
/* loaded from: classes4.dex */
public final class C0189f implements InterfaceC13997c {

    /* renamed from: a */
    public final C0185b f455a;

    public C0189f(C0185b c0185b) {
        this.f455a = c0185b;
    }

    /* renamed from: a */
    public static C0189f m627a(C0185b c0185b) {
        return new C0189f(c0185b);
    }

    /* renamed from: c */
    public static ConfirmCodeAnalytics m628c(C0185b c0185b) {
        return (ConfirmCodeAnalytics) AbstractC13999e.m49569e(c0185b.m610d());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConfirmCodeAnalytics get() {
        return m628c(this.f455a);
    }
}
