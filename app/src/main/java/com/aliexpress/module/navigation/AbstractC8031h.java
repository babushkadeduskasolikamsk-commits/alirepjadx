package com.aliexpress.module.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import ar.AbstractC3083a;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.common.util.AbstractC7863e;
import com.aliexpress.common.util.AbstractC7870l;
import com.aliexpress.framework.inject.traffic.TrafficService;
import com.aliexpress.module.navigation.AEDispatcher;
import com.aliexpress.module.navigation.AEExecutor;
import com.aliexpress.module.navigation.dispatcher.AEDispatcherCart;
import com.aliexpress.module.navigation.mixer.MixerBackToDispatcher;
import com.aliexpress.module.navigation.mixer.MixerBackToRootDispatcher;
import com.aliexpress.module.navigation.mixer.MixerFlowBottomSheetDispatcher;
import com.aliexpress.module.navigation.mixer.MixerFlowCloseDispatcher;
import com.aliexpress.module.navigation.mixer.MixerFlowFullscreenDispatcher;
import com.aliexpress.module.navigation.mixer.MixerScreenAddDispatcher;
import com.aliexpress.module.navigation.mixer.MixerScreenCloseDispatcher;
import com.aliexpress.module.navigation.mixer.MixerScreenReplaceDispatcher;
import com.aliexpress.module.navigation.onboarding.dispatcher.OnBoardingQueueAppendDispatcher;
import com.aliexpress.module.navigation.onboarding.dispatcher.OnBoardingQueueCancelAllDispatcher;
import com.aliexpress.module.navigation.onboarding.dispatcher.OnBoardingQueueInsertDispatcher;
import com.aliexpress.module.ugc.adapter.service.IUgcAdapterService;
import com.aliexpress.service.nav.AbstractC8172a;
import com.aliexpress.service.nav.C8174c;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;
import java.util.Map;
import p317j0.InterfaceC17370c;
import p364kf.C17759a;
import p548r9.AbstractC20694c;
import p564rr.AbstractC20866c;
import p625tp.AbstractC21913a;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;

/* renamed from: com.aliexpress.module.navigation.h */
/* loaded from: classes.dex */
public abstract class AbstractC8031h {

    /* renamed from: a */
    public static boolean f24757a = false;

    /* renamed from: com.aliexpress.module.navigation.h$a */
    /* loaded from: classes4.dex */
    public class a implements InterfaceC22816b {

        /* renamed from: a */
        public final /* synthetic */ Activity f24758a;

        /* renamed from: b */
        public final /* synthetic */ String f24759b;

        public a(Activity activity, String str) {
            this.f24758a = activity;
            this.f24759b = str;
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            Nav.m30740h(this.f24758a).m30750D(this.f24759b);
        }
    }

    /* renamed from: com.aliexpress.module.navigation.h$b */
    /* loaded from: classes4.dex */
    public class b implements InterfaceC22816b {

        /* renamed from: a */
        public final /* synthetic */ Map f24760a;

        /* renamed from: b */
        public final /* synthetic */ Activity f24761b;

        public b(Map map, Activity activity) {
            this.f24760a = map;
            this.f24761b = activity;
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            String str = (String) this.f24760a.get("return_url");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Nav.m30740h(this.f24761b).m30750D("https://aliexpress.ru/new_inapp_browser?url=" + str);
            this.f24761b.finish();
        }
    }

    static {
        m30209h();
    }

    /* renamed from: a */
    public static void m30202a(String str, AEDispatcher aEDispatcher) {
        m30204c(str, aEDispatcher);
        m30203b(str, aEDispatcher);
    }

    /* renamed from: b */
    public static void m30203b(String str, AEDispatcher aEDispatcher) {
        AEExecutor.m30128h(str, aEDispatcher);
    }

    /* renamed from: c */
    public static void m30204c(String str, AEDispatcher aEDispatcher) {
        AEDispatcher.m30105j(str, aEDispatcher);
    }

    /* renamed from: d */
    public static boolean m30205d(Activity activity, String str) {
        Intent intent = new Intent();
        intent.setData(Uri.parse(str));
        intent.setAction("android.intent.action.VIEW");
        intent.setPackage(activity.getApplicationContext().getPackageName());
        return !activity.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
    }

    /* renamed from: e */
    public static String m30206e(Activity activity, String str, String str2) {
        return (((Boolean) C17759a.m57845h0().getValue()).booleanValue() && m30205d(activity, str)) ? C8036m.m30215g().m30223i(str) : C8036m.m30215g().m30219d(str, str2);
    }

    /* renamed from: f */
    public static boolean m30207f(Activity activity, Context context, Fragment fragment, InterfaceC17370c interfaceC17370c, String str) {
        String strReplace;
        try {
            if (!f24757a) {
                m30209h();
            }
            if (TextUtils.isEmpty(str)) {
                strReplace = str;
            } else {
                HashMap map = new HashMap();
                strReplace = str.trim();
                map.put("url", strReplace);
                if (strReplace.contains("itao") || strReplace.contains("src")) {
                    TrackUtil.onCommitEvent("DISPATCHER_URL_ACTION", map);
                }
                TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
                if (trafficService != null) {
                    trafficService.trackAffUrl(activity, strReplace);
                }
            }
            if (strReplace.startsWith("android-app://com.alibaba.aliexpresshd/aliexpress/")) {
                strReplace = strReplace.replace("android-app://com.alibaba.aliexpresshd/aliexpress/", "aliexpress://");
            }
            HashMap mapM29441c = AbstractC7863e.m29441c(strReplace);
            String str2 = (String) mapM29441c.get("_login");
            if ((AbstractC8194m.m30880a(str2, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES) || AbstractC8194m.m30880a(str2, "YES")) && !C7039f.f22165a.mo26839a()) {
                C8174c.m30783e(strReplace);
                C8174c.m30788j(strReplace, "Auth screen is opening");
                AbstractC22815a.m72456b(activity, new a(activity, strReplace));
                return true;
            }
            if (strReplace.matches("(http|https)://login\\.aliexpress\\.(com|ru).*") && !C7039f.f22165a.mo26839a()) {
                C8174c.m30783e(strReplace);
                C8174c.m30788j(strReplace, "Auth screen is opening");
                AbstractC22815a.m72456b(activity, new b(mapM29441c, activity));
                return true;
            }
            IUgcAdapterService iUgcAdapterService = (IUgcAdapterService) AbstractC20694c.getServiceInstance(IUgcAdapterService.class);
            if (strReplace.startsWith("aliexpress")) {
                String strM30206e = m30206e(activity, strReplace, "aliexpress");
                if (TextUtils.isEmpty(strM30206e)) {
                    strM30206e = strReplace;
                } else {
                    if (strM30206e.startsWith(OConstant.HTTP) ? m30208g(activity, fragment, interfaceC17370c, strM30206e) : false) {
                        return true;
                    }
                }
                if (!AbstractC20866c.m66750g(strM30206e) || iUgcAdapterService == null) {
                    AEDispatcher.m30101f(activity, context, strM30206e);
                } else {
                    C8174c.m30786h(strM30206e, "UgcService is involved");
                    iUgcAdapterService.dispatch(activity, strM30206e, "", null, fragment);
                }
                return true;
            }
            if (strReplace.startsWith("aecmd")) {
                String strM30206e2 = m30206e(activity, strReplace, "aecmd");
                if (TextUtils.isEmpty(strM30206e2)) {
                    strM30206e2 = strReplace;
                } else {
                    if (strM30206e2.startsWith(OConstant.HTTP) ? m30208g(activity, fragment, interfaceC17370c, strM30206e2) : false) {
                        return true;
                    }
                }
                if (!AbstractC20866c.m66750g(strM30206e2) || iUgcAdapterService == null) {
                    C8174c.m30786h(strM30206e2, "aecmd command is involved");
                    AEExecutor.m30124d(interfaceC17370c, activity, strM30206e2);
                } else {
                    C8174c.m30786h(strM30206e2, "UgcService is involved");
                    iUgcAdapterService.dispatch(activity, strM30206e2, "", null, fragment);
                }
                return true;
            }
            if (AbstractC20866c.m66750g(strReplace) && iUgcAdapterService != null) {
                C8174c.m30786h(strReplace, "UgcService is involved");
                iUgcAdapterService.dispatch(activity, strReplace, "", null, fragment);
                return true;
            }
            if (!TextUtils.isEmpty(strReplace)) {
                if (strReplace.startsWith(AbstractC3083a.f11235a)) {
                    HashMap map2 = new HashMap();
                    map2.put("url", strReplace);
                    TrackUtil.onCommitEvent("EVENT_URL_NO_SCHEME", map2);
                    strReplace = AbstractC3083a.f11236b + strReplace;
                } else if (strReplace.startsWith("intent://") || strReplace.startsWith("itao://") || strReplace.startsWith("market://") || strReplace.startsWith("mailto://") || strReplace.startsWith("tel://")) {
                    C8174c.m30786h(strReplace, "Unexpected scheme");
                    try {
                        activity.startActivity(AbstractC8172a.m30778a(strReplace, activity));
                        activity.finish();
                    } catch (Exception e11) {
                        AbstractC8190i.m30866d("", e11, new Object[0]);
                    }
                    return true;
                }
            }
            if (strReplace.startsWith(AbstractC21913a.f65243c)) {
                strReplace = strReplace.replace(AbstractC21913a.f65243c, "");
            }
            if (strReplace.startsWith(AbstractC21913a.f65244d)) {
                strReplace = strReplace.replace(AbstractC21913a.f65244d, "");
            }
            HashMap mapM29441c2 = AbstractC7863e.m29441c(strReplace);
            if ((mapM29441c2 != null && (!TextUtils.isEmpty((CharSequence) mapM29441c2.get("_tile_tpl")) || Boolean.parseBoolean((String) mapM29441c2.get("wh_tile")))) || (strReplace != null && strReplace.matches(".*preview.aliexpress.com/tile.*"))) {
                try {
                    Bundle bundle = new Bundle();
                    bundle.putString("url", strReplace);
                    C8174c.m30786h(strReplace, "Unexpected url, called bricks");
                    Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.com/app/bricks.html");
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
            if (mapM29441c2 != null && mapM29441c2.get("_outSide") != null && ((String) mapM29441c2.get("_outSide")).equals("YES")) {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strReplace));
                C8174c.m30786h(strReplace, "Unexpected param _outside");
                activity.startActivity(intent);
                return true;
            }
            if (mapM29441c2 != null && mapM29441c2.get("_needLogo") != null && !TextUtils.isEmpty((CharSequence) mapM29441c2.get("_needLogo"))) {
                String strM29456a = AbstractC7870l.m29456a(AbstractC7870l.m29456a("aecmd://native/goto/url", "url", AbstractC7870l.m29458c(strReplace)), "_needLogo", (String) mapM29441c2.get("_needLogo"));
                C8174c.m30786h(strReplace, "Unexpected param _needLogo");
                AEExecutor.m30124d(interfaceC17370c, activity, strM29456a);
                return true;
            }
            if (!strReplace.startsWith("http://s.click.aliexpress.com") && !strReplace.startsWith("https://s.click.aliexpress.com") && !strReplace.startsWith("http://a.aliexpress.ru") && !strReplace.startsWith("https://a.aliexpress.com") && !strReplace.startsWith("https://m.aliexpress.com/app/tips_overlay")) {
                String strM30206e3 = m30206e(activity, strReplace, null);
                if (!TextUtils.isEmpty(strM30206e3)) {
                    if (strM30206e3.startsWith(OConstant.HTTP) ? m30208g(activity, fragment, interfaceC17370c, strM30206e3) : false) {
                        return true;
                    }
                    return m30210i(activity, interfaceC17370c, strM30206e3);
                }
            }
            return false;
        } catch (Exception e12) {
            AbstractC8190i.m30866d("", e12, new Object[0]);
            return false;
        }
    }

    /* renamed from: g */
    public static boolean m30208g(Activity activity, Fragment fragment, InterfaceC17370c interfaceC17370c, String str) {
        return m30207f(activity, activity, fragment, interfaceC17370c, str);
    }

    /* renamed from: h */
    public static void m30209h() {
        m30204c("goto", new AEDispatcher.AEDispatcherGotoUrl());
        m30204c("recommend", new AEDispatcher.AEDispatcherDetail());
        m30204c("wishlist/reduced", new AEDispatcher.AEDispatcherWishList());
        m30204c("mobilerecharge", new AEDispatcher.AEDispatcherMobileRecharge());
        m30204c("feedback2sns", new AEDispatcher.AEDispatcherFeedBackToSNS());
        m30203b("webapp/system/showimg", new AEExecutor.AECmdShowImg());
        m30203b("webapp/system/storeProducts", new AEExecutor.AEViewStoreProducts());
        m30203b("webapp/system/game325", new AEExecutor.AECmdGameApi());
        m30203b("webapp/interactive/playservice", new AEExecutor.AECmdPlayService());
        m30203b("webapp/goto/url", new AEExecutor.AECmdGo());
        m30203b("native/goto/url", new AEExecutor.AECmdGo());
        m30203b("webapp/datatrack/event", new AEExecutor.AECmdTrackEvent());
        m30203b("webapp/datatrack/page", new AEExecutor.AECmdTrackPage());
        m30203b("webapp/window/size", new AEExecutor.AECmdWinSize());
        m30203b("webapp/window/dismiss", new AEExecutor.AECmdWinDismiss());
        m30203b("webapp/window/openShakeMode", new AEExecutor.AECmdShakeOpen());
        m30203b("webapp/window/closeShakeMode", new AEExecutor.AECmdShakeClose());
        m30203b("webapp/window/landscape", new AEExecutor.AECmdLandScape());
        m30203b("webapp/window/portrait", new AEExecutor.AECmdPortrait());
        m30203b("webapp/share", new AEExecutor.AECmdShare());
        m30203b("native/data/service", new AEExecutor.AECmdDataService());
        m30203b("webapp/system/upload/photo", new AEExecutor.AECmdUploadPhoto());
        m30203b("store/home", new AEExecutor.AECmdStoreHome());
        m30203b("webapp/system/saveimg", new AEExecutor.AECmdSaveImg());
        m30203b("webapp/window/toast", new AEExecutor.AECmdToast());
        m30203b("webapp/system/login", new AEExecutor.AECmdLogin());
        m30203b("webapp/system/islogin", new AEExecutor.AECmdIsLogin());
        m30203b("webapp/window/shake", new AEExecutor.AECmdShake());
        m30203b("webapp/system/send", new AEExecutor.AECmdSend());
        m30203b("webapp/system/sendwithlogin", new AEExecutor.AECmdSendWithLogin());
        m30203b("webapp/system/network", new AEExecutor.AECmdNetWork());
        m30203b("webapp/system/appinfo", new AEExecutor.AECmdAppInfo());
        m30203b("webapp/system/battery", new AEExecutor.AECmdBattery());
        m30203b("webapp/redirect/url", new AEExecutor.AECmdGo());
        m30203b("webapp/system/copy", new AEExecutor.AECmdCopy());
        m30203b("address", new AEExecutor.AECmdAddress());
        m30203b("Logistics", new AEExecutor.AECmdMyTrackInfo());
        m30203b("opendispute", new AEExecutor.AECmdDisputeOpen());
        m30203b("disputedetail", new AEExecutor.AECmdDisputeDetail());
        m30203b("buy/product/similar", new AEExecutor.AECmdCartGetSimilarProducts());
        m30203b("canShareOrderList", new AEExecutor.AECmdCanShareOrderList());
        m30203b("feedbacklist2photoreview", new AEExecutor.AECmdCanShareOrderList());
        m30203b("coins/refreshUserCoinsInfo", new AEExecutor.AECmdCoinsRefreshUserCoinsInfo());
        m30203b("docointask", new AEExecutor.AECmdCoinTask());
        m30203b("search", new AEExecutor.AEViewSearch());
        m30203b("search/mainSearch", new AEExecutor.AEViewSearch());
        m30203b("search/images", new AEExecutor.AEViewSearchImage());
        m30203b("app/nav", new AEExecutor.AppNavDispatcher());
        m30203b("search/albume", new AEExecutor.AlbumDetailExecutor());
        m30203b("QandADetail", new AEExecutor.QandADetailExecutor());
        m30203b("webapp/gdpr/get", new AEExecutor.AECmdGDPRGet());
        m30203b("webapp/gdpr/save", new AEExecutor.AECmdGDPRSave());
        m30202a("native/goto/category", new AEExecutor.AEGotoCategory());
        m30202a("wishlist", new AEDispatcher.AEDispatcherWishList());
        m30202a("home", new AEDispatcher.AEDispatcherHome());
        m30202a("superdeal", new AEDispatcher.AEDispatcherHome());
        m30202a("account", new AEDispatcher.AEDispatcherMyAccount());
        m30202a("cart", new AEDispatcherCart());
        m30202a("product/detail", new AEDispatcher.AEDispatcherDetail());
        m30202a("list", new AEDispatcher.AEDispatcherProductList());
        m30202a(AEDispatcher.f24651d, new AEDispatcher.AEDispatcherProductList());
        m30202a("search/ru/catProductList", new AEDispatcher.AEDispatcherCategoryResult());
        m30202a("product/feedback", new AEDispatcher.AEDispatcherBuyerFeedback());
        m30202a("tasklist", new AEDispatcher.AEDispatcherMyTaskList());
        m30202a("taskdetail", new AEDispatcher.AEDispatcherMyTaskList());
        m30202a("allorders", new AEDispatcher.AEDispatcherOrderList());
        m30202a("order/detail", new AEDispatcher.AEDispatcherOrderDetail());
        m30202a("order/writeToSupport", new AEDispatcher.AEDispatcherOrderWriteToSupport());
        m30202a("product/coinsExchangeDetail", new AEDispatcher.AEDispatcherCoinsExchangeProductDetail());
        m30202a("native/channel", new AEExecutor.AEGotoChannel());
        m30202a("product/sku", new AEDispatcher.AEDispatcherProductSku());
        m30202a("video/live/show", new AEDispatcher.AEDispatcherLiveDetail());
        m30202a("video/live/push", new AEDispatcher.AEDispatcherLiveStream());
        m30202a("video/live/landing", new AEDispatcher.AEDispatcherLiveLanding());
        m30202a("ugcShopNews/postdetail", new AEDispatcher.AEDispatcherStoreClubDetail());
        MixerFlowFullscreenDispatcher.m30242q();
        MixerFlowBottomSheetDispatcher.m30238q();
        MixerScreenAddDispatcher.m30244s();
        MixerScreenReplaceDispatcher.m30248s();
        MixerScreenCloseDispatcher.m30246s();
        MixerFlowCloseDispatcher.m30240s();
        MixerBackToDispatcher.m30234r();
        MixerBackToRootDispatcher.m30236r();
        AbstractC8029f.m30200a();
        m30202a("address/edit", new AEDispatcher.AEDispatcherAddressEdit());
        m30202a("address/address/add", new AEDispatcher.AEDispatcherAddressEdit());
        m30202a("dynamic/broadcastChannel", new AEExecutor.AECmdDynamicBroadcastChannel());
        m30202a("share/backflow", new AEExecutor.AECmdUniformShareBack());
        m30202a("productdetail/golden_item_popup", new AEDispatcher.AEGoldenItemPopupDispatcher());
        m30202a("productdetail/product/description", new AEDispatcher.AEProductDetail5HDispatcher());
        m30202a("productdetail/product/reviewImagePreview", new AEDispatcher.AEReviewImagePreviewDispatcher());
        m30202a("productdetail/product/pick", new AEDispatcher.AEMiniProductDetail());
        m30202a("flashdeal", new AEFlashDeal());
        m30202a("1pnn", new AEOnePNN());
        m30202a("bigsaveDeeplink", new AEBigSave());
        m30202a("hitsDeeplink", new AEDispatcherHits());
        m30202a("choiceDeeplink", new AEChoice());
        m30202a("productdetail/gallery", new AEDispatcher.AEProductGallery());
        m30202a("qna", new AEDispatcherQna());
        m30202a("productdetail/price_badge", new AEDispatcher.AEPdpBadgeInfoPopupDispatcher());
        m30202a("member/signin", new AEExecutor.LoginAEDispatcher());
        m30202a("member/signin/dialog", new AEExecutor.LoginDialogAEDispatcher());
        m30202a("member/settings", new AEExecutor.AccountSettingsDispatcher());
        m30202a("member/change/email", new AEExecutor.ChangeEmailDispatcher());
        m30202a("member/change/emailV2", new AEExecutor.ChangeEmailV2Dispatcher());
        m30202a("member/change/phone", new AEExecutor.ChangePhoneDispatcher());
        m30202a("member/change/phoneV2", new AEExecutor.ChangePhoneV2Dispatcher());
        m30202a("member/change/password", new AEExecutor.ChangePasswordDispatcher());
        m30202a("orders/list", new AEDispatcher.AEDispatcherOrderList());
        m30202a("account/wishlist", new AEDispatcher.AEDispatcherWishList());
        m30202a("profile/wishlist", new AEDispatcher.AEDispatcherWishList());
        m30202a("account/aboutApp", new AEExecutor.AboutAppDispatcher());
        m30202a("message/chat", new AEExecutor.MessagesDispatcher());
        m30202a("function/notification/settings", new AEExecutor.NotificationSettingsDispatcher());
        m30202a("function/appsuggestion", new AEExecutor.AppSuggestionDispatcher());
        m30202a("delivery/address/map", new AEDispatcher.DeliveryAddressMap());
        m30202a("member/logout/dialog", new AEExecutor.LogoutDispatcher());
        m30202a("captcha/verify/finish", new AEExecutor.CaptchaVerifyFinish());
        m30202a("captcha/verify/success", new AEExecutor.CaptchaVerifySuccess());
        m30202a("session/verify/finish", new AEExecutor.SessionVerifyFinish());
        m30202a("session/verify/logout", new AEExecutor.SessionVerifyLogout());
        m30202a("reviews/product/create", new AEDispatcherReviewsCreate("https://m.aliexpress.ru/reviews/product/create.html"));
        m30202a("reviews/shipping/create", new AEDispatcherReviewsCreate("https://m.aliexpress.ru/reviews/shipping/create.html"));
        m30202a("reviews/product/additional/create", new AEDispatcherReviewsCreate("https://m.aliexpress.ru/reviews/product/create.html"));
        m30202a("reviews/open/rateProduct", new AEDispatcherReviewsPushRedirect("https://m.aliexpress.ru/reviews/open/rateProduct.htm"));
        m30202a("reviews/product/all", new AEDispatcher.AEDispatcherReviewsList());
        m30202a("buy/startAddToCartUseCase", new AEDispatcher.AEDispatcherAddToCart());
        m30203b("reviewsGallery", new AEDispatcher.AEDispatcherReviewsGallery());
        m30202a("member/bindEmail", new AEDispatcher.BindingEmailDispatcher());
        m30202a("member/bindEmailV2", new AEDispatcher.BindingEmailV2Dispatcher());
        m30202a("member/bindPhone", new AEDispatcher.BindingPhoneDispatcher());
        m30202a("member/bindPhoneV2", new AEDispatcher.BindingPhoneV2Dispatcher());
        m30203b("buy/shopcart/update", new AEExecutor.ShopcartUpdateDispatcher());
        m30204c("openNativePhoneApp", new AEExecutor.FusionCallNativePhoneScreen());
        m30202a("requestAppReview", new AEExecutor.InAppReviewDispatcher());
        m30202a("filePicker/imageBottomSheet", new AEDispatcher.FilePickerImageBottomSheetDispatcher());
        m30202a("filePicker/imageBottomSheetLime", new AEDispatcher.FilePickerImageBottomSheetLimeDispatcher());
        m30202a("filePicker/imageBottomSheetV3", new AEDispatcher.FilePickerImageBottomSheetV3Dispatcher());
        m30202a("console", new AEDispatcher.AnalyticsConsole());
        m30202a("onboardingQueue/append", new OnBoardingQueueAppendDispatcher());
        m30202a("onboardingQueue/insert", new OnBoardingQueueInsertDispatcher());
        m30202a("onboardingQueue/cancelAll", new OnBoardingQueueCancelAllDispatcher());
        f24757a = true;
    }

    /* renamed from: i */
    public static boolean m30210i(Activity activity, InterfaceC17370c interfaceC17370c, String str) {
        if (str.startsWith("aliexpress://")) {
            AEDispatcher.m30101f(activity, activity, str);
            return true;
        }
        if (!str.startsWith("aecmd://")) {
            return false;
        }
        AEExecutor.m30124d(interfaceC17370c, activity, str);
        return true;
    }
}
