package p717wp;

import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18803m;
import kw.InterfaceC18801k;
import p682vp.InterfaceC22569c;

/* renamed from: wp.a */
/* loaded from: classes.dex */
public final class C22813a implements InterfaceC8684c {

    /* renamed from: a */
    public final InterfaceC22569c f67714a;

    /* renamed from: b */
    public final String f67715b;

    public C22813a(InterfaceC22569c currencyManager) {
        Intrinsics.checkNotNullParameter(currencyManager, "currencyManager");
        this.f67714a = currencyManager;
        this.f67715b = "getAppCurrencyCode";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        return AbstractC18803m.m60500a(this.f67714a.mo71947b());
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f67715b;
    }
}
