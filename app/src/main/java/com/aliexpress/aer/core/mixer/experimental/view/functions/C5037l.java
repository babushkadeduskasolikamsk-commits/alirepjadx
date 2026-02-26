package com.aliexpress.aer.core.mixer.experimental.view.functions;

import com.aliexpress.aer.core.mixer.experimental.view.functions.system.ColorSystemElementsChanger;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.C18800j;
import kw.InterfaceC18801k;
import p297ig.InterfaceC15389a;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.l */
/* loaded from: classes.dex */
public final class C5037l implements InterfaceC8684c {

    /* renamed from: a */
    public final InterfaceC15389a f17770a;

    /* renamed from: b */
    public final String f17771b;

    public C5037l(InterfaceC15389a systemBarState) {
        Intrinsics.checkNotNullParameter(systemBarState, "systemBarState");
        this.f17770a = systemBarState;
        this.f17771b = "statusBarStyle";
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
            this.f17770a.mo20838c(ColorSystemElementsChanger.BarStyle.INSTANCE.m20892a(strM60492c));
        }
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17771b;
    }
}
