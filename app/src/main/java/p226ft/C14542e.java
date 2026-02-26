package p226ft;

import android.content.Context;
import com.aliexpress.module.share.service.unit.UnitInfoFactory;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8182a;
import et.AbstractC14291a;
import java.util.ArrayList;
import java.util.List;
import p140ct.C13836c;

/* renamed from: ft.e */
/* loaded from: classes4.dex */
public class C14542e extends AbstractC14291a {
    @Override // et.AbstractC14291a
    /* renamed from: b */
    public List mo50438b(Context context) {
        ArrayList arrayList = new ArrayList();
        if (AbstractC8182a.m30844w(AbstractC8160a.m30717b(), UnitInfoFactory.PACKAGEID_KAKAOTALK)) {
            arrayList.add(this.f42216a.getShareUnitFactory().buildSystemDefaultShareUnit(UnitInfoFactory.buildKakaotalkShareUnitInfo()));
        }
        if (AbstractC8182a.m30844w(AbstractC8160a.m30717b(), UnitInfoFactory.PACKAGEID_WHATSAPP)) {
            arrayList.add(this.f42216a.getShareUnitFactory().buildSystemDefaultShareUnit(UnitInfoFactory.buildWhatsAppShareUnitInfo()));
        }
        if (AbstractC8182a.m30844w(AbstractC8160a.m30717b(), UnitInfoFactory.PACKAGEID_MESSENGER)) {
            arrayList.add(new C13836c());
        }
        if (AbstractC8182a.m30844w(AbstractC8160a.m30717b(), UnitInfoFactory.PACKAGEID_INSTAGRAM)) {
            arrayList.add(this.f42216a.getShareUnitFactory().buildSystemDefaultShareUnit(UnitInfoFactory.buildInstagramDirectShareUnitInfo()));
        }
        if (AbstractC8182a.m30844w(AbstractC8160a.m30717b(), UnitInfoFactory.PACKAGEID_TWITTER)) {
            arrayList.add(this.f42216a.getShareUnitFactory().buildSystemDefaultShareUnit(UnitInfoFactory.buildTwitterShareUnitInfo()));
        }
        if (AbstractC8182a.m30844w(AbstractC8160a.m30717b(), UnitInfoFactory.PACKAGEID_GMAIL)) {
            arrayList.add(this.f42216a.getShareUnitFactory().buildSystemDefaultShareUnit(UnitInfoFactory.buildGmailShareUnitInfo()));
        }
        if (AbstractC8182a.m30844w(AbstractC8160a.m30717b(), UnitInfoFactory.PACKAGEID_TELEGRAM)) {
            arrayList.add(this.f42216a.getShareUnitFactory().buildSystemDefaultShareUnit(UnitInfoFactory.buildTelegramShareUnitInfo()));
        }
        m50437a(arrayList, context);
        return arrayList;
    }
}
