package com.aliexpress.aer.search;

import android.content.Context;
import android.net.Uri;
import com.alibaba.aliexpress.gundam.ocean.mtop.C4067b;
import com.alibaba.fastjson.JSON;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.utils.C5294f;
import com.aliexpress.aer.search.SearchResultInterceptor;
import com.aliexpress.service.app.AbstractC8160a;
import com.taobao.orange.OConstant;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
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
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;
import tn.C21905a;
import tn.C21909e;

@Metadata(m57990d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u00190\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u001a\u0010\"\u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001d¨\u0006#"}, m57991d2 = {"Lcom/aliexpress/aer/search/SearchResultInterceptor;", "Lnd0/a;", "Lsg/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "requestParams", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder;", "x", "(Ljava/util/Map;)Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder;", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "c", "Ljava/util/List;", "()Ljava/util/List;", "activitiesClassList", "Lrg/d;", "d", "a", "filters", "module-aer-search_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nSearchResultInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchResultInterceptor.kt\ncom/aliexpress/aer/search/SearchResultInterceptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,155:1\n1869#2,2:156\n29#3:158\n*S KotlinDebug\n*F\n+ 1 SearchResultInterceptor.kt\ncom/aliexpress/aer/search/SearchResultInterceptor\n*L\n89#1:156,2\n127#1:158\n*E\n"})
/* loaded from: classes.dex */
public final class SearchResultInterceptor implements InterfaceC19430a, InterfaceC21534a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List activitiesClassList = CollectionsKt.listOf(SearchResultActivity.class);

    /* renamed from: d, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: gn.c
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return SearchResultInterceptor.m28106n((InterfaceC20813e) obj);
        }
    });

    /* renamed from: n */
    public static final Unit m28106n(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: gn.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchResultInterceptor.m28107o((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: gn.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchResultInterceptor.m28108p((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: gn.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchResultInterceptor.m28109q((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: gn.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchResultInterceptor.m28110r((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: gn.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchResultInterceptor.m28111s((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: gn.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchResultInterceptor.m28112t((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: gn.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchResultInterceptor.m28113u((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: gn.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchResultInterceptor.m28114v((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: gn.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchResultInterceptor.m28115w((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: o */
    public static final Unit m28107o(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c(OConstant.HTTP, "https");
        filter.mo66656a(".*\\.aliexpress\\.com", ".*?\\.aliexpress\\.ru");
        filter.mo66657b("/app/aer-search\\.htm");
        return Unit.INSTANCE;
    }

    /* renamed from: p */
    public static final Unit m28108p(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c(OConstant.HTTP, "https");
        filter.mo66656a("m\\.aliexpress\\.com");
        filter.mo66657b("/search\\.htm");
        return Unit.INSTANCE;
    }

    /* renamed from: q */
    public static final Unit m28109q(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c(OConstant.HTTP, "https");
        filter.mo66656a(".*\\.aliexpress\\.com");
        filter.mo66657b("/wholesale-");
        return Unit.INSTANCE;
    }

    /* renamed from: r */
    public static final Unit m28110r(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c(OConstant.HTTP, "https");
        filter.mo66656a("www\\.aliexpress\\.com", ".*\\.aliexpress\\.com");
        filter.mo66657b("/w/wholesale-.*\\.html");
        return Unit.INSTANCE;
    }

    /* renamed from: s */
    public static final Unit m28111s(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c(OConstant.HTTP, "https");
        filter.mo66656a(".*\\.aliexpress\\.ru", "aliexpress\\.ru");
        filter.mo66657b("/wholesale");
        return Unit.INSTANCE;
    }

    /* renamed from: t */
    public static final Unit m28112t(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c(OConstant.HTTP, "https");
        filter.mo66656a(".*\\.aliexpress\\.ru", "aliexpress\\.ru");
        filter.mo66657b("/popular/.+");
        return Unit.INSTANCE;
    }

    /* renamed from: u */
    public static final Unit m28113u(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c(OConstant.HTTP, "https");
        filter.mo66656a(".*\\.aliexpress\\.ru", "aliexpress\\.ru");
        filter.mo66657b("/category/[0-9]+.*");
        return Unit.INSTANCE;
    }

    /* renamed from: v */
    public static final Unit m28114v(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aecmd", "aliexpress");
        filter.mo66656a("list");
        return Unit.INSTANCE;
    }

    /* renamed from: w */
    public static final Unit m28115w(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aecmd", "aliexpress");
        filter.mo66656a("search");
        filter.mo66657b("list");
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
        Map mapM69968e;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(screenCloseCallbackList, "screenCloseCallbackList");
        Map mutableMap = MapsKt.toMutableMap(params);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            if (!mutableMap.containsKey(str)) {
                Intrinsics.checkNotNull(str);
                mutableMap.put(str, uri.getQueryParameter(str));
            }
        }
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        C21909e c21909e = new C21909e(contextM30717b);
        String path = uri.getPath();
        if (path == null || !StringsKt.startsWith$default(path, "/popular", false, 2, (Object) null)) {
            String path2 = uri.getPath();
            if (path2 == null || !StringsKt.startsWith$default(path2, "/category", false, 2, (Object) null)) {
                mapM69968e = c21909e.m69968e(mutableMap);
            } else {
                String str2 = uri.getPathSegments().get(1);
                if (str2 == null) {
                    throw new IllegalArgumentException("Category id is missing. Category list screen is handled by CategoriesCoordinator");
                }
                String str3 = str2;
                mapM69968e = MapsKt.toMutableMap(c21909e.m69968e(mutableMap));
                mapM69968e.put("cid", str3);
                mapM69968e.put("categoryId", str3);
                mapM69968e.put("osf", "nav_category");
                mapM69968e.put("source", "nav_category");
                String strM69957a = C21905a.f65231a.m69957a(uri);
                if (strM69957a != null) {
                    mapM69968e.put("query", strM69957a);
                }
            }
        } else {
            String strM69958b = C21905a.f65231a.m69958b(uri);
            if (strM69958b == null) {
                return false;
            }
            mapM69968e = MapsKt.toMutableMap(c21909e.m69968e(mutableMap));
            mapM69968e.put("query", strM69958b);
        }
        return chain.mo69127a(Uri.parse(m28116x(mapM69968e).m20723c(MixerArgs.Builder.ScreenType.SCREEN_ADD)), params, presenter, screenCloseCallbackList);
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c, reason: from getter */
    public List getActivitiesClassList() {
        return this.activitiesClassList;
    }

    /* renamed from: x */
    public final MixerArgs.Builder m28116x(Map requestParams) {
        String strM17099b = C4067b.m17097c().m17099b("mtop", "aer.acs.aliexpress.ru");
        String jSONString = JSON.toJSONString(requestParams);
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/" + C5294f.m21559l().m21517b());
        builder.m20734o(jSONString);
        builder.m20729j(MapsKt.mapOf(TuplesKt.m57998to("x-reqbiz-ext", strM17099b)));
        Map mutableMap = MapsKt.toMutableMap(requestParams);
        Intrinsics.checkNotNull(strM17099b);
        mutableMap.put("reqBizExt", strM17099b);
        builder.m20733n(mutableMap);
        builder.m20727h(new MixerArgs.Builder.C4989a("ProductList", true));
        return builder;
    }
}
