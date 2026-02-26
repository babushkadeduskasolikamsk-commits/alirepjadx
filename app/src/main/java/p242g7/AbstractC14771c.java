package p242g7;

import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.AbstractC4064f;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8194m;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p035b7.C3317h;
import p374ku.C18780e;

/* renamed from: g7.c */
/* loaded from: classes.dex */
public abstract class AbstractC14771c {

    /* renamed from: a */
    public static List f43673a = new ArrayList();

    /* renamed from: b */
    public static HashMap f43674b = new HashMap();

    /* renamed from: c */
    public static HashMap f43675c;

    static {
        HashMap map = new HashMap();
        f43675c = map;
        map.put("order.placeOrder", "1E1851699NIBGRYXAQRZ6U");
        f43675c.put("task.exchangeRewardCoupon", "1E18108AHO70XO4MS7VZQK");
        f43675c.put("MobileMessageSeckill.seckillSubScribe", "1E18108UJMC0XOX46XUK5V");
        f43675c.put("coinGameService.doCoinTask", "1E185166OO27GR8LPVID6S");
        f43675c.put("Ugc.UgcLikeMobileApi.likeOrUnlikePost", "1E1851658R37GRS8VFI5KM");
        f43675c.put("Ugc.UgcGameMobileApi.receiveCoupon", "1E18108P06S0XO0Y1RR5S6");
        f43675c.put("marketing.obtainShoppingCoupon", "1E18516C27Y6GRFX89SBHX");
        f43675c.put("member.deviceRegister", "1A181087Z111XOB46S2M4Q");
        f43675c.put("invite.receiveNewUserCoupon", "1E18516I6437GRRL0IZ745");
        f43675c.put("member.accountActive", "1A181087Z111XOB46S2M4Q");
        f43675c.put("order.placerechargeorder", "1E185161TELBGR5SWTR05M");
        f43675c.put("Ugc.CouponMobileApi.getCoupon", "1E18516XB2HBGRQPQVQ8FL");
        f43675c.put("marketing.getShareShoppingCoupon", "1E185167AJZ6GRT1FDGALJ");
        f43675c.put("marketing.vote", "1E185164UEV6GR7ZT4LYSO");
        f43675c.put("marketing.assignPlateCouponByPromotionId", "1E18516WIODBGRW2F8OSXC");
        f43675c.put("order.placeOrder_coin", "1E1851699NIBGRYXAQRZ6U");
        f43675c.put("MarketingTrialService.doApply", "1E189135E5B2UTJW13ZBMD");
        f43673a.add("order.placeOrder");
        f43673a.add("order.placeOrder_coin");
        f43673a.add("payment.applyForPayment");
        f43673a.add("task.exchangeRewardCoupon");
        f43673a.add("MobileApiService.callApiWithTokenH5");
        f43673a.add("MobileApiService.callApiWithoutTokenH5");
        f43673a.add("order.orderConfirmEdit");
        f43673a.add("coupon.sendCouponByAwardCode");
        f43673a.add("MobileMessageSeckill.seckillSubScribe");
        f43673a.add("order.orderConfirm");
        f43673a.add("gameAPI");
        f43673a.add("member.register");
        f43673a.add("member.login");
        f43673a.add("member.loginandbind");
        f43673a.add("member.snslogin");
        f43673a.add("issue.cancelIssue");
        f43673a.add("issue.createIssue");
        f43673a.add("issue.agreeSolution");
        f43673a.add("deviceInfo");
        f43673a.add("coinGameService.doCoinTask");
        f43673a.add("marketing.exchangeShoppingCouponWithCoin");
        f43673a.add("marketing.obtainShoppingCoupon");
        f43673a.add("Ugc.UgcGameMobileApi.receiveCoupon");
        f43673a.add("Ugc.UgcLikeMobileApi.likeOrUnlikePost");
        f43673a.add("member.deviceRegister");
        f43673a.add("invite.receiveNewUserCoupon");
        f43673a.add("member.accountActive");
        f43673a.add("order.placerechargeorder");
        f43674b.put("order.placeOrder", "1");
        f43674b.put("order.placeOrder_coin", "1");
        f43674b.put("payment.applyForPayment", "1");
        f43674b.put("task.exchangeRewardCoupon", "1");
        f43674b.put("MobileApiService.callApiWithTokenH5", "1");
        f43674b.put("MobileApiService.callApiWithoutTokenH5", "1");
        f43674b.put("order.orderConfirmEdit", "1");
        f43674b.put("coupon.sendCouponByAwardCode", "1");
        f43674b.put("MobileMessageSeckill.seckillSubScribe", "1");
        f43674b.put("order.orderConfirm", "1");
        f43674b.put("gameAPI", "1");
        f43674b.put("member.register", "1");
        f43674b.put("member.login", "1");
        f43674b.put("member.loginandbind", "1");
        f43674b.put("member.snslogin", "1");
        f43674b.put("issue.cancelIssue", "1");
        f43674b.put("issue.createIssue", "1");
        f43674b.put("issue.agreeSolution", "1");
        f43674b.put("deviceInfo", "1");
        f43674b.put("coinGameService.doCoinTask", "1");
        f43674b.put("marketing.exchangeShoppingCouponWithCoin", "1");
        f43674b.put("marketing.obtainShoppingCoupon", "1");
        f43674b.put("Ugc.UgcGameMobileApi.receiveCoupon", "1");
        f43674b.put("Ugc.UgcLikeMobileApi.likeOrUnlikePost", "1");
        f43674b.put("member.deviceRegister", "1");
        f43674b.put("invite.receiveNewUserCoupon", "1");
        f43674b.put("member.accountActive", "1");
        f43674b.put("order.placerechargeorder", "1");
    }

    /* renamed from: a */
    public static void m51931a(C3317h.a aVar) {
        aVar.m15034b(DictionaryKeys.V2_UMID, AbstractC4064f.m17068k(AbstractC8160a.m30717b()));
        aVar.m15034b("umidTokenType", "SECURITY_TOKEN");
        aVar.m15034b("t", String.valueOf(AbstractC4064f.m17067j()));
        aVar.m15034b("appKey", C18780e.m60429b().m60431c().mo60414a());
        aVar.m15034b("wua", AbstractC4064f.m17069l(AbstractC8160a.m30717b()));
    }

    /* renamed from: b */
    public static void m51932b(GdmOceanNetScene gdmOceanNetScene) {
        if (gdmOceanNetScene.f13900rr.f13893a != null) {
            String strM51935e = m51935e(gdmOceanNetScene);
            if (f43674b.get(gdmOceanNetScene.getApiName()) == null && !gdmOceanNetScene.isNeedAddMteeHeader() && strM51935e == null) {
                return;
            }
            if (strM51935e != null) {
                gdmOceanNetScene.putRequest("asac", strM51935e);
            }
            gdmOceanNetScene.putRequest(DictionaryKeys.V2_UMID, AbstractC4064f.m17068k(AbstractC8160a.m30717b()));
            gdmOceanNetScene.putRequest("umidTokenType", "SECURITY_TOKEN");
            gdmOceanNetScene.putRequest("t", String.valueOf(AbstractC4064f.m17067j()));
            gdmOceanNetScene.putRequest("wua", AbstractC4064f.m17069l(AbstractC8160a.m30717b()));
            gdmOceanNetScene.putRequest("aliId", GdmNetConfig.m16987v().m17012s());
            gdmOceanNetScene.putRequest("appKey", GdmNetConfig.m16987v().m17013t());
        }
    }

    /* renamed from: c */
    public static void m51933c(String str, C3317h.a aVar) {
        Iterator it = f43673a.iterator();
        while (it.hasNext()) {
            if (str.contains((String) it.next())) {
                m51931a(aVar);
                return;
            }
        }
    }

    /* renamed from: d */
    public static String m51934d(String str) {
        return (String) f43675c.get(str);
    }

    /* renamed from: e */
    public static String m51935e(GdmOceanNetScene gdmOceanNetScene) {
        String strM17131a = gdmOceanNetScene.f13900rr.f13893a.m17131a("asac");
        return AbstractC8194m.m30883d(strM17131a) ? m51934d(gdmOceanNetScene.getApiName()) : strM17131a;
    }

    /* renamed from: f */
    public static void m51936f(String str, String str2) {
        if (AbstractC8194m.m30886g(str2) && AbstractC8194m.m30886g(str)) {
            f43675c.put(str, str2);
        }
    }
}
