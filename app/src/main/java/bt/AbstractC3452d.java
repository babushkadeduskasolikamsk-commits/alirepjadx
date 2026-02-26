package bt;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.aliexpress.module.share.service.IShareService;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.module.share.service.unit.UnitInfo;
import com.aliexpress.module.share.service.unit.UnitInfoFactory;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8194m;
import ht.C15204e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p140ct.C13841h;
import p548r9.AbstractC20694c;
import st.AbstractC21593a;

/* renamed from: bt.d */
/* loaded from: classes4.dex */
public abstract class AbstractC3452d {

    /* renamed from: a */
    public static final HashMap f12048a;

    /* renamed from: b */
    public static final Map f12049b;

    /* renamed from: c */
    public static final Map f12050c;

    static {
        HashMap map = new HashMap();
        f12048a = map;
        map.put("sns_VK", "com.vkontakte.android");
        map.put("sns_WhatsApp", UnitInfoFactory.PACKAGEID_WHATSAPP);
        map.put("sns_Viber", UnitInfoFactory.PACKAGEID_VIBER);
        map.put("sns_Instagram", UnitInfoFactory.PACKAGEID_INSTAGRAM);
        map.put("sns_Messenger", UnitInfoFactory.PACKAGEID_MESSENGER);
        map.put("sns_Twitter", UnitInfoFactory.PACKAGEID_TWITTER);
        map.put("sns_Mail", UnitInfoFactory.PACKAGEID_GMAIL);
        map.put("sns_KakaoTalk", UnitInfoFactory.PACKAGEID_KAKAOTALK);
        map.put("sns_Telegram", UnitInfoFactory.PACKAGEID_TELEGRAM);
        map.put("sns_OK", UnitInfoFactory.PACKAGEID_RU_OK);
        HashMap map2 = new HashMap();
        f12049b = map2;
        HashMap map3 = new HashMap();
        f12050c = map3;
        map2.put("Facebook", "com.facebook.katana");
        map2.put("Twitter", UnitInfoFactory.PACKAGEID_TWITTER);
        map2.put("Vkontakte", "com.vkontakte.android");
        map3.put("com.facebook.katana", "Facebook");
        map3.put(UnitInfoFactory.PACKAGEID_TWITTER, "Twitter");
        map3.put("com.vkontakte.android", "Vkontakte");
    }

    /* renamed from: a */
    public static IShareUnit m15344a(String str) {
        String str2 = (String) f12049b.get(str);
        if (TextUtils.isEmpty(str2)) {
            str2 = str;
        }
        String str3 = (String) f12050c.get(str);
        IShareService iShareService = (IShareService) AbstractC20694c.getServiceInstance(IShareService.class);
        if (UnitInfoFactory.PACKAGEID_TWITTER.equals(str2) || "Twitter".equals(str3)) {
            return iShareService.getShareUnitFactory().buildTwitterUnifyShareUnit();
        }
        if ("com.vkontakte.android".equals(str2) || "Vkontakte".equals(str3)) {
            return iShareService.getShareUnitFactory().buildVkUnifyShareUnit();
        }
        if ("Pinterest".equals(str3)) {
            return iShareService.getShareUnitFactory().buildPinterestUnifyShareUnit();
        }
        if (!AbstractC8182a.m30844w(AbstractC8160a.m30717b(), str2)) {
            return null;
        }
        UnitInfo unitInfo = new UnitInfo();
        unitInfo.setCheckInstalled(true);
        unitInfo.setPkgId(str2);
        return iShareService.getShareUnitFactory().buildSystemDefaultShareUnit(unitInfo);
    }

    /* renamed from: b */
    public static ArrayList m15345b(Activity activity, Intent intent, boolean z11) {
        PackageManager packageManager = activity.getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
            return new ArrayList();
        }
        ResolveInfo resolveInfo = listQueryIntentActivities.get(0);
        if (resolveInfo == null) {
            return new ArrayList();
        }
        IShareService iShareService = (IShareService) AbstractC20694c.getServiceInstance(IShareService.class);
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo2 : listQueryIntentActivities) {
            if (resolveInfo2 != null && resolveInfo.priority == resolveInfo2.priority && resolveInfo.isDefault == resolveInfo2.isDefault) {
                UnitInfo unitInfo = new UnitInfo();
                unitInfo.setPkgId(resolveInfo2.activityInfo.packageName);
                unitInfo.setClassName(resolveInfo2.activityInfo.name);
                CharSequence charSequenceLoadLabel = resolveInfo2.loadLabel(packageManager);
                if (charSequenceLoadLabel == null) {
                    charSequenceLoadLabel = resolveInfo2.activityInfo.packageName;
                }
                unitInfo.setDisplayName(charSequenceLoadLabel.toString());
                unitInfo.setIconDrawable(AbstractC21593a.m69262b(resolveInfo2));
                arrayList.add(new C13841h(unitInfo));
            }
        }
        arrayList.add(iShareService.getShareUnitFactory().buildQrCodeShareUnit(activity));
        Collections.sort(arrayList, new C15204e());
        if (z11) {
            arrayList.add(0, iShareService.getShareUnitFactory().buildCopyClickBoardShareUnit(activity));
        }
        return arrayList;
    }

    /* renamed from: c */
    public static List m15346c(Activity activity, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IShareUnit iShareUnit = (IShareUnit) it.next();
            if (iShareUnit != null) {
                UnitInfo unitInfo = iShareUnit.getUnitInfo();
                if (unitInfo == null || !AbstractC8194m.m30886g(unitInfo.getPkgId()) || unitInfo.getPkgId().startsWith(UnitInfoFactory.PACKAGEID_PRE_ALIEXPRESS)) {
                    arrayList.add(iShareUnit);
                } else if (AbstractC8182a.m30844w(activity, unitInfo.getPkgId())) {
                    arrayList.add(iShareUnit);
                }
            }
        }
        return arrayList;
    }
}
