package com.aliexpress.aer.core.mixer.experimental.view.functions;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.C18800j;
import kw.InterfaceC18801k;
import p599s3.C21406a;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.u */
/* loaded from: classes.dex */
public final class C5065u implements InterfaceC8684c {

    /* renamed from: a */
    public final Context f17822a;

    /* renamed from: b */
    public final String f17823b;

    public C5065u(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f17822a = context;
        this.f17823b = "saveLastCategoryId";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        String strM60492c;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        if (c18800j != null && (strM60492c = c18800j.m60492c()) != null) {
            Bundle bundle = new Bundle();
            bundle.putString("categoryId", strM60492c);
            Intent intent = new Intent("loadCategoryIdOnPdp");
            intent.putExtras(bundle);
            C21406a.m68717b(this.f17822a).m68720d(intent);
        }
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17823b;
    }
}
