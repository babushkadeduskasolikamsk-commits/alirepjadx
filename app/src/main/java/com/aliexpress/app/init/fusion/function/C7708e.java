package com.aliexpress.app.init.fusion.function;

import com.aliexpress.service.app.AbstractC8160a;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.C18797g;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.app.init.fusion.function.e */
/* loaded from: classes.dex */
public final class C7708e implements InterfaceC8684c {

    /* renamed from: a */
    public final String f23781a = "getHeightWidth";

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        return new C18797g(AbstractC8160a.m30717b().getResources().getConfiguration().screenHeightDp);
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f23781a;
    }
}
