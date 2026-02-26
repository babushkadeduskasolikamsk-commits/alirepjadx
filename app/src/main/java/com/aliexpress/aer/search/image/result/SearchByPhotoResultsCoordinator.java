package com.aliexpress.aer.search.image.result;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import com.aliexpress.aer.search.image.result.SearchByPhotoResultsFragment;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p518qg.AbstractC20474b;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;

@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0014¢\u0006\u0004\b\f\u0010\rJ?\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/result/SearchByPhotoResultsCoordinator;", "Lcom/aliexpress/aer/core/navigation/coordinator/SimpleScreenCoordinator;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "", "", "params", "Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/navigation/presenter/Screen;", "f", "(Landroid/net/Uri;Ljava/util/Map;)Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lcom/aliexpress/aer/core/navigation/presenter/m;", "screenCloseCallback", "", "b", "(Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lcom/aliexpress/aer/core/navigation/presenter/m;)Z", "p", "(Landroid/net/Uri;Ljava/util/Map;)Landroid/net/Uri;", "Lrg/d;", "e", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nSearchByPhotoResultsCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchByPhotoResultsCoordinator.kt\ncom/aliexpress/aer/search/image/result/SearchByPhotoResultsCoordinator\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,48:1\n29#2:49\n*S KotlinDebug\n*F\n+ 1 SearchByPhotoResultsCoordinator.kt\ncom/aliexpress/aer/search/image/result/SearchByPhotoResultsCoordinator\n*L\n45#1:49\n*E\n"})
/* loaded from: classes.dex */
public final class SearchByPhotoResultsCoordinator extends SimpleScreenCoordinator {

    /* renamed from: e, reason: from kotlin metadata */
    public final List filters = AbstractC20474b.m65471a(this, new Function1() { // from class: com.aliexpress.aer.search.image.result.h
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return SearchByPhotoResultsCoordinator.m28301n((InterfaceC20813e) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public static final Unit m28301n(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: com.aliexpress.aer.search.image.result.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchByPhotoResultsCoordinator.m28302o((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static final Unit m28302o(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("https");
        filter.mo66656a("m\\.aliexpress\\.com");
        filter.mo66657b("/aer/search/imageResult\\.html");
        return Unit.INSTANCE;
    }

    @Override // p518qg.InterfaceC20473a
    /* renamed from: a, reason: from getter */
    public List getFilters() {
        return this.filters;
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator, p518qg.InterfaceC20473a
    /* renamed from: b */
    public boolean mo17443b(Uri uri, Map params, InterfaceC5141d presenter, InterfaceC5178m screenCloseCallback) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        if (m28303p(uri, params) != null) {
            return super.mo17443b(uri, params, presenter, screenCloseCallback);
        }
        return false;
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator
    /* renamed from: f */
    public Fragment mo17403f(Uri uri, Map params) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Uri uriM28303p = m28303p(uri, params);
        Intrinsics.checkNotNull(uriM28303p);
        Object obj = params.get("searchTrigger");
        String str = obj instanceof String ? (String) obj : null;
        SearchByPhotoResultsFragment.Companion companion = SearchByPhotoResultsFragment.INSTANCE;
        if (str == null) {
            str = "";
        }
        return companion.m28345a(uriM28303p, str);
    }

    /* renamed from: p */
    public final Uri m28303p(Uri uri, Map params) {
        Object obj = params.get("imageurl");
        Uri uri2 = obj instanceof Uri ? (Uri) obj : null;
        if (uri2 != null) {
            return uri2;
        }
        String queryParameter = uri.getQueryParameter("imageurl");
        if (queryParameter != null) {
            return Uri.parse(queryParameter);
        }
        return null;
    }
}
