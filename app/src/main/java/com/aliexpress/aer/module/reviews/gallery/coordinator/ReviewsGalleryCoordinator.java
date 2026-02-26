package com.aliexpress.aer.module.reviews.gallery.coordinator;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator;
import com.aliexpress.aer.module.reviews.gallery.coordinator.ReviewsGalleryCoordinator;
import com.aliexpress.aer.module.reviews.gallery.p080ui.ReviewsGalleryActivity;
import com.aliexpress.aer.module.reviews.gallery.p080ui.ReviewsGalleryFragment;
import com.aliexpress.module.productdesc.service.pojo.Block;
import com.aliexpress.module.share.service.ShareConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import nd0.InterfaceC19430a;
import p518qg.AbstractC20474b;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import va0.AbstractC22443a;

@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0014¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001a0\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0013¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/coordinator/ReviewsGalleryCoordinator;", "Lcom/aliexpress/aer/core/navigation/coordinator/SimpleScreenCoordinator;", "Lnd0/a;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "", "", "params", "Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/navigation/presenter/Screen;", "f", "(Landroid/net/Uri;Ljava/util/Map;)Landroidx/fragment/app/Fragment;", "Lrg/d;", "e", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "defaultOpenType", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "c", "activitiesClassList", "g", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nReviewsGalleryCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewsGalleryCoordinator.kt\ncom/aliexpress/aer/module/reviews/gallery/coordinator/ReviewsGalleryCoordinator\n+ 2 Json.kt\nkotlinx/serialization/json/Json\n*L\n1#1,81:1\n147#2:82\n*S KotlinDebug\n*F\n+ 1 ReviewsGalleryCoordinator.kt\ncom/aliexpress/aer/module/reviews/gallery/coordinator/ReviewsGalleryCoordinator\n*L\n40#1:82\n*E\n"})
/* loaded from: classes.dex */
public final class ReviewsGalleryCoordinator extends SimpleScreenCoordinator implements InterfaceC19430a {

    /* renamed from: e, reason: from kotlin metadata */
    public final List filters = AbstractC20474b.m65471a(this, new Function1() { // from class: rl.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ReviewsGalleryCoordinator.m26920o((InterfaceC20813e) obj);
        }
    });

    /* renamed from: f, reason: from kotlin metadata */
    public final String defaultOpenType = "fullscreen_migration";

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static final Unit m26920o(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: rl.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReviewsGalleryCoordinator.m26921p((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: rl.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReviewsGalleryCoordinator.m26922q((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static final Unit m26921p(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aliexpress", "aecmd");
        filter.mo66656a("productdetail");
        filter.mo66657b("gallery");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static final Unit m26922q(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aliexpress", "aecmd");
        filter.mo66656a("reviewsGallery");
        return Unit.INSTANCE;
    }

    @Override // p518qg.InterfaceC20473a
    /* renamed from: a, reason: from getter */
    public List getFilters() {
        return this.filters;
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c */
    public List getActivitiesClassList() {
        return CollectionsKt.listOf(ReviewsGalleryActivity.class);
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator
    /* renamed from: f */
    public Fragment mo17403f(Uri uri, Map params) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        String str = (String) params.get(ShareConstants.SHARE_TITLE);
        String str2 = (String) params.get("productId");
        Long longOrNull = str2 != null ? StringsKt.toLongOrNull(str2) : null;
        Long l11 = (Long) params.get("productSource");
        String str3 = (String) params.get(Block.BLOCK_TYPE_MEDIA);
        AbstractC22443a.a aVar = AbstractC22443a.f66721d;
        String str4 = str3 == null ? "" : str3;
        aVar.mo65355a();
        int size = ((JsonArray) aVar.mo65389c(JsonArray.INSTANCE.serializer(), str4)).size();
        String strValueOf = (String) params.get("totalCount");
        if (strValueOf == null) {
            strValueOf = String.valueOf(size);
        }
        String str5 = strValueOf;
        String strValueOf2 = String.valueOf(params.get("position"));
        String str6 = (String) params.get("paginationPageSize");
        String str7 = (String) params.get("mixerId");
        String str8 = (String) params.get("mixerEventName");
        Boolean bool = (Boolean) params.get("needLeftTopBarButton");
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        Boolean bool2 = (Boolean) params.get("isMuted");
        return ReviewsGalleryFragment.INSTANCE.m27012a(str, longOrNull, l11, str5, strValueOf2, str6, str3, str7, str8, zBooleanValue, bool2 != null ? bool2.booleanValue() : true, (String) params.get("output"));
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator
    /* renamed from: j, reason: from getter */
    public String getDefaultOpenType() {
        return this.defaultOpenType;
    }
}
