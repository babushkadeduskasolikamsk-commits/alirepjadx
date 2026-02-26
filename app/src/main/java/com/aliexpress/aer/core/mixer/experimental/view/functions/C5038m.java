package com.aliexpress.aer.core.mixer.experimental.view.functions;

import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.InterfaceC18801k;
import p464ok.C19680b;
import p464ok.InterfaceC19679a;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.m */
/* loaded from: classes.dex */
public final class C5038m implements InterfaceC8684c {

    /* renamed from: a */
    public final InterfaceC5091o0 f17772a;

    /* renamed from: b */
    public final String f17773b = "сompleteLoginFlow";

    /* renamed from: c */
    public final InterfaceC19679a f17774c = new C19680b();

    public C5038m(InterfaceC5091o0 interfaceC5091o0) {
        this.f17772a = interfaceC5091o0;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC5091o0 interfaceC5091o0 = this.f17772a;
        if (interfaceC5091o0 != null) {
            interfaceC5091o0.mo20761g();
        }
        this.f17774c.mo62814a();
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17773b;
    }
}
