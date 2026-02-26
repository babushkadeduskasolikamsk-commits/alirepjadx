package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashClientModule;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashClientModuleDummy;

/* renamed from: io.appmetrica.analytics.impl.ed */
/* loaded from: classes6.dex */
public final class C16231ed {

    /* renamed from: a */
    public final C16035We f47609a;

    /* renamed from: b */
    public final NativeCrashClientModule f47610b;

    /* renamed from: c */
    public final C16718y0 f47611c;

    /* renamed from: d */
    public C16693x0 f47612d;

    public C16231ed(C16035We c16035We) {
        this.f47609a = c16035We;
        NativeCrashClientModule nativeCrashClientModule = (NativeCrashClientModule) ReflectionUtils.loadAndInstantiateClassWithDefaultConstructor("io.appmetrica.analytics.ndkcrashes.NativeCrashClientModuleImpl", NativeCrashClientModule.class);
        this.f47610b = nativeCrashClientModule == null ? new NativeCrashClientModuleDummy() : nativeCrashClientModule;
        this.f47611c = new C16718y0();
    }
}
