package ir;

import com.aliexpress.framework.manager.shipTo.C7940a;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.C18795e;
import kw.C18800j;
import kw.InterfaceC18801k;
import p340jr.AbstractC17533a;

/* renamed from: ir.a */
/* loaded from: classes.dex */
public final class C16861a implements InterfaceC8684c {

    /* renamed from: a */
    public final String f49264a = "shipToGeoSelect";

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        String strM60492c = c18800j != null ? c18800j.m60492c() : null;
        InterfaceC18801k interfaceC18801kM32886e2 = args.m32886e(1);
        C18800j c18800j2 = interfaceC18801kM32886e2 instanceof C18800j ? (C18800j) interfaceC18801kM32886e2 : null;
        String strM60492c2 = c18800j2 != null ? c18800j2.m60492c() : null;
        InterfaceC18801k interfaceC18801kM32886e3 = args.m32886e(2);
        C18800j c18800j3 = interfaceC18801kM32886e3 instanceof C18800j ? (C18800j) interfaceC18801kM32886e3 : null;
        String strM60492c3 = c18800j3 != null ? c18800j3.m60492c() : null;
        InterfaceC18801k interfaceC18801kM32886e4 = args.m32886e(3);
        C18800j c18800j4 = interfaceC18801kM32886e4 instanceof C18800j ? (C18800j) interfaceC18801kM32886e4 : null;
        String strM60492c4 = c18800j4 != null ? c18800j4.m60492c() : null;
        InterfaceC18801k interfaceC18801kM32886e5 = args.m32886e(4);
        C18800j c18800j5 = interfaceC18801kM32886e5 instanceof C18800j ? (C18800j) interfaceC18801kM32886e5 : null;
        String strM60492c5 = c18800j5 != null ? c18800j5.m60492c() : null;
        InterfaceC18801k interfaceC18801kM32886e6 = args.m32886e(5);
        C18795e c18795e = interfaceC18801kM32886e6 instanceof C18795e ? (C18795e) interfaceC18801kM32886e6 : null;
        Double dValueOf = c18795e != null ? Double.valueOf(c18795e.m60483c()) : null;
        InterfaceC18801k interfaceC18801kM32886e7 = args.m32886e(6);
        C18795e c18795e2 = interfaceC18801kM32886e7 instanceof C18795e ? (C18795e) interfaceC18801kM32886e7 : null;
        Double dValueOf2 = c18795e2 != null ? Double.valueOf(c18795e2.m60483c()) : null;
        InterfaceC18801k interfaceC18801kM32886e8 = args.m32886e(7);
        C18800j c18800j6 = interfaceC18801kM32886e8 instanceof C18800j ? (C18800j) interfaceC18801kM32886e8 : null;
        String strM60492c6 = c18800j6 != null ? c18800j6.m60492c() : null;
        InterfaceC18801k interfaceC18801kM32886e9 = args.m32886e(8);
        C18800j c18800j7 = interfaceC18801kM32886e9 instanceof C18800j ? (C18800j) interfaceC18801kM32886e9 : null;
        String strM60492c7 = c18800j7 != null ? c18800j7.m60492c() : null;
        InterfaceC18801k interfaceC18801kM32886e10 = args.m32886e(9);
        C18800j c18800j8 = interfaceC18801kM32886e10 instanceof C18800j ? (C18800j) interfaceC18801kM32886e10 : null;
        AbstractC17533a.m57280a(C7940a.f24493a, strM60492c, strM60492c2, strM60492c3, strM60492c4, strM60492c5, dValueOf, dValueOf2, strM60492c6, strM60492c7, c18800j8 != null ? c18800j8.m60492c() : null);
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f49264a;
    }
}
