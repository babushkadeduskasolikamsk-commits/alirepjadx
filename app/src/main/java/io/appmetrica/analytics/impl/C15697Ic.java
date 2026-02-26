package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.Ic */
/* loaded from: classes6.dex */
public final class C15697Ic implements ModuleSelfReporter {

    /* renamed from: a */
    public final C16437mj f46239a = AbstractC16494p1.m55214a();

    /* renamed from: b */
    public final int f46240b = 4;

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportError(@NotNull String str, @Nullable Throwable th2) {
        C16437mj c16437mj = this.f46239a;
        c16437mj.getClass();
        c16437mj.m55109a(new C16412lj(str, th2));
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportEvent(@NotNull String str) {
        C16437mj c16437mj = this.f46239a;
        ModuleEvent moduleEventBuild = ModuleEvent.newBuilder(this.f46240b).withName(str).build();
        c16437mj.getClass();
        c16437mj.m55109a(new C16187cj(moduleEventBuild));
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportError(@NotNull String str, @Nullable String str2) {
        this.f46239a.reportError(str, str2);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportEvent(@NotNull String str, @Nullable Map<String, ? extends Object> map) {
        C16437mj c16437mj = this.f46239a;
        ModuleEvent moduleEventBuild = ModuleEvent.newBuilder(this.f46240b).withName(str).withAttributes(map).build();
        c16437mj.getClass();
        c16437mj.m55109a(new C16187cj(moduleEventBuild));
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportEvent(@NotNull String str, @Nullable String str2) {
        C16437mj c16437mj = this.f46239a;
        ModuleEvent moduleEventBuild = ModuleEvent.newBuilder(this.f46240b).withName(str).withValue(str2).build();
        c16437mj.getClass();
        c16437mj.m55109a(new C16187cj(moduleEventBuild));
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportEvent(int i11, @NotNull String str, @Nullable String str2) {
        C16437mj c16437mj = this.f46239a;
        ModuleEvent moduleEventBuild = ModuleEvent.newBuilder(i11).withName(str).withValue(str2).build();
        c16437mj.getClass();
        c16437mj.m55109a(new C16187cj(moduleEventBuild));
    }
}
