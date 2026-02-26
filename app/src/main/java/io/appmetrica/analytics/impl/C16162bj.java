package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* renamed from: io.appmetrica.analytics.impl.bj */
/* loaded from: classes6.dex */
public final class C16162bj implements InterfaceC15720Ja {

    /* renamed from: a */
    public final /* synthetic */ String f47397a;

    /* renamed from: b */
    public final /* synthetic */ String f47398b;

    /* renamed from: c */
    public final /* synthetic */ PluginErrorDetails f47399c;

    public C16162bj(String str, String str2, PluginErrorDetails pluginErrorDetails) {
        this.f47397a = str;
        this.f47398b = str2;
        this.f47399c = pluginErrorDetails;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15720Ja
    /* renamed from: a */
    public final void mo53923a(InterfaceC15744Ka interfaceC15744Ka) {
        interfaceC15744Ka.getPluginExtension().reportError(this.f47397a, this.f47398b, this.f47399c);
    }
}
