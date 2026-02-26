package p162dp;

import com.aliexpress.aer.login.tools.AbstractC5775f;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.usecase.C5787b;
import com.fusion.functions.InterfaceC8684c;
import java.io.IOException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: dp.a */
/* loaded from: classes.dex */
public final class C14073a implements InterfaceC8684c {

    /* renamed from: a */
    public final C5787b f41601a = C5753d.f19763a.m23206g();

    /* renamed from: b */
    public final String f41602b = "updateLocalUserInfo";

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
        Pair pairM49733b = strM60492c5 != null ? m49733b(strM60492c5) : new Pair(null, null);
        this.f41601a.m23341a(strM60492c4, (String) pairM49733b.component2(), (String) pairM49733b.component1(), strM60492c2, strM60492c3, strM60492c);
        return null;
    }

    /* renamed from: b */
    public final Pair m49733b(String str) throws IOException {
        String strM23276c = AbstractC5775f.m23276c(StringsKt.substringBefore$default(str, ' ', (String) null, 2, (Object) null));
        if (Intrinsics.areEqual(strM23276c, "8")) {
            strM23276c = "7";
        }
        return new Pair(strM23276c, AbstractC5775f.m23276c(StringsKt.substringAfter$default(str, ' ', (String) null, 2, (Object) null)));
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f41602b;
    }
}
