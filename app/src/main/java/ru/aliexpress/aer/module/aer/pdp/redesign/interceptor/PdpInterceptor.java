package ru.aliexpress.aer.module.aer.pdp.redesign.interceptor;

import android.net.Uri;
import com.adjust.sdk.Constants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.net.URLDecoder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd0.InterfaceC19430a;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import ru.aliexpress.aer.module.aer.pdp.redesign.analytics.CategoryViewAnalytics;
import ru.aliexpress.aer.module.aer.pdp.redesign.interceptor.PdpInterceptor;
import ru.aliexpress.aer.module.aer.pdp.redesign.legacy.ProductDetailActivity;
import ru.aliexpress.aer.module.aer.pdp.redesign.pdpExperimental.mainView.PdpActivityV3;
import ru.aliexpress.mixer.data.MixerRequestMeta;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;
import zc0.AbstractC23391a;

@Metadata(m57990d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJE\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001d\u001a\u00020\u00152\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010$\u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\"\u0010(\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020'0&0%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010#¨\u0006*"}, m57991d2 = {"Lru/aliexpress/aer/module/aer/pdp/redesign/interceptor/PdpInterceptor;", "Lsg/a;", "Lnd0/a;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "", "", "paramsMap", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder;", "i", "(Landroid/net/Uri;Ljava/util/Map;)Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder;", "Lsg/c;", "chain", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "j", "(Ljava/util/Map;)Ljava/util/Map;", "f", "(Landroid/net/Uri;Ljava/util/Map;)Ljava/util/Map;", "map", "k", "(Ljava/util/Map;)Z", "Lrg/d;", "c", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "activitiesClassList", "d", "module-aer-pdp-redesign_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nPdpInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PdpInterceptor.kt\nru/aliexpress/aer/module/aer/pdp/redesign/interceptor/PdpInterceptor\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n29#2:125\n506#3,7:126\n465#3:133\n415#3:134\n1252#4,4:135\n1869#4,2:140\n1#5:139\n*S KotlinDebug\n*F\n+ 1 PdpInterceptor.kt\nru/aliexpress/aer/module/aer/pdp/redesign/interceptor/PdpInterceptor\n*L\n43#1:125\n62#1:126,7\n63#1:133\n63#1:134\n63#1:135,4\n84#1:140,2\n*E\n"})
/* loaded from: classes3.dex */
public final class PdpInterceptor implements InterfaceC21534a, InterfaceC19430a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: yc0.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PdpInterceptor.m66776g((InterfaceC20813e) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final Unit m66776g(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: yc0.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PdpInterceptor.m66777h((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static final Unit m66777h(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66657b("(?:\\w+)?(?:/\\w+)?/item(?:/\\w+)?/([\\w-]+)(?:\\(.html?\\)|\\.html?)?");
        return Unit.INSTANCE;
    }

    /* renamed from: i */
    private final MixerArgs.Builder m66778i(Uri uri, Map paramsMap) {
        MixerArgs.Builder builder = new MixerArgs.Builder("mobile-layout/pdp-v3");
        builder.m20732m(uri.toString());
        builder.m20731l(MixerRequestMeta.Method.POST);
        builder.m20728i(m66779f(uri, paramsMap));
        builder.m20727h(new MixerArgs.Builder.C4989a("Detail", true));
        builder.m20733n(m66780j(paramsMap));
        return builder;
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
        return chain.mo69127a(Uri.parse(m66778i(uri, params).m20723c(MixerArgs.Builder.ScreenType.SCREEN_ADD)), params, presenter, screenCloseCallbackList);
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c */
    public List getActivitiesClassList() {
        return CollectionsKt.listOf((Object[]) new Class[]{ProductDetailActivity.class, PdpActivityV3.class});
    }

    /* renamed from: f */
    public final Map m66779f(Uri uri, Map params) {
        Map mutableMap = MapsKt.toMutableMap(params);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            try {
                Result.Companion companion = Result.INSTANCE;
                mutableMap.put(str, uri.getQueryParameter(str));
                Result.m74317constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
        }
        AbstractC23391a.a aVar = AbstractC23391a.f69690a;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        mutableMap.put("productId", aVar.m74032a(string));
        mutableMap.remove("preloaded");
        if (m66781k(mutableMap)) {
            mutableMap.remove("channel");
        }
        String queryParameter = uri.getQueryParameter("sku_id");
        if (queryParameter == null) {
            queryParameter = uri.getQueryParameter("skuId");
        }
        if (AbstractC8194m.m30886g(queryParameter)) {
            mutableMap.put("skuId", queryParameter);
        }
        String strM66770c = CategoryViewAnalytics.m66770c();
        if (!AbstractC8194m.m30886g(strM66770c)) {
            strM66770c = null;
        }
        if (strM66770c != null) {
            mutableMap.put("categoryJson", strM66770c);
        }
        return mutableMap;
    }

    /* renamed from: j */
    public final Map m66780j(Map params) {
        Object objM74317constructorimpl;
        Object objM74317constructorimpl2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : params.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Object value = entry2.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Any");
            linkedHashMap2.put(key, value);
        }
        Map mutableMap = MapsKt.toMutableMap(linkedHashMap2);
        Object objRemove = mutableMap.remove("preloaded");
        if (objRemove != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(URLDecoder.decode(objRemove.toString(), Constants.ENCODING));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            String string = objRemove.toString();
            if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
                objM74317constructorimpl = string;
            }
            try {
                objM74317constructorimpl2 = Result.m74317constructorimpl(JSON.parseObject((String) objM74317constructorimpl));
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                objM74317constructorimpl2 = Result.m74317constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m74323isFailureimpl(objM74317constructorimpl2)) {
                objM74317constructorimpl2 = null;
            }
            JSONObject jSONObject = (JSONObject) objM74317constructorimpl2;
            if (jSONObject != null) {
                mutableMap.putAll(jSONObject);
            }
        }
        if (m66781k(mutableMap)) {
            mutableMap.remove("channel");
        }
        return mutableMap;
    }

    /* renamed from: k */
    public final boolean m66781k(Map map) {
        return !Intrinsics.areEqual(map.get("isFromApp"), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES) && Intrinsics.areEqual(map.get("channel"), "choice");
    }
}
