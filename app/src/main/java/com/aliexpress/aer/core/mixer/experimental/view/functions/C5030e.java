package com.aliexpress.aer.core.mixer.experimental.view.functions;

import com.aliexpress.aer.core.mixer.experimental.view.modules.AbstractC5087c;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.C18798h;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.e */
/* loaded from: classes.dex */
public final class C5030e implements InterfaceC8684c {

    /* renamed from: a */
    public final String f17758a;

    public C5030e(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f17758a = name;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        if (c18800j == null) {
            return null;
        }
        InterfaceC18801k interfaceC18801kM32886e2 = args.m32886e(1);
        C18798h c18798h = interfaceC18801kM32886e2 instanceof C18798h ? (C18798h) interfaceC18801kM32886e2 : null;
        EventCenter.m30729a().m30733e(EventBean.build(AbstractC5087c.m20915b(c18800j.m60492c()), c18798h != null ? c18798h.m60488d() : null));
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17758a;
    }

    public /* synthetic */ C5030e(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "broadcastSend" : str);
    }
}
