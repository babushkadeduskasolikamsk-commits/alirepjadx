package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.lj */
/* loaded from: classes6.dex */
public final class C16412lj implements InterfaceC15720Ja {

    /* renamed from: a */
    public final /* synthetic */ String f48108a;

    /* renamed from: b */
    public final /* synthetic */ Throwable f48109b;

    public C16412lj(String str, Throwable th2) {
        this.f48108a = str;
        this.f48109b = th2;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15720Ja
    /* renamed from: a */
    public final void mo53923a(InterfaceC15744Ka interfaceC15744Ka) {
        interfaceC15744Ka.reportError(this.f48108a, this.f48109b);
    }
}
