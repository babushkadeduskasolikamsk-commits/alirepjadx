package com.aliexpress.android.aerOrders;

import android.net.Uri;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.utils.C5294f;
import com.taobao.orange.OConstant;
import java.util.Arrays;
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
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0002+\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013JE\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR(\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001e0\u001d0\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R \u0010-\u001a\u00020)8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b*\u0010 \u0012\u0004\b,\u0010\u0004\u001a\u0004\b+\u0010!¨\u0006/"}, m57991d2 = {"Lcom/aliexpress/android/aerOrders/RedirectOrderListInterceptor;", "Lsg/a;", "Lnd0/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "j", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "b", "h", "()Landroid/net/Uri;", "orderId", "i", "(Ljava/lang/String;)Landroid/net/Uri;", "o", "(Landroid/net/Uri;)Z", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "c", "Ljava/util/List;", "()Ljava/util/List;", "activitiesClassList", "", "d", "[Ljava/lang/String;", OConstant.SYSKEY_PROBE_HOSTS, "e", "paths", "Lrg/d;", "f", "a", "getFilters-9_BxmbA$annotations", "filters", "g", "module-aer-orders_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nRedirectOrderListInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedirectOrderListInterceptor.kt\ncom/aliexpress/android/aerOrders/RedirectOrderListInterceptor\n+ 2 LoginUtils.kt\nru/aliexpress/buyer/aer/navigation/LoginUtilsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,183:1\n6#2,5:184\n24#2,4:189\n29#3:193\n29#3:194\n29#3:195\n*S KotlinDebug\n*F\n+ 1 RedirectOrderListInterceptor.kt\ncom/aliexpress/android/aerOrders/RedirectOrderListInterceptor\n*L\n69#1:184,5\n69#1:189,4\n95#1:193\n112#1:194\n136#1:195\n*E\n"})
/* loaded from: classes.dex */
public final class RedirectOrderListInterceptor implements InterfaceC21534a, InterfaceC19430a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List activitiesClassList = CollectionsKt.listOf(RedirectOrderListActivity.class);

    /* renamed from: d, reason: from kotlin metadata */
    public final String[] hosts = {"m.aliexpress.com", "m.aliexpress.ru", "trade.aliexpress.com", "trade.aliexpress.ru", "aliexpress.com", "aliexpress.ru", "feedback.aliexpress.ru", "feedback.aliexpress.com"};

    /* renamed from: e, reason: from kotlin metadata */
    public final String[] paths = {"/orderList/orderList.htm", "/myaccount/orderList.htm", "/order_list.htm", "/orderList.htm", "/order-list", "/order-list/.*", "/management/feedbackBuyerList.htm"};

    /* renamed from: f, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: com.aliexpress.android.aerOrders.d
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RedirectOrderListInterceptor.m28998k(this.f23660a, (InterfaceC20813e) obj);
        }
    });

    /* renamed from: com.aliexpress.android.aerOrders.RedirectOrderListInterceptor$b */
    /* loaded from: classes4.dex */
    public static final class C7637b {

        /* renamed from: a */
        public static final C7637b f23658a = new C7637b();

        /* renamed from: a */
        public final String m29005a(String str) {
            MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/" + C5294f.m21557j().m21517b());
            builder.m20730k(CollectionsKt.listOf((Object[]) new MixerArgs.Builder.MixerInterceptor[]{MixerArgs.Builder.MixerInterceptor.MTOP, MixerArgs.Builder.MixerInterceptor.MIXER}));
            if (str != null && str.length() != 0) {
                builder.m20734o("{\"tab\":\"" + str + "\"}");
            }
            builder.m20733n(MapsKt.mapOf(TuplesKt.m57998to("mixerId", "mixerIdValue"), TuplesKt.m57998to("isNeedDisplayTabbar", Boolean.TRUE)));
            builder.m20727h(new MixerArgs.Builder.C4989a("OrderList", true));
            return builder.m20723c(MixerArgs.Builder.ScreenType.FULLSCREEN);
        }
    }

    /* renamed from: j */
    private final boolean m28997j(InterfaceC21536c chain, Uri uri, Map params, InterfaceC5141d presenter, InterfaceC21536c.a screenCloseCallbackList) {
        if (m29004o(uri)) {
            return chain.mo69127a(m29002h(), params, presenter, screenCloseCallbackList);
        }
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        MatchResult matchResultMatchEntire = new Regex("^/order-list/(\\d+)$").matchEntire(path);
        if (matchResultMatchEntire != null) {
            return chain.mo69127a(m29003i(matchResultMatchEntire.getGroupValues().get(1)), params, presenter, screenCloseCallbackList);
        }
        return chain.mo69127a(Uri.parse(C7637b.f23658a.m29005a(uri.getQueryParameter("tab"))), params, presenter, screenCloseCallbackList);
    }

    /* renamed from: k */
    public static final Unit m28998k(final RedirectOrderListInterceptor redirectOrderListInterceptor, InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: com.aliexpress.android.aerOrders.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RedirectOrderListInterceptor.m28999l(this.f23661a, (InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: com.aliexpress.android.aerOrders.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RedirectOrderListInterceptor.m29000m((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: com.aliexpress.android.aerOrders.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RedirectOrderListInterceptor.m29001n((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: l */
    public static final Unit m28999l(RedirectOrderListInterceptor redirectOrderListInterceptor, InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c(OConstant.HTTP, "https");
        String[] strArr = redirectOrderListInterceptor.hosts;
        filter.mo66656a((String[]) Arrays.copyOf(strArr, strArr.length));
        String[] strArr2 = redirectOrderListInterceptor.paths;
        filter.mo66657b((String[]) Arrays.copyOf(strArr2, strArr2.length));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public static final Unit m29000m(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aliexpress");
        filter.mo66656a("allorders");
        filter.mo66657b("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public static final Unit m29001n(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aliexpress");
        filter.mo66656a("orders");
        filter.mo66657b("/list", "/list/.*");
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
            return m28997j(chain, uri, params, presenter, screenCloseCallbackList);
        }
        c19103a.m61436b(true);
        return false;
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c, reason: from getter */
    public List getActivitiesClassList() {
        return this.activitiesClassList;
    }

    /* renamed from: h */
    public final Uri m29002h() {
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/my-reviews");
        builder.m20730k(CollectionsKt.listOf((Object[]) new MixerArgs.Builder.MixerInterceptor[]{MixerArgs.Builder.MixerInterceptor.MTOP, MixerArgs.Builder.MixerInterceptor.MIXER}));
        builder.m20727h(new MixerArgs.Builder.C4989a("My_Reviews", true));
        return Uri.parse(builder.m20723c(MixerArgs.Builder.ScreenType.FULLSCREEN));
    }

    /* renamed from: i */
    public final Uri m29003i(String orderId) {
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/order-details-redesign23");
        builder.m20734o("{\"orderId\":\"" + orderId + "\",\"orderSource\":\"GlobalTrade\"}");
        builder.m20730k(CollectionsKt.listOf((Object[]) new MixerArgs.Builder.MixerInterceptor[]{MixerArgs.Builder.MixerInterceptor.MTOP, MixerArgs.Builder.MixerInterceptor.MIXER}));
        Pair pairM57998to = TuplesKt.m57998to("mixerId", "mixerIdValue");
        Boolean bool = Boolean.TRUE;
        builder.m20733n(MapsKt.mapOf(pairM57998to, TuplesKt.m57998to("isNeedDisplayTabbar", bool), TuplesKt.m57998to("reloadOnAppear", bool)));
        builder.m20727h(new MixerArgs.Builder.C4989a("OrderDetail", true));
        return Uri.parse(builder.m20723c(MixerArgs.Builder.ScreenType.FULLSCREEN));
    }

    /* renamed from: o */
    public final boolean m29004o(Uri uri) {
        String path;
        if (Intrinsics.areEqual(uri.getQueryParameter("ORDERLIST_TYPE"), "aeWaitBuyerFeedbackOrders")) {
            return true;
        }
        String host = uri.getHost();
        return host != null && (path = uri.getPath()) != null && StringsKt.contains$default((CharSequence) host, (CharSequence) "feedback.aliexpress.ru", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) path, (CharSequence) "management/feedbackBuyerList.htm", false, 2, (Object) null);
    }
}
