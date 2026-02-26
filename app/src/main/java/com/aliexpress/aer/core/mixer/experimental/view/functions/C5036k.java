package com.aliexpress.aer.core.mixer.experimental.view.functions;

import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.C18797g;
import kw.InterfaceC18801k;
import p297ig.InterfaceC15389a;
import p364kf.C17759a;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.k */
/* loaded from: classes.dex */
public final class C5036k implements InterfaceC8684c {

    /* renamed from: a */
    public final InterfaceC15389a f17768a;

    /* renamed from: b */
    public final String f17769b;

    public C5036k(InterfaceC15389a systemBarState) {
        Intrinsics.checkNotNullParameter(systemBarState, "systemBarState");
        this.f17768a = systemBarState;
        this.f17769b = "topSafeAreaBackground";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18797g c18797g = interfaceC18801kM32886e instanceof C18797g ? (C18797g) interfaceC18801kM32886e : null;
        if (c18797g != null) {
            int iM60486c = (int) c18797g.m60486c();
            if (!C17759a.m57860r()) {
                this.f17768a.mo20839d(iM60486c);
            }
        }
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17769b;
    }
}
