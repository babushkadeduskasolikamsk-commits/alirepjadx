package com.aliexpress.aer.reviews.delivery.data.pojo;

import com.aliexpress.aer.reviews.product.data.pojo.AnalyticsEventDto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/delivery/data/pojo/GetDeliveryReviewConfigTrackInfo;", "", "snippetExposure", "Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;", "textInputClick", "publishButtonClick", "<init>", "(Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;)V", "getSnippetExposure", "()Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;", "getTextInputClick", "getPublishButtonClick", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class GetDeliveryReviewConfigTrackInfo {

    @NotNull
    private final AnalyticsEventDto publishButtonClick;

    @NotNull
    private final AnalyticsEventDto snippetExposure;

    @NotNull
    private final AnalyticsEventDto textInputClick;

    public GetDeliveryReviewConfigTrackInfo(@NotNull AnalyticsEventDto snippetExposure, @NotNull AnalyticsEventDto textInputClick, @NotNull AnalyticsEventDto publishButtonClick) {
        Intrinsics.checkNotNullParameter(snippetExposure, "snippetExposure");
        Intrinsics.checkNotNullParameter(textInputClick, "textInputClick");
        Intrinsics.checkNotNullParameter(publishButtonClick, "publishButtonClick");
        this.snippetExposure = snippetExposure;
        this.textInputClick = textInputClick;
        this.publishButtonClick = publishButtonClick;
    }

    @NotNull
    public final AnalyticsEventDto getPublishButtonClick() {
        return this.publishButtonClick;
    }

    @NotNull
    public final AnalyticsEventDto getSnippetExposure() {
        return this.snippetExposure;
    }

    @NotNull
    public final AnalyticsEventDto getTextInputClick() {
        return this.textInputClick;
    }
}
