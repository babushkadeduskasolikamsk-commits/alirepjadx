package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.AppMetricaPlugins;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.z0 */
/* loaded from: classes6.dex */
public final class C16743z0 implements AppMetricaPlugins {

    /* renamed from: a */
    public final C15585E0 f48917a;

    public C16743z0(@NotNull C15585E0 c15585e0) {
        this.f48917a = c15585e0;
    }

    @Override // io.appmetrica.analytics.plugins.AppMetricaPlugins
    public final void reportError(@NotNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        C15585E0 c15585e0 = this.f48917a;
        C16382ke c16382ke = c15585e0.f46038c;
        c16382ke.f48048a.mo53754a(null);
        c16382ke.f48049b.mo53754a(pluginErrorDetails);
        if (c16382ke.f48051d.mo53754a((Collection<Object>) (pluginErrorDetails != null ? pluginErrorDetails.getStacktrace() : null)).f48365a) {
            C16457ne c16457ne = c15585e0.f46039d;
            Intrinsics.checkNotNull(pluginErrorDetails);
            c16457ne.getClass();
            c15585e0.f46036a.execute(new RunnableC15510B0(c15585e0, pluginErrorDetails, str));
        }
    }

    @Override // io.appmetrica.analytics.plugins.AppMetricaPlugins
    public final void reportUnhandledException(@NotNull PluginErrorDetails pluginErrorDetails) {
        C15585E0 c15585e0 = this.f48917a;
        C16382ke c16382ke = c15585e0.f46038c;
        c16382ke.f48048a.mo53754a(null);
        c16382ke.f48049b.mo53754a(pluginErrorDetails);
        C16457ne c16457ne = c15585e0.f46039d;
        Intrinsics.checkNotNull(pluginErrorDetails);
        c16457ne.getClass();
        c15585e0.f46036a.execute(new RunnableC15560D0(c15585e0, pluginErrorDetails));
    }

    public C16743z0() {
        this(new C15585E0(C16647v4.m55487h().m55491c()));
    }

    @Override // io.appmetrica.analytics.plugins.AppMetricaPlugins
    public final void reportError(@NotNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
        C15585E0 c15585e0 = this.f48917a;
        C16382ke c16382ke = c15585e0.f46038c;
        c16382ke.f48048a.mo53754a(null);
        c16382ke.f48050c.mo53754a(str);
        C16457ne c16457ne = c15585e0.f46039d;
        Intrinsics.checkNotNull(str);
        c16457ne.getClass();
        c15585e0.f46036a.execute(new RunnableC15535C0(c15585e0, str, str2, pluginErrorDetails));
    }
}
