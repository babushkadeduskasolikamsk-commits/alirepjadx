package com.aliexpress.aer.reviews.product.coordinator;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import com.aliexpress.aer.reviews.product.coordinator.ReviewProductCreateCoordinator;
import com.aliexpress.aer.reviews.product.p084ui.ReviewCreateActivity;
import com.aliexpress.aer.reviews.product.p084ui.ReviewCreateFragment;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import md0.C19103a;
import nd0.InterfaceC19430a;
import p518qg.AbstractC20474b;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;

@Metadata(m57990d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001\u0019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J?\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0014\u001a\u00060\u0012j\u0002`\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010$\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\"0!0 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001a¨\u0006&"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/coordinator/ReviewProductCreateCoordinator;", "Lcom/aliexpress/aer/core/navigation/coordinator/SimpleScreenCoordinator;", "Lnd0/a;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lcom/aliexpress/aer/core/navigation/presenter/m;", "screenCloseCallback", "", "b", "(Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lcom/aliexpress/aer/core/navigation/presenter/m;)Z", "Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/navigation/presenter/Screen;", "f", "(Landroid/net/Uri;Ljava/util/Map;)Landroidx/fragment/app/Fragment;", "Lrg/d;", "e", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "defaultOpenType", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "c", "activitiesClassList", "g", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nReviewProductCreateCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewProductCreateCoordinator.kt\ncom/aliexpress/aer/reviews/product/coordinator/ReviewProductCreateCoordinator\n+ 2 LoginUtils.kt\nru/aliexpress/buyer/aer/navigation/LoginUtilsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,72:1\n12#2,16:73\n37#3:89\n36#3,3:90\n*S KotlinDebug\n*F\n+ 1 ReviewProductCreateCoordinator.kt\ncom/aliexpress/aer/reviews/product/coordinator/ReviewProductCreateCoordinator\n*L\n38#1:73,16\n51#1:89\n51#1:90,3\n*E\n"})
/* loaded from: classes.dex */
public final class ReviewProductCreateCoordinator extends SimpleScreenCoordinator implements InterfaceC19430a {

    /* renamed from: e, reason: from kotlin metadata */
    public final List filters = AbstractC20474b.m65471a(this, new Function1() { // from class: an.d
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ReviewProductCreateCoordinator.m27620p((InterfaceC20813e) obj);
        }
    });

    /* renamed from: f, reason: from kotlin metadata */
    public final String defaultOpenType = "fullscreen_migration";

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static final boolean m27619o(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !Intrinsics.areEqual(it, "null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static final Unit m27620p(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: an.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReviewProductCreateCoordinator.m27621q((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static final Unit m27621q(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aliexpress", "aecmd");
        filter.mo66656a("reviews");
        filter.mo66657b("product/create", "product/additional/create");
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
        Object obj = params.get("loginData");
        C19103a c19103a = obj instanceof C19103a ? (C19103a) obj : null;
        if (c19103a == null) {
            return super.mo17443b(uri, params, presenter, screenCloseCallback);
        }
        c19103a.m61436b(true);
        return false;
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c */
    public List getActivitiesClassList() {
        return CollectionsKt.listOf(ReviewCreateActivity.class);
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator
    /* renamed from: f */
    public Fragment mo17403f(Uri uri, Map params) {
        Sequence sequenceSplitToSequence$default;
        Sequence sequenceFilter;
        Set set;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        String queryParameter = uri.getQueryParameter("rating");
        String queryParameter2 = uri.getQueryParameter("orderLineId");
        String[] strArr = null;
        Long longOrNull = queryParameter2 != null ? StringsKt.toLongOrNull(queryParameter2) : null;
        boolean zContains = uri.getPathSegments().contains("additional");
        boolean z11 = Boolean.parseBoolean(uri.getQueryParameter("fromPush"));
        String queryParameter3 = uri.getQueryParameter("from");
        String queryParameter4 = uri.getQueryParameter("mixerId");
        if (queryParameter4 != null && (sequenceSplitToSequence$default = StringsKt.splitToSequence$default((CharSequence) queryParameter4, new String[]{","}, false, 0, 6, (Object) null)) != null && (sequenceFilter = SequencesKt.filter(sequenceSplitToSequence$default, new Function1() { // from class: an.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ReviewProductCreateCoordinator.m27619o((String) obj));
            }
        })) != null && (set = SequencesKt.toSet(sequenceFilter)) != null) {
            strArr = (String[]) set.toArray(new String[0]);
        }
        return ReviewCreateFragment.INSTANCE.m27745a(longOrNull != null ? longOrNull.longValue() : 0L, queryParameter, Boolean.valueOf(zContains), strArr, z11, queryParameter3);
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator
    /* renamed from: j, reason: from getter */
    public String getDefaultOpenType() {
        return this.defaultOpenType;
    }
}
