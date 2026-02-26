package p811zc;

import com.aliexpress.aer.adultSettings.localStorage.InterfaceC4577a;
import com.aliexpress.aer.adultSettings.localStorage.LocalUserAdultInfo;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.C18793c;
import kw.InterfaceC18801k;

/* renamed from: zc.e */
/* loaded from: classes.dex */
public final class C23390e implements InterfaceC8684c {

    /* renamed from: a */
    public final InterfaceC4577a f69688a;

    /* renamed from: b */
    public final String f69689b;

    public C23390e(InterfaceC4577a userAdultInfoLocalStorage) {
        Intrinsics.checkNotNullParameter(userAdultInfoLocalStorage, "userAdultInfoLocalStorage");
        this.f69688a = userAdultInfoLocalStorage;
        this.f69689b = "setAdultInfo";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18793c c18793c = interfaceC18801kM32886e instanceof C18793c ? (C18793c) interfaceC18801kM32886e : null;
        this.f69688a.mo19174b(LocalUserAdultInfo.Status.INSTANCE.m19172a(c18793c != null ? Boolean.valueOf(c18793c.m60472c()) : null));
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f69689b;
    }
}
