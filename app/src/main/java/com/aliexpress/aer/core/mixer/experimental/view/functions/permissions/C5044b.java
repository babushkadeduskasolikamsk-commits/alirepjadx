package com.aliexpress.aer.core.mixer.experimental.view.functions.permissions;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18803m;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.permissions.b */
/* loaded from: classes.dex */
public final class C5044b implements InterfaceC8684c {

    /* renamed from: a */
    public final Context f17794a;

    /* renamed from: b */
    public final String f17795b;

    public C5044b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f17794a = context;
        this.f17795b = "checkPermission";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        if (c18800j == null) {
            return AbstractC18803m.m60500a(Boolean.FALSE);
        }
        Object objMo60471b = c18800j.mo60471b();
        String str = objMo60471b instanceof String ? (String) objMo60471b : null;
        if (str == null) {
            return AbstractC18803m.m60500a(Boolean.FALSE);
        }
        String strM20879b = C5043a.f17792a.m20879b(str);
        if (strM20879b == null) {
            return AbstractC18803m.m60500a(Boolean.FALSE);
        }
        return AbstractC18803m.m60500a(Boolean.valueOf(ContextCompat.m6897a(this.f17794a, strM20879b) == 0));
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17795b;
    }
}
