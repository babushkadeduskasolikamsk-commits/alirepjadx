package com.aliexpress.aer.reviews.product.interceptor;

import android.net.Uri;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.reviews.product.interceptor.RedirectPushAddReviewInterceptor;
import com.aliexpress.aer.reviews.product.p084ui.RedirectPushAddReviewActivity;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.C19103a;
import nd0.InterfaceC19430a;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001c0\u001b0\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/interceptor/RedirectPushAddReviewInterceptor;", "Lsg/a;", "Lnd0/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "Lrg/d;", "c", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "activitiesClassList", "d", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nRedirectPushAddReviewInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedirectPushAddReviewInterceptor.kt\ncom/aliexpress/aer/reviews/product/interceptor/RedirectPushAddReviewInterceptor\n+ 2 LoginUtils.kt\nru/aliexpress/buyer/aer/navigation/LoginUtilsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,54:1\n6#2,5:55\n24#2,3:60\n27#2:64\n29#3:63\n*S KotlinDebug\n*F\n+ 1 RedirectPushAddReviewInterceptor.kt\ncom/aliexpress/aer/reviews/product/interceptor/RedirectPushAddReviewInterceptor\n*L\n36#1:55,5\n36#1:60,3\n36#1:64\n44#1:63\n*E\n"})
/* loaded from: classes.dex */
public final class RedirectPushAddReviewInterceptor implements InterfaceC21534a, InterfaceC19430a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: dn.c
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RedirectPushAddReviewInterceptor.m27642f((InterfaceC20813e) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final Unit m27642f(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: dn.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RedirectPushAddReviewInterceptor.m27643g((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final Unit m27643g(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aliexpress", "aecmd");
        filter.mo66656a("reviews");
        filter.mo66657b("open/rateProduct");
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
        if (c19103a != null) {
            c19103a.m61436b(true);
            return false;
        }
        String queryParameter = uri.getQueryParameter("orderLineId");
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/review-my-product");
        builder.m20732m(uri.toString());
        builder.m20734o("{\"order_line_id\":\"" + queryParameter + "\"}");
        builder.m20727h(new MixerArgs.Builder.C4989a("My_Reviews", true));
        builder.m20733n(MapsKt.mapOf(TuplesKt.m57998to("fromPush", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)));
        return chain.mo69127a(Uri.parse(builder.m20723c(MixerArgs.Builder.ScreenType.FULLSCREEN)), params, presenter, screenCloseCallbackList);
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c */
    public List getActivitiesClassList() {
        return CollectionsKt.listOf(RedirectPushAddReviewActivity.class);
    }
}
