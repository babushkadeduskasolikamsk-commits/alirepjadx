package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController;
import io.appmetrica.analytics.coreapi.internal.crypto.CryptoProvider;
import io.appmetrica.analytics.coreapi.internal.identifiers.PlatformIdentifiers;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrier;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionConditionService;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.SdkEnvironmentProvider;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateProvider;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeTypeProvider;
import io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider;
import io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter;
import io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleController;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceNetworkContext;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceWakeLock;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.uj */
/* loaded from: classes6.dex */
public final class C16637uj implements ServiceContext {

    /* renamed from: a */
    public final ModuleServiceLifecycleController f48704a;

    /* renamed from: b */
    public final C16506pd f48705b = new C16506pd(getContext());

    /* renamed from: c */
    public final C15697Ic f48706c = new C15697Ic();

    /* renamed from: d */
    public final C15704Ij f48707d = new C15704Ij(getContext(), new C15679Hj(new C15926S1()));

    /* renamed from: e */
    public final C15604Ej f48708e = new C15604Ej(getContext(), C16278ga.m54855h().m54878w(), C16099Z6.m54513a(getContext()).m54524h());

    /* renamed from: f */
    public final C16652v9 f48709f = new C16652v9();

    /* renamed from: g */
    public final C16574s6 f48710g = new C16574s6();

    public C16637uj(@NotNull ModuleServiceLifecycleController moduleServiceLifecycleController) {
        this.f48704a = moduleServiceLifecycleController;
    }

    @NotNull
    /* renamed from: a */
    public final C16506pd m55480a() {
        return this.f48705b;
    }

    @NotNull
    /* renamed from: b */
    public final C15697Ic m55481b() {
        return this.f48706c;
    }

    @NotNull
    /* renamed from: c */
    public final C15604Ej m55482c() {
        return this.f48708e;
    }

    @NotNull
    /* renamed from: d */
    public final C15704Ij m55483d() {
        return this.f48707d;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final ActivationBarrier getActivationBarrier() {
        return C16278ga.f47728C.f47730B.getActivationBarrier();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final ApplicationStateProvider getApplicationStateProvider() {
        return C16278ga.f47728C.m54864i().f48472b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final ChargeTypeProvider getChargeTypeProvider() {
        C16321i3 c16321i3;
        C16278ga c16278ga = C16278ga.f47728C;
        C16321i3 c16321i32 = c16278ga.f47735e;
        if (c16321i32 != null) {
            return c16321i32;
        }
        synchronized (c16278ga) {
            try {
                c16321i3 = c16278ga.f47735e;
                if (c16321i3 == null) {
                    c16321i3 = new C16321i3(c16278ga.f47734d.m53641a(), c16278ga.m54864i().f48471a);
                    c16278ga.f47735e = c16321i3;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c16321i3;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final Context getContext() {
        return C16278ga.f47728C.f47731a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final CryptoProvider getCryptoProvider() {
        return this.f48710g;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final DataSendingRestrictionController getDataSendingRestrictionController() {
        return C16278ga.f47728C.m54862f();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final ExecutorProvider getExecutorProvider() {
        return this.f48709f;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final FirstExecutionConditionService getFirstExecutionConditionService() {
        return C16278ga.f47728C.f47730B.getFirstExecutionService();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final LocationServiceApi getLocationServiceApi() {
        return C16278ga.f47728C.m54865j();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final ModuleServiceLifecycleController getModuleServiceLifecycleController() {
        return this.f48704a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    public final ServiceNetworkContext getNetworkContext() {
        return this.f48705b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final PlatformIdentifiers getPlatformIdentifiers() {
        return C16278ga.f47728C.m54871p();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final SdkEnvironmentProvider getSdkEnvironmentProvider() {
        return C16278ga.f47728C.m54874s();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    public final ModuleSelfReporter getSelfReporter() {
        return this.f48706c;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    public final ServiceStorageProvider getServiceStorageProvider() {
        return this.f48708e;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    public final ServiceWakeLock getServiceWakeLock() {
        return this.f48707d;
    }
}
