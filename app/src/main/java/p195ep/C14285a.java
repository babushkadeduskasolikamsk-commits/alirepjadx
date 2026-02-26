package p195ep;

import com.aliexpress.android.aerShopcartService.AerShopcartService;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.C18797g;
import kw.InterfaceC18801k;
import p548r9.AbstractC20694c;

/* renamed from: ep.a */
/* loaded from: classes.dex */
public final class C14285a implements InterfaceC8684c {

    /* renamed from: a */
    public static final C14285a f42202a = new C14285a();

    /* renamed from: b */
    public static final String f42203b = "updateLocalCartCount";

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        AerShopcartService aerShopcartService;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18797g c18797g = interfaceC18801kM32886e instanceof C18797g ? (C18797g) interfaceC18801kM32886e : null;
        if (c18797g == null || (aerShopcartService = (AerShopcartService) AbstractC20694c.getServiceInstance(AerShopcartService.class)) == null) {
            return null;
        }
        aerShopcartService.setLocalShopcartCount((int) c18797g.m60486c());
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return f42203b;
    }
}
