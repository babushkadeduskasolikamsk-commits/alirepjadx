package com.aliexpress.aer.core.mixer.experimental.view.functions;

import com.fusion.functions.InterfaceC8684c;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kw.C18793c;
import kw.InterfaceC18801k;
import rd0.InterfaceC20767g;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.v */
/* loaded from: classes.dex */
public final class C5066v implements InterfaceC8684c {

    /* renamed from: a */
    public final WeakReference f17824a;

    /* renamed from: b */
    public final String f17825b;

    public C5066v(WeakReference weakFragment) {
        Intrinsics.checkNotNullParameter(weakFragment, "weakFragment");
        this.f17824a = weakFragment;
        this.f17825b = "reportHandlesInsets";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18793c c18793c = interfaceC18801kM32886e instanceof C18793c ? (C18793c) interfaceC18801kM32886e : null;
        if (c18793c != null) {
            boolean zM60472c = c18793c.m60472c();
            InterfaceC20767g interfaceC20767g = (InterfaceC20767g) this.f17824a.get();
            if (interfaceC20767g != null) {
                interfaceC20767g.mo20628G(zM60472c);
            }
        }
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17825b;
    }
}
