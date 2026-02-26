package com.aliexpress.aer.reviews.delivery.data.pojo;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/delivery/data/pojo/GetDeliveryReviewConfigResponse;", "", "orderId", "", "staticText", "Lcom/aliexpress/aer/reviews/delivery/data/pojo/CreateDeliveryReviewStaticText;", "deliveryDate", "", "textLimit", "", "trackInfo", "Lcom/aliexpress/aer/reviews/delivery/data/pojo/GetDeliveryReviewConfigTrackInfo;", "<init>", "(JLcom/aliexpress/aer/reviews/delivery/data/pojo/CreateDeliveryReviewStaticText;Ljava/lang/String;ILcom/aliexpress/aer/reviews/delivery/data/pojo/GetDeliveryReviewConfigTrackInfo;)V", "getOrderId", "()J", "getStaticText", "()Lcom/aliexpress/aer/reviews/delivery/data/pojo/CreateDeliveryReviewStaticText;", "getDeliveryDate", "()Ljava/lang/String;", "getTextLimit", "()I", "getTrackInfo", "()Lcom/aliexpress/aer/reviews/delivery/data/pojo/GetDeliveryReviewConfigTrackInfo;", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class GetDeliveryReviewConfigResponse {

    @NotNull
    private final String deliveryDate;
    private final long orderId;

    @NotNull
    private final CreateDeliveryReviewStaticText staticText;
    private final int textLimit;

    @NotNull
    private final GetDeliveryReviewConfigTrackInfo trackInfo;

    public GetDeliveryReviewConfigResponse(long j11, @NotNull CreateDeliveryReviewStaticText staticText, @NotNull String deliveryDate, int i11, @NotNull GetDeliveryReviewConfigTrackInfo trackInfo) {
        Intrinsics.checkNotNullParameter(staticText, "staticText");
        Intrinsics.checkNotNullParameter(deliveryDate, "deliveryDate");
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        this.orderId = j11;
        this.staticText = staticText;
        this.deliveryDate = deliveryDate;
        this.textLimit = i11;
        this.trackInfo = trackInfo;
    }

    @NotNull
    public final String getDeliveryDate() {
        return this.deliveryDate;
    }

    public final long getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final CreateDeliveryReviewStaticText getStaticText() {
        return this.staticText;
    }

    public final int getTextLimit() {
        return this.textLimit;
    }

    @NotNull
    public final GetDeliveryReviewConfigTrackInfo getTrackInfo() {
        return this.trackInfo;
    }
}
