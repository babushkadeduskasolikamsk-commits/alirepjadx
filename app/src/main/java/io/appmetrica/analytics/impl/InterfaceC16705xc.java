package io.appmetrica.analytics.impl;

import android.location.Location;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleLocationSourcesServiceController;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServicesDatabase;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.xc */
/* loaded from: classes6.dex */
public interface InterfaceC16705xc extends InterfaceC15937Sc {
    @NotNull
    /* renamed from: a */
    List<ModuleServicesDatabase> mo54092a();

    @NotNull
    /* renamed from: b */
    /* synthetic */ Map mo54095b();

    @NotNull
    /* renamed from: c */
    /* synthetic */ Map mo54096c();

    @NotNull
    /* renamed from: d */
    List<Consumer<Location>> mo54097d();

    @Nullable
    /* renamed from: e */
    ModuleLocationSourcesServiceController mo54098e();

    @Nullable
    /* renamed from: f */
    Toggle mo54099f();

    @NotNull
    /* renamed from: g */
    /* synthetic */ List mo54100g();
}
