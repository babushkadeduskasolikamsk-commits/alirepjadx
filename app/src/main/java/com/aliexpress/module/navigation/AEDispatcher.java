package com.aliexpress.module.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.Html;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import ar.AbstractC3083a;
import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.featuremanager.AbstractC4052g;
import com.alibaba.aliexpress.featuremanager.FeatureLoadingActivity;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.felin.optional.dialog.C4426a;
import com.aliexpress.aer.core.firebase.utils.AbstractC4884d;
import com.aliexpress.aer.core.firebase.utils.WebViewCallLocationException;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.aer.core.navigation.tracer.NavigationTracer;
import com.aliexpress.aer.core.utils.C5291c;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.common.util.AbstractC7863e;
import com.aliexpress.common.util.AbstractC7864f;
import com.aliexpress.framework.inject.traffic.TrafficService;
import com.aliexpress.module.navigation.aerConfig.C8023a;
import com.aliexpress.module.navigation.service.pojo.QrActionResult;
import com.aliexpress.module.productdesc.service.pojo.Block;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.webview.SimpleWebViewActivity;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.nav.C8174c;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8191j;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.orange.OConstant;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import dd0.AbstractC14012a;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p317j0.InterfaceC17370c;
import p364kf.C17759a;
import p530qs.C20514b;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;
import p532qu.InterfaceC20519a;
import p532qu.InterfaceC20520b;
import p546r7.AbstractC20679a;
import p548r9.AbstractC20694c;
import p563rq.AbstractC20861f;
import p564rr.AbstractC20866c;
import p599s3.C21406a;
import p625tp.AbstractC21913a;
import p655uq.AbstractC22274a;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;
import p758xu.AbstractC23040a;
import ru.aliexpress.aer.module.aer.pdp.redesign.legacy.ProductDetailActivity;
import ru.aliexpress.aer.module.aer.pdp.redesign.modalCore.ModalActivity;
import ru.aliexpress.aer.module.aer.pdp.redesign.pdpExperimental.mainView.PdpActivityV3;
import se.AbstractC21520b;
import sh.C21545a;
import ss.AbstractC21591c;
import ss.C21590b;

/* loaded from: classes.dex */
public abstract class AEDispatcher extends AbstractC3083a {

    /* renamed from: c */
    public static final Map f24650c = new HashMap();

    /* renamed from: d */
    public static String f24651d = "search/list";

    public static class AEDispatcherAddToCart extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Uri uri = Uri.parse(str);
            Bundle bundle = new Bundle();
            for (String str2 : uri.getQueryParameterNames()) {
                bundle.putSerializable(str2, uri.getQueryParameter(str2));
            }
            Nav.m30740h(activity).m30754H("android.intent.category.DEFAULT").m30755I(bundle).m30750D("https://m.aliexpress.ru/app/aer-search/addToCart.html");
        }
    }

    public static class AEDispatcherAddressEdit extends AEDispatcher {

        /* renamed from: com.aliexpress.module.navigation.AEDispatcher$AEDispatcherAddressEdit$a */
        /* loaded from: classes4.dex */
        public class C7988a implements InterfaceC22816b {

            /* renamed from: a */
            public final /* synthetic */ Activity f24652a;

            /* renamed from: b */
            public final /* synthetic */ String f24653b;

            public C7988a(Activity activity, String str) {
                this.f24652a = activity;
                this.f24653b = str;
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginCancel() {
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginSuccess() {
                AEDispatcher.m30102g(this.f24652a, this.f24653b);
            }
        }

        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            if (C7039f.f22165a.mo26839a()) {
                AEDispatcher.m30102g(activity, str);
            } else {
                AbstractC22815a.m72456b(activity, new C7988a(activity, str));
            }
        }
    }

    public static class AEDispatcherBuyerFeedback extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            Bundle bundle = new Bundle();
            bundle.putString("productId", (String) mapM29441c.get("productId"));
            Nav.m30740h(activity).m30755I(bundle).m30750D(MessageFormat.format("https://m.aliexpress.com/getSiteProductEvaluationPwa.htm?productId={0}", mapM29441c.get("productId")));
        }
    }

    public static class AEDispatcherCategoryResult extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Bundle bundleM29444f;
            if (str == null || str.isEmpty() || (bundleM29444f = AbstractC7863e.m29444f(str)) == null) {
                return;
            }
            bundleM29444f.putBoolean("openNewCategorySearch", true);
            if (!AbstractC8194m.m30885f(bundleM29444f.getString("cateName"))) {
                try {
                    bundleM29444f.putString("cateName", URLDecoder.decode(bundleM29444f.getString("cateName"), Constants.ENCODING));
                } catch (Exception unused) {
                }
            }
            String strM30185g = C8023a.m30185g(bundleM29444f.getString("cid"));
            if ((!TextUtils.isEmpty(strM30185g) ? Nav.m30740h(activity).m30755I(bundleM29444f).m30750D(strM30185g) : Nav.m30740h(activity).m30755I(bundleM29444f).m30750D("https://m.aliexpress.com/search.htm")) && (activity instanceof SimpleWebViewActivity)) {
                activity.finish();
            }
        }
    }

    public static class AEDispatcherCoinsExchangeProductDetail extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AEDispatcherCoinsExchangeProductDetail url: " + str, new Object[0]);
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            String str2 = (String) mapM29441c.get("productId");
            if (AbstractC8194m.m30886g(str2)) {
                String str3 = (String) mapM29441c.get("promotionId");
                Bundle bundle = new Bundle();
                bundle.putString("productId", str2);
                bundle.putString("promotionId", str3);
                if (activity != null) {
                    Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.com/app/coin_exchange.html");
                }
            }
        }
    }

    public static class AEDispatcherDetail extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            HashMap mapM29442d = AbstractC7863e.m29442d(str);
            Bundle bundle = new Bundle();
            for (Map.Entry entry : mapM29442d.entrySet()) {
                bundle.putString((String) entry.getKey(), (String) entry.getValue());
            }
            Bundle bundleM30099d = AEDispatcher.m30099d(mapM29442d, bundle);
            String str2 = (String) mapM29442d.get("productId");
            bundleM30099d.putString("productId", str2);
            if (mapM29442d.containsKey("_t")) {
                bundleM30099d.putString("_t", (String) mapM29442d.get("_t"));
            }
            try {
                if (mapM29442d.get("displayPrice") != null) {
                    bundleM30099d.putString("displayPrice", URLDecoder.decode((String) mapM29442d.get("displayPrice"), Constants.ENCODING));
                }
            } catch (UnsupportedEncodingException e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
            bundleM30099d.putString("focusType", (String) mapM29442d.get("focusType"));
            if (mapM29442d.get("promotionId") != null && AbstractC8191j.m30873c((String) mapM29442d.get("promotionId"))) {
                bundleM30099d.putString("promotionId", (String) mapM29442d.get("promotionId"));
            }
            bundleM30099d.putString("promotionType", (String) mapM29442d.get("promotionType"));
            if (MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(mapM29442d.get("turnOnDetailCache"))) {
                bundleM30099d.putBoolean("turnOnDetailCache", true);
            }
            if (mapM29442d.get("productDetail_image_url") != null) {
                bundleM30099d.putString("productDetail_image_url", (String) mapM29442d.get("productDetail_image_url"));
            }
            if (mapM29442d.get("product_detail_thumb_width") != null) {
                bundleM30099d.putString("product_detail_thumb_width", (String) mapM29442d.get("product_detail_thumb_width"));
            }
            if (mapM29442d.get("product_detail_thumb_height") != null) {
                bundleM30099d.putString("product_detail_thumb_height", (String) mapM29442d.get("product_detail_thumb_height"));
            }
            String str3 = (String) mapM29442d.get("pageFrom");
            if (!TextUtils.isEmpty(str3)) {
                bundleM30099d.putString("pageFrom", str3);
            } else if (activity instanceof DispatcherActivity) {
                bundleM30099d.putString("pageFrom", "html");
            } else {
                bundleM30099d.putString("pageFrom", "native");
            }
            bundleM30099d.putString("actId", (String) mapM29442d.get("actId"));
            if (AbstractC8194m.m30886g((String) mapM29442d.get("source"))) {
                bundleM30099d.putString("source", (String) mapM29442d.get("source"));
                bundleM30099d.putLong("start_time", System.currentTimeMillis());
                String stringExtra = activity.getIntent().getStringExtra("android.intent.extra.REFERRER_NAME");
                if (AbstractC8194m.m30886g(stringExtra)) {
                    bundleM30099d.putString("android.intent.extra.REFERRER_NAME", stringExtra);
                }
            }
            if (mapM29442d.get("listno") != null) {
                try {
                    bundleM30099d.putInt("listno", Integer.parseInt((String) mapM29442d.get("listno")));
                } catch (NumberFormatException e12) {
                    AbstractC8190i.m30866d("Route.AEDispatcher", e12, new Object[0]);
                }
            }
            if (mapM29442d.containsKey("channel")) {
                bundleM30099d.putString("channel", (String) mapM29442d.get("channel"));
            }
            if (mapM29442d.containsKey("groupBuyId")) {
                bundleM30099d.putString("groupBuyId", (String) mapM29442d.get("groupBuyId"));
            }
            if (mapM29442d.containsKey("sourceType")) {
                bundleM30099d.putString("sourceType", (String) mapM29442d.get("sourceType"));
            }
            if (mapM29442d.containsKey("requestId")) {
                bundleM30099d.putString("requestId", (String) mapM29442d.get("requestId"));
            }
            if (mapM29442d.get("tpp") != null) {
                bundleM30099d.putString("tpp", (String) mapM29442d.get("tpp"));
            }
            if (mapM29442d.containsKey("scm-url")) {
                bundleM30099d.putString("scm-url", (String) mapM29442d.get("scm-url"));
                if (mapM29442d.containsKey("scm-cnt")) {
                    bundleM30099d.putString("scm-cnt", (String) mapM29442d.get("scm-cnt"));
                }
                if (mapM29442d.containsKey("pvid")) {
                    bundleM30099d.putString("pvid", (String) mapM29442d.get("pvid"));
                }
                bundleM30099d = AEDispatcher.m30099d(mapM29442d, bundleM30099d);
            }
            if (AbstractC8194m.m30886g((String) mapM29442d.get("tid"))) {
                bundleM30099d.putString("tid", (String) mapM29442d.get("tid"));
            }
            if (AbstractC8194m.m30886g((String) mapM29442d.get("md"))) {
                bundleM30099d.putString("md", (String) mapM29442d.get("md"));
            }
            if (AbstractC8194m.m30886g((String) mapM29442d.get("srcSns"))) {
                bundleM30099d.putString("srcSns", (String) mapM29442d.get("srcSns"));
            }
            if (AbstractC8194m.m30886g((String) mapM29442d.get("invitationCode"))) {
                bundleM30099d.putString("invitationCode", (String) mapM29442d.get("invitationCode"));
            }
            if (AbstractC8194m.m30886g((String) mapM29442d.get("businessType"))) {
                bundleM30099d.putString("businessType", (String) mapM29442d.get("businessType"));
            }
            if (AbstractC8194m.m30886g((String) mapM29442d.get("spreadType"))) {
                bundleM30099d.putString("spreadType", (String) mapM29442d.get("spreadType"));
            }
            if (AbstractC8194m.m30886g((String) mapM29442d.get("preApiToken"))) {
                bundleM30099d.putString("preApiToken", (String) mapM29442d.get("preApiToken"));
            }
            if (AbstractC8194m.m30886g((String) mapM29442d.get("afTraceInfo"))) {
                bundleM30099d.putString("afTraceInfo", (String) mapM29442d.get("afTraceInfo"));
            }
            if (TextUtils.isEmpty(bundleM30099d.getString("afTraceInfo")) && AbstractC8194m.m30886g((String) mapM29442d.get("af_trace_info"))) {
                bundleM30099d.putString("afTraceInfo", (String) mapM29442d.get("af_trace_info"));
            }
            AbstractC21520b.m69058c(bundleM30099d, str);
            if (C17759a.m57808F0()) {
                Nav.m30740h(activity).m30755I(bundleM30099d).m30750D("https://aliexpress.ru/item/" + str2);
                return;
            }
            Intent intent = new Intent(activity, (Class<?>) PdpActivityV3.class);
            intent.putExtras(bundleM30099d);
            TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
            if (trafficService != null) {
                trafficService.handleCPSItemClick(intent);
            }
            activity.startActivity(intent);
        }
    }

    public static class AEDispatcherFeedBackToSNS extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AEDispatcherFeedBackToSNS url: " + str, new Object[0]);
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            Bundle bundle = new Bundle();
            bundle.putString("from", (String) mapM29441c.get("_from"));
            Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.com/app/invite_friends.html");
        }
    }

    @Deprecated(since = "new nav: replaced with GoToInterceptor")
    public static class AEDispatcherGotoUrl extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) throws UnsupportedEncodingException {
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            Bundle bundle = new Bundle();
            if (mapM29441c != null) {
                try {
                    String str2 = (String) mapM29441c.get("url");
                    if (str2 != null) {
                        String strDecode = URLDecoder.decode(str2, OConstant.UTF_8);
                        if (!strDecode.startsWith("http://api.m.aliexpress.com") && !strDecode.startsWith("https://api.m.aliexpress.com")) {
                            bundle.putString("url", strDecode);
                            String strM30218c = C8036m.m30215g().m30218c(strDecode);
                            if (!TextUtils.isEmpty(strM30218c)) {
                                Nav.m30740h(activity).m30757K(interfaceC17370c).m30750D(strM30218c);
                                return;
                            }
                        }
                        AEDispatcher.m30104i(strDecode, activity);
                        return;
                    }
                    String str3 = (String) mapM29441c.get("target_url");
                    if (!TextUtils.isEmpty(str3)) {
                        bundle.putString("url", URLDecoder.decode(str3, OConstant.UTF_8));
                    }
                    String str4 = (String) mapM29441c.get("_needLogo");
                    if (str4 != null) {
                        bundle.putString("_needLogo", URLDecoder.decode(str4, OConstant.UTF_8));
                    }
                    String str5 = (String) mapM29441c.get("targetTitle");
                    if (str5 != null) {
                        bundle.putString("_title", URLDecoder.decode(str5, OConstant.UTF_8));
                    } else if (activity != null && activity.getIntent().hasExtra("_title")) {
                        String stringExtra = activity.getIntent().getStringExtra("_title");
                        bundle.putString("_title", stringExtra);
                        bundle.putString("page", stringExtra);
                        bundle.putBoolean("needTrack", false);
                    }
                } catch (UnsupportedEncodingException unused) {
                    AbstractC8190i.m30865c("Route.AEDispatcher", "url error", new Object[0]);
                }
            }
            AEDispatcher.m30099d(mapM29441c, bundle);
            m30108n(mapM29441c, bundle);
            if (!OrangeConfig.getInstance().getConfig("app_config", "goto_direct_open_native_page", "1").equals("1") || !bundle.containsKey("url")) {
                if (activity != null) {
                    AbstractC4884d.m20320b(bundle, new WebViewCallLocationException());
                    Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.com/app/web_view.htm");
                    return;
                }
                return;
            }
            String string = bundle.getString("url");
            if (activity == null || TextUtils.isEmpty(string)) {
                return;
            }
            Nav.m30740h(activity).m30755I(bundle).m30756J(268435456).m30750D(string);
        }

        /* renamed from: n */
        public final void m30108n(Map map, Bundle bundle) {
            if (map == null) {
                return;
            }
            for (String str : map.keySet()) {
                if (!bundle.containsKey(str)) {
                    bundle.putString(str, (String) map.get(str));
                }
            }
        }
    }

    public static class AEDispatcherHome extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            m30109n(activity, str);
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            Bundle bundle = new Bundle();
            if (mapM29441c != null) {
                bundle.putString("type", (String) mapM29441c.get("type"));
            }
            if (activity != null) {
                Nav.m30740h(activity).m30755I(bundle).m30756J(603979776).m30750D("https://m.aliexpress.com/home.htm");
            }
        }

        /* renamed from: n */
        public final void m30109n(Activity activity, String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                Uri.parse(str).getQueryParameter("outSource");
            } catch (Exception e11) {
                AbstractC8190i.m30866d("Route.AEDispatcher", e11, new Object[0]);
            }
        }
    }

    public static class AEDispatcherLiveDetail extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            try {
                String str2 = (String) mapM29441c.get("id");
                String str3 = (String) mapM29441c.get("liveFrom");
                if (AbstractC8194m.m30886g(str2) && AbstractC8191j.m30873c(str2)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("android.intent.extra.UID", Long.parseLong(str2));
                    if (AbstractC8194m.m30886g(str3)) {
                        bundle.putString("liveFrom", str3);
                    }
                    if (Activity.class.isAssignableFrom(activity.getClass())) {
                        Nav.m30740h(activity).m30755I(bundle).m30750D("https://live.aliexpress.com/live/" + str2);
                        return;
                    }
                    Nav.m30740h(activity).m30756J(268435456).m30755I(bundle).m30750D("https://live.aliexpress.com/live/" + str2);
                }
            } catch (Exception e11) {
                AbstractC8190i.m30866d("Route.AEDispatcher", e11, new Object[0]);
            }
        }
    }

    public static class AEDispatcherLiveLanding extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            try {
                String str2 = (String) AbstractC7863e.m29441c(str).get("id");
                if (AbstractC8194m.m30886g(str2) && AbstractC8191j.m30873c(str2)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("android.intent.extra.UID", Long.parseLong(str2));
                    Nav.m30740h(activity).m30755I(bundle).m30750D("https://live.aliexpress.com/activite/landing.htm?id=" + str2);
                }
            } catch (Exception e11) {
                AbstractC8190i.m30866d("Route.AEDispatcher", e11, new Object[0]);
            }
        }
    }

    public static class AEDispatcherLiveStream extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            try {
                Bundle bundle = new Bundle();
                String str2 = (String) mapM29441c.get("artpUrl");
                if (AbstractC8194m.m30886g(str2)) {
                    bundle.putString("url", URLDecoder.decode(str2, Constants.ENCODING));
                    String str3 = (String) mapM29441c.get("landscape");
                    if (AbstractC8194m.m30886g(str3)) {
                        bundle.putBoolean("screen_orientation", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(str3));
                    } else {
                        bundle.putBoolean("screen_orientation", false);
                    }
                    String str4 = (String) mapM29441c.get("camerafront");
                    if (AbstractC8194m.m30886g(str3) && AbstractC8191j.m30873c(str4)) {
                        bundle.putInt("camera_front_facing", Integer.parseInt(str4));
                    } else {
                        bundle.putInt("camera_front_facing", 1);
                    }
                    Nav.m30740h(activity).m30755I(bundle).m30750D("https://live.aliexpress.com/record.htm");
                }
            } catch (Exception e11) {
                AbstractC8190i.m30866d("Route.AEDispatcher", e11, new Object[0]);
            }
        }
    }

    public static class AEDispatcherMobileRecharge extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Bundle bundle = new Bundle();
            HashMap mapM29441c = AbstractC7863e.m29441c(Html.fromHtml(str).toString());
            if (mapM29441c != null) {
                if (mapM29441c.get("sellerAliMemberId") != null) {
                    bundle.putString("sellerAliMemberId", (String) mapM29441c.get("sellerAliMemberId"));
                }
                if (mapM29441c.get("promotionId") != null) {
                    bundle.putString("promotionId", (String) mapM29441c.get("promotionId"));
                }
                if (mapM29441c.get("country") != null) {
                    bundle.putString("country", (String) mapM29441c.get("country"));
                }
            }
            Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.com/app/mobile_recharge.html");
        }
    }

    public static class AEDispatcherMyAccount extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Nav.m30740h(activity).m30750D("https://home.aliexpress.com/index.htm");
        }
    }

    public static class AEDispatcherMyTaskList extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Nav.m30740h(activity).m30750D("https://m.aliexpress.com/app/invite_friends.html");
        }
    }

    public static class AEDispatcherOrderDetail extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Bundle bundle = new Bundle();
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            bundle.putString("orderId", (String) mapM29441c.get("orderId"));
            bundle.putString("from", Constants.PUSH);
            Nav.m30740h(activity).m30755I(bundle).m30756J(268435456).m30750D(MessageFormat.format("https://trade.aliexpress.com/order_detail.htm?orderId={0}", mapM29441c.get("orderId")));
        }
    }

    public static class AEDispatcherOrderList extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            String str2;
            AbstractC8190i.m30867e("Route.AEDispatcher", "AEDispatcherOrderList url: " + str, new Object[0]);
            String str3 = (String) AbstractC7863e.m29441c(str).get("currentOrderStatus");
            Bundle bundle = new Bundle();
            if (AbstractC8194m.m30886g(str3)) {
                bundle.putString("ORDERLIST_TYPE", str3);
            } else {
                bundle.putString("ORDERLIST_TYPE", "aeAllOrders");
            }
            HashMap mapM29443e = AbstractC7863e.m29443e(str);
            if (mapM29443e != null && (str2 = (String) mapM29443e.get("tab")) != null) {
                bundle.putString("ORDERLIST_TAB", str2);
            }
            Nav.m30740h(activity).m30754H("android.intent.category.DEFAULT").m30755I(bundle).m30750D("https://m.aliexpress.com/orderList/orderList.htm");
        }
    }

    public static class AEDispatcherOrderWriteToSupport extends AEDispatcher {
        /* renamed from: n */
        public static void m30110n(Context context) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("url", "https://" + C21545a.m69153a("webview") + "/chat?_title=Поддержка%20AliExpress&entry_point=OrderDetail");
                bundle.putString("_title", context.getString(AbstractC20861f.f61758A));
                bundle.putBoolean("extra_hide_search_menu", true);
                AbstractC4884d.m20320b(bundle, new WebViewCallLocationException());
                Nav.m30740h(context).m30755I(bundle).m30750D("https://m.aliexpress.com/app/web_view.htm");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        /* renamed from: o */
        public static void m30111o(Context context, String str, Map map) {
            String str2 = "https://servicehall.aliexpress.com/pageTemplate.htm?hcPageCode=home&hcNewSession=true&hcMapRule=aeMapRule&language=ru";
            try {
                try {
                    String strM72961a = AbstractC23040a.m72961a("country_diversity", "hc_url_" + C4886a.m20334a().split("_")[0], "https://servicehall.aliexpress.com/pageTemplate.htm?hcPageCode=home&hcNewSession=true&hcMapRule=aeMapRule&language=ru");
                    if (!TextUtils.isEmpty(strM72961a)) {
                        str2 = strM72961a;
                    }
                } catch (Exception unused) {
                    AbstractC8190i.m30865c("onlineSupportAction", "hc_url parse error", new Object[0]);
                }
                if (!TextUtils.isEmpty(str)) {
                    str2 = str2 + "&from=" + str;
                }
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        str2 = str2 + "&" + ((String) entry.getKey()) + "=" + ((String) entry.getValue());
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putString("url", str2);
                bundle.putString("_title", context.getString(AbstractC20861f.f61758A));
                bundle.putBoolean("extra_hide_search_menu", true);
                AbstractC4884d.m20320b(bundle, new WebViewCallLocationException());
                Nav.m30740h(context).m30755I(bundle).m30750D("https://m.aliexpress.com/app/web_view.htm");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            String str2 = (String) mapM29441c.get(ShareConstants.SHARE_SCENE);
            if (str2 == null) {
                str2 = "orderDetail";
            }
            if (str2.equals("orderDetail")) {
                m30110n(activity);
            } else {
                m30111o(activity, str2, new HashMap<String, String>(mapM29441c) { // from class: com.aliexpress.module.navigation.AEDispatcher.AEDispatcherOrderWriteToSupport.1
                    final /* synthetic */ Map val$paraMap;

                    {
                        this.val$paraMap = mapM29441c;
                        String str3 = (String) mapM29441c.get("orderId");
                        if (str3 != null) {
                            put("orderId", str3);
                        }
                    }
                });
            }
        }
    }

    public static class AEDispatcherProductList extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Bundle bundleM29444f;
            if (str == null || str.isEmpty() || (bundleM29444f = AbstractC7863e.m29444f(str)) == null) {
                return;
            }
            if (!AbstractC8194m.m30885f(bundleM29444f.getString("cateName"))) {
                try {
                    bundleM29444f.putString("cateName", URLDecoder.decode(bundleM29444f.getString("cateName"), Constants.ENCODING));
                } catch (Exception unused) {
                }
            }
            String strM30185g = C8023a.m30185g(bundleM29444f.getString("cid"));
            if ((!TextUtils.isEmpty(strM30185g) ? Nav.m30740h(activity).m30755I(bundleM29444f).m30750D(strM30185g) : Nav.m30740h(activity).m30755I(bundleM29444f).m30750D("https://m.aliexpress.com/search.htm")) && (activity instanceof SimpleWebViewActivity)) {
                activity.finish();
            }
        }
    }

    public static class AEDispatcherProductSku extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            HashMap mapM29442d = AbstractC7863e.m29442d(str);
            if (mapM29442d != null) {
                String str2 = (String) mapM29442d.get("productId");
                if (activity == null || !AbstractC8194m.m30886g(str2)) {
                    return;
                }
                Bundle bundle = new Bundle();
                for (Map.Entry entry : mapM29442d.entrySet()) {
                    bundle.putString(entry.getKey().toString(), entry.getValue().toString());
                }
                bundle.putString("productId", str2);
                for (Map.Entry entry2 : mapM29442d.entrySet()) {
                    if (!TextUtils.isEmpty((CharSequence) entry2.getKey()) && !TextUtils.isEmpty((CharSequence) entry2.getValue())) {
                        bundle.putString((String) entry2.getKey(), (String) entry2.getValue());
                    }
                }
                Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.com/app/product_sku.html");
            }
        }
    }

    public static class AEDispatcherReviewsGallery extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter(ShareConstants.SHARE_TITLE);
            String queryParameter2 = uri.getQueryParameter("productId");
            String queryParameter3 = uri.getQueryParameter("productSource");
            String queryParameter4 = uri.getQueryParameter("totalCount");
            String queryParameter5 = uri.getQueryParameter("position");
            String queryParameter6 = uri.getQueryParameter("paginationPageSize");
            String queryParameter7 = uri.getQueryParameter(Block.BLOCK_TYPE_MEDIA);
            String queryParameter8 = uri.getQueryParameter("output");
            Bundle bundle = new Bundle();
            bundle.putString(ShareConstants.SHARE_TITLE, queryParameter);
            bundle.putString("productId", queryParameter2);
            bundle.putString("productSource", queryParameter3);
            bundle.putString("totalCount", queryParameter4);
            bundle.putString("position", queryParameter5);
            bundle.putString("paginationPageSize", queryParameter6);
            bundle.putString(Block.BLOCK_TYPE_MEDIA, queryParameter7);
            bundle.putString("output", queryParameter8);
            Nav.m30740h(activity).m30754H("android.intent.category.DEFAULT").m30755I(bundle).m30750D("https://m.aliexpress.ru/reviews/gallery.html");
        }
    }

    public static class AEDispatcherReviewsList extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("productId");
            String queryParameter2 = uri.getQueryParameter("productSource");
            String queryParameter3 = uri.getQueryParameter("mixerId");
            Bundle bundle = new Bundle();
            bundle.putString("productId", queryParameter);
            bundle.putString("productSource", queryParameter2);
            bundle.putString("mixerId", queryParameter3);
            Nav.m30740h(activity).m30754H("android.intent.category.DEFAULT").m30755I(bundle).m30750D("https://m.aliexpress.ru/reviews/product/all.html");
        }
    }

    public static class AEDispatcherStoreClubDetail extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            try {
                String str2 = (String) mapM29441c.get("postId");
                String str3 = (String) mapM29441c.get("type");
                if (AbstractC8194m.m30886g(str2) && AbstractC8194m.m30886g(str3)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("postId", str2);
                    bundle.putString("appType", str3);
                    String str4 = (String) mapM29441c.get("src");
                    if (AbstractC8194m.m30886g(str4)) {
                        bundle.putString("src", str4);
                    }
                    String str5 = (String) mapM29441c.get("albslr");
                    if (AbstractC8194m.m30886g(str5)) {
                        bundle.putString("albslr", str5);
                    }
                    String str6 = (String) mapM29441c.get("albbt");
                    if (AbstractC8194m.m30886g(str6)) {
                        bundle.putString("albbt", str6);
                    }
                    Nav.m30740h(activity).m30755I(bundle).m30750D("https://shopnews.aliexpress.com/shopnews/postDetail.htm");
                }
            } catch (Exception e11) {
                Log.e("Route.AEDispatcher", e11.toString());
            }
        }
    }

    public static class AEDispatcherWishList extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Bundle bundle = new Bundle();
            for (Map.Entry entry : AbstractC7863e.m29441c(str).entrySet()) {
                bundle.putString((String) entry.getKey(), (String) entry.getValue());
            }
            Nav.m30740h(activity).m30755I(bundle).m30750D("https://aliexpress.ru/wishlist/wish_list_product_list.htm");
        }
    }

    public static class AEGoldenItemPopupDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Intent intent = new Intent();
            intent.setAction("ACTION_SHOW_GOLDEN_ITEMS_POPUP");
            intent.putExtra("GOLDEN_ITEMS_POPUP_URL", str);
            C21406a.m68717b(AbstractC8160a.m30717b()).m68720d(intent);
        }
    }

    public static class AEMiniProductDetail extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Intent intent = C5291c.m21519b().m21498c() ? new Intent(activity, (Class<?>) ModalActivity.class) : new Intent(activity, (Class<?>) ProductDetailActivity.class);
            HashMap mapM29442d = AbstractC7863e.m29442d(str);
            Bundle bundle = new Bundle();
            for (Map.Entry entry : mapM29442d.entrySet()) {
                bundle.putString((String) entry.getKey(), (String) entry.getValue());
            }
            intent.putExtras(bundle);
            activity.startActivity(intent);
        }
    }

    public static class AEPdpBadgeInfoPopupDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Intent intent = new Intent();
            intent.setAction("ACTION_SHOW_PDP_BADGES_POPUP");
            intent.putExtra("PDP_BADGES_POPUP_URL", str);
            C21406a.m68717b(AbstractC8160a.m30717b()).m68720d(intent);
        }
    }

    public static class AEProductDetail5HDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Intent intent = new Intent();
            intent.setAction("ACTION_SHOW_H5_DESCRIPTION");
            intent.putExtra("H5_DESCRIPTION_URL", str);
            C21406a.m68717b(AbstractC8160a.m30717b()).m68720d(intent);
        }
    }

    public static class AEProductGallery extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter(ShareConstants.SHARE_TITLE);
            String queryParameter2 = uri.getQueryParameter("position");
            String queryParameter3 = uri.getQueryParameter("mixerId");
            String queryParameter4 = uri.getQueryParameter(Block.BLOCK_TYPE_MEDIA);
            String queryParameter5 = uri.getQueryParameter("isMuted");
            List listM49595c = AbstractC14012a.m49595c(queryParameter4);
            int size = listM49595c.size();
            if (size == 0) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString(ShareConstants.SHARE_TITLE, queryParameter);
            bundle.putString("position", queryParameter2);
            bundle.putString("mixerId", queryParameter3);
            bundle.putBoolean("isMuted", Boolean.parseBoolean(queryParameter5));
            bundle.putString(Block.BLOCK_TYPE_MEDIA, AbstractC14012a.m49594b(listM49595c));
            bundle.putString("totalCount", Integer.toString(size));
            bundle.putString("mixerEventName", "onFullscreenMediaIndexChange");
            Nav.m30740h(activity).m30754H("android.intent.category.DEFAULT").m30755I(bundle).m30750D("https://m.aliexpress.ru/reviews/gallery.html");
        }
    }

    public static class AEReviewImagePreviewDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Intent intent = new Intent();
            intent.setAction("ACTION_SHOW_REVIEW_IMAGE");
            intent.putExtra("REVIEW_IMAGE_URL", str);
            C21406a.m68717b(AbstractC8160a.m30717b()).m68720d(intent);
        }
    }

    public static class AnalyticsConsole extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Nav.m30740h(activity).m30755I(new C21590b(str).m69250a()).m30750D("https://m.aliexpress.ru/app/analytics/console.html");
        }
    }

    public static class BindingEmailDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            String queryParameter = Uri.parse(str).getQueryParameter("email");
            Bundle bundle = new Bundle();
            bundle.putString("presetEmail", queryParameter);
            Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.ru/app/bindEmail.htm");
        }
    }

    public static class BindingEmailV2Dispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            String queryParameter = Uri.parse(str).getQueryParameter("email");
            Bundle bundle = new Bundle();
            bundle.putString("presetEmail", queryParameter);
            Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.ru/app/bindEmailV2.htm");
        }
    }

    public static class BindingPhoneDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Nav.m30740h(activity).m30750D("https://m.aliexpress.ru/app/bindPhone.htm");
        }
    }

    public static class BindingPhoneV2Dispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Nav.m30740h(activity).m30750D("https://m.aliexpress.ru/app/bindPhoneV2.htm");
        }
    }

    public static class DeliveryAddressMap extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Nav.m30740h(activity).m30754H("android.intent.category.DEFAULT").m30755I(new C21590b(str).m69250a()).m30750D("https://m.aliexpress.ru/delivery/address/map.html");
        }
    }

    public static class FilePickerImageBottomSheetDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            String queryParameter = Uri.parse(str).getQueryParameter("mixerId");
            Bundle bundle = new Bundle();
            bundle.putString("mixerId", queryParameter);
            Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.ru/app/mediaPicker.html");
        }
    }

    public static class FilePickerImageBottomSheetLimeDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            String queryParameter = Uri.parse(str).getQueryParameter("mixerId");
            Bundle bundle = new Bundle();
            bundle.putString("mixerId", queryParameter);
            Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.ru/app/mediaPickerLime.html");
        }
    }

    public static class FilePickerImageBottomSheetV3Dispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            String queryParameter = Uri.parse(str).getQueryParameter("mixerId");
            Bundle bundle = new Bundle();
            bundle.putString("mixerId", queryParameter);
            Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.ru/app/mediaPickerV3.html");
        }
    }

    /* renamed from: com.aliexpress.module.navigation.AEDispatcher$a */
    /* loaded from: classes4.dex */
    public class C7990a implements AbstractC20524f.a {

        /* renamed from: a */
        public final /* synthetic */ String f24655a;

        /* renamed from: b */
        public final /* synthetic */ Activity f24656b;

        public C7990a(String str, Activity activity) {
            this.f24655a = str;
            this.f24656b = activity;
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public QrActionResult mo552a(AbstractC20524f.b bVar) {
            try {
                HashMap mapM29441c = AbstractC7863e.m29441c(this.f24655a);
                String strReplace = this.f24655a;
                if (strReplace.startsWith(AbstractC21913a.f65243c)) {
                    strReplace = strReplace.replace(AbstractC21913a.f65243c, "");
                }
                if (strReplace.startsWith(AbstractC21913a.f65244d)) {
                    strReplace = strReplace.replace(AbstractC21913a.f65244d, "");
                }
                C20514b c20514b = new C20514b();
                c20514b.setCustomUrl(strReplace);
                c20514b.putRequest("k", "ae");
                c20514b.putRequest("o", ConstantDeviceInfo.APP_PLATFORM);
                c20514b.putRequest(MtopJSBridge.MtopJSParam.f38572V, AbstractC8182a.m30838q(this.f24656b) + "");
                c20514b.putRequest("l", C4886a.m20334a());
                c20514b.putRequest("d", URLEncoder.encode(AbstractC20679a.m66169c(AbstractC8160a.m30717b()), Constants.ENCODING));
                if (mapM29441c != null) {
                    for (String str : mapM29441c.keySet()) {
                        c20514b.putRequest(str, (String) mapM29441c.get(str));
                    }
                }
                return c20514b.request();
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
    }

    /* renamed from: d */
    public static Bundle m30099d(Map map, Bundle bundle) {
        if (map != null) {
            String str = (String) map.get("spm");
            if (TextUtils.isEmpty(str)) {
                str = (String) map.get(AbstractC21913a.f65246f);
            }
            if (str != null) {
                bundle.putString(AbstractC21913a.f65246f, str);
            }
        }
        return bundle;
    }

    /* renamed from: e */
    public static void m30100e(Activity activity, String str) {
        TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
        if (trafficService != null) {
            trafficService.trackAffUrl(activity, str);
        }
    }

    /* renamed from: f */
    public static void m30101f(Activity activity, Context context, String str) {
        AbstractC8190i.m30863a("Router.AEExecutor", str, new Object[0]);
        C8174c.m30792n(str);
        String strM30103h = m30103h(str);
        m30100e(activity, str);
        if (strM30103h != null && strM30103h.startsWith(Constants.DEEPLINK)) {
            C8174c.m30786h(str, "GoogleDeepLinkDispatcher is involved");
            GoogleDeepLinkDispatcher.m30155a(activity, str);
            return;
        }
        AEDispatcher aEDispatcher = (AEDispatcher) f24650c.get(strM30103h);
        if (aEDispatcher != null) {
            try {
                HashMap mapM29441c = AbstractC7863e.m29441c(str);
                if (mapM29441c != null && mapM29441c.containsKey("outSource")) {
                    AbstractC21591c.m69256f(m30103h(str), (String) mapM29441c.get("outSource"), (String) mapM29441c.get("msgId"));
                }
                C8174c.m30784f(aEDispatcher, str);
                NavigationTracer.m21117r(activity, aEDispatcher.getClass().getSimpleName(), false);
                aEDispatcher.mo30107k(null, activity, context, str);
                return;
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
                return;
            }
        }
        if (str == null || strM30103h == null || !FeatureLoadingActivity.m16878L2(activity, strM30103h, str)) {
            try {
                HashMap map = new HashMap();
                if (TextUtils.isEmpty(str)) {
                    map.put("url", "emptyUrl");
                } else {
                    map.put("url", str);
                }
                TrackUtil.onCommitEvent("DISPATCHER_URL_FAILED", map);
            } catch (Exception e12) {
                AbstractC8190i.m30866d("", e12, new Object[0]);
            }
        }
        C8174c.m30785g(str);
    }

    /* renamed from: g */
    public static void m30102g(Activity activity, String str) {
        if (activity == null || activity.isFinishing() || TextUtils.isEmpty(str)) {
            return;
        }
        HashMap mapM29441c = AbstractC7863e.m29441c(str);
        Bundle bundle = new Bundle();
        if (mapM29441c != null) {
            for (Map.Entry entry : mapM29441c.entrySet()) {
                bundle.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        bundle.putBoolean("needShowRealToolBar", true);
        String str2 = (String) mapM29441c.get("requestCode");
        m30099d(mapM29441c, bundle);
        if (TextUtils.isEmpty(str2)) {
            Nav.m30740h(activity).m30755I(bundle).m30750D("https://ilogisticsaddress.aliexpress.com/addaddress.htm");
        } else {
            Nav.m30740h(activity).m30755I(bundle).m30763g(Integer.parseInt(str2)).m30750D("https://ilogisticsaddress.aliexpress.com/addaddress.htm");
        }
        AbstractC7864f.m29446a(activity);
    }

    /* renamed from: h */
    public static String m30103h(String str) {
        if (str != null && str.startsWith("http://")) {
            return "http/detail";
        }
        if (str != null && str.indexOf("://") >= 0) {
            try {
                return str.substring(str.indexOf("://") + 3, str.contains(WVUtils.URL_DATA_CHAR) ? str.indexOf(WVUtils.URL_DATA_CHAR) : str.length());
            } catch (Exception e11) {
                AbstractC8190i.m30866d("getPrefix error : url = " + str, e11, new Object[0]);
            }
        }
        return null;
    }

    /* renamed from: i */
    public static void m30104i(String str, Activity activity) {
        AbstractC20523e.m65574b().mo65567b(new C7990a(str, activity), new C7991b(activity, str), true);
    }

    /* renamed from: j */
    public static void m30105j(String str, AEDispatcher aEDispatcher) {
        f24650c.put(str, aEDispatcher);
    }

    /* renamed from: m */
    public static void m30106m(Activity activity, String str) {
        if (activity != null) {
            try {
                String strM70958c = AbstractC22274a.m70958c(activity, str, C7039f.f22165a.m26850i().accessToken);
                Nav.m30740h(activity).m30756J(603979776).m30750D("https://m.aliexpress.com/home.htm");
                Bundle bundle = new Bundle();
                bundle.putString("url", strM70958c);
                bundle.putString(ShareConstants.SHARE_TITLE, "");
                bundle.putString("page", "GameWebView");
                AbstractC4884d.m20320b(bundle, new WebViewCallLocationException());
                Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.com/app/web_view.htm");
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
        }
    }

    /* renamed from: k */
    public void mo30107k(InterfaceC17370c interfaceC17370c, Activity activity, Context context, String str) {
        mo30092l(interfaceC17370c, activity, str);
    }

    /* renamed from: l */
    public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
        if (activity != null) {
            Nav.m30740h(activity).m30756J(603979776).m30750D("https://m.aliexpress.com/home.htm");
        }
    }

    /* renamed from: com.aliexpress.module.navigation.AEDispatcher$b */
    /* loaded from: classes4.dex */
    public class C7991b implements InterfaceC20520b {

        /* renamed from: a */
        public final /* synthetic */ Activity f24657a;

        /* renamed from: b */
        public final /* synthetic */ String f24658b;

        /* renamed from: com.aliexpress.module.navigation.AEDispatcher$b$a */
        public class a implements InterfaceC22816b {

            /* renamed from: a */
            public final /* synthetic */ QrActionResult f24659a;

            public a(QrActionResult qrActionResult) {
                this.f24659a = qrActionResult;
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginCancel() {
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginSuccess() {
                AEDispatcher.m30106m(C7991b.this.f24657a, this.f24659a.targetAction);
            }
        }

        /* renamed from: com.aliexpress.module.navigation.AEDispatcher$b$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
            }
        }

        /* renamed from: com.aliexpress.module.navigation.AEDispatcher$b$c */
        public class c implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ String f24662a;

            public c(String str) {
                this.f24662a = str;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                if (!this.f24662a.equals("update")) {
                    if (this.f24662a.equals("webview")) {
                        C7991b.this.f24657a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(C7991b.this.f24658b)));
                        return;
                    }
                    return;
                }
                C7991b.this.f24657a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + C7991b.this.f24657a.getPackageName())));
            }
        }

        public C7991b(Activity activity, String str) {
            this.f24657a = activity;
            this.f24658b = str;
        }

        @Override // p532qu.InterfaceC20520b
        /* renamed from: b */
        public void mo29985b(InterfaceC20519a interfaceC20519a) {
            String str;
            QrActionResult qrActionResult = (QrActionResult) interfaceC20519a.get();
            if (qrActionResult == null || (str = qrActionResult.actionType) == null) {
                return;
            }
            if (!str.equals("url")) {
                if (!qrActionResult.actionType.equals("alt") && !qrActionResult.actionType.equals("update")) {
                    if (qrActionResult.actionType.equals("toast")) {
                        Toast.makeText(this.f24657a, qrActionResult.targetAction, 1).show();
                        return;
                    }
                    return;
                }
                C4426a c4426a = new C4426a(this.f24657a);
                c4426a.m18547m("notice");
                c4426a.m18544j(qrActionResult.targetAction);
                String strM66747d = AbstractC20866c.m66747d(this.f24657a, qrActionResult.targetAction, qrActionResult.actionType);
                c4426a.m18545k(this.f24657a.getString(AbstractC4052g.f13764a), new b());
                c4426a.m18546l(this.f24657a.getString(AbstractC20861f.f61779q), new c(strM66747d));
                c4426a.m18548n();
                return;
            }
            if (qrActionResult.authentication.equals("Y")) {
                if (C7039f.f22165a.mo26839a()) {
                    AEDispatcher.m30106m(this.f24657a, qrActionResult.targetAction);
                    return;
                }
                Activity activity = this.f24657a;
                if (activity != null) {
                    AbstractC22815a.m72456b(activity, new a(qrActionResult));
                    return;
                }
                return;
            }
            if (AbstractC20866c.m66748e(this.f24657a, qrActionResult.targetAction).equals("native")) {
                try {
                    Activity activity2 = this.f24657a;
                    if (activity2 != null) {
                        Nav.m30740h(activity2).m30756J(603979776).m30750D("https://m.aliexpress.com/home.htm");
                    }
                    this.f24657a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(qrActionResult.targetAction)));
                    return;
                } catch (Exception e11) {
                    AbstractC8190i.m30866d("", e11, new Object[0]);
                    return;
                }
            }
            Activity activity3 = this.f24657a;
            if (activity3 != null) {
                Nav.m30740h(activity3).m30756J(603979776).m30750D("https://m.aliexpress.com/home.htm");
            }
            Bundle bundle = new Bundle();
            bundle.putString("url", qrActionResult.targetAction);
            bundle.putString(ShareConstants.SHARE_TITLE, "");
            bundle.putString("page", "GameWebView");
            if (this.f24657a != null) {
                AbstractC4884d.m20320b(bundle, new WebViewCallLocationException());
                Nav.m30740h(this.f24657a).m30755I(bundle).m30750D("https://m.aliexpress.com/app/web_view.htm");
            }
        }

        @Override // p532qu.InterfaceC20520b
        /* renamed from: a */
        public void mo29984a(InterfaceC20519a interfaceC20519a) {
        }
    }
}
