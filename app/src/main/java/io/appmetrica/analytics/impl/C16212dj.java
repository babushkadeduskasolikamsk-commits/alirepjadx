package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.dj */
/* loaded from: classes6.dex */
public final class C16212dj implements InterfaceC15720Ja {

    /* renamed from: a */
    public final /* synthetic */ String f47545a;

    /* renamed from: b */
    public final /* synthetic */ byte[] f47546b;

    public C16212dj(String str, byte[] bArr) {
        this.f47545a = str;
        this.f47546b = bArr;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15720Ja
    /* renamed from: a */
    public final void mo53923a(InterfaceC15744Ka interfaceC15744Ka) {
        interfaceC15744Ka.setSessionExtra(this.f47545a, this.f47546b);
    }
}
