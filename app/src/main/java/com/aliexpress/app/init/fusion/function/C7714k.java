package com.aliexpress.app.init.fusion.function;

import android.content.Context;
import com.aliexpress.aer.core.utils.C5291c;
import com.aliexpress.aer.core.utils.restart.C5299a;
import com.aliexpress.service.app.AbstractC8160a;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.app.init.fusion.function.k */
/* loaded from: classes.dex */
public final class C7714k implements InterfaceC8684c {

    /* renamed from: a */
    public final String f23788a = "reload_app";

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        if (!C5291c.m21518a().m21498c()) {
            return null;
        }
        C5299a c5299a = C5299a.f18353a;
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        c5299a.m21575c(contextM30717b);
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f23788a;
    }
}
