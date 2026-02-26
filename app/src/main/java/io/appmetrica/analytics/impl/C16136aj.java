package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* renamed from: io.appmetrica.analytics.impl.aj */
/* loaded from: classes6.dex */
public final class C16136aj implements InterfaceC15720Ja {

    /* renamed from: a */
    public final /* synthetic */ PluginErrorDetails f47329a;

    /* renamed from: b */
    public final /* synthetic */ String f47330b;

    public C16136aj(PluginErrorDetails pluginErrorDetails, String str) {
        this.f47329a = pluginErrorDetails;
        this.f47330b = str;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15720Ja
    /* renamed from: a */
    public final void mo53923a(InterfaceC15744Ka interfaceC15744Ka) {
        interfaceC15744Ka.getPluginExtension().reportError(this.f47329a, this.f47330b);
    }
}
