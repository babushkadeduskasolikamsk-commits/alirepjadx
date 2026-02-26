package com.aliexpress.app.init.fusion.function;

import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.C18800j;
import kw.InterfaceC18801k;
import p553rf.AbstractC20804a;

/* renamed from: com.aliexpress.app.init.fusion.function.c */
/* loaded from: classes.dex */
public final class C7706c implements InterfaceC8684c {

    /* renamed from: b */
    public static final a f23778b = new a(null);

    /* renamed from: a */
    public final String f23779a = "formatWithMask";

    /* renamed from: com.aliexpress.app.init.fusion.function.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        String strM60492c;
        String strM60492c2;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        if (c18800j != null && (strM60492c = c18800j.m60492c()) != null) {
            InterfaceC18801k interfaceC18801kM32886e2 = args.m32886e(1);
            C18800j c18800j2 = interfaceC18801kM32886e2 instanceof C18800j ? (C18800j) interfaceC18801kM32886e2 : null;
            if (c18800j2 != null && (strM60492c2 = c18800j2.m60492c()) != null) {
                args.m32885d(2, new C18800j(AbstractC20804a.m66643a(strM60492c, strM60492c2)));
            }
        }
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f23779a;
    }
}
