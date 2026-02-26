package com.aliexpress.app.init.fusion.function;

import com.fusion.functions.InterfaceC8684c;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.app.init.fusion.function.g */
/* loaded from: classes.dex */
public final class C7710g implements InterfaceC8684c {

    /* renamed from: a */
    public final String f23783a = "getTimezoneId";

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        String id2 = TimeZone.getDefault().getID();
        Intrinsics.checkNotNullExpressionValue(id2, "getID(...)");
        return new C18800j(id2);
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f23783a;
    }
}
