package p515qd;

import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;

/* renamed from: qd.e */
/* loaded from: classes4.dex */
public final class C20452e implements InterfaceC13997c {

    /* renamed from: a */
    public final C20449b f60170a;

    public C20452e(C20449b c20449b) {
        this.f60170a = c20449b;
    }

    /* renamed from: a */
    public static C20452e m65425a(C20449b c20449b) {
        return new C20452e(c20449b);
    }

    /* renamed from: c */
    public static ConfirmCodeAnalytics m65426c(C20449b c20449b) {
        return (ConfirmCodeAnalytics) AbstractC13999e.m49569e(c20449b.m65410c());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConfirmCodeAnalytics get() {
        return m65426c(this.f60170a);
    }
}
