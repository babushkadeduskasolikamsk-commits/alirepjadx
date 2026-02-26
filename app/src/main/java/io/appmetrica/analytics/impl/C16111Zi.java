package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* renamed from: io.appmetrica.analytics.impl.Zi */
/* loaded from: classes6.dex */
public final class C16111Zi implements InterfaceC15720Ja {

    /* renamed from: a */
    public final /* synthetic */ PluginErrorDetails f47262a;

    public C16111Zi(PluginErrorDetails pluginErrorDetails) {
        this.f47262a = pluginErrorDetails;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15720Ja
    /* renamed from: a */
    public final void mo53923a(InterfaceC15744Ka interfaceC15744Ka) {
        interfaceC15744Ka.getPluginExtension().reportUnhandledException(this.f47262a);
    }
}
