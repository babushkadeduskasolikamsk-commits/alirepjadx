package ru.aliexpress.aer.module.aer.promotions;

import android.net.Uri;
import com.alibaba.aliexpress.masonry.track.AbstractC4088g;
import com.alibaba.fastjson.JSON;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.taobao.orange.OConstant;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
import ru.aliexpress.aer.module.aer.promotions.PromotionInterceptor;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JE\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0013JE\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0013R \u0010\u001e\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020!0 0\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001c¨\u0006$"}, m57991d2 = {"Lru/aliexpress/aer/module/aer/promotions/PromotionInterceptor;", "Lsg/a;", "Lnd0/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "j", "(Landroid/net/Uri;)Z", "i", "h", "Lrg/d;", "c", "Ljava/util/List;", "a", "()Ljava/util/List;", "getFilters-9_BxmbA$annotations", "filters", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "activitiesClassList", "d", "module-aer-promotions_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nPromotionInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PromotionInterceptor.kt\nru/aliexpress/aer/module/aer/promotions/PromotionInterceptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,106:1\n1869#2,2:107\n29#3:109\n*S KotlinDebug\n*F\n+ 1 PromotionInterceptor.kt\nru/aliexpress/aer/module/aer/promotions/PromotionInterceptor\n*L\n70#1:107,2\n83#1:109\n*E\n"})
/* loaded from: classes3.dex */
public final class PromotionInterceptor implements InterfaceC21534a, InterfaceC19430a {

    /* renamed from: e */
    public static final String[] f61854e = {OConstant.HTTP, "https"};

    /* renamed from: f */
    public static final String[] f61855f = {"aliexpress.ru", "mixer-dev.aliexpress.ru", "wapi.aliexpress.ru"};

    /* renamed from: g */
    public static final String[] f61856g = {"/promotions/sl.*", "/promotions/pcp.*", "/promotions/mcp.*"};

    /* renamed from: c, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: ed0.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PromotionInterceptor.m66813f((InterfaceC20813e) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final Unit m66813f(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: ed0.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PromotionInterceptor.m66814g((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final Unit m66814g(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        String[] strArr = f61854e;
        filter.mo66658c((String[]) Arrays.copyOf(strArr, strArr.length));
        String[] strArr2 = f61855f;
        filter.mo66656a((String[]) Arrays.copyOf(strArr2, strArr2.length));
        String[] strArr3 = f61856g;
        filter.mo66657b((String[]) Arrays.copyOf(strArr3, strArr3.length));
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
        return m66817j(uri) ? m66816i(chain, uri, params, presenter, screenCloseCallbackList) : m66815h(chain, uri, params, presenter, screenCloseCallbackList);
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c */
    public List getActivitiesClassList() {
        return CollectionsKt.listOf(PromotionActivity.class);
    }

    /* renamed from: h */
    public final boolean m66815h(InterfaceC21536c chain, Uri uri, Map params, InterfaceC5141d presenter, InterfaceC21536c.a screenCloseCallbackList) {
        MixerArgs.Builder.ScreenType screenType = Intrinsics.areEqual(uri.getQueryParameter("fusionOpenFlowBottomSheet"), "y") ? MixerArgs.Builder.ScreenType.BOTTOM_SHEET : MixerArgs.Builder.ScreenType.FULLSCREEN;
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            Intrinsics.checkNotNull(str);
            String strM17176b = AbstractC4088g.m17176b(uri, str);
            if (strM17176b != null) {
                mapCreateMapBuilder.put(str, strM17176b);
            }
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        mapCreateMapBuilder.put("shareURL", string);
        Map mapBuild = MapsKt.build(mapCreateMapBuilder);
        MixerArgs.Builder builder = new MixerArgs.Builder("mobile-layout" + uri.getPath());
        builder.m20734o(JSON.toJSONString(mapBuild));
        builder.m20733n(mapBuild);
        return chain.mo69127a(Uri.parse(builder.m20723c(screenType)), params, presenter, screenCloseCallbackList);
    }

    /* renamed from: i */
    public final boolean m66816i(InterfaceC21536c chain, Uri uri, Map params, InterfaceC5141d presenter, InterfaceC21536c.a screenCloseCallbackList) {
        return chain.mo69127a(uri, params, presenter, screenCloseCallbackList);
    }

    /* renamed from: j */
    public final boolean m66817j(Uri uri) {
        return Intrinsics.areEqual(uri.getQueryParameter("fusion"), "n");
    }
}
