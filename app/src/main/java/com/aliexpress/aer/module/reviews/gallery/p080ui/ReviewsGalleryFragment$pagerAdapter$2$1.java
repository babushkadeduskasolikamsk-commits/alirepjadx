package com.aliexpress.aer.module.reviews.gallery.p080ui;

import com.aliexpress.aer.module.reviews.gallery.data.pojo.AnalyticsEventDto;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class ReviewsGalleryFragment$pagerAdapter$2$1 extends FunctionReferenceImpl implements Function1<AnalyticsEventDto, Unit> {
    public ReviewsGalleryFragment$pagerAdapter$2$1(Object obj) {
        super(1, obj, ReviewsGalleryFragment.class, "trackMediaExposure", "trackMediaExposure(Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/AnalyticsEventDto;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AnalyticsEventDto analyticsEventDto) {
        invoke2(analyticsEventDto);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AnalyticsEventDto p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((ReviewsGalleryFragment) this.receiver).m26993D6(p02);
    }
}
