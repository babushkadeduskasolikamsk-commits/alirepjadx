package com.aliexpress.aer.core.mixer.experimental.view.functions;

import android.content.Context;
import androidx.core.os.AbstractC1586d;
import com.aliexpress.service.nav.Nav;
import com.fusion.functions.InterfaceC8684c;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.s */
/* loaded from: classes.dex */
public final class C5048s implements InterfaceC8684c {

    /* renamed from: a */
    public final Context f17802a;

    /* renamed from: b */
    public final String f17803b;

    public C5048s(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f17802a = context;
        this.f17803b = "searchByImage";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        String strM60492c;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        if (c18800j == null) {
            return null;
        }
        InterfaceC18801k interfaceC18801kM32886e2 = args.m32886e(1);
        C18800j c18800j2 = interfaceC18801kM32886e2 instanceof C18800j ? (C18800j) interfaceC18801kM32886e2 : null;
        Pair pairM57998to = TuplesKt.m57998to("imageurl", c18800j.m60492c());
        if (c18800j2 == null || (strM60492c = c18800j2.m60492c()) == null) {
            strM60492c = "";
        }
        Nav.m30740h(this.f17802a).m30755I(AbstractC1586d.m7068b(pairM57998to, TuplesKt.m57998to("searchTrigger", strM60492c))).m30750D("https://m.aliexpress.com/app/imagesearch/uploading.html");
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17803b;
    }
}
