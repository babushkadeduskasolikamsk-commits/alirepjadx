package com.aliexpress.aer.search;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator;
import com.aliexpress.aer.core.utils.C5294f;
import com.aliexpress.aer.search.CategoriesListCoordinator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p518qg.AbstractC20474b;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0014¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000f\u001a\u00020\u000e2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u00078\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/aer/search/CategoriesListCoordinator;", "Lcom/aliexpress/aer/core/navigation/coordinator/SimpleScreenCoordinator;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "", "", "params", "Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/navigation/presenter/Screen;", "f", "(Landroid/net/Uri;Ljava/util/Map;)Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder;", "p", "(Ljava/util/Map;)Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder;", "Lrg/d;", "e", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "defaultBackstackTag", "module-aer-search_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class CategoriesListCoordinator extends SimpleScreenCoordinator {

    /* renamed from: e, reason: from kotlin metadata */
    public final List filters = AbstractC20474b.m65471a(this, new Function1() { // from class: gn.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return CategoriesListCoordinator.m28093n((InterfaceC20813e) obj);
        }
    });

    /* renamed from: f, reason: from kotlin metadata */
    public final String defaultBackstackTag = "categories";

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public static final Unit m28093n(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: gn.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CategoriesListCoordinator.m28094o((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static final Unit m28094o(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66656a(".*\\.aliexpress\\.ru", "aliexpress\\.ru");
        filter.mo66657b("/category", "/category\\.html");
        return Unit.INSTANCE;
    }

    @Override // p518qg.InterfaceC20473a
    /* renamed from: a, reason: from getter */
    public List getFilters() {
        return this.filters;
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator
    /* renamed from: f */
    public Fragment mo17403f(Uri uri, Map params) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        return AerMixerFragment.Companion.m20700b(AerMixerFragment.INSTANCE, m28095p(MapsKt.mapOf(TuplesKt.m57998to("isNeedDisplayNavbar", Boolean.TRUE))).m20722b(), false, false, 6, null);
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator
    /* renamed from: h, reason: from getter */
    public String getDefaultBackstackTag() {
        return this.defaultBackstackTag;
    }

    /* renamed from: p */
    public final MixerArgs.Builder m28095p(Map params) {
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/" + C5294f.m21549b().m21517b());
        builder.m20727h(new MixerArgs.Builder.C4989a("Categories", true));
        builder.m20733n(params);
        return builder;
    }
}
