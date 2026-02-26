package io.appmetrica.analytics.impl;

import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;

/* renamed from: io.appmetrica.analytics.impl.Ff */
/* loaded from: classes6.dex */
public final class C15625Ff implements InstallReferrerStateListener {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC15916Rf f46108a;

    /* renamed from: b */
    public final /* synthetic */ C15675Hf f46109b;

    public C15625Ff(C15675Hf c15675Hf, InterfaceC15916Rf interfaceC15916Rf) {
        this.f46109b = c15675Hf;
        this.f46108a = interfaceC15916Rf;
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public final void onInstallReferrerServiceDisconnected() {
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public final void onInstallReferrerSetupFinished(int i11) {
        if (i11 == 0) {
            try {
                ReferrerDetails installReferrer = this.f46109b.f46207a.getInstallReferrer();
                this.f46109b.f46208b.execute(new RunnableC15600Ef(this, new C15797Mf(installReferrer.getInstallReferrer(), installReferrer.getReferrerClickTimestampSeconds(), installReferrer.getInstallBeginTimestampSeconds(), EnumC15773Lf.f46456c)));
            } catch (Throwable th2) {
                this.f46109b.f46208b.execute(new RunnableC15650Gf(this.f46108a, th2));
            }
        } else {
            this.f46109b.f46208b.execute(new RunnableC15650Gf(this.f46108a, new IllegalStateException("Referrer check failed with error " + i11)));
        }
        try {
            this.f46109b.f46207a.endConnection();
        } catch (Throwable unused) {
        }
    }
}
