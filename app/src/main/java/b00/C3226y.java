package b00;

import a00.C0013d;
import android.app.Activity;
import androidx.collection.C1379b;
import com.google.android.gms.common.ConnectionResult;
import d00.AbstractC13910m;

/* renamed from: b00.y */
/* loaded from: classes5.dex */
public final class C3226y extends AbstractDialogInterfaceOnCancelListenerC3189o2 {

    /* renamed from: f */
    public final C1379b f11617f;

    /* renamed from: g */
    public final C3150f f11618g;

    public C3226y(InterfaceC3166j interfaceC3166j, C3150f c3150f, C0013d c0013d) {
        super(interfaceC3166j, c0013d);
        this.f11617f = new C1379b();
        this.f11618g = c3150f;
        this.f11446a.mo14602a1("ConnectionlessLifecycleHelper", this);
    }

    /* renamed from: t */
    public static void m14886t(Activity activity, C3150f c3150f, C3133b c3133b) {
        InterfaceC3166j interfaceC3166jM14720c = AbstractC3162i.m14720c(activity);
        C3226y c3226y = (C3226y) interfaceC3166jM14720c.mo14601X("ConnectionlessLifecycleHelper", C3226y.class);
        if (c3226y == null) {
            c3226y = new C3226y(interfaceC3166jM14720c, c3150f, C0013d.m8p());
        }
        AbstractC13910m.m49336m(c3133b, "ApiKey cannot be null");
        c3226y.f11617f.add(c3133b);
        c3150f.m14693q(c3226y);
    }

    @Override // b00.AbstractC3162i
    /* renamed from: h */
    public final void mo14727h() {
        super.mo14727h();
        m14888v();
    }

    @Override // b00.AbstractDialogInterfaceOnCancelListenerC3189o2, b00.AbstractC3162i
    /* renamed from: j */
    public final void mo14729j() {
        super.mo14729j();
        m14888v();
    }

    @Override // b00.AbstractDialogInterfaceOnCancelListenerC3189o2, b00.AbstractC3162i
    /* renamed from: k */
    public final void mo14730k() {
        super.mo14730k();
        this.f11618g.m14694r(this);
    }

    @Override // b00.AbstractDialogInterfaceOnCancelListenerC3189o2
    /* renamed from: o */
    public final void mo14744o(ConnectionResult connectionResult, int i11) {
        this.f11618g.m14675A(connectionResult, i11);
    }

    @Override // b00.AbstractDialogInterfaceOnCancelListenerC3189o2
    /* renamed from: p */
    public final void mo14745p() {
        this.f11618g.m14696t();
    }

    /* renamed from: u */
    public final C1379b m14887u() {
        return this.f11617f;
    }

    /* renamed from: v */
    public final void m14888v() {
        if (this.f11617f.isEmpty()) {
            return;
        }
        this.f11618g.m14693q(this);
    }
}
