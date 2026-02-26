package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ReporterConfig;

/* renamed from: io.appmetrica.analytics.impl.Vm */
/* loaded from: classes6.dex */
public class C16019Vm {

    /* renamed from: a */
    public final String f46988a;

    /* renamed from: b */
    public final InterfaceC15792Ma f46989b;

    public C16019Vm(InterfaceC15792Ma interfaceC15792Ma, String str) {
        this.f46989b = interfaceC15792Ma;
        this.f46988a = str;
    }

    /* renamed from: a */
    public InterfaceC15816Na mo54147a() {
        return this.f46989b.mo53900a().mo53904b(ReporterConfig.newConfigBuilder(this.f46988a).build());
    }
}
