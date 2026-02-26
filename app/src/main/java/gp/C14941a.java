package gp;

import com.aliexpress.aer.core.localization.tools.C4886a;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: gp.a */
/* loaded from: classes.dex */
public final class C14941a implements InterfaceC8684c {

    /* renamed from: a */
    public final C4886a f44107a;

    /* renamed from: b */
    public final String f44108b;

    public C14941a(C4886a localeManager) {
        Intrinsics.checkNotNullParameter(localeManager, "localeManager");
        this.f44107a = localeManager;
        this.f44108b = "setAppLanguage";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        String strM60492c;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        if (c18800j != null && (strM60492c = c18800j.m60492c()) != null) {
            if (StringsKt.isBlank(strM60492c)) {
                strM60492c = null;
            }
            if (strM60492c != null) {
                this.f44107a.m20341g(strM60492c);
            }
        }
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f44108b;
    }
}
