package p516qe;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.aer.core.mixer.p074ab.storage.C4947b;
import com.aliexpress.aer.core.mixer.p074ab.storage.dto.MixerAB;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.framework.manager.shipTo.City;
import com.aliexpress.framework.manager.shipTo.Region;
import com.aliexpress.framework.manager.shipTo.ShipTo;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p682vp.C22568b;
import pe.C20170g;

/* renamed from: qe.e */
/* loaded from: classes.dex */
public final class C20468e {

    /* renamed from: a */
    public static final C20468e f60192a = new C20468e();

    /* renamed from: b */
    public static C20170g f60193b = new C20170g(null, null, null, false, null, null, null, null, null, null, null, null, null, 8191, null);

    /* renamed from: a */
    public final C20170g m65460a(C20170g c20170g) {
        Boolean booleanStrictOrNull;
        Object next;
        String value;
        ShipTo shipToMo29931b = C7940a.f24493a.mo29931b();
        LoginInfo loginInfoM26851j = C7039f.f22165a.m26851j();
        Iterator it = C4947b.f17514a.m20488d().get().iterator();
        while (true) {
            booleanStrictOrNull = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((MixerAB) next).getAlias(), "abtest_override")) {
                break;
            }
        }
        MixerAB mixerAB = (MixerAB) next;
        String string = loginInfoM26851j != null ? Long.valueOf(loginInfoM26851j.memberSeq).toString() : null;
        String str = loginInfoM26851j != null ? loginInfoM26851j.loginId : null;
        C7039f c7039f = C7039f.f22165a;
        String strM26849h = c7039f.m26849h();
        String strM20334a = C4886a.m20334a();
        boolean zMo26839a = c7039f.mo26839a();
        String strMo71947b = C22568b.f67111a.mo71947b();
        String isoCode = shipToMo29931b.getCountry().getIsoCode();
        Region region = shipToMo29931b.getRegion();
        String strM29901a = region != null ? region.getCode() : null;
        City city = shipToMo29931b.getCity();
        String strM29885a = city != null ? city.getCode() : null;
        String isoCode2 = shipToMo29931b.getCountry().getIsoCode();
        if (mixerAB != null && (value = mixerAB.getValue()) != null) {
            booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(value);
        }
        return C20170g.copy$default(c20170g, string, str, strM20334a, zMo26839a, strMo71947b, isoCode, strM29901a, strM29885a, isoCode2, null, null, strM26849h, booleanStrictOrNull, 1536, null);
    }

    /* renamed from: b */
    public final C20170g m65461b() {
        return m65460a(f60193b);
    }

    /* renamed from: c */
    public final void m65462c(C20170g c20170g) {
        Intrinsics.checkNotNullParameter(c20170g, "<set-?>");
        f60193b = c20170g;
    }
}
