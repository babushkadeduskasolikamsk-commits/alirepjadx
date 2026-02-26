package com.aliexpress.module.navigation;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import androidx.view.ComponentActivity;
import ar.AbstractC3084b;
import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.featuremanager.FeatureLoadingActivity;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.aliexpress.aer.core.firebase.utils.AbstractC4884d;
import com.aliexpress.aer.core.firebase.utils.WebViewCallLocationException;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.aer.core.navigation.tracer.NavigationTracer;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.android.aerShopcartService.AerShopcartService;
import com.aliexpress.common.apibase.util.JsonHashMap;
import com.aliexpress.common.p085io.net.akita.exception.AkException;
import com.aliexpress.common.util.AbstractC7863e;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.component.webview.SimpleWebViewFragment;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a;
import com.aliexpress.module.coinsdk.service.ICoinSdkService;
import com.aliexpress.module.cointask.service.AbstractCoinTaskCallback;
import com.aliexpress.module.cointask.service.AbstractInterceptCoinTaskCallback;
import com.aliexpress.module.cointask.service.pojo.CoinTaskBean;
import com.aliexpress.module.navigation.AEExecutor;
import com.aliexpress.module.navigation.service.pojo.GameApiResult;
import com.aliexpress.module.qrcode.view.QRCodeImageSearchActivity;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.ShareLog;
import com.aliexpress.module.share.service.ShareServiceHelperInner;
import com.aliexpress.module.webview.service.IWebviewService;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8185d;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.AbstractC11154b;
import com.google.android.play.core.review.InterfaceC11153a;
import com.google.android.play.core.review.ReviewInfo;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.taobao.orange.OConstant;
import com.taobao.process.interaction.utils.MonitorContants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import gf.AbstractC14826c;
import i10.InterfaceC15260e;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kr.AbstractC18762b;
import kr.AbstractC18764d;
import kr.AbstractC18765e;
import lr.C18979d;
import mt.C19207a;
import org.android.agoo.common.AgooConstants;
import p163dq.C14074a;
import p317j0.InterfaceC17370c;
import p373kt.AbstractC18770a;
import p373kt.AbstractC18774e;
import p426n7.AbstractC19397a;
import p473ou.InterfaceC19972b;
import p530qs.C20513a;
import p530qs.C20515c;
import p546r7.AbstractC20679a;
import p548r9.AbstractC20694c;
import p599s3.C21406a;
import p607sp.AbstractC21584a;
import p607sp.AbstractC21585b;
import p625tp.AbstractC21913a;
import p682vp.C22568b;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;
import p720wt.AbstractC22821b;
import ss.AbstractC21589a;
import st.AbstractC21595c;
import su.AbstractC21602a;

/* loaded from: classes.dex */
public abstract class AEExecutor extends AbstractC3084b {

    /* renamed from: a */
    public static final Map f24671a = new HashMap();

    /* renamed from: b */
    public static Map f24672b = new HashMap();

    public static class AECmdAddress extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdAddress url: " + str, new Object[0]);
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            IWebviewService iWebviewService = (IWebviewService) AbstractC20694c.getServiceInstance(IWebviewService.class);
            if (iWebviewService == null || !iWebviewService.isSimpleWebViewActivity(activity)) {
                return;
            }
            iWebviewService.selectAddress(activity, (String) mapM29441c.get("_tag"), (String) mapM29441c.get("data"));
        }
    }

    public static class AECmdAppInfo extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdAppInfo url: " + str, new Object[0]);
            if (activity != null) {
                String strM20334a = C4886a.m20334a();
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                HashMap map3 = new HashMap();
                map2.put("code", "200");
                map2.put("message", "success");
                map3.put("lang", strM20334a);
                map3.put("version", AbstractC8182a.m30839r(activity));
                map3.put("versionNum", AbstractC8182a.m30838q(activity) + "");
                map3.put("currency", C22568b.f67111a.mo71947b());
                map3.put("deviceId", AbstractC20679a.m66169c(activity));
                map3.put("deviceModel", AbstractC8182a.m30827f());
                map3.put("network", AbstractC8182a.m30833l(activity));
                map3.put("isJailbreak", AbstractC8182a.m30845x() + "");
                map3.put("channel", AbstractC21584a.m69232a());
                map3.put("status_bar_height", AbstractC18765e.m60393a(activity) + "");
                map3.put("country", C7940a.f24493a.mo29931b().getCountry().getIsoCode());
                map.put("head", map2);
                map.put(AgooConstants.MESSAGE_BODY, map3);
                String strM30130j = AEExecutor.m30130j(str, map);
                if (interfaceC17370c != null) {
                    interfaceC17370c.loadUrl(strM30130j);
                }
            }
        }
    }

    public static class AECmdBattery extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            String str2;
            FragmentManager supportFragmentManagerFromSimpleWebviewActivity;
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdBattery url: " + str, new Object[0]);
            IWebviewService iWebviewService = (IWebviewService) AbstractC20694c.getServiceInstance(IWebviewService.class);
            if (iWebviewService == null || !iWebviewService.isSimpleWebViewActivity(activity) || (supportFragmentManagerFromSimpleWebviewActivity = iWebviewService.getSupportFragmentManagerFromSimpleWebviewActivity(activity)) == null) {
                str2 = "";
            } else {
                str2 = ((SimpleWebViewFragment) supportFragmentManagerFromSimpleWebviewActivity.m9789p0(AbstractC22821b.f67726d)) + "";
            }
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            String str3 = str2.equals("") ? "error" : "success";
            map2.put("code", "200");
            map2.put("message", str3);
            map3.put("battery", str2);
            map.put("head", map2);
            map.put(AgooConstants.MESSAGE_BODY, map3);
            String strM30130j = AEExecutor.m30130j(str, map);
            if (interfaceC17370c != null) {
                interfaceC17370c.loadUrl(strM30130j);
            }
        }
    }

    public static class AECmdCanShareOrderList extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) throws NumberFormatException {
            int i11;
            Bundle bundle = new Bundle();
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            if (mapM29441c != null && mapM29441c.get("topicId") != null) {
                bundle.putString("topicId", (String) mapM29441c.get("topicId"));
            }
            if (mapM29441c != null && mapM29441c.get("fromPageId") != null) {
                try {
                    i11 = Integer.parseInt((String) mapM29441c.get("fromPageId"));
                } catch (NumberFormatException e11) {
                    AbstractC8190i.m30866d("Route.AEDispatcher", e11, new Object[0]);
                    i11 = 0;
                }
                bundle.putInt("fromPageId", i11);
            }
            Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.com/app/can_share_order_list.html");
        }
    }

    public static class AECmdCartGetSimilarProducts extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdCartGetSimilarProducts url: " + str, new Object[0]);
            if (activity == null || activity.isFinishing()) {
                return;
            }
            try {
                m30132n(activity, AbstractC7863e.m29441c(str));
            } catch (Exception e11) {
                AbstractC8190i.m30865c("Route.AEDispatcher", "AECmdCartGetSimilarProducts error: " + e11, new Object[0]);
            }
        }

        /* renamed from: n */
        public final void m30132n(Activity activity, Map map) {
            try {
                if (map.containsKey("productID") && (activity instanceof AEBasicActivity)) {
                    String str = (String) map.get("productID");
                    String str2 = map.containsKey(ShareConstants.SHARE_SCENE) ? (String) map.get(ShareConstants.SHARE_SCENE) : "";
                    if (str == null || str.isEmpty()) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("productId", str);
                    bundle.putString("recommendScene", str2);
                    bundle.putString("recommendInfo", "");
                    Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.com/app/findSimilarProduct.html");
                }
            } catch (Exception e11) {
                AbstractC8190i.m30865c("Route.AEDispatcher", "AECmdCartGetSimilarProducts get params error: " + e11, new Object[0]);
            }
        }
    }

    public static class AECmdCoinTask extends AEDispatcher {

        /* renamed from: com.aliexpress.module.navigation.AEExecutor$AECmdCoinTask$a */
        /* loaded from: classes4.dex */
        public class C7995a extends AbstractC7998d {

            /* renamed from: c */
            public final /* synthetic */ InterfaceC17370c f24673c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7995a(String str, InterfaceC17370c interfaceC17370c) {
                super(str);
                this.f24673c = interfaceC17370c;
            }

            @Override // com.aliexpress.module.cointask.service.AbstractCoinTaskCallback, com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback
            public void onFailed(int i11, String str, Object obj) {
                if (this.f24673c == null || obj == null) {
                    return;
                }
                this.f24673c.loadUrl(AECmdCoinTask.this.m30136q(AbstractC19397a.m62159c(obj)));
            }

            @Override // com.aliexpress.module.cointask.service.AbstractCoinTaskCallback, com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback
            public void onSuccess(Object obj) {
                if (this.f24673c == null || obj == null) {
                    return;
                }
                this.f24673c.loadUrl(AECmdCoinTask.this.m30136q(AbstractC19397a.m62159c(obj)));
            }
        }

        /* renamed from: com.aliexpress.module.navigation.AEExecutor$AECmdCoinTask$b */
        /* loaded from: classes4.dex */
        public class C7996b extends AbstractInterceptCoinTaskCallback {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC17370c f24675a;

            public C7996b(InterfaceC17370c interfaceC17370c) {
                this.f24675a = interfaceC17370c;
            }

            @Override // com.aliexpress.module.cointask.service.AbstractInterceptCoinTaskCallback, com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback
            public void onFailed(int i11, String str, Object obj) {
                if (this.f24675a == null || obj == null) {
                    return;
                }
                this.f24675a.loadUrl(AECmdCoinTask.this.m30136q(AbstractC19397a.m62159c(obj)));
            }

            @Override // com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback
            public void onResponse(CoinTaskBean coinTaskBean) {
                if (this.f24675a == null || coinTaskBean == null) {
                    return;
                }
                this.f24675a.loadUrl(AECmdCoinTask.this.m30136q(AbstractC19397a.m62159c(coinTaskBean)));
            }
        }

        /* renamed from: com.aliexpress.module.navigation.AEExecutor$AECmdCoinTask$c */
        /* loaded from: classes4.dex */
        public class C7997c implements InterfaceC22816b {

            /* renamed from: a */
            public final /* synthetic */ boolean f24677a;

            /* renamed from: b */
            public final /* synthetic */ Activity f24678b;

            /* renamed from: c */
            public final /* synthetic */ InterfaceC17370c f24679c;

            /* renamed from: d */
            public final /* synthetic */ String f24680d;

            public C7997c(boolean z11, Activity activity, InterfaceC17370c interfaceC17370c, String str) {
                this.f24677a = z11;
                this.f24678b = activity;
                this.f24679c = interfaceC17370c;
                this.f24680d = str;
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginCancel() {
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginSuccess() {
                AECmdCoinTask.this.m30135o(this.f24677a, this.f24678b, this.f24679c, this.f24680d);
            }
        }

        /* renamed from: com.aliexpress.module.navigation.AEExecutor$AECmdCoinTask$d */
        /* loaded from: classes4.dex */
        public static abstract class AbstractC7998d extends AbstractCoinTaskCallback {

            /* renamed from: b */
            public static List f24682b;

            /* renamed from: a */
            public String f24683a;

            static {
                ArrayList arrayList = new ArrayList();
                f24682b = arrayList;
                arrayList.add(ICoinSdkService.CoinTaskType.MY_FAVOURITE_DAILY);
            }

            public AbstractC7998d(String str) {
                this.f24683a = str;
            }

            @Override // com.aliexpress.module.cointask.service.AbstractCoinTaskCallback, com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback
            public boolean needShowErrorToast() {
                return f24682b.contains(this.f24683a);
            }
        }

        /* renamed from: p */
        public static boolean m30134p(String str) {
            return str.equalsIgnoreCase("Y");
        }

        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdCoinTask url：" + str, new Object[0]);
            if (activity != null && !activity.isFinishing()) {
                HashMap mapM29441c = AbstractC7863e.m29441c(str);
                String str2 = (String) mapM29441c.get(ShareConstants.SHARE_BIZTYPE);
                String str3 = (String) mapM29441c.get("showInNative");
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    boolean zM30134p = m30134p(str3);
                    if (mapM29441c.get("_login") == null || !AbstractC8185d.m30853b((String) mapM29441c.get("_login"))) {
                        m30135o(zM30134p, activity, interfaceC17370c, str2);
                    } else if (C7039f.f22165a.mo26839a()) {
                        m30135o(zM30134p, activity, interfaceC17370c, str2);
                    } else {
                        AbstractC22815a.m72456b(activity, new C7997c(zM30134p, activity, interfaceC17370c, str2));
                    }
                }
            }
        }

        /* renamed from: o */
        public void m30135o(boolean z11, Activity activity, InterfaceC17370c interfaceC17370c, String str) {
            if (z11) {
                ICoinSdkService iCoinSdkService = (ICoinSdkService) AbstractC20694c.getServiceInstance(ICoinSdkService.class);
                if (iCoinSdkService != null) {
                    iCoinSdkService.doTask(activity, str, new C7995a(str, interfaceC17370c));
                    return;
                }
                return;
            }
            ICoinSdkService iCoinSdkService2 = (ICoinSdkService) AbstractC20694c.getServiceInstance(ICoinSdkService.class);
            if (iCoinSdkService2 != null) {
                iCoinSdkService2.doTask(activity, str, null, new C7996b(interfaceC17370c));
            }
        }

        /* renamed from: q */
        public final String m30136q(String str) {
            return "javascript:__nativecb('coinTask'," + str + ")";
        }
    }

    public static class AECmdCoinsRefreshUserCoinsInfo extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            EventCenter.m30729a().m30733e(EventBean.build(EventType.build("CoinsExchangeEvent", 100)));
        }
    }

    public static class AECmdCopy extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdCopy url: " + str, new Object[0]);
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            String str2 = (String) mapM29441c.get("text");
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            String str3 = (String) mapM29441c.get("alertMsg");
            ((ClipboardManager) activity.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, str2));
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            try {
                ToastUtil.m29427e(activity, URLDecoder.decode(str3, Constants.ENCODING), ToastUtil.ToastType.INFO);
            } catch (UnsupportedEncodingException e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
        }
    }

    public static class AECmdDataService extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Object obj;
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdDataService url: " + str, new Object[0]);
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            if (((String) mapM29441c.get("action")).equals("put")) {
                C14074a c14074aM49734c = C14074a.m49734c();
                String str2 = (String) mapM29441c.get(ExperimentGroupDO.COLUMN_KEY);
                Object obj2 = mapM29441c.get("value");
                obj = ExperimentGroupDO.COLUMN_KEY;
                c14074aM49734c.put(str2, (String) obj2);
                if (interfaceC17370c != null) {
                    try {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        HashMap map3 = new HashMap();
                        map3.put(IWaStat.KEY_VERIFY_RESULT, (String) mapM29441c.get("value"));
                        map2.put("code", "200");
                        map2.put("message", "success");
                        map.put("head", map2);
                        map.put(AgooConstants.MESSAGE_BODY, map3);
                        interfaceC17370c.loadUrl(AEExecutor.m30130j(str, map));
                    } catch (Exception e11) {
                        AbstractC8190i.m30866d("Route.AEDispatcher", e11, new Object[0]);
                    }
                }
            } else {
                obj = ExperimentGroupDO.COLUMN_KEY;
            }
            if (((String) mapM29441c.get("action")).equals("get")) {
                String str3 = C14074a.m49734c().get((String) mapM29441c.get(obj));
                if (interfaceC17370c != null) {
                    try {
                        HashMap map4 = new HashMap();
                        HashMap map5 = new HashMap();
                        HashMap map6 = new HashMap();
                        map6.put(IWaStat.KEY_VERIFY_RESULT, str3);
                        map5.put("code", "200");
                        map5.put("message", "success");
                        map4.put("head", map5);
                        map4.put(AgooConstants.MESSAGE_BODY, map6);
                        interfaceC17370c.loadUrl(AEExecutor.m30130j(str, map4));
                    } catch (Exception e12) {
                        AbstractC8190i.m30866d("Route.AEDispatcher", e12, new Object[0]);
                    }
                }
            }
        }
    }

    public static class AECmdDisputeDetail extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdDisputeDetail url: " + str, new Object[0]);
            if (activity == null || activity.isFinishing()) {
                return;
            }
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            String str2 = mapM29441c.containsKey("subOrderId") ? (String) mapM29441c.get("subOrderId") : "";
            String str3 = mapM29441c.containsKey("sellerOperatorAliid") ? (String) mapM29441c.get("sellerOperatorAliid") : "";
            Bundle bundle = new Bundle();
            bundle.putString("orderId", str2);
            bundle.putString("mainOrderId", (String) mapM29441c.get("mainOrderId"));
            bundle.putString("sellerOperatorAliid", str3);
            if (AbstractC8194m.m30886g(str2)) {
                Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.com/app/dispute_detail.html");
            }
        }
    }

    public static class AECmdDisputeOpen extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdDisputeOpen url: " + str, new Object[0]);
            if (activity == null || activity.isFinishing()) {
                return;
            }
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            Bundle bundle = new Bundle();
            bundle.putString("parentOrderId", (String) mapM29441c.get("parentOrderId"));
            bundle.putString("subOrderId", (String) mapM29441c.get("subOrderId"));
            bundle.putString("issueId", (String) mapM29441c.get("issueId"));
            bundle.putString("solutionId", (String) mapM29441c.get("solutionId"));
            bundle.putString("actionMode", "open");
            Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.com/app/open_modify_dispute.html");
        }
    }

    public static class AECmdDynamicBroadcastChannel extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            HashMap mapM29441c;
            HashMap mapM29441c2;
            if (TextUtils.isEmpty(str) || (mapM29441c = AbstractC7863e.m29441c(str)) == null) {
                return;
            }
            String str2 = (String) mapM29441c.get("name");
            String str3 = (String) mapM29441c.get("params");
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            Intent intent = new Intent(str2);
            try {
                if (!TextUtils.isEmpty(str3) && (mapM29441c2 = AbstractC7863e.m29441c(URLDecoder.decode(str3, Constants.ENCODING))) != null && mapM29441c2.size() > 0) {
                    for (Map.Entry entry : mapM29441c2.entrySet()) {
                        if (entry.getKey() != null && entry.getValue() != null) {
                            intent.putExtra((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                }
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
            C21406a.m68717b(AbstractC8160a.m30717b()).m68720d(intent);
        }
    }

    public static class AECmdGDPRGet extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            int iM60880e = C18979d.m60878f().m60880e();
            if (iM60880e < 0) {
                iM60880e = 0;
            }
            HashMap map = new HashMap();
            map.put("ae_u_p_s", String.valueOf(iM60880e));
            if (interfaceC17370c != null) {
                String strM30131k = AEExecutor.m30131k(str, map, true);
                AbstractC8190i.m30863a("AEExecutor.GDPR", strM30131k, new Object[0]);
                interfaceC17370c.loadUrl(strM30131k);
            }
            TrackUtil.onCommitEvent("NEW_GDPR_GET", map);
        }
    }

    public static class AECmdGDPRSave extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            if (mapM29441c == null || mapM29441c.isEmpty()) {
                return;
            }
            String str2 = (String) mapM29441c.get("_action");
            if (!TextUtils.isEmpty(str2)) {
                boolean zM60879d = C18979d.m60878f().m60879d("agree".equals(str2) ? 2 : "disagree".equals(str2) ? 1 : 0);
                HashMap map = new HashMap();
                map.put(IWaStat.KEY_VERIFY_RESULT, Boolean.toString(zM60879d).toString());
                if (interfaceC17370c != null) {
                    String strM30131k = AEExecutor.m30131k(str, map, true);
                    AbstractC8190i.m30863a("AEExecutor.GDPR", strM30131k, new Object[0]);
                    interfaceC17370c.loadUrl(strM30131k);
                }
            }
            HashMap map2 = new HashMap();
            if (TextUtils.isEmpty(str2)) {
                map2.put("action", str2);
            } else {
                map2.put("action", "null");
            }
            TrackUtil.onCommitEvent("NEW_GDPR_SAVE", map2);
        }
    }

    public static class AECmdGameApi extends AEDispatcher {

        /* renamed from: com.aliexpress.module.navigation.AEExecutor$AECmdGameApi$a */
        /* loaded from: classes4.dex */
        public class C7999a implements InterfaceC22816b {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC17370c f24684a;

            /* renamed from: b */
            public final /* synthetic */ Activity f24685b;

            /* renamed from: c */
            public final /* synthetic */ String f24686c;

            public C7999a(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
                this.f24684a = interfaceC17370c;
                this.f24685b = activity;
                this.f24686c = str;
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginCancel() {
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginSuccess() {
                AECmdGameApi.this.m30138o(this.f24684a, this.f24685b, this.f24686c);
            }
        }

        /* renamed from: com.aliexpress.module.navigation.AEExecutor$AECmdGameApi$b */
        /* loaded from: classes4.dex */
        public class AsyncTaskC8000b extends AbstractAsyncTaskC7945a {

            /* renamed from: a */
            public final /* synthetic */ Map f24688a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC17370c f24689b;

            /* renamed from: c */
            public final /* synthetic */ Activity f24690c;

            public AsyncTaskC8000b(Map map, InterfaceC17370c interfaceC17370c, Activity activity) {
                this.f24688a = map;
                this.f24689b = interfaceC17370c;
                this.f24690c = activity;
            }

            @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public GameApiResult onDoAsync() throws UnsupportedEncodingException {
                String strDecode;
                String strDecode2 = "";
                try {
                    strDecode = URLDecoder.decode((String) this.f24688a.get(MonitorContants.MonitorConstantsCallName), Constants.ENCODING);
                    try {
                        strDecode2 = URLDecoder.decode((String) this.f24688a.get("data"), Constants.ENCODING);
                    } catch (UnsupportedEncodingException e11) {
                        e = e11;
                        AbstractC8190i.m30866d("Route.AEDispatcher", e, new Object[0]);
                        C20513a c20513a = new C20513a();
                        c20513a.setApiName(strDecode);
                        c20513a.m65562g(strDecode2);
                        return c20513a.request();
                    }
                } catch (UnsupportedEncodingException e12) {
                    e = e12;
                    strDecode = "";
                }
                C20513a c20513a2 = new C20513a();
                c20513a2.setApiName(strDecode);
                c20513a2.m65562g(strDecode2);
                return c20513a2.request();
            }

            @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onUIAfter(GameApiResult gameApiResult) throws AkException {
                if (gameApiResult != null) {
                    try {
                        String str = gameApiResult.data;
                        if (str != null) {
                            AbstractC8190i.m30868f("Route.AEDispatcher", str, new Object[0]);
                            InterfaceC17370c interfaceC17370c = this.f24689b;
                            if (interfaceC17370c != null) {
                                interfaceC17370c.loadUrl("javascript:__nativecb(325," + gameApiResult.data + ")");
                            }
                        }
                    } catch (Exception e11) {
                        AbstractC8190i.m30866d("Route.AEDispatcher", e11, new Object[0]);
                        throw new AkException(e11.getMessage());
                    }
                }
            }

            @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
            public void onUIBefore() {
            }
        }

        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "Router.AECmdGameApi url: " + str, new Object[0]);
            if (interfaceC17370c == null || activity == null) {
                return;
            }
            if (C7039f.f22165a.mo26839a()) {
                m30138o(interfaceC17370c, activity, str);
            } else {
                AbstractC22815a.m72456b(activity, new C7999a(interfaceC17370c, activity, str));
            }
        }

        /* renamed from: o */
        public final void m30138o(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            new AsyncTaskC8000b(AbstractC7863e.m29441c(str), interfaceC17370c, activity).fire();
        }
    }

    public static class AECmdGo extends AEDispatcher {

        /* renamed from: com.aliexpress.module.navigation.AEExecutor$AECmdGo$a */
        /* loaded from: classes4.dex */
        public class C8001a implements InterfaceC22816b {

            /* renamed from: a */
            public final /* synthetic */ Activity f24692a;

            /* renamed from: b */
            public final /* synthetic */ Map f24693b;

            public C8001a(Activity activity, Map map) {
                this.f24692a = activity;
                this.f24693b = map;
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginCancel() {
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginSuccess() throws UnsupportedEncodingException {
                AECmdGo.this.m30142o(this.f24692a, this.f24693b);
            }
        }

        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdGo url: " + str, new Object[0]);
            if (activity == null || activity.isFinishing()) {
                return;
            }
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            try {
                if (!TextUtils.isEmpty((CharSequence) mapM29441c.get("_browser"))) {
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(URLDecoder.decode((String) mapM29441c.get("url"), Constants.ENCODING))));
                    return;
                }
                if (!TextUtils.isEmpty((CharSequence) mapM29441c.get("_itao")) && AbstractC8182a.m30843v(activity)) {
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("itao://app/dispatcher?target=" + ((String) mapM29441c.get("url")))));
                    return;
                }
                if (!TextUtils.isEmpty((CharSequence) mapM29441c.get("ssoLogin"))) {
                    mapM29441c.put("_ssoLogin", (String) mapM29441c.get("ssoLogin"));
                }
                if (mapM29441c.get("_login") == null || (!AbstractC8185d.m30853b((String) mapM29441c.get("_login")) && (mapM29441c.get("_ssoLogin") == null || !AbstractC8185d.m30853b((String) mapM29441c.get("_ssoLogin"))))) {
                    m30142o(activity, mapM29441c);
                } else if (C7039f.f22165a.mo26839a()) {
                    m30142o(activity, mapM29441c);
                } else {
                    AbstractC22815a.m72456b(activity, new C8001a(activity, mapM29441c));
                }
            } catch (Exception unused) {
            }
        }

        /* renamed from: o */
        public final void m30142o(Activity activity, Map map) throws UnsupportedEncodingException {
            if (activity == null || map == null) {
                return;
            }
            Bundle bundle = new Bundle();
            try {
                String str = (String) map.get("url");
                if (str != null) {
                    String strDecode = URLDecoder.decode(str, OConstant.UTF_8);
                    bundle.putString("url", strDecode);
                    String strM30218c = C8036m.m30215g().m30218c(strDecode);
                    if (!TextUtils.isEmpty(strM30218c)) {
                        Nav.m30740h(activity).m30750D(strM30218c);
                        return;
                    }
                }
                String str2 = (String) map.get("_needLogo");
                if (str2 != null) {
                    bundle.putString("_needLogo", URLDecoder.decode(str2, OConstant.UTF_8));
                }
                if (map.get("_title") != null) {
                    bundle.putString("_title", URLDecoder.decode((String) map.get("_title"), Constants.ENCODING));
                }
            } catch (Exception unused) {
                AbstractC8190i.m30865c("Route.AEDispatcher", "url error", new Object[0]);
            }
            bundle.putBoolean("game", true);
            bundle.putString("_immersiveMode", (String) map.get("_immersiveMode"));
            bundle.putString("_fullscreenMode", (String) map.get("_fullscreenMode"));
            bundle.putString("_browser", (String) map.get("_browser"));
            bundle.putString("_itao", (String) map.get("_itao"));
            bundle.putString("_shakeMode", (String) map.get("_shakeMode"));
            bundle.putString("_fullscreenMode", (String) map.get("_fullscreenMode"));
            bundle.putString("header_color", (String) map.get("header_color"));
            bundle.putString("hasShadow", (String) map.get("hasShadow"));
            bundle.putString("_landscape", (String) map.get("_landscape"));
            bundle.putString("_scrollHiden", (String) map.get("_scrollHiden"));
            bundle.putString("_usePullRefresh", (String) map.get("_usePullRefresh"));
            bundle.putString("nav", (String) map.get("nav"));
            bundle.putString("_subscribeType", (String) map.get("_subscribeType"));
            bundle.putString("_needAppear", (String) map.get("_needAppear"));
            Bundle bundleM30099d = AEDispatcher.m30099d(map, bundle);
            try {
                String str3 = (String) map.get("_ssoLogin");
                String str4 = (String) map.get("_focus_ssologin");
                if (AbstractC8194m.m30886g(str3) && (AbstractC8185d.m30853b(str3) || AbstractC8185d.m30853b(str3))) {
                    String strDecode2 = URLDecoder.decode((String) map.get("url"), Constants.ENCODING);
                    if (AbstractC8185d.m30853b(str4) || !AbstractC14826c.m52027a(strDecode2)) {
                        bundleM30099d.putString("_needSyncLoginCookie", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                    }
                    bundleM30099d.putString("url", strDecode2);
                    bundleM30099d.putString("page", "GameWebView");
                }
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
            AbstractC4884d.m20320b(bundleM30099d, new WebViewCallLocationException());
            Nav.m30740h(activity).m30755I(bundleM30099d).m30750D("https://m.aliexpress.com/app/web_view.htm");
        }
    }

    public static class AECmdIsLogin extends AEDispatcher {
        /* JADX WARN: Removed duplicated region for block: B:26:0x00d2  */
        /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo30092l(p317j0.InterfaceC17370c r17, android.app.Activity r18, java.lang.String r19) {
            /*
                Method dump skipped, instructions count: 231
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.navigation.AEExecutor.AECmdIsLogin.mo30092l(j0.c, android.app.Activity, java.lang.String):void");
        }
    }

    public static class AECmdLandScape extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdLandScape url: " + str, new Object[0]);
            IWebviewService iWebviewService = (IWebviewService) AbstractC20694c.getServiceInstance(IWebviewService.class);
            if (iWebviewService == null || !iWebviewService.isSimpleWebViewActivity(activity)) {
                return;
            }
            iWebviewService.setLandscape(activity, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            if (activity.getRequestedOrientation() != 0) {
                activity.setRequestedOrientation(0);
            }
        }
    }

    public static class AECmdLogin extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdLogin url: " + str, new Object[0]);
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            boolean zMo26839a = C7039f.f22165a.mo26839a();
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdLogin isLogined: " + zMo26839a, new Object[0]);
            if (zMo26839a || activity == null) {
                return;
            }
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdLogin call showLoginView", new Object[0]);
            AbstractC22815a.m72455a(activity, mapM29441c, new C8010a(interfaceC17370c));
        }
    }

    public static class AECmdMyTrackInfo extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            if (mapM29441c == null || mapM29441c.get("orderId") == null) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("orderId", (String) mapM29441c.get("orderId"));
            if (mapM29441c.get("currentItemList") != null) {
                bundle.putString("currentItemList", (String) mapM29441c.get("currentItemList"));
            }
            Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.com/app/tracking_info.html");
        }
    }

    public static class AECmdNetWork extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            String str2;
            String str3;
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdNetWork url: " + str, new Object[0]);
            String strM30833l = AbstractC8182a.m30833l(activity);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            if (strM30833l.equals("")) {
                str2 = "error";
                str3 = "false";
            } else {
                str2 = "success";
                str3 = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES;
            }
            map2.put("code", "200");
            map2.put("message", str2);
            map3.put("isOnline", str3);
            map3.put("netType", strM30833l);
            map.put("head", map2);
            map.put(AgooConstants.MESSAGE_BODY, map3);
            String strM30130j = AEExecutor.m30130j(str, map);
            if (interfaceC17370c != null) {
                interfaceC17370c.loadUrl(strM30130j);
            }
        }
    }

    public static class AECmdPlayService extends AEDispatcher {

        /* renamed from: com.aliexpress.module.navigation.AEExecutor$AECmdPlayService$a */
        /* loaded from: classes4.dex */
        public class AsyncTaskC8002a extends AbstractAsyncTaskC7945a {

            /* renamed from: a */
            public final /* synthetic */ Map f24695a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC17370c f24696b;

            /* renamed from: c */
            public final /* synthetic */ String f24697c;

            /* renamed from: d */
            public final /* synthetic */ Activity f24698d;

            public AsyncTaskC8002a(Map map, InterfaceC17370c interfaceC17370c, String str, Activity activity) {
                this.f24695a = map;
                this.f24696b = interfaceC17370c;
                this.f24697c = str;
                this.f24698d = activity;
            }

            @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
            public void onHandleException(Exception exc) {
                AbstractC18762b.m60376a(exc, this.f24698d);
                try {
                    if (this.f24696b != null) {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        HashMap map3 = new HashMap();
                        map2.put("code", "500");
                        map2.put("message", "error");
                        map.put("head", map2);
                        map.put(AgooConstants.MESSAGE_BODY, map3);
                        this.f24696b.loadUrl(AEExecutor.m30130j(this.f24697c, map));
                    }
                } catch (Exception e11) {
                    AbstractC8190i.m30866d("Route.AEDispatcher", e11, new Object[0]);
                }
            }

            @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
            public void onUIBefore() {
            }

            @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
            public String onDoAsync() {
                C20515c c20515c = new C20515c();
                Map map = this.f24695a;
                if (map != null && !map.keySet().isEmpty()) {
                    for (String str : this.f24695a.keySet()) {
                        c20515c.putRequest(str, URLDecoder.decode((String) this.f24695a.get(str), OConstant.UTF_8));
                    }
                }
                return c20515c.request();
            }

            @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
            public void onUIAfter(String str) throws AkException {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    AbstractC8190i.m30868f("Route.AEDispatcher", str, new Object[0]);
                    if (this.f24696b != null) {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        HashMap map3 = new HashMap();
                        map2.put("code", "200");
                        map2.put("message", "");
                        map3.put("data", str);
                        map.put("head", map2);
                        map.put(AgooConstants.MESSAGE_BODY, map3);
                        this.f24696b.loadUrl(AEExecutor.m30130j(this.f24697c, map));
                    }
                } catch (Exception e11) {
                    AbstractC8190i.m30866d("Route.AEDispatcher", e11, new Object[0]);
                    throw new AkException(e11.getMessage());
                }
            }
        }

        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "Router.AECmdPlayService url: " + str, new Object[0]);
            if (interfaceC17370c == null || activity == null) {
                return;
            }
            m30143n(interfaceC17370c, activity, str);
        }

        /* renamed from: n */
        public final void m30143n(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            new AsyncTaskC8002a(AbstractC7863e.m29441c(str), interfaceC17370c, str, activity).fire();
        }
    }

    public static class AECmdPortrait extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdPortrait url: " + str, new Object[0]);
            IWebviewService iWebviewService = (IWebviewService) AbstractC20694c.getServiceInstance(IWebviewService.class);
            if (iWebviewService == null || !iWebviewService.isSimpleWebViewActivity(activity)) {
                return;
            }
            iWebviewService.setLandscape(activity, "false");
            if (activity.getRequestedOrientation() != 1) {
                activity.setRequestedOrientation(1);
            }
        }
    }

    public static class AECmdSaveImg extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdSaveImg url: " + str, new Object[0]);
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            if (AbstractC21602a.m69284d(activity.getBaseContext(), "android.permission.WRITE_EXTERNAL_STORAGE")) {
                AbstractC18764d.m60391h(URLDecoder.decode((String) mapM29441c.get("imgurl")));
            } else {
                AbstractC21602a.m69288h(activity, "We need your sdcard permission!", 201, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
        }
    }

    public static class AECmdSend extends AEDispatcher {

        /* renamed from: com.aliexpress.module.navigation.AEExecutor$AECmdSend$a */
        /* loaded from: classes4.dex */
        public class AsyncTaskC8003a extends AbstractAsyncTaskC7945a {

            /* renamed from: a */
            public final /* synthetic */ Map f24700a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC17370c f24701b;

            /* renamed from: c */
            public final /* synthetic */ String f24702c;

            /* renamed from: d */
            public final /* synthetic */ Activity f24703d;

            public AsyncTaskC8003a(Map map, InterfaceC17370c interfaceC17370c, String str, Activity activity) {
                this.f24700a = map;
                this.f24701b = interfaceC17370c;
                this.f24702c = str;
                this.f24703d = activity;
            }

            @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
            public void onUIBefore() {
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
            @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.String onDoAsync() throws java.io.UnsupportedEncodingException {
                /*
                    r8 = this;
                    java.lang.String r0 = "Route.AEDispatcher"
                    java.lang.String r1 = "data"
                    java.lang.String r2 = "apiName"
                    java.lang.String r3 = ""
                    r4 = 0
                    java.util.Map r5 = r8.f24700a     // Catch: java.io.UnsupportedEncodingException -> L20
                    java.lang.Object r5 = r5.get(r2)     // Catch: java.io.UnsupportedEncodingException -> L20
                    java.lang.String r6 = "UTF-8"
                    if (r5 == 0) goto L22
                    java.util.Map r5 = r8.f24700a     // Catch: java.io.UnsupportedEncodingException -> L20
                    java.lang.Object r5 = r5.get(r2)     // Catch: java.io.UnsupportedEncodingException -> L20
                    java.lang.String r5 = (java.lang.String) r5     // Catch: java.io.UnsupportedEncodingException -> L20
                    java.lang.String r5 = java.net.URLDecoder.decode(r5, r6)     // Catch: java.io.UnsupportedEncodingException -> L20
                    goto L23
                L20:
                    r1 = r3
                    goto L50
                L22:
                    r5 = r3
                L23:
                    java.util.Map r7 = r8.f24700a     // Catch: java.io.UnsupportedEncodingException -> L4e
                    java.lang.Object r7 = r7.get(r1)     // Catch: java.io.UnsupportedEncodingException -> L4e
                    if (r7 == 0) goto L59
                    java.util.Map r7 = r8.f24700a     // Catch: java.io.UnsupportedEncodingException -> L4e
                    java.lang.Object r1 = r7.get(r1)     // Catch: java.io.UnsupportedEncodingException -> L4e
                    java.lang.String r1 = (java.lang.String) r1     // Catch: java.io.UnsupportedEncodingException -> L4e
                    java.lang.String r3 = java.net.URLDecoder.decode(r1, r6)     // Catch: java.io.UnsupportedEncodingException -> L4e
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.io.UnsupportedEncodingException -> L4e
                    r1.<init>()     // Catch: java.io.UnsupportedEncodingException -> L4e
                    java.lang.String r6 = "data:"
                    r1.append(r6)     // Catch: java.io.UnsupportedEncodingException -> L4e
                    r1.append(r3)     // Catch: java.io.UnsupportedEncodingException -> L4e
                    java.lang.String r1 = r1.toString()     // Catch: java.io.UnsupportedEncodingException -> L4e
                    java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch: java.io.UnsupportedEncodingException -> L4e
                    com.aliexpress.service.utils.AbstractC8190i.m30865c(r0, r1, r6)     // Catch: java.io.UnsupportedEncodingException -> L4e
                    goto L59
                L4e:
                    r1 = r3
                    r3 = r5
                L50:
                    java.lang.String r5 = "url error"
                    java.lang.Object[] r4 = new java.lang.Object[r4]
                    com.aliexpress.service.utils.AbstractC8190i.m30865c(r0, r5, r4)
                    r5 = r3
                    r3 = r1
                L59:
                    qs.d r0 = new qs.d
                    r0.<init>()
                    r0.putRequest(r2, r5)
                    java.util.HashMap r1 = com.aliexpress.service.utils.AbstractC8194m.m30882c(r3)
                    if (r1 == 0) goto L85
                    java.util.Set r2 = r1.keySet()
                    java.util.Iterator r2 = r2.iterator()
                L6f:
                    boolean r3 = r2.hasNext()
                    if (r3 == 0) goto L85
                    java.lang.Object r3 = r2.next()
                    java.lang.String r3 = (java.lang.String) r3
                    java.lang.Object r4 = r1.get(r3)
                    java.lang.String r4 = (java.lang.String) r4
                    r0.putRequest(r3, r4)
                    goto L6f
                L85:
                    java.lang.Object r0 = r0.request()
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.navigation.AEExecutor.AECmdSend.AsyncTaskC8003a.onDoAsync():java.lang.String");
            }

            @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
            public void onUIAfter(String str) {
                if (str == null || str.equals("") || this.f24701b == null) {
                    return;
                }
                this.f24701b.loadUrl(AEExecutor.m30129i(this.f24702c, str));
            }
        }

        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdSend url: " + str, new Object[0]);
            new AsyncTaskC8003a(AbstractC7863e.m29441c(str), interfaceC17370c, str, activity).fire();
        }
    }

    public static class AECmdSendWithLogin extends AEDispatcher {

        /* renamed from: com.aliexpress.module.navigation.AEExecutor$AECmdSendWithLogin$a */
        /* loaded from: classes4.dex */
        public class C8004a implements InterfaceC22816b {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC17370c f24705a;

            /* renamed from: b */
            public final /* synthetic */ Activity f24706b;

            /* renamed from: c */
            public final /* synthetic */ String f24707c;

            public C8004a(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
                this.f24705a = interfaceC17370c;
                this.f24706b = activity;
                this.f24707c = str;
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginCancel() {
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginSuccess() {
                AECmdSendWithLogin.this.m30145o(this.f24705a, this.f24706b, this.f24707c);
            }
        }

        /* renamed from: com.aliexpress.module.navigation.AEExecutor$AECmdSendWithLogin$b */
        /* loaded from: classes4.dex */
        public class AsyncTaskC8005b extends AbstractAsyncTaskC7945a {

            /* renamed from: a */
            public final /* synthetic */ Map f24709a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC17370c f24710b;

            /* renamed from: c */
            public final /* synthetic */ String f24711c;

            /* renamed from: d */
            public final /* synthetic */ Activity f24712d;

            public AsyncTaskC8005b(Map map, InterfaceC17370c interfaceC17370c, String str, Activity activity) {
                this.f24709a = map;
                this.f24710b = interfaceC17370c;
                this.f24711c = str;
                this.f24712d = activity;
            }

            @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
            public void onHandleException(Exception exc) {
                try {
                    super.onHandleException(exc);
                    AbstractC8190i.m30867e("Route.AEDispatcher", "doSendWithLoginAction onHandleAkException mAkException: " + exc.toString(), new Object[0]);
                    AbstractC18762b.m60376a(this.mAkException, this.f24712d);
                    if (this.f24710b != null) {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        HashMap map3 = new HashMap();
                        map2.put("code", "500");
                        map2.put("message", "error");
                        map.put("head", map2);
                        map.put(AgooConstants.MESSAGE_BODY, map3);
                        this.f24710b.loadUrl(AEExecutor.m30130j(this.f24711c, map));
                    }
                } catch (Exception e11) {
                    AbstractC8190i.m30866d("", e11, new Object[0]);
                }
            }

            @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
            public void onUIBefore() {
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
            @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.String onDoAsync() throws java.io.UnsupportedEncodingException {
                /*
                    r6 = this;
                    java.lang.String r0 = "data"
                    java.lang.String r1 = "apiName"
                    java.lang.String r2 = ""
                    java.util.Map r3 = r6.f24709a     // Catch: java.io.UnsupportedEncodingException -> L1d
                    java.lang.Object r3 = r3.get(r1)     // Catch: java.io.UnsupportedEncodingException -> L1d
                    java.lang.String r4 = "UTF-8"
                    if (r3 == 0) goto L1f
                    java.util.Map r3 = r6.f24709a     // Catch: java.io.UnsupportedEncodingException -> L1d
                    java.lang.Object r3 = r3.get(r1)     // Catch: java.io.UnsupportedEncodingException -> L1d
                    java.lang.String r3 = (java.lang.String) r3     // Catch: java.io.UnsupportedEncodingException -> L1d
                    java.lang.String r3 = java.net.URLDecoder.decode(r3, r4)     // Catch: java.io.UnsupportedEncodingException -> L1d
                    goto L20
                L1d:
                    r3 = r2
                    goto L35
                L1f:
                    r3 = r2
                L20:
                    java.util.Map r5 = r6.f24709a     // Catch: java.io.UnsupportedEncodingException -> L35
                    java.lang.Object r5 = r5.get(r0)     // Catch: java.io.UnsupportedEncodingException -> L35
                    if (r5 == 0) goto L3f
                    java.util.Map r5 = r6.f24709a     // Catch: java.io.UnsupportedEncodingException -> L35
                    java.lang.Object r0 = r5.get(r0)     // Catch: java.io.UnsupportedEncodingException -> L35
                    java.lang.String r0 = (java.lang.String) r0     // Catch: java.io.UnsupportedEncodingException -> L35
                    java.lang.String r2 = java.net.URLDecoder.decode(r0, r4)     // Catch: java.io.UnsupportedEncodingException -> L35
                    goto L3f
                L35:
                    r0 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    java.lang.String r4 = "Route.AEDispatcher"
                    java.lang.String r5 = "url error"
                    com.aliexpress.service.utils.AbstractC8190i.m30865c(r4, r5, r0)
                L3f:
                    qs.e r0 = new qs.e
                    r0.<init>()
                    r0.putRequest(r1, r3)
                    java.util.HashMap r1 = com.aliexpress.service.utils.AbstractC8194m.m30882c(r2)
                    if (r1 == 0) goto L6b
                    java.util.Set r2 = r1.keySet()
                    java.util.Iterator r2 = r2.iterator()
                L55:
                    boolean r3 = r2.hasNext()
                    if (r3 == 0) goto L6b
                    java.lang.Object r3 = r2.next()
                    java.lang.String r3 = (java.lang.String) r3
                    java.lang.Object r4 = r1.get(r3)
                    java.lang.String r4 = (java.lang.String) r4
                    r0.putRequest(r3, r4)
                    goto L55
                L6b:
                    java.lang.Object r0 = r0.request()
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.navigation.AEExecutor.AECmdSendWithLogin.AsyncTaskC8005b.onDoAsync():java.lang.String");
            }

            @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
            public void onUIAfter(String str) throws AkException {
                try {
                    AbstractC8190i.m30867e("Route.AEDispatcher", "doSendWithLoginAction onUIAfter webappSendResult: " + str, new Object[0]);
                    if (str == null || str.equals("") || this.f24710b == null) {
                        return;
                    }
                    String strM30129i = AEExecutor.m30129i(this.f24711c, str);
                    AbstractC8190i.m30867e("Route.AEDispatcher", "doSendWithLoginAction onUIAfter result_url: " + strM30129i, new Object[0]);
                    this.f24710b.loadUrl(strM30129i);
                } catch (Exception e11) {
                    AbstractC8190i.m30866d("Route.AEDispatcher", e11, new Object[0]);
                    throw new AkException(e11.getMessage());
                }
            }
        }

        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdSendWithLogin url: " + str, new Object[0]);
            if (activity != null) {
                if (C7039f.f22165a.mo26839a()) {
                    AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdSendWithLogin user already logined", new Object[0]);
                    m30145o(interfaceC17370c, activity, str);
                } else {
                    AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdSendWithLogin user does not login", new Object[0]);
                    AbstractC22815a.m72456b(activity, new C8004a(interfaceC17370c, activity, str));
                }
            }
        }

        /* renamed from: o */
        public final void m30145o(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "doSendWithLoginAction url: " + str, new Object[0]);
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            String str2 = (String) mapM29441c.get("_needPostId");
            HashMap map = new HashMap();
            if (TextUtils.isEmpty(str2)) {
                map.putAll(mapM29441c);
            } else {
                HashMap mapM29441c2 = AbstractC7863e.m29441c((String) AEExecutor.f24672b.get(str2));
                if (mapM29441c2 != null && !mapM29441c2.isEmpty()) {
                    map.putAll(mapM29441c2);
                }
            }
            AbstractC8190i.m30867e("Route.AEDispatcher", "dataDetail:" + AbstractC19397a.m62159c(map), new Object[0]);
            new AsyncTaskC8005b(map, interfaceC17370c, str, activity).fire();
        }
    }

    public static class AECmdShake extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            IWebviewService iWebviewService;
            FragmentManager supportFragmentManagerFromSimpleWebviewActivity;
            FragmentManager supportFragmentManagerFromSimpleWebviewActivity2;
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdShake url: " + str, new Object[0]);
            if (activity != null) {
                HashMap mapM29441c = AbstractC7863e.m29441c(str);
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                HashMap map3 = new HashMap();
                map2.put("code", "200");
                map2.put("message", "success");
                map.put("head", map2);
                map.put(AgooConstants.MESSAGE_BODY, map3);
                String strM30130j = AEExecutor.m30130j(str, map);
                String str2 = (String) mapM29441c.get("on");
                if (AbstractC8185d.m30853b(str2)) {
                    IWebviewService iWebviewService2 = (IWebviewService) AbstractC20694c.getServiceInstance(IWebviewService.class);
                    if (iWebviewService2 == null || !iWebviewService2.isSimpleWebViewActivity(activity) || (supportFragmentManagerFromSimpleWebviewActivity2 = iWebviewService2.getSupportFragmentManagerFromSimpleWebviewActivity(activity)) == null) {
                        return;
                    }
                    ((SimpleWebViewFragment) supportFragmentManagerFromSimpleWebviewActivity2.m9789p0(AbstractC22821b.f67726d)).m29806V5();
                    if (interfaceC17370c != null) {
                        interfaceC17370c.loadUrl(strM30130j);
                        return;
                    }
                    return;
                }
                if (!AbstractC8185d.m30852a(str2) || (iWebviewService = (IWebviewService) AbstractC20694c.getServiceInstance(IWebviewService.class)) == null || !iWebviewService.isSimpleWebViewActivity(activity) || (supportFragmentManagerFromSimpleWebviewActivity = iWebviewService.getSupportFragmentManagerFromSimpleWebviewActivity(activity)) == null) {
                    return;
                }
                ((SimpleWebViewFragment) supportFragmentManagerFromSimpleWebviewActivity.m9789p0(AbstractC22821b.f67726d)).m29807W5();
                if (interfaceC17370c != null) {
                    interfaceC17370c.loadUrl(strM30130j);
                }
            }
        }
    }

    public static class AECmdShakeClose extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            FragmentManager supportFragmentManagerFromSimpleWebviewActivity;
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdShakeClose url: " + str, new Object[0]);
            IWebviewService iWebviewService = (IWebviewService) AbstractC20694c.getServiceInstance(IWebviewService.class);
            if (iWebviewService == null || (supportFragmentManagerFromSimpleWebviewActivity = iWebviewService.getSupportFragmentManagerFromSimpleWebviewActivity(activity)) == null) {
                return;
            }
            ((SimpleWebViewFragment) supportFragmentManagerFromSimpleWebviewActivity.m9789p0(AbstractC22821b.f67726d)).m29807W5();
        }
    }

    public static class AECmdShakeOpen extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            FragmentManager supportFragmentManagerFromSimpleWebviewActivity;
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdShakeOpen url: " + str, new Object[0]);
            IWebviewService iWebviewService = (IWebviewService) AbstractC20694c.getServiceInstance(IWebviewService.class);
            if (iWebviewService == null || (supportFragmentManagerFromSimpleWebviewActivity = iWebviewService.getSupportFragmentManagerFromSimpleWebviewActivity(activity)) == null) {
                return;
            }
            ((SimpleWebViewFragment) supportFragmentManagerFromSimpleWebviewActivity.m9789p0(AbstractC22821b.f67726d)).m29806V5();
        }
    }

    public static class AECmdShare extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) throws IOException {
            AbstractC8190i.m30867e(ShareLog.TAG, "AECmdShare url: " + str, new Object[0]);
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            String str2 = (String) mapM29441c.get("sellerId");
            String str3 = (String) mapM29441c.get("_needScreenShot");
            C19207a c19207aM60406a = AbstractC18774e.m60406a(mapM29441c, str2);
            if (!TextUtils.isEmpty(str3) && AbstractC8185d.m30853b(str3)) {
                ShareServiceHelperInner.shareScreenShot((ComponentActivity) activity, c19207aM60406a);
            } else {
                AbstractC18770a.m60394a((ComponentActivity) activity, c19207aM60406a);
                AbstractC21595c.m69267b(c19207aM60406a);
            }
        }
    }

    public static class AECmdShowImg extends AEDispatcher {
    }

    public static class AECmdStoreHome extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) throws UnsupportedEncodingException {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdStoreHome url: " + str, new Object[0]);
            Nav.m30740h(activity).m30755I(AbstractC7863e.m29444f(str)).m30750D("https://m.aliexpress.com/app/storeHome.html");
        }
    }

    public static class AECmdToast extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) throws UnsupportedEncodingException {
            String strDecode;
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdToast url: " + str, new Object[0]);
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            if (activity == null || mapM29441c == null) {
                return;
            }
            try {
                strDecode = URLDecoder.decode((String) mapM29441c.get("content"), Constants.ENCODING);
            } catch (UnsupportedEncodingException e11) {
                AbstractC8190i.m30866d("Route.AEDispatcher", e11, new Object[0]);
                strDecode = "";
            }
            ToastUtil.m29427e(activity, strDecode, ToastUtil.ToastType.INFO);
        }
    }

    public static class AECmdTrackEvent extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdTrackEvent url: " + str, new Object[0]);
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            TrackUtil.onCommitEvent("H5_CALL_NATIVE_TRACK", mapM29441c);
            TrackUtil.onUserClick(mapM29441c.containsKey("page") ? (String) mapM29441c.remove("page") : "GameWebView", mapM29441c.containsKey("eventId") ? (String) mapM29441c.remove("eventId") : "Button", mapM29441c);
            try {
                interfaceC17370c.loadUrl("javascript:__nativecb(1,{\"head\":{\"code\":200,\"message\":\"success\"},\"body\":{\"message\":\"Dummy Response.\"}})");
            } catch (Exception e11) {
                AbstractC8190i.m30866d("Route.AEDispatcher", e11, new Object[0]);
            }
        }
    }

    @Deprecated
    public static class AECmdTrackPage extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdTrackPage url: " + str, new Object[0]);
            AbstractC7863e.m29441c(str);
        }
    }

    public static class AECmdUniformShareBack extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) throws UnsupportedEncodingException {
            String strSubstring;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            String str2 = (String) mapM29441c.get("redirectUrl");
            try {
                strSubstring = str2.substring(0, str2.indexOf(63));
            } catch (Exception unused) {
                strSubstring = "";
            }
            String str3 = (String) mapM29441c.get("target_url");
            if (!TextUtils.isEmpty(strSubstring) && ((strSubstring.equals("https://aliexpress.com") || Uri.decode(str2).indexOf(61) == -1) && !TextUtils.isEmpty(str3))) {
                Nav.m30740h(activity).m30750D(Uri.decode(str3));
                return;
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            Bundle bundleM29444f = AbstractC7863e.m29444f(str);
            if (bundleM29444f == null) {
                bundleM29444f = new Bundle();
            }
            Uri uri = Uri.parse(Uri.decode(str2));
            String queryParameter = uri.getQueryParameter("tid");
            if (AbstractC8194m.m30886g(queryParameter)) {
                bundleM29444f.putString("tid", queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter("md");
            if (AbstractC8194m.m30886g(queryParameter2)) {
                bundleM29444f.putString("md", queryParameter2);
            }
            String queryParameter3 = uri.getQueryParameter("srcSns");
            if (AbstractC8194m.m30886g(queryParameter3)) {
                bundleM29444f.putString("srcSns", queryParameter3);
            }
            String queryParameter4 = uri.getQueryParameter("businessType");
            if (AbstractC8194m.m30886g(queryParameter4)) {
                bundleM29444f.putString("businessType", queryParameter4);
            }
            String queryParameter5 = uri.getQueryParameter("spreadType");
            if (AbstractC8194m.m30886g(queryParameter5)) {
                bundleM29444f.putString("spreadType", queryParameter5);
            }
            String queryParameter6 = uri.getQueryParameter("invitationCode");
            if (AbstractC8194m.m30886g(queryParameter6)) {
                bundleM29444f.putString("invitationCode", queryParameter6);
            }
            Nav.m30740h(activity).m30755I(bundleM29444f).m30750D(uri.toString());
        }
    }

    public static class AECmdUploadPhoto extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdUploadPhoto url: " + str, new Object[0]);
            if (interfaceC17370c != null) {
                String url = interfaceC17370c.getUrl();
                if (!TextUtils.isEmpty(url)) {
                    HashMap map = new HashMap(1);
                    map.put("url", URLEncoder.encode(url));
                    TrackUtil.onCommitEvent("AE_WEB_HAWE_UPLOAD_PHOTO", map);
                }
            }
            if (activity != null) {
                HashMap mapM29441c = AbstractC7863e.m29441c(str);
                Intent intent = new Intent(activity, (Class<?>) PhotoPickerActivity.class);
                intent.putExtra("_tag", (String) mapM29441c.get("_tag"));
                intent.putExtra("isChooseOne", true);
                intent.putExtra("needCrop", AbstractC8185d.m30853b((String) mapM29441c.get("edit")));
                activity.startActivityForResult(intent, 2001);
            }
        }
    }

    public static class AECmdWinDismiss extends AEDispatcher {

        /* renamed from: com.aliexpress.module.navigation.AEExecutor$AECmdWinDismiss$a */
        /* loaded from: classes4.dex */
        public class C8006a extends Thread {
            public C8006a() {
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    new Instrumentation().sendKeyDownUpSync(4);
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdWinDismiss url: " + str, new Object[0]);
            if (activity == null || activity.isFinishing()) {
                return;
            }
            ComponentName componentName = activity.getComponentName();
            if (componentName == null || !componentName.getClassName().contains("MainActivity")) {
                activity.finish();
            } else {
                new C8006a().start();
            }
        }
    }

    public static class AECmdWinSize extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AECmdWinSize url: " + str, new Object[0]);
            HashMap map = new HashMap();
            map.put("width", AbstractC21585b.c.m69240d() + "");
            map.put("height", AbstractC21585b.c.m69237a() + "");
            if (interfaceC17370c != null) {
                try {
                    interfaceC17370c.loadUrl("javascript:__nativecb(2,{\"head\":{\"code\":200,\"message\":\"success\"},\"body\":" + AbstractC19397a.m62159c(map) + "})");
                } catch (Exception e11) {
                    AbstractC8190i.m30866d("Route.AEDispatcher", e11, new Object[0]);
                }
            }
        }
    }

    public static class AEGotoCategory extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            String str2;
            String str3;
            String str4;
            String str5;
            AbstractC8190i.m30867e("Route.AEDispatcher", "AEGotoCategory url: " + str, new Object[0]);
            if (activity != null) {
                Bundle bundle = new Bundle();
                HashMap mapM29441c = AbstractC7863e.m29441c(str);
                if (mapM29441c != null) {
                    if (mapM29441c.entrySet() != null) {
                        for (Map.Entry entry : mapM29441c.entrySet()) {
                            String str6 = (String) entry.getValue();
                            if (str6 != null) {
                                try {
                                    entry.setValue(URLDecoder.decode(str6, OConstant.UTF_8));
                                    bundle.putString((String) entry.getKey(), (String) entry.getValue());
                                } catch (Exception e11) {
                                    AbstractC8190i.m30865c("Route.AEDispatcher", e11.toString(), new Object[0]);
                                }
                            }
                        }
                    }
                    str2 = (String) mapM29441c.get("categoryName");
                    str3 = (String) mapM29441c.get("id");
                    str4 = (String) mapM29441c.get("subid");
                    str5 = (String) mapM29441c.get("categoryLevel");
                    if (mapM29441c.get("af_only") != null && ((String) mapM29441c.get("af_only")).equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
                        bundle.putBoolean("af_only", true);
                    }
                } else {
                    str2 = null;
                    str3 = null;
                    str4 = null;
                    str5 = null;
                }
                if (AbstractC8194m.m30883d(str3)) {
                    str4 = "0";
                    str5 = str4;
                }
                if (AbstractC8194m.m30883d(str4)) {
                    bundle.putString("id", "0");
                    bundle.putString("categoryLevel", "0");
                } else {
                    bundle.putString("id", str4);
                    bundle.putString("categoryLevel", str5);
                }
                bundle.putString("categoryName", str2);
                Nav.m30740h(activity).m30755I(AEDispatcher.m30099d(mapM29441c, bundle)).m30750D("https://m.aliexpress.com/app/category.html");
            }
        }
    }

    public static class AEGotoChannel extends AEDispatcher {

        /* renamed from: e */
        public static List f24715e = Arrays.asList("AppMainVenue", "AppMyVenue", "MustHaveVenue");

        /* renamed from: com.aliexpress.module.navigation.AEExecutor$AEGotoChannel$a */
        /* loaded from: classes4.dex */
        public class C8007a implements InterfaceC22816b {

            /* renamed from: a */
            public final /* synthetic */ HashMap f24716a;

            /* renamed from: b */
            public final /* synthetic */ Activity f24717b;

            public C8007a(HashMap map, Activity activity) {
                this.f24716a = map;
                this.f24717b = activity;
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginCancel() {
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginSuccess() throws UnsupportedEncodingException {
                AEGotoChannel.this.m30147o(this.f24716a, this.f24717b);
            }
        }

        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) throws UnsupportedEncodingException {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AEGotoChannel url: " + str, new Object[0]);
            if (activity != null) {
                HashMap mapM29441c = AbstractC7863e.m29441c(str);
                if (mapM29441c.get("_login") == null || (!AbstractC8185d.m30853b((String) mapM29441c.get("_login")) && (mapM29441c.get("_ssoLogin") == null || !AbstractC8185d.m30853b((String) mapM29441c.get("_ssoLogin"))))) {
                    m30147o(mapM29441c, activity);
                } else if (C7039f.f22165a.mo26839a()) {
                    m30147o(mapM29441c, activity);
                } else {
                    AbstractC22815a.m72456b(activity, new C8007a(mapM29441c, activity));
                }
            }
        }

        /* renamed from: o */
        public final void m30147o(HashMap map, Activity activity) throws UnsupportedEncodingException {
            String strDecode = (String) map.get("_title");
            String str = (String) map.get("sceneId");
            String str2 = (String) map.get("productIds");
            String str3 = (String) map.get("header_color");
            Bundle bundle = new Bundle();
            String strM69247a = AbstractC21589a.m69247a(str, (String) map.get("apiVersion"));
            if (strDecode != null) {
                try {
                    strDecode = URLDecoder.decode(strDecode, OConstant.UTF_8);
                } catch (Exception e11) {
                    AbstractC8190i.m30866d("", e11, new Object[0]);
                }
                bundle.putString("_title", strDecode);
                map.remove("_title");
            }
            if (str != null) {
                bundle.putString("INTENT_EXTRA_CHANNEL_ID", str);
                map.remove("sceneId");
                if (f24715e.contains(str)) {
                    map.remove("_needLogo");
                    map.put("_needLogo", "//ae01.alicdn.com/kf/HTB1mJsRhLNNTKJjSspe761SwpXay.png");
                }
            }
            if (str2 != null) {
                bundle.putString("productId", str2);
                map.remove("productIds");
            }
            if (str3 != null) {
                bundle.putString("header_color", str3);
                map.remove("header_color");
            }
            bundle.putSerializable("mapValue", map);
            Nav.m30740h(activity).m30755I(bundle).m30750D(strM69247a);
        }
    }

    public static class AEViewSearch extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) throws UnsupportedEncodingException {
            AbstractC8190i.m30867e("Route.AEDispatcher", "AEViewSearch url: " + str, new Object[0]);
            if (activity != null) {
                Bundle bundleM29444f = AbstractC7863e.m29444f(str);
                String string = "https://m.aliexpress.com/app/search.htm";
                try {
                    Uri.Builder builderBuildUpon = Uri.parse("https://m.aliexpress.com/app/search.htm").buildUpon();
                    if (AbstractC8194m.m30886g(bundleM29444f.getString("spm"))) {
                        builderBuildUpon.appendQueryParameter("spm", bundleM29444f.getString("spm"));
                        string = builderBuildUpon.toString();
                    }
                } catch (Exception e11) {
                    AbstractC8190i.m30865c("", "" + e11, new Object[0]);
                }
                Nav.m30740h(activity).m30755I(bundleM29444f).m30750D(string);
            }
        }
    }

    public static class AEViewSearchImage extends AEDispatcher {

        /* renamed from: com.aliexpress.module.navigation.AEExecutor$AEViewSearchImage$a */
        /* loaded from: classes4.dex */
        public class C8008a implements InterfaceC22816b {

            /* renamed from: a */
            public final /* synthetic */ Activity f24719a;

            /* renamed from: b */
            public final /* synthetic */ String f24720b;

            public C8008a(Activity activity, String str) {
                this.f24719a = activity;
                this.f24720b = str;
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginCancel() {
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginSuccess() {
                Intent intent = new Intent(this.f24719a, (Class<?>) QRCodeImageSearchActivity.class);
                intent.setData(Uri.parse(this.f24720b));
                intent.setPackage(AbstractC8160a.m30717b().getPackageName());
                this.f24719a.startActivity(intent);
            }
        }

        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            boolean z11 = false;
            AbstractC8190i.m30867e("Route.AEDispatcher", "AEViewSearchImage url: " + str, new Object[0]);
            Uri uri = Uri.parse(str);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            String string = "https://m.aliexpress.com/app/search/imageSearch.html";
            if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                Uri.Builder builderBuildUpon = Uri.parse("https://m.aliexpress.com/app/search/imageSearch.html").buildUpon();
                for (String str2 : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str2);
                    builderBuildUpon.appendQueryParameter(str2, queryParameter);
                    if (str2 != null && queryParameter != null && str2.equals("_login") && queryParameter.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
                        z11 = true;
                    }
                }
                string = builderBuildUpon.toString();
            }
            if (!z11) {
                Intent intent = new Intent(activity, (Class<?>) QRCodeImageSearchActivity.class);
                intent.setData(Uri.parse(string));
                intent.setPackage(AbstractC8160a.m30717b().getPackageName());
                activity.startActivity(intent);
                return;
            }
            if (!C7039f.f22165a.mo26839a()) {
                AbstractC22815a.m72456b(activity, new C8008a(activity, string));
                return;
            }
            Intent intent2 = new Intent(activity, (Class<?>) QRCodeImageSearchActivity.class);
            intent2.setData(Uri.parse(string));
            intent2.setPackage(AbstractC8160a.m30717b().getPackageName());
            activity.startActivity(intent2);
        }
    }

    public static class AEViewStoreProducts extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            HashMap mapM29441c;
            String str2;
            AbstractC8190i.m30867e("Route.AEDispatcher", "AEViewStoreProducts url: " + str, new Object[0]);
            if (activity == null || (mapM29441c = AbstractC7863e.m29441c(str)) == null || (str2 = (String) mapM29441c.get("companyId")) == null) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("VIEW_STORE_PRODUCT", true);
            bundle.putString("STORE_COMPANY_ID", str2);
            String str3 = (String) mapM29441c.get("spm");
            if (TextUtils.isEmpty(str3)) {
                str3 = (String) mapM29441c.get(AbstractC21913a.f65246f);
            }
            if (str3 != null) {
                bundle.putString("spm", str3);
            }
            Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.com/search.htm");
        }
    }

    public static class AboutAppDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Nav.m30740h(activity).m30750D("https://m.aliexpress.ru/app/aboutApp.html");
        }
    }

    public static class AccountSettingsDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Nav.m30740h(activity).m30750D("https://m.aliexpress.com/app/my_account_settings.html");
        }
    }

    public static class AlbumDetailExecutor extends NavExecutor {
        @Override // com.aliexpress.module.navigation.AEExecutor.NavExecutor
        /* renamed from: n */
        public String mo30148n() {
            return "https://m.aliexpress.com/app/search/albumDetail.html";
        }
    }

    public static class AppNavDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            if (activity == null || activity.isFinishing()) {
                return;
            }
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            String str2 = (String) mapM29441c.get("an");
            try {
                mapM29441c.remove("an");
                Bundle bundle = new Bundle();
                for (String str3 : mapM29441c.keySet()) {
                    if (str3.equalsIgnoreCase("url")) {
                        bundle.putString(str3, URLDecoder.decode((String) mapM29441c.get(str3), Constants.ENCODING));
                    } else {
                        bundle.putString(str3, (String) mapM29441c.get(str3));
                    }
                }
                C8035l.m30211b(activity, str2).m30214d(bundle).m30213c();
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
        }
    }

    public static class AppSuggestionDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Nav.m30740h(activity).m30750D("https://m.aliexpress.com/app/suggestion.html");
        }
    }

    public static class CaptchaVerifyFinish extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            EventCenter.m30729a().m30733e(EventBean.build(EventType.build("captcha_event", 51)));
        }
    }

    public static class CaptchaVerifySuccess extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            EventCenter.m30729a().m30733e(EventBean.build(EventType.build("captcha_event", 50)));
        }
    }

    public static class ChangeEmailDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Nav.m30740h(activity).m30750D("https://m.aliexpress.ru/app/changeEmail.htm");
        }
    }

    public static class ChangeEmailV2Dispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Nav.m30740h(activity).m30750D("https://m.aliexpress.ru/app/changeEmailV2.htm");
        }
    }

    public static class ChangePasswordDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Nav.m30740h(activity).m30750D("https://m.aliexpress.ru/app/changePassword.htm");
        }
    }

    public static class ChangePhoneDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Nav.m30740h(activity).m30750D("https://m.aliexpress.ru/app/changePhone.htm");
        }
    }

    public static class ChangePhoneV2Dispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Nav.m30740h(activity).m30750D("https://m.aliexpress.ru/app/changePhoneV2.htm");
        }
    }

    public static class FusionCallNativePhoneScreen extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            String str2 = (String) AbstractC7863e.m29441c(str).get("phone");
            if (str2 == null) {
                return;
            }
            Nav.m30740h(activity).m30750D("tel://" + str2);
        }
    }

    public static class InAppReviewDispatcher extends AEDispatcher {
        /* renamed from: n */
        public static /* synthetic */ void m30149n(InterfaceC11153a interfaceC11153a, Activity activity, Task task) {
            if (task.mo37733q()) {
                interfaceC11153a.mo40426b(activity, (ReviewInfo) task.mo37729m());
            }
        }

        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, final Activity activity, String str) {
            final InterfaceC11153a interfaceC11153aM40427a = AbstractC11154b.m40427a(activity);
            interfaceC11153aM40427a.mo40425a().mo37719c(new InterfaceC15260e() { // from class: com.aliexpress.module.navigation.g
                @Override // i10.InterfaceC15260e
                public final void onComplete(Task task) {
                    AEExecutor.InAppReviewDispatcher.m30149n(interfaceC11153aM40427a, activity, task);
                }
            });
        }
    }

    public static class LoginAEDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AbstractC22815a.m72456b(activity, null);
        }
    }

    public static class LoginDialogAEDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            HashMap map = new HashMap();
            map.put("action", "show_warning");
            AbstractC22815a.m72455a(activity, map, null);
        }
    }

    public static class LogoutDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Nav.m30740h(activity).m30750D("https://m.aliexpress.com/app/logout.html");
        }
    }

    public static class MessagesDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Nav.m30740h(activity).m30750D("https://m.aliexpress.com/app/messages.html");
        }
    }

    public static class NavExecutor extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            if (activity == null || activity.isFinishing()) {
                return;
            }
            Nav.m30740h(activity).m30755I(AEExecutor.m30126f(AbstractC7863e.m29441c(str))).m30750D(mo30148n());
        }

        /* renamed from: n */
        public abstract String mo30148n();
    }

    public static class NotificationSettingsDispatcher extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            Bundle bundle = new Bundle();
            HashMap mapM29441c = AbstractC7863e.m29441c(str);
            if (mapM29441c != null) {
                bundle.putString("notificationCode", (String) mapM29441c.get("notificationCode"));
            }
            Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.com/app/notification_setting.html");
        }
    }

    public static class QandADetailExecutor extends NavExecutor {
        @Override // com.aliexpress.module.navigation.AEExecutor.NavExecutor
        /* renamed from: n */
        public String mo30148n() {
            return "https://m.aliexpress.com/app/question/questionDetail.html";
        }
    }

    public static class SessionVerifyFinish extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            EventCenter.m30729a().m30733e(EventBean.build(EventType.build("verify_event", 52)));
        }
    }

    public static class SessionVerifyLogout extends AEDispatcher {
        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            EventCenter.m30729a().m30733e(EventBean.build(EventType.build("verify_event", 53)));
        }
    }

    public static class ShopcartUpdateDispatcher extends AEDispatcher {

        /* renamed from: com.aliexpress.module.navigation.AEExecutor$ShopcartUpdateDispatcher$a */
        /* loaded from: classes4.dex */
        public class C8009a implements InterfaceC19972b {

            /* renamed from: a */
            public final /* synthetic */ AerShopcartService f24722a;

            public C8009a(AerShopcartService aerShopcartService) {
                this.f24722a = aerShopcartService;
            }

            @Override // p473ou.InterfaceC19972b
            /* renamed from: Z */
            public void mo29843Z(BusinessResult businessResult) {
                this.f24722a.notifyShopcartChanged();
            }
        }

        @Override // com.aliexpress.module.navigation.AEDispatcher
        /* renamed from: l */
        public void mo30092l(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
            AerShopcartService aerShopcartService = (AerShopcartService) AbstractC20694c.getServiceInstance(AerShopcartService.class);
            if (aerShopcartService != null) {
                HashMap mapM29441c = AbstractC7863e.m29441c(str);
                if (mapM29441c.containsKey("needCountRequest") && ((String) mapM29441c.get("needCountRequest")).equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
                    aerShopcartService.updateShopcartCount(new C8009a(aerShopcartService));
                } else {
                    aerShopcartService.notifyShopcartChanged();
                }
            }
        }
    }

    /* renamed from: com.aliexpress.module.navigation.AEExecutor$a */
    /* loaded from: classes4.dex */
    public static class C8010a implements InterfaceC22816b {

        /* renamed from: a */
        public InterfaceC17370c f24724a;

        public C8010a(InterfaceC17370c interfaceC17370c) {
            this.f24724a = interfaceC17370c;
        }

        /* renamed from: c */
        public static String m30150c(String str, JsonHashMap jsonHashMap) {
            try {
                if (jsonHashMap == null) {
                    return "javascript:window['Hawe'].nativeTrigger(\"" + str + "\")";
                }
                return "javascript:window['Hawe'].nativeTrigger(\"" + str + "\"," + AbstractC19397a.m62159c(jsonHashMap) + ")";
            } catch (Exception e11) {
                AbstractC8190i.m30866d("Route.AEExecutor", e11, new Object[0]);
                return null;
            }
        }

        /* renamed from: a */
        public final void m30151a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x00c0  */
        /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m30152b() {
            /*
                Method dump skipped, instructions count: 219
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.navigation.AEExecutor.C8010a.m30152b():void");
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
            AbstractC8190i.m30867e("Route.AEExecutor", "WebViewLoginCallback onLoginCancel", new Object[0]);
            m30151a();
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            AbstractC8190i.m30867e("Route.AEExecutor", "WebViewLoginCallback onLoginSuccess", new Object[0]);
            m30152b();
        }
    }

    /* renamed from: d */
    public static void m30124d(InterfaceC17370c interfaceC17370c, Activity activity, String str) {
        AbstractC8190i.m30863a("Router.AEExecutor", str, new Object[0]);
        try {
            String strM30125e = m30125e(str);
            AEDispatcher aEDispatcher = (AEDispatcher) f24671a.get(strM30125e);
            if (aEDispatcher != null) {
                NavigationTracer.m21117r(activity, aEDispatcher.getClass().getSimpleName(), false);
                aEDispatcher.mo30092l(interfaceC17370c, activity, str);
                return;
            }
            if (str == null || strM30125e == null || !FeatureLoadingActivity.m16878L2(activity, strM30125e, str)) {
                try {
                    HashMap map = new HashMap();
                    if (TextUtils.isEmpty(str)) {
                        map.put("url", "emptyUrl");
                    } else {
                        map.put("url", str);
                    }
                    TrackUtil.onCommitEvent("DISPATCHER_URL_FAILED", map);
                } catch (Exception e11) {
                    AbstractC8190i.m30866d("", e11, new Object[0]);
                }
            }
        } catch (Exception e12) {
            AbstractC8190i.m30866d("Route.AEExecutor", e12, new Object[0]);
        }
    }

    /* renamed from: e */
    public static String m30125e(String str) {
        if (str != null && str.contains("://")) {
            try {
                return str.substring(str.indexOf("://") + 3, str.contains(WVUtils.URL_DATA_CHAR) ? str.indexOf(WVUtils.URL_DATA_CHAR) : str.length());
            } catch (Exception e11) {
                AbstractC8190i.m30866d("getPrefix error ,url : " + str, e11, new Object[0]);
            }
        }
        return null;
    }

    /* renamed from: f */
    public static Bundle m30126f(Map map) {
        Bundle bundle = new Bundle();
        if (map != null && !map.keySet().isEmpty()) {
            for (String str : map.keySet()) {
                bundle.putString(str, (String) map.get(str));
            }
        }
        return bundle;
    }

    /* renamed from: g */
    public static void m30127g(Map map) {
        f24672b.putAll(map);
    }

    /* renamed from: h */
    public static void m30128h(String str, AEDispatcher aEDispatcher) {
        f24671a.put(str, aEDispatcher);
    }

    /* renamed from: i */
    public static String m30129i(String str, String str2) {
        HashMap mapM29441c = AbstractC7863e.m29441c(str);
        return "javascript:window['Hawe'].nativecb(" + (mapM29441c != null ? (String) mapM29441c.get("_tag") : "") + "," + str2 + ")";
    }

    /* renamed from: j */
    public static String m30130j(String str, HashMap map) {
        HashMap mapM29441c = AbstractC7863e.m29441c(str);
        try {
            return "javascript:window['Hawe'].nativecb(" + (mapM29441c != null ? (String) mapM29441c.get("_tag") : "") + "," + AbstractC19397a.m62159c(map) + ")";
        } catch (Exception e11) {
            AbstractC8190i.m30866d("Route.AEExecutor", e11, new Object[0]);
            return null;
        }
    }

    /* renamed from: k */
    public static String m30131k(String str, Map map, boolean z11) {
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        String str2 = !z11 ? "error" : "success";
        map3.put("code", "200");
        map3.put("message", str2);
        if (map != null) {
            map4.putAll(map);
        }
        map2.put("head", map3);
        map2.put(AgooConstants.MESSAGE_BODY, map4);
        try {
            return m30130j(str, map2);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("Route.AEExecutor", e11, new Object[0]);
            return null;
        }
    }
}
