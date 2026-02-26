package com.aliexpress.aer.wishlist.tools;

import android.net.Uri;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.C19103a;
import nd0.InterfaceC19430a;
import org.jetbrains.annotations.NotNull;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013JE\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013R(\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u00160\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001a\u0010\u001f\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001a¨\u0006!"}, m57991d2 = {"Lcom/aliexpress/aer/wishlist/tools/SharedWishlistInterceptor;", "Lsg/a;", "Lnd0/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "f", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "c", "Ljava/util/List;", "()Ljava/util/List;", "activitiesClassList", "Lrg/d;", "d", "a", "filters", "SharedWishlistQueryParams", "module-wishlist-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nSharedWishlistInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedWishlistInterceptor.kt\ncom/aliexpress/aer/wishlist/tools/SharedWishlistInterceptor\n+ 2 LoginUtils.kt\nru/aliexpress/buyer/aer/navigation/LoginUtilsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,69:1\n6#2,5:70\n24#2,4:75\n29#3:79\n*S KotlinDebug\n*F\n+ 1 SharedWishlistInterceptor.kt\ncom/aliexpress/aer/wishlist/tools/SharedWishlistInterceptor\n*L\n40#1:70,5\n40#1:75,4\n59#1:79\n*E\n"})
/* loaded from: classes4.dex */
public final class SharedWishlistInterceptor implements InterfaceC21534a, InterfaceC19430a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List activitiesClassList = CollectionsKt.listOf(WishListRedirectActivity.class);

    /* renamed from: d, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: com.aliexpress.aer.wishlist.tools.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return SharedWishlistInterceptor.m28960g((InterfaceC20813e) obj);
        }
    });

    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/aer/wishlist/tools/SharedWishlistInterceptor$SharedWishlistQueryParams;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "module-wishlist-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class SharedWishlistQueryParams {

        @SerializedName("id")
        @NotNull
        private final String id;

        public SharedWishlistQueryParams(@NotNull String id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            this.id = id2;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SharedWishlistQueryParams) && Intrinsics.areEqual(this.id, ((SharedWishlistQueryParams) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "SharedWishlistQueryParams(id=" + this.id + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final Unit m28960g(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: com.aliexpress.aer.wishlist.tools.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SharedWishlistInterceptor.m28961h((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static final Unit m28961h(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("https");
        filter.mo66656a("aliexpress\\.ru");
        filter.mo66657b("/sharedWishlist", "/sharedWishlist\\.htm", "/sharedWishlist\\.html");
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
            return m28962f(chain, uri, params, presenter, screenCloseCallbackList);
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
    public final boolean m28962f(InterfaceC21536c chain, Uri uri, Map params, InterfaceC5141d presenter, InterfaceC21536c.a screenCloseCallbackList) {
        String queryParameter = uri.getQueryParameter("analyticsPageName");
        if (queryParameter == null) {
            queryParameter = "Favourites";
        }
        String queryParameter2 = uri.getQueryParameter("id");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        MixerArgs.Builder builder = new MixerArgs.Builder("mobile-layout/profile/sharedWishlist");
        builder.m20727h(new MixerArgs.Builder.C4989a(queryParameter, true));
        builder.m20734o(new Gson().m44593w(new SharedWishlistQueryParams(queryParameter2)));
        return chain.mo69127a(Uri.parse(builder.m20723c(MixerArgs.Builder.ScreenType.FULLSCREEN)), params, presenter, screenCloseCallbackList);
    }
}
