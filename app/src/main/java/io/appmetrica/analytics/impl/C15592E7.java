package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentsInitializer;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.E7 */
/* loaded from: classes6.dex */
public final class C15592E7 implements ServiceComponentsInitializer {
    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentsInitializer
    public final void onCreate(@NotNull Context context) {
        C16755zc c16755zc = C16278ga.f47728C.f47749s;
        InterfaceC16730yc[] interfaceC16730ycArr = {new C16673w5("io.appmetrica.analytics.remotepermissions.internal.RemotePermissionsModuleEntryPoint"), new C16532qe(context, "io.appmetrica.analytics.modules.ads", "lsm")};
        synchronized (c16755zc) {
            CollectionsKt.addAll(c16755zc.f48925a, interfaceC16730ycArr);
        }
    }
}
