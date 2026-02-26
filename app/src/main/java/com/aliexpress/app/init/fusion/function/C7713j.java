package com.aliexpress.app.init.fusion.function;

import bi.C3404b;
import com.aliexpress.aer.core.toggle.legacy.C5287a;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.C18793c;
import kw.C18800j;
import kw.InterfaceC18801k;
import p364kf.C17760b;
import p459of.C19651g;
import p459of.InterfaceC19655k;

/* renamed from: com.aliexpress.app.init.fusion.function.j */
/* loaded from: classes.dex */
public final class C7713j implements InterfaceC8684c {

    /* renamed from: a */
    public final String f23787a = "is_feature_enabled";

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        boolean zM21498c = false;
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        if (c18800j == null) {
            return new C18793c(false);
        }
        InterfaceC19655k interfaceC19655kM57883a = C17760b.f52747a.m57883a(c18800j.m60492c());
        if (interfaceC19655kM57883a instanceof C19651g) {
            zM21498c = ((Boolean) ((C19651g) interfaceC19655kM57883a).getValue()).booleanValue();
        } else if (interfaceC19655kM57883a instanceof C3404b) {
            zM21498c = ((C3404b) interfaceC19655kM57883a).m15243f();
        } else if (interfaceC19655kM57883a instanceof C5287a) {
            zM21498c = ((C5287a) interfaceC19655kM57883a).m21498c();
        }
        return new C18793c(zM21498c);
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f23787a;
    }
}
