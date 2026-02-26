package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AnrListener;
import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import java.util.ArrayList;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.gc */
/* loaded from: classes6.dex */
public final class C16280gc extends C15652Gh implements InterfaceC15520Ba {
    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: a */
    public final void mo53663a(@Nullable Activity activity) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: b */
    public final void mo53673b(@Nullable Activity activity) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: c */
    public final void mo53677c() {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: e */
    public final List<String> mo53678e() {
        return new ArrayList();
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(@NonNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
    }

    @Override // io.appmetrica.analytics.impl.C15652Gh, io.appmetrica.analytics.IModuleReporter
    public final void reportEvent(@NonNull ModuleEvent moduleEvent) {
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportUnhandledException(@NonNull PluginErrorDetails pluginErrorDetails) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba, io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    public final void mo53664a(@Nullable Location location) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: b */
    public final void mo53674b(@NonNull String str) {
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(@NonNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: a */
    public final void mo53665a(@NonNull AnrListener anrListener) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba, io.appmetrica.analytics.impl.InterfaceC16678wa
    /* renamed from: b */
    public final void mo53675b(@NonNull String str, @Nullable String str2) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: a */
    public final void mo53666a(@NonNull ExternalAttribution externalAttribution) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba, io.appmetrica.analytics.impl.InterfaceC16678wa
    /* renamed from: b */
    public final boolean mo53676b() {
        return false;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: a */
    public final void mo53667a(@NonNull C15683Hn c15683Hn) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: a */
    public final void mo53668a(@NonNull EnumC16492p enumC16492p) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba, io.appmetrica.analytics.impl.InterfaceC16678wa
    /* renamed from: a */
    public final void mo53669a(@NonNull String str) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba, io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    public final void mo53670a(String str, String str2) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: a */
    public final void mo53671a(@NonNull String str, boolean z11) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba, io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    public final void mo53672a(boolean z11) {
    }
}
