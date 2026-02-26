package com.aliexpress.app.init.fusion.function;

import com.fusion.functions.InterfaceC8684c;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import kotlin.jvm.internal.Intrinsics;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.app.init.fusion.function.d */
/* loaded from: classes.dex */
public final class C7707d implements InterfaceC8684c {

    /* renamed from: a */
    public final String f23780a = "get_platform";

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        return new C18800j(ConstantDeviceInfo.APP_PLATFORM);
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f23780a;
    }
}
