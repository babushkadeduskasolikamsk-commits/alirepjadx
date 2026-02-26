package p340jr;

import com.aliexpress.framework.manager.shipTo.Country;
import com.aliexpress.framework.manager.shipTo.ShipTo;
import hr.InterfaceC15195a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: jr.a */
/* loaded from: classes.dex */
public abstract class AbstractC17533a {
    /* renamed from: a */
    public static final boolean m57280a(InterfaceC15195a shipToManager, String str, String str2, String str3, String str4, String str5, Double d11, Double d12, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(shipToManager, "shipToManager");
        ShipTo shipToMo29931b = shipToManager.mo29931b();
        if (str == null && str2 == null && str4 == null) {
            shipToManager.mo29932c(shipToMo29931b.getCountry(), null, null, null, null, null, null);
            return true;
        }
        ShipTo shipToM29918a = new ShipTo.C7939b().m29924g(str != null ? new Country(str, null) : shipToMo29931b.getCountry()).m29928k(str2, str3).m29921d(str4, str5).m29923f(d11, d12).m29926i(str6).m29929l(str7).m29919b(str8).m29918a();
        if (Intrinsics.areEqual(shipToMo29931b, shipToM29918a)) {
            return false;
        }
        shipToManager.mo29930a(shipToM29918a);
        return true;
    }
}
