package com.aliexpress.app.init.fusion.function;

import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.C18800j;

/* renamed from: com.aliexpress.app.init.fusion.function.a */
/* loaded from: classes.dex */
public final class C7704a implements InterfaceC8684c {

    /* renamed from: a */
    public final String f23775a = "aer_version";

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C18800j mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        return new C18800j("8.69.1.2997108");
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f23775a;
    }
}
