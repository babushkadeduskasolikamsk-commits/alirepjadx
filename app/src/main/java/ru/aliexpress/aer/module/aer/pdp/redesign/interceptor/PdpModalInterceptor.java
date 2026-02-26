package ru.aliexpress.aer.module.aer.pdp.redesign.interceptor;

import android.net.Uri;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import com.aliexpress.aer.core.utils.C5294f;
import com.aliexpress.common.util.AbstractC7863e;
import com.aliexpress.module.share.service.ShareConstants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import dk.C14059a;
import gd0.AbstractC14817c;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import nd0.InterfaceC19430a;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import ru.aliexpress.aer.module.aer.pdp.redesign.analytics.CategoryViewAnalytics;
import ru.aliexpress.aer.module.aer.pdp.redesign.interceptor.PdpModalInterceptor;
import ru.aliexpress.aer.module.aer.pdp.redesign.modalCore.ModalActivity;
import ru.aliexpress.aer.module.aer.pdp.redesign.pojo.SocialShareParams;
import ru.aliexpress.mixer.data.MixerRequestMeta;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u00020\n2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\"\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\"\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020%0$0#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010!¨\u0006("}, m57991d2 = {"Lru/aliexpress/aer/module/aer/pdp/redesign/interceptor/PdpModalInterceptor;", "Lsg/a;", "Lnd0/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "k", "(Landroid/net/Uri;Lcom/aliexpress/aer/core/navigation/presenter/d;)Ljava/util/Map;", "l", "(Ljava/util/Map;)Ljava/util/Map;", "n", "(Ljava/util/Map;)Ljava/lang/String;", "m", "j", "(Landroid/net/Uri;)Ljava/lang/String;", "Lrg/d;", "c", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "activitiesClassList", "d", "module-aer-pdp-redesign_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nPdpModalInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PdpModalInterceptor.kt\nru/aliexpress/aer/module/aer/pdp/redesign/interceptor/PdpModalInterceptor\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,160:1\n506#2,7:161\n29#3:168\n1#4:169\n*S KotlinDebug\n*F\n+ 1 PdpModalInterceptor.kt\nru/aliexpress/aer/module/aer/pdp/redesign/interceptor/PdpModalInterceptor\n*L\n58#1:161,7\n69#1:168\n*E\n"})
/* loaded from: classes3.dex */
public final class PdpModalInterceptor implements InterfaceC21534a, InterfaceC19430a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: yc0.c
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PdpModalInterceptor.m66785g((InterfaceC20813e) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final Unit m66785g(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: yc0.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PdpModalInterceptor.m66786h((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: yc0.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PdpModalInterceptor.m66787i((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static final Unit m66786h(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("https");
        filter.mo66656a("m.aliexpress.ru", "m.aliexpress.com");
        filter.mo66657b("app/product_experimental_sku.html", "product_pick.html");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static final Unit m66787i(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aliexpress", "aecmd");
        filter.mo66656a("productdetail");
        filter.mo66657b("product/pick");
        return Unit.INSTANCE;
    }

    @Override // sg.InterfaceC21534a
    /* renamed from: a, reason: from getter */
    public List getFilters() {
        return this.filters;
    }

    @Override // sg.InterfaceC21534a
    /* renamed from: b */
    public boolean mo16852b(InterfaceC21536c chain, Uri uri, Map params, InterfaceC5141d presenter, InterfaceC21536c.a screenCloseCallbackList) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(screenCloseCallbackList, "screenCloseCallbackList");
        String str = "/mobile-layout/" + m66788j(uri);
        HashMap mapM29441c = AbstractC7863e.m29441c(uri.toString());
        Intrinsics.checkNotNull(mapM29441c);
        Map mapM66790l = m66790l(MapsKt.plus(mapM29441c, params));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapM66790l.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map mapPlus = MapsKt.plus(params, linkedHashMap);
        MixerArgs.Builder builder = new MixerArgs.Builder(str);
        builder.m20732m(uri.toString());
        builder.m20729j(MapsKt.mapOf(TuplesKt.m57998to("x-aer-page-v2", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)));
        builder.m20728i(mapPlus);
        builder.m20731l(MixerRequestMeta.Method.POST);
        builder.m20733n(m66789k(uri, presenter));
        return chain.mo69127a(Uri.parse(builder.m20723c(MixerArgs.Builder.ScreenType.BOTTOM_SHEET) + "&has-toolbar=false&bottom-sheet-height=1.0"), params, presenter, screenCloseCallbackList);
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c */
    public List getActivitiesClassList() {
        return CollectionsKt.listOf(ModalActivity.class);
    }

    /* renamed from: j */
    public final String m66788j(Uri uri) {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String encodedPath = uri.getEncodedPath();
            objM74317constructorimpl = Result.m74317constructorimpl(Boolean.valueOf(encodedPath != null ? StringsKt.endsWith$default(encodedPath, "sku.html", false, 2, (Object) null) : false));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74320exceptionOrNullimpl(objM74317constructorimpl) != null) {
            objM74317constructorimpl = Boolean.FALSE;
        }
        return ((Boolean) objM74317constructorimpl).booleanValue() ? C5294f.m21556i().m21517b() : C5294f.m21555h().m21517b();
    }

    /* renamed from: k */
    public final Map m66789k(Uri uri, InterfaceC5141d presenter) {
        HashMap mapM29442d = AbstractC7863e.m29442d(uri.toString());
        Intrinsics.checkNotNullExpressionValue(mapM29442d, "getParamsAfterUnescape(...)");
        String string = (String) MapsKt.toMutableMap(mapM29442d).get(ShareConstants.SHARE_TITLE);
        if (string == null || StringsKt.isBlank(string)) {
            string = PresenterExtensionsKt.m20985k(presenter).getString(AbstractC14817c.f43800a);
        }
        Intrinsics.checkNotNull(string);
        return MapsKt.mapOf(TuplesKt.m57998to("navigationTitle", string), TuplesKt.m57998to("analyticsNeedTrackPage", "false"));
    }

    /* renamed from: l */
    public final Map m66790l(Map params) {
        String strM66791m = m66791m(params);
        String strValueOf = (String) params.get("sku_id");
        if (strValueOf == null) {
            strValueOf = String.valueOf((Long) params.get("skuId"));
        }
        return MapsKt.mapOf(TuplesKt.m57998to("productId", strM66791m), TuplesKt.m57998to("originalUrl", C14059a.m49704b().m49710g("outside_original_url", "")), TuplesKt.m57998to("promotionId", (String) params.get("promotionId")), TuplesKt.m57998to("channel", (String) params.get("channel")), TuplesKt.m57998to("socialShareParamJson", m66792n(params)), TuplesKt.m57998to("compareFields", (String) params.get("compareFields")), TuplesKt.m57998to("preselectLogisticsCompany", (String) params.get("preselectLogisticsCompany")), TuplesKt.m57998to("preselectLogisticsGroup", (String) params.get("preselectLogisticsGroup")), TuplesKt.m57998to("sourceType", (String) params.get("sourceType")), TuplesKt.m57998to("sourceId", String.valueOf((Long) params.get("sourceId"))), TuplesKt.m57998to("skuId", strValueOf), TuplesKt.m57998to("allSkuIds", (String) params.get("allSkuIds")), TuplesKt.m57998to("categoryJson", CategoryViewAnalytics.m66770c()), TuplesKt.m57998to("contentType", (String) params.get("contentType")));
    }

    /* renamed from: m */
    public final String m66791m(Map params) {
        String str = (String) params.get("compositeKey");
        if (str != null && str.length() > 0) {
            return str;
        }
        Object obj = params.get("productId");
        return obj != null ? obj.toString() : "";
    }

    /* renamed from: n */
    public final String m66792n(Map params) {
        String str = (String) params.get("invitationCode");
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            return JSON.toJSONString(new SocialShareParams("ProductDetail", "socialShare", str));
        } catch (JSONException e11) {
            Log.e("SocialShareParams", "Jsonify failed, spreadCode = " + str, e11);
            return null;
        }
    }
}
