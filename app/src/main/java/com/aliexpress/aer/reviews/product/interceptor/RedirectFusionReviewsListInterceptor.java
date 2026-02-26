package com.aliexpress.aer.reviews.product.interceptor;

import android.net.Uri;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.reviews.product.interceptor.RedirectFusionReviewsListInterceptor;
import com.aliexpress.aer.reviews.product.p084ui.RedirectFusionReviewsListActivity;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd0.InterfaceC19430a;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001c0\u001b0\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/interceptor/RedirectFusionReviewsListInterceptor;", "Lsg/a;", "Lnd0/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "Lrg/d;", "c", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "activitiesClassList", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nRedirectFusionReviewsListInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedirectFusionReviewsListInterceptor.kt\ncom/aliexpress/aer/reviews/product/interceptor/RedirectFusionReviewsListInterceptor\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,46:1\n648#2,5:47\n29#3:52\n*S KotlinDebug\n*F\n+ 1 RedirectFusionReviewsListInterceptor.kt\ncom/aliexpress/aer/reviews/product/interceptor/RedirectFusionReviewsListInterceptor\n*L\n36#1:47,5\n42#1:52\n*E\n"})
/* loaded from: classes.dex */
public final class RedirectFusionReviewsListInterceptor implements InterfaceC21534a, InterfaceC19430a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: dn.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RedirectFusionReviewsListInterceptor.m27638f((InterfaceC20813e) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final Unit m27638f(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: dn.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RedirectFusionReviewsListInterceptor.m27639g((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final Unit m27639g(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66656a("aliexpress.ru");
        filter.mo66657b("item-reviews(?:/\\w+)?/([\\w-]+)(?:.html?)?");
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
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment != null) {
            int length = lastPathSegment.length();
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    if (lastPathSegment.charAt(i11) == '.') {
                        lastPathSegment = lastPathSegment.substring(0, i11);
                        Intrinsics.checkNotNullExpressionValue(lastPathSegment, "substring(...)");
                        break;
                    }
                    i11++;
                } else {
                    break;
                }
            }
        } else {
            lastPathSegment = null;
        }
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/product-reviews-list");
        builder.m20732m(uri.toString());
        builder.m20734o("{\"compositeID\":\"" + lastPathSegment + "\"}");
        builder.m20727h(new MixerArgs.Builder.C4989a("Reviews", true));
        return chain.mo69127a(Uri.parse(builder.m20723c(MixerArgs.Builder.ScreenType.FULLSCREEN)), params, presenter, screenCloseCallbackList);
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c */
    public List getActivitiesClassList() {
        return CollectionsKt.listOf(RedirectFusionReviewsListActivity.class);
    }
}
