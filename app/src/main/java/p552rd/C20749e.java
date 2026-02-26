package p552rd;

import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;

/* renamed from: rd.e */
/* loaded from: classes4.dex */
public final class C20749e implements InterfaceC13997c {

    /* renamed from: a */
    public final C20746b f61326a;

    public C20749e(C20746b c20746b) {
        this.f61326a = c20746b;
    }

    /* renamed from: a */
    public static C20749e m66452a(C20746b c20746b) {
        return new C20749e(c20746b);
    }

    /* renamed from: c */
    public static ConfirmCodeAnalytics m66453c(C20746b c20746b) {
        return (ConfirmCodeAnalytics) AbstractC13999e.m49569e(c20746b.m66436c());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConfirmCodeAnalytics get() {
        return m66453c(this.f61326a);
    }
}
