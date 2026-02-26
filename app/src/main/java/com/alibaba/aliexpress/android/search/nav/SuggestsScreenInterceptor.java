package com.alibaba.aliexpress.android.search.nav;

import android.net.Uri;
import com.alibaba.aliexpress.android.search.nav.SuggestsScreenInterceptor;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.utils.C5294f;
import com.google.gson.C12445k;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd0.InterfaceC19430a;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u0019\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R(\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020#0\"0\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b\u001b\u0010%R\u001a\u0010*\u001a\u00020'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b)\u0010%¨\u0006+"}, m57991d2 = {"Lcom/alibaba/aliexpress/android/search/nav/SuggestsScreenInterceptor;", "Lnd0/a;", "Lsg/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder;", "l", "(Landroid/net/Uri;Ljava/util/Map;)Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder;", "n", "(Landroid/net/Uri;Ljava/util/Map;)Ljava/util/Map;", "m", "(Landroid/net/Uri;Ljava/util/Map;)Ljava/lang/String;", "c", "Ljava/lang/String;", "tag", "", "d", "Ljava/util/List;", "ignoredParams", "Ljava/lang/Class;", "Landroid/app/Activity;", "e", "()Ljava/util/List;", "activitiesClassList", "Lrg/d;", "f", "a", "filters", "module-search_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nSuggestsScreenInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuggestsScreenInterceptor.kt\ncom/alibaba/aliexpress/android/search/nav/SuggestsScreenInterceptor\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,109:1\n29#2:110\n*S KotlinDebug\n*F\n+ 1 SuggestsScreenInterceptor.kt\ncom/alibaba/aliexpress/android/search/nav/SuggestsScreenInterceptor\n*L\n56#1:110\n*E\n"})
/* loaded from: classes.dex */
public final class SuggestsScreenInterceptor implements InterfaceC19430a, InterfaceC21534a {

    /* renamed from: c, reason: from kotlin metadata */
    public final String tag = "SuggestsScreenIntercept";

    /* renamed from: d, reason: from kotlin metadata */
    public final List ignoredParams = CollectionsKt.listOf((Object[]) new String[]{"AEUIPresentAnimaitonDisableUserInfoKey", "back_reload_hint", "__alias", "from"});

    /* renamed from: e, reason: from kotlin metadata */
    public final List activitiesClassList = CollectionsKt.listOf(SearchActivity.class);

    /* renamed from: f, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: z6.b
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return SuggestsScreenInterceptor.m16847h((InterfaceC20813e) obj);
        }
    });

    /* renamed from: h */
    public static final Unit m16847h(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: z6.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SuggestsScreenInterceptor.m16848i((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: z6.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SuggestsScreenInterceptor.m16849j((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: z6.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SuggestsScreenInterceptor.m16850k((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: i */
    public static final Unit m16848i(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("https");
        filter.mo66656a("m\\.aliexpress\\.com");
        filter.mo66657b("/app/search\\.htm");
        return Unit.INSTANCE;
    }

    /* renamed from: j */
    public static final Unit m16849j(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aecmd", "aliexpress");
        filter.mo66656a("search");
        filter.mo66657b("mainSearch");
        return Unit.INSTANCE;
    }

    /* renamed from: k */
    public static final Unit m16850k(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aecmd", "aliexpress");
        filter.mo66656a("search");
        filter.mo66657b("");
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
        return chain.mo69127a(Uri.parse(m16854l(uri, params).m20723c(MixerArgs.Builder.ScreenType.SCREEN_ADD)), params, presenter, screenCloseCallbackList);
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c, reason: from getter */
    public List getActivitiesClassList() {
        return this.activitiesClassList;
    }

    /* renamed from: l */
    public final MixerArgs.Builder m16854l(Uri uri, Map params) {
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/" + C5294f.m21561n().m21517b());
        builder.m20733n(m16856n(uri, params));
        builder.m20734o(m16855m(uri, params));
        return builder;
    }

    /* renamed from: m */
    public final String m16855m(Uri uri, Map params) {
        C12445k c12445k = new C12445k();
        Iterator<String> it = uri.getQueryParameterNames().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (!this.ignoredParams.contains(next)) {
                String queryParameter = uri.getQueryParameter(next);
                c12445k.m44847s(next, queryParameter != null ? queryParameter : "");
            }
        }
        for (String str : params.keySet()) {
            if (!this.ignoredParams.contains(str)) {
                Object obj = params.get(str);
                String str2 = obj instanceof String ? (String) obj : null;
                if (str2 == null) {
                    str2 = "";
                }
                c12445k.m44847s(str, str2);
            }
        }
        String string = c12445k.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: n */
    public final Map m16856n(Uri uri, Map params) {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        Iterator<String> it = uri.getQueryParameterNames().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (!this.ignoredParams.contains(next)) {
                Intrinsics.checkNotNull(next);
                String queryParameter = uri.getQueryParameter(next);
                mapCreateMapBuilder.put(next, queryParameter != null ? queryParameter : "");
            }
        }
        for (String str : params.keySet()) {
            if (!this.ignoredParams.contains(str)) {
                Object obj = params.get(str);
                String str2 = obj instanceof String ? (String) obj : null;
                if (str2 == null) {
                    str2 = "";
                }
                mapCreateMapBuilder.put(str, str2);
            }
        }
        mapCreateMapBuilder.put("analyticsPageName", "Search");
        return MapsKt.build(mapCreateMapBuilder);
    }
}
