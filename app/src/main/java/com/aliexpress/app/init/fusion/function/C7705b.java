package com.aliexpress.app.init.fusion.function;

import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kw.C18793c;
import kw.C18800j;
import kw.InterfaceC18801k;
import p315j$.time.LocalDate;
import p315j$.time.chrono.IsoEra;
import p315j$.time.format.DateTimeFormatterBuilder;
import p315j$.time.format.ResolverStyle;
import p315j$.time.temporal.ChronoField;

/* renamed from: com.aliexpress.app.init.fusion.function.b */
/* loaded from: classes.dex */
public final class C7705b implements InterfaceC8684c {

    /* renamed from: b */
    public static final a f23776b = new a(null);

    /* renamed from: a */
    public final String f23777a = "dateValidator";

    /* renamed from: com.aliexpress.app.init.fusion.function.b$a */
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
        LocalDate localDate;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        boolean z11 = false;
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        String strM60492c = c18800j != null ? c18800j.m60492c() : null;
        InterfaceC18801k interfaceC18801kM32886e2 = args.m32886e(1);
        C18800j c18800j2 = interfaceC18801kM32886e2 instanceof C18800j ? (C18800j) interfaceC18801kM32886e2 : null;
        String strM60492c2 = c18800j2 != null ? c18800j2.m60492c() : null;
        InterfaceC18801k interfaceC18801kM32886e3 = args.m32886e(2);
        C18793c c18793c = interfaceC18801kM32886e3 instanceof C18793c ? (C18793c) interfaceC18801kM32886e3 : null;
        Boolean boolValueOf = c18793c != null ? Boolean.valueOf(c18793c.m60472c()) : null;
        if (strM60492c == null || StringsKt.isBlank(strM60492c) || strM60492c2 == null || StringsKt.isBlank(strM60492c2) || boolValueOf == null) {
            return new C18793c(false);
        }
        try {
            localDate = LocalDate.parse(strM60492c, new DateTimeFormatterBuilder().appendPattern(strM60492c2).parseDefaulting(ChronoField.ERA, IsoEra.f49429CE.getValue()).toFormatter().withResolverStyle(ResolverStyle.STRICT));
        } catch (Exception unused) {
        }
        if (localDate == null) {
            return new C18793c(false);
        }
        LocalDate localDateNow = LocalDate.now();
        if (!boolValueOf.booleanValue() || !localDate.isAfter(localDateNow)) {
            z11 = true;
        }
        return new C18793c(z11);
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f23777a;
    }
}
