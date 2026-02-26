package com.aliexpress.app.init.fusion.function;

import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.app.init.fusion.function.i */
/* loaded from: classes.dex */
public final class C7712i implements InterfaceC8684c {

    /* renamed from: a */
    public final String f23785a = "is_android_feature_enabled";

    /* renamed from: b */
    public final C7713j f23786b = new C7713j();

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        return this.f23786b.mo20860a(args, uiController);
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f23785a;
    }
}
