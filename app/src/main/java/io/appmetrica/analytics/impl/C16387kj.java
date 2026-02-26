package io.appmetrica.analytics.impl;

import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.kj */
/* loaded from: classes6.dex */
public final class C16387kj implements InterfaceC15720Ja {

    /* renamed from: a */
    public final /* synthetic */ String f48058a;

    /* renamed from: b */
    public final /* synthetic */ Map f48059b;

    public C16387kj(String str, Map map) {
        this.f48058a = str;
        this.f48059b = map;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15720Ja
    /* renamed from: a */
    public final void mo53923a(InterfaceC15744Ka interfaceC15744Ka) {
        interfaceC15744Ka.reportEvent(this.f48058a, this.f48059b);
    }
}
