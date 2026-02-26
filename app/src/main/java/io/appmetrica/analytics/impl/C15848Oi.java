package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.Oi */
/* loaded from: classes6.dex */
public final class C15848Oi implements InterfaceC15720Ja {

    /* renamed from: a */
    public final /* synthetic */ String f46641a;

    /* renamed from: b */
    public final /* synthetic */ String f46642b;

    /* renamed from: c */
    public final /* synthetic */ Throwable f46643c;

    public C15848Oi(String str, String str2, Throwable th2) {
        this.f46641a = str;
        this.f46642b = str2;
        this.f46643c = th2;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15720Ja
    /* renamed from: a */
    public final void mo53923a(InterfaceC15744Ka interfaceC15744Ka) {
        interfaceC15744Ka.reportError(this.f46641a, this.f46642b, this.f46643c);
    }
}
