package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.T2 */
/* loaded from: classes6.dex */
public abstract class AbstractC15951T2 implements ModulePreferences {

    /* renamed from: a */
    public final InterfaceC15580Dk f46865a;

    public AbstractC15951T2(@NotNull InterfaceC15580Dk interfaceC15580Dk) {
        this.f46865a = interfaceC15580Dk;
    }

    @NotNull
    /* renamed from: a */
    public abstract String mo53802a(@NotNull String str);

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final boolean getBoolean(@NotNull String str, boolean z11) {
        return ((AbstractC16156bd) this.f46865a).m54631c(str, z11);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final int getInt(@NotNull String str, int i11) {
        return ((AbstractC16156bd) this.f46865a).m54628c(str, i11);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final long getLong(@NotNull String str, long j11) {
        return ((AbstractC16156bd) this.f46865a).m54629c(mo53802a(str), j11);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    @Nullable
    public final String getString(@NotNull String str, @Nullable String str2) {
        return ((AbstractC16156bd) this.f46865a).m54630c(mo53802a(str), str2);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final void putBoolean(@NotNull String str, boolean z11) {
        AbstractC16156bd abstractC16156bd = (AbstractC16156bd) this.f46865a;
        ((AbstractC16607te) ((InterfaceC15580Dk) abstractC16156bd.m55440b(abstractC16156bd.mo54637f(mo53802a(str)), z11))).m55441b();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final void putInt(@NotNull String str, int i11) {
        AbstractC16156bd abstractC16156bd = (AbstractC16156bd) this.f46865a;
        ((AbstractC16607te) ((InterfaceC15580Dk) abstractC16156bd.m55437b(abstractC16156bd.mo54637f(str), i11))).m55441b();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final void putLong(@NotNull String str, long j11) {
        AbstractC16156bd abstractC16156bd = (AbstractC16156bd) this.f46865a;
        ((AbstractC16607te) ((InterfaceC15580Dk) abstractC16156bd.m55438b(abstractC16156bd.mo54637f(mo53802a(str)), j11))).m55441b();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final void putString(@NotNull String str, @Nullable String str2) {
        AbstractC16156bd abstractC16156bd = (AbstractC16156bd) this.f46865a;
        ((AbstractC16607te) ((InterfaceC15580Dk) abstractC16156bd.m55439b(abstractC16156bd.mo54637f(mo53802a(str)), str2))).m55441b();
    }
}
