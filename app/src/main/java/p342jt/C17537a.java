package p342jt;

import android.content.Context;
import android.text.TextUtils;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.module.share.service.unit.UnitInfoFactory;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8182a;
import et.AbstractC14291a;
import java.util.ArrayList;
import java.util.List;
import p140ct.C13836c;

/* renamed from: jt.a */
/* loaded from: classes4.dex */
public class C17537a extends AbstractC14291a {

    /* renamed from: b */
    public List f50662b;

    public C17537a(List list) {
        this.f50662b = list;
    }

    @Override // et.AbstractC14291a
    /* renamed from: b */
    public List mo50438b(Context context) {
        ArrayList arrayList = new ArrayList();
        String isoCode = C7940a.f24493a.mo29931b().getCountry().getIsoCode();
        for (C17542f c17542f : this.f50662b) {
            if (!TextUtils.isEmpty(c17542f.f50674b) && AbstractC8182a.m30844w(AbstractC8160a.m30717b(), c17542f.f50674b)) {
                if (!isoCode.equalsIgnoreCase("RU")) {
                    if (UnitInfoFactory.PACKAGEID_INSTAGRAM.equals(c17542f.f50674b)) {
                        arrayList.add(this.f42216a.getShareUnitFactory().buildSystemDefaultShareUnit(UnitInfoFactory.buildInstagramDirectShareUnitInfo()));
                    } else if (UnitInfoFactory.PACKAGEID_MESSENGER.equals(c17542f.f50674b)) {
                        arrayList.add(new C13836c());
                    }
                }
                if (UnitInfoFactory.PACKAGEID_TWITTER.equals(c17542f.f50674b)) {
                    arrayList.add(this.f42216a.getShareUnitFactory().buildSystemDefaultShareUnit(UnitInfoFactory.buildTwitterShareUnitInfo()));
                } else if ("com.vkontakte.android".equals(c17542f.f50674b)) {
                    arrayList.add(this.f42216a.getShareUnitFactory().buildSystemDefaultShareUnit(UnitInfoFactory.buildVkShareUnitInfo()));
                } else if (UnitInfoFactory.PACKAGEID_WHATSAPP.equals(c17542f.f50674b)) {
                    arrayList.add(this.f42216a.getShareUnitFactory().buildSystemDefaultShareUnit(UnitInfoFactory.buildWhatsAppShareUnitInfo()));
                } else if (UnitInfoFactory.PACKAGEID_VIBER.equals(c17542f.f50674b)) {
                    arrayList.add(this.f42216a.getShareUnitFactory().buildSystemDefaultShareUnit(UnitInfoFactory.buildViberShareUnitInfo()));
                } else if (UnitInfoFactory.PACKAGEID_RU_OK.equals(c17542f.f50674b)) {
                    arrayList.add(this.f42216a.getShareUnitFactory().buildSystemDefaultShareUnit(UnitInfoFactory.buildOkShareUnitInfo()));
                } else if (UnitInfoFactory.PACKAGEID_GMAIL.equals(c17542f.f50674b)) {
                    arrayList.add(this.f42216a.getShareUnitFactory().buildSystemDefaultShareUnit(UnitInfoFactory.buildGmailShareUnitInfo()));
                } else if (UnitInfoFactory.PACKAGEID_TELEGRAM.equals(c17542f.f50674b)) {
                    arrayList.add(this.f42216a.getShareUnitFactory().buildSystemDefaultShareUnit(UnitInfoFactory.buildTelegramShareUnitInfo()));
                }
            }
        }
        m50437a(arrayList, context);
        return arrayList;
    }
}
