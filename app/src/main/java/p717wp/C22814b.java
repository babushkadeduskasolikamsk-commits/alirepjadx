package p717wp;

import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.C18800j;
import kw.InterfaceC18801k;
import p753xp.C23026a;

/* renamed from: wp.b */
/* loaded from: classes.dex */
public final class C22814b implements InterfaceC8684c {

    /* renamed from: a */
    public final C23026a f67716a;

    /* renamed from: b */
    public final String f67717b;

    public C22814b(C23026a updateCurrencyUseCase) {
        Intrinsics.checkNotNullParameter(updateCurrencyUseCase, "updateCurrencyUseCase");
        this.f67716a = updateCurrencyUseCase;
        this.f67717b = "updateCurrency";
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
            this.f67716a.m72930a(strM60492c);
        }
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f67717b;
    }
}
