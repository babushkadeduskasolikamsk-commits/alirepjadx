package com.aliexpress.aer.core.mixer.experimental.view.functions;

import android.content.Context;
import com.fusion.functions.InterfaceC8684c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kw.C18793c;
import kw.C18800j;
import kw.InterfaceC18801k;
import sj.C21568m;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.y */
/* loaded from: classes.dex */
public final class C5069y implements InterfaceC8684c {

    /* renamed from: a */
    public final Context f17830a;

    /* renamed from: b */
    public final String f17831b;

    public C5069y(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f17830a = context;
        this.f17831b = "showAlertDialog";
    }

    /* renamed from: d */
    public static final Unit m20903d(InterfaceC8684c.a aVar, InterfaceC8684c.b bVar) {
        aVar.m32884c(4);
        bVar.m32888a();
        return Unit.INSTANCE;
    }

    /* renamed from: e */
    public static final Unit m20904e(InterfaceC8684c.a aVar, InterfaceC8684c.b bVar) {
        aVar.m32884c(5);
        bVar.m32888a();
        return Unit.INSTANCE;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(final InterfaceC8684c.a args, final InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        InterfaceC18801k interfaceC18801kM32886e2 = args.m32886e(1);
        C18800j c18800j2 = interfaceC18801kM32886e2 instanceof C18800j ? (C18800j) interfaceC18801kM32886e2 : null;
        InterfaceC18801k interfaceC18801kM32886e3 = args.m32886e(2);
        C18800j c18800j3 = interfaceC18801kM32886e3 instanceof C18800j ? (C18800j) interfaceC18801kM32886e3 : null;
        InterfaceC18801k interfaceC18801kM32886e4 = args.m32886e(3);
        C18800j c18800j4 = interfaceC18801kM32886e4 instanceof C18800j ? (C18800j) interfaceC18801kM32886e4 : null;
        InterfaceC18801k interfaceC18801kM32886e5 = args.m32886e(6);
        C18793c c18793c = interfaceC18801kM32886e5 instanceof C18793c ? (C18793c) interfaceC18801kM32886e5 : null;
        C21568m c21568m = new C21568m(c18800j != null ? c18800j.m60492c() : null, c18800j2 != null ? c18800j2.m60492c() : null);
        c21568m.m69185m(c18800j3 != null ? c18800j3.m60492c() : null, new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.functions.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5069y.m20903d(args, uiController);
            }
        });
        c21568m.m69184l(c18800j4 != null ? c18800j4.m60492c() : null, new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.functions.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5069y.m20904e(args, uiController);
            }
        });
        c21568m.m69188v(c18793c != null ? Boolean.valueOf(c18793c.m60472c()) : null);
        c21568m.m69187o(this.f17830a);
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17831b;
    }
}
