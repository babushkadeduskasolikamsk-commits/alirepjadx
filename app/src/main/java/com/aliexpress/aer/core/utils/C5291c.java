package com.aliexpress.aer.core.utils;

import bi.C3404b;
import bi.C3407e;
import ci.AbstractC3701e;
import ci.C3697a;
import ci.C3698b;
import ci.C3700d;
import com.aliexpress.aer.core.feature.extractor.AndroidEnableExtractor;
import com.aliexpress.aer.core.toggle.legacy.C5287a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.android.agoo.common.AgooConstants;
import p000.FeaturesInProgress;
import p159di.C14052a;
import p159di.C14054c;
import p364kf.AbstractC17761c;

/* renamed from: com.aliexpress.aer.core.utils.c */
/* loaded from: classes.dex */
public final class C5291c {

    /* renamed from: A */
    public static final C3404b f18290A;

    /* renamed from: B */
    public static final C3404b f18291B;

    /* renamed from: C */
    public static final C3404b f18292C;

    /* renamed from: a */
    public static final C5291c f18293a = new C5291c();

    /* renamed from: b */
    public static final C5287a f18294b = C5287a.a.m21500g(new C5287a.a().m21508j("Help relogin"), "help_relogin", false, null, 4, null).m21504d(FeaturesInProgress.HELP_RELOGIN).m21507i("help_relogin_feature_toggle_force").m21503c();

    /* renamed from: c */
    public static final C5287a f18295c = C5287a.a.m21500g(new C5287a.a().m21508j("UtAnalytics via background thread"), "ut_analytics_background_thread", false, null, 6, null).m21504d(FeaturesInProgress.UT_ANALYTICS_BACKGROUND_THREAD).m21507i("ut_analytics_in_background_preferences").m21503c();

    /* renamed from: d */
    public static final C5287a f18296d = C5287a.a.m21500g(new C5287a.a().m21508j("Host Gray List for WebView"), "web_view_url_gray_list_feature", false, null, 6, null).m21504d(FeaturesInProgress.WEB_VIEW_URL_GRAY_LIST_FEATURE).m21507i("web_view_url_gray_list_preferences").m21503c();

    /* renamed from: e */
    public static final C5287a f18297e = C5287a.a.m21500g(new C5287a.a().m21508j("Help Center https url fix"), "help_center_https_url", false, null, 6, null).m21504d(FeaturesInProgress.HELP_CENTER_HTTPS_URL).m21507i("help_center_https_url_fix_preferences").m21503c();

    /* renamed from: f */
    public static final C5287a f18298f = C5287a.a.m21500g(new C5287a.a().m21508j("Localized feedback endpoints"), "is_local_feedback_enabled", false, null, 6, null).m21504d(FeaturesInProgress.IS_LOCAL_FEEDBACK_ENABLED).m21507i("is_local_feedback_enabled_preferences").m21503c();

    /* renamed from: g */
    public static final C5287a f18299g = C5287a.a.m21500g(new C5287a.a().m21508j("Feedback complaint enabled"), "feedback_complaint_enabled", false, null, 6, null).m21504d(FeaturesInProgress.FEEDBACK_COMPLAINT_ENABLED).m21507i("feedback_complaint_enabled_preferences").m21503c();

    /* renamed from: h */
    public static final C5287a f18300h = C5287a.a.m21500g(new C5287a.a().m21508j("Feedback complaint enabled"), "force_https_protocol_in_webview", false, null, 6, null).m21504d(FeaturesInProgress.FORCE_HTTPS_PROTOCOL_IN_WEBVIEW).m21507i("force_https_protocol_in_webview_pref").m21503c();

    /* renamed from: i */
    public static final C5287a f18301i = C5287a.a.m21500g(new C5287a.a().m21508j("Pdp SKU L2L"), "pdp_sku_price_list_l2l", false, null, 6, null).m21504d(FeaturesInProgress.PDP_SKU_PRICE_LIST_L2L).m21507i("sku_price_list_l2l").m21503c();

    /* renamed from: j */
    public static final C5287a f18302j = C5287a.a.m21500g(new C5287a.a().m21508j("Enable Mixer Freight"), "pdp_logistic_l2l", false, null, 6, null).m21504d(FeaturesInProgress.PDP_LOGISTIC_L2L).m21507i("pdp_logistic_l2l_pref").m21503c();

    /* renamed from: k */
    public static final C5287a f18303k;

    /* renamed from: l */
    public static final C5287a f18304l;

    /* renamed from: m */
    public static final C5287a f18305m;

    /* renamed from: n */
    public static final C5287a f18306n;

    /* renamed from: o */
    public static final C5287a f18307o;

    /* renamed from: p */
    public static final C5287a f18308p;

    /* renamed from: q */
    public static final C5287a f18309q;

    /* renamed from: r */
    public static final C5287a f18310r;

    /* renamed from: s */
    public static final C5287a f18311s;

    /* renamed from: t */
    public static final C5287a f18312t;

    /* renamed from: u */
    public static final C5287a f18313u;

    /* renamed from: v */
    public static final C3404b f18314v;

    /* renamed from: w */
    public static final C3407e f18315w;

    /* renamed from: x */
    public static final C3407e f18316x;

    /* renamed from: y */
    public static final C3407e f18317y;

    /* renamed from: z */
    public static final C3407e f18318z;

    static {
        C5287a.a aVarM21500g = C5287a.a.m21500g(new C5287a.a().m21508j("Enable reload function on Fusion"), "enable_fusion_reload_function", false, null, 6, null);
        Boolean bool = Boolean.FALSE;
        f18303k = aVarM21500g.m21505e(bool).m21507i("enable_fusion_reload_function_pref").m21503c();
        f18304l = C5287a.a.m21500g(new C5287a.a().m21508j("Use xman session in aer webview"), "xman_session_in_aer_webview", false, null, 4, null).m21504d(FeaturesInProgress.XMAN_SESSION_IN_AER_WEBVIEW).m21507i("xman_session_in_aer_webview_pref").m21503c();
        f18305m = C5287a.a.m21500g(new C5287a.a().m21508j("EnableMiniPdp"), "enable_mini_pdp", true, null, 4, null).m21504d(FeaturesInProgress.ENABLE_MINI_PDP).m21507i("enable_mini_pdp_link_pref").m21503c();
        f18306n = C5287a.a.m21500g(new C5287a.a().m21508j("Enable support back pressed on MainActivity if flow host is null"), "main_activity_back_pressed_without_flow", false, null, 6, null).m21504d(FeaturesInProgress.MAIN_ACTIVITY_BACK_PRESSED_WITHOUT_FLOW).m21507i("pdp_full_fusion_main_activity_back_pressed_without_flow_pref").m21503c();
        f18307o = C5287a.a.m21500g(new C5287a.a().m21508j("Enable(disable) dynamic mixer navigation from native screens"), "is_dynamic_mixer_navigation_from_native_screens_enabled", false, null, 6, null).m21505e(bool).m21507i("is_dynamic_mixer_navigation_from_native_screens_enabled_pref").m21503c();
        f18308p = C5287a.a.m21500g(new C5287a.a().m21508j("Open Google Play feedback form after product review"), "reviews_google_play_feedback", false, null, 6, null).m21504d(FeaturesInProgress.REVIEWS_GOOGLE_PLAY_FEEDBACK_PREF).m21507i("reviews_google_play_feedback_pref").m21503c();
        f18309q = C5287a.a.m21500g(new C5287a.a().m21508j("Open AerWebView in tabs instead of fullscreen"), "open_aerwv_in_tabs", false, null, 6, null).m21504d(FeaturesInProgress.OPEN_AERWV_IN_TABS).m21507i("open_aerwv_in_tabs").m21503c();
        f18310r = C5287a.a.m21500g(new C5287a.a().m21508j("Fusion home screen"), "fusion_home_screen", false, null, 4, null).m21504d(FeaturesInProgress.FUSION_HOME_SCREEN).m21507i("fusion_home_screen_pref").m21503c();
        f18311s = C5287a.a.m21500g(new C5287a.a().m21508j("Init Sky in AeApp"), "init_sky_in_ae_app", true, null, 4, null).m21505e(bool).m21507i("init_sky_in_ae_app_pref").m21503c();
        f18312t = C5287a.a.m21500g(new C5287a.a().m21508j("Enable Navigation Bar Animation"), "enable_navigation_bar_animation", false, null, 4, null).m21505e(bool).m21507i("enable_navigation_bar_animation_pref").m21503c();
        f18313u = C5287a.a.m21500g(new C5287a.a().m21508j("Open RateMoreProduct screen after order review"), "open_rate_more_products", false, null, 6, null).m21504d(FeaturesInProgress.OPEN_RATE_MORE_PRODUCTS).m21507i("open_rate_more_products_pref").m21503c();
        int i11 = 8;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z11 = false;
        f18314v = (C3404b) AbstractC17761c.m57885a(new C3404b("Review new image mixer upload gateway", z11, new C3697a(new C3698b("mixer_review_photo_uploads_enable"), AndroidEnableExtractor.f17371a), null, false, true, new C14052a("mixer_review_photo_uploads_enable"), i11, defaultConstructorMarker));
        f18315w = (C3407e) AbstractC17761c.m57885a(new C3407e("Localized channel FlashDeal, Mixer AB", false, new C3700d("LocalizedFlashDeal"), null, true, new C14054c("LocalizedFlashDeal", CollectionsKt.listOf((Object[]) new String[]{"none", AgooConstants.MESSAGE_LOCAL}))));
        f18316x = (C3407e) AbstractC17761c.m57885a(new C3407e("Localized channel FlashDeal, Firebase", false, new C3698b("localized_flash_deal"), "{\"path_to_replace\": \"/wow/gcp/aer/channel/aer/aerflashdeals/DFG3HDMPTr\"}", true, new C14054c("localized_flash_deal", CollectionsKt.listOf((Object[]) new String[]{"none", "{\"path_to_replace\": \"/wow/gcp/aer/channel/aer/aerflashdeals/DFG3HDMPTr\"}"}))));
        f18317y = (C3407e) AbstractC17761c.m57885a(new C3407e("Localized channel 1pnn, Firebase", false, new C3698b("localized_one_price"), "{\"path_to_replace\": \"/wow/gcp/aer/daily/aer/nn/GNhAhQrcKG\"}", true, new C14054c("localized_one_price", CollectionsKt.listOf((Object[]) new String[]{"none", "{\"path_to_replace\": \"/wow/gcp/aer/daily/aer/nn/GNhAhQrcKG\"}"}))));
        f18318z = (C3407e) AbstractC17761c.m57885a(new C3407e("Localized channel BWHM, Firebase", false, new C3698b("localized_bwh"), "{\"path_to_replace\": \"/wow/gcp/aer/daily/aer/nn/BwDHcDWixK\"}", true, new C14054c("localized_bwh", CollectionsKt.listOf((Object[]) new String[]{"none", "{\"path_to_replace\": \"/wow/gcp/aer/daily/aer/nn/BwDHcDWixK\"}"}))));
        int i12 = 2;
        AbstractC3701e abstractC3701e = null;
        boolean z12 = false;
        boolean z13 = true;
        f18290A = (C3404b) AbstractC17761c.m57885a(new C3404b("Meta templates", z11, new C3697a(new C3698b("meta_templates"), null, i12, 0 == true ? 1 : 0), abstractC3701e, z12, z13, new C14052a("enable_aer_meta_templates"), i11, defaultConstructorMarker));
        f18291B = (C3404b) AbstractC17761c.m57885a(new C3404b("Uz to Ru fallback on webview screens", z11, new C3697a(new C3698b("uz_to_ru_fallback_wv"), 0 == true ? 1 : 0, i12, 0 == true ? 1 : 0), abstractC3701e, z12, z13, new C14052a("uz_to_ru_fallback_wv"), i11, defaultConstructorMarker));
        f18292C = (C3404b) AbstractC17761c.m57885a(new C3404b("Redirect gid to AerWebView with wapi domen", z11, new C3697a(new C3698b("gid_redirect_to_wapi"), 0 == true ? 1 : 0, i12, 0 == true ? 1 : 0), abstractC3701e, z12, z13, new C14052a("gid_redirect_to_wapi"), i11, defaultConstructorMarker));
    }

    /* renamed from: a */
    public static final C5287a m21518a() {
        return f18303k;
    }

    /* renamed from: b */
    public static final C5287a m21519b() {
        return f18305m;
    }

    /* renamed from: c */
    public static final C5287a m21520c() {
        return f18312t;
    }

    /* renamed from: d */
    public static final C5287a m21521d() {
        return f18300h;
    }

    /* renamed from: e */
    public static final C5287a m21522e() {
        return f18311s;
    }

    /* renamed from: f */
    public static final C3407e m21523f() {
        return f18317y;
    }

    /* renamed from: g */
    public static final C3407e m21524g() {
        return f18318z;
    }

    /* renamed from: h */
    public static final C3407e m21525h() {
        return f18316x;
    }

    /* renamed from: i */
    public static final C3407e m21526i() {
        return f18315w;
    }

    /* renamed from: j */
    public static final C5287a m21527j() {
        return f18298f;
    }

    /* renamed from: k */
    public static final C3404b m21528k() {
        return f18290A;
    }

    /* renamed from: l */
    public static final C5287a m21529l() {
        return f18309q;
    }

    /* renamed from: m */
    public static final C5287a m21530m() {
        return f18313u;
    }

    /* renamed from: n */
    public static final C5287a m21531n() {
        return f18308p;
    }

    /* renamed from: o */
    public static final C5287a m21532o() {
        return f18306n;
    }

    /* renamed from: p */
    public static final C5287a m21533p() {
        return f18304l;
    }

    /* renamed from: q */
    public static final C5287a m21534q() {
        return f18295c;
    }

    /* renamed from: r */
    public static final C3404b m21535r() {
        return f18291B;
    }

    /* renamed from: s */
    public static final C5287a m21536s() {
        return f18296d;
    }

    /* renamed from: t */
    public static final C5287a m21537t() {
        return f18307o;
    }
}
