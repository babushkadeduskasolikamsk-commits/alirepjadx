package com.aliexpress.android.aerOrders;

import android.net.Uri;
import android.util.Log;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.taobao.orange.OConstant;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import md0.C19103a;
import nd0.InterfaceC19430a;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import s30.C21415i;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013JE\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR(\u0010#\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001f0\u001e0\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u001a\u0010'\u001a\u00020$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\"¨\u0006)"}, m57991d2 = {"Lcom/aliexpress/android/aerOrders/RedirectOrderDetailsInterceptor;", "Lsg/a;", "Lnd0/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "g", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "b", "i", "(Landroid/net/Uri;)Ljava/lang/String;", "orderId", "mixerId", "f", "(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;", "h", "(Landroid/net/Uri;Ljava/util/Map;)Ljava/lang/String;", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "c", "Ljava/util/List;", "()Ljava/util/List;", "activitiesClassList", "Lrg/d;", "d", "a", "filters", "OrderIdNotFoundException", "module-aer-orders_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nRedirectOrderDetailsInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedirectOrderDetailsInterceptor.kt\ncom/aliexpress/android/aerOrders/RedirectOrderDetailsInterceptor\n+ 2 LoginUtils.kt\nru/aliexpress/buyer/aer/navigation/LoginUtilsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,114:1\n6#2,5:115\n24#2,4:120\n29#3:124\n*S KotlinDebug\n*F\n+ 1 RedirectOrderDetailsInterceptor.kt\ncom/aliexpress/android/aerOrders/RedirectOrderDetailsInterceptor\n*L\n38#1:115,5\n38#1:120,4\n95#1:124\n*E\n"})
/* loaded from: classes.dex */
public final class RedirectOrderDetailsInterceptor implements InterfaceC21534a, InterfaceC19430a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List activitiesClassList = CollectionsKt.listOf(RedirectOrderDetailActivity.class);

    /* renamed from: d, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: com.aliexpress.android.aerOrders.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RedirectOrderDetailsInterceptor.m28978j((InterfaceC20813e) obj);
        }
    });

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/android/aerOrders/RedirectOrderDetailsInterceptor$OrderIdNotFoundException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "<init>", "()V", "module-aer-orders_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class OrderIdNotFoundException extends IllegalStateException {
    }

    /* renamed from: g */
    private final boolean m28977g(InterfaceC21536c chain, Uri uri, Map params, InterfaceC5141d presenter, InterfaceC21536c.a screenCloseCallbackList) {
        String strM28982i = m28982i(uri);
        if (strM28982i != null && !StringsKt.isBlank(strM28982i)) {
            return chain.mo69127a(m28980f(strM28982i, m28981h(uri, params)), params, presenter, screenCloseCallbackList);
        }
        C21415i.m68740b().m68743e(new OrderIdNotFoundException());
        Log.e("OrderDetailInterceptor", "Redirect failed. OrderId not found");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static final Unit m28978j(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: com.aliexpress.android.aerOrders.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RedirectOrderDetailsInterceptor.m28979k((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public static final Unit m28979k(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("https", OConstant.HTTP);
        filter.mo66656a("trade.aliexpress.com", "trade.aliexpress.ru");
        filter.mo66657b("/order_detail.htm.*");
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
        Object obj = params.get("loginData");
        C19103a c19103a = obj instanceof C19103a ? (C19103a) obj : null;
        if (c19103a == null) {
            return m28977g(chain, uri, params, presenter, screenCloseCallbackList);
        }
        c19103a.m61436b(true);
        return false;
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c, reason: from getter */
    public List getActivitiesClassList() {
        return this.activitiesClassList;
    }

    /* renamed from: f */
    public final Uri m28980f(String orderId, String mixerId) {
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/order-details-redesign23");
        builder.m20734o("{\"orderId\":\"" + orderId + "\"}");
        builder.m20730k(CollectionsKt.listOf((Object[]) new MixerArgs.Builder.MixerInterceptor[]{MixerArgs.Builder.MixerInterceptor.MTOP, MixerArgs.Builder.MixerInterceptor.MIXER}));
        Pair pairM57998to = TuplesKt.m57998to("mixerId", mixerId);
        Boolean bool = Boolean.TRUE;
        builder.m20733n(MapsKt.mapOf(pairM57998to, TuplesKt.m57998to("isNeedDisplayTabbar", bool), TuplesKt.m57998to("reloadOnAppear", bool)));
        builder.m20727h(new MixerArgs.Builder.C4989a("OrderDetail", true));
        return Uri.parse(builder.m20723c(MixerArgs.Builder.ScreenType.FULLSCREEN));
    }

    /* renamed from: h */
    public final String m28981h(Uri uri, Map params) {
        Object obj = params.get("mixerId");
        String string = obj != null ? obj.toString() : null;
        if (string != null && !StringsKt.isBlank(string)) {
            return string;
        }
        String queryParameter = uri.getQueryParameter("mixerId");
        return (queryParameter == null || StringsKt.isBlank(queryParameter)) ? "mixerIdValue" : queryParameter;
    }

    /* renamed from: i */
    public final String m28982i(Uri uri) {
        MatchResult matchResultFind$default;
        List<String> groupValues;
        String queryParameter = uri.getQueryParameter("orderId");
        if (queryParameter != null) {
            return queryParameter;
        }
        String path = uri.getPath();
        if (path == null || (matchResultFind$default = Regex.find$default(new Regex("/order-list/(\\d+)"), path, 0, 2, null)) == null || (groupValues = matchResultFind$default.getGroupValues()) == null) {
            return null;
        }
        return groupValues.get(1);
    }
}
