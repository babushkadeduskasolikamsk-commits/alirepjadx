package p223fp;

import com.aliexpress.aer.login.tools.AbstractC5775f;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: fp.a */
/* loaded from: classes.dex */
public final class C14532a implements InterfaceC8684c {

    /* renamed from: a */
    public final String f42922a = "formatPhoneNumber";

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        String strM60492c;
        String strM60492c2;
        String strM60492c3;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        if (c18800j != null && (strM60492c = c18800j.m60492c()) != null) {
            InterfaceC18801k interfaceC18801kM32886e2 = args.m32886e(1);
            C18800j c18800j2 = interfaceC18801kM32886e2 instanceof C18800j ? (C18800j) interfaceC18801kM32886e2 : null;
            if (c18800j2 != null && (strM60492c2 = c18800j2.m60492c()) != null) {
                InterfaceC18801k interfaceC18801kM32886e3 = args.m32886e(2);
                C18800j c18800j3 = interfaceC18801kM32886e3 instanceof C18800j ? (C18800j) interfaceC18801kM32886e3 : null;
                if (c18800j3 != null && (strM60492c3 = c18800j3.m60492c()) != null) {
                    args.m32885d(3, new C18800j(new PhoneMask(AbstractC5775f.m23276c(strM60492c), strM60492c2).m23298a(StringsKt.substringAfter$default(strM60492c3, AbstractC5775f.m23276c(strM60492c), (String) null, 2, (Object) null))));
                }
            }
        }
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f42922a;
    }
}
