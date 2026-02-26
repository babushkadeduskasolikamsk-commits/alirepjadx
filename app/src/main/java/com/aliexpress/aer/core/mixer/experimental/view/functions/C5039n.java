package com.aliexpress.aer.core.mixer.experimental.view.functions;

import com.aliexpress.aer.core.mixer.experimental.view.modules.Debounce;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.n */
/* loaded from: classes.dex */
public final class C5039n implements InterfaceC8684c {

    /* renamed from: c */
    public static final a f17775c = new a(null);

    /* renamed from: a */
    public final Debounce f17776a;

    /* renamed from: b */
    public final String f17777b;

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.n$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C5039n(Debounce debounce) {
        Intrinsics.checkNotNullParameter(debounce, "debounce");
        this.f17776a = debounce;
        this.f17777b = "cancelDebounce";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        String strM60492c = c18800j != null ? c18800j.m60492c() : null;
        if (strM60492c != null) {
            this.f17776a.m20908c(strM60492c);
        } else {
            this.f17776a.m20907b();
        }
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17777b;
    }
}
