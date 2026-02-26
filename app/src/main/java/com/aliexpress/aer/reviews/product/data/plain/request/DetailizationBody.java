package com.aliexpress.aer.reviews.product.data.plain.request;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Keep
@Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/plain/request/DetailizationBody;", "", "properties", "", "Lcom/aliexpress/aer/reviews/product/data/plain/request/Property;", "recommendation", "Lcom/aliexpress/aer/reviews/product/data/plain/request/Recommendation;", "reviewId", "", "productId", "<init>", "(Ljava/util/List;Lcom/aliexpress/aer/reviews/product/data/plain/request/Recommendation;JJ)V", "getProperties", "()Ljava/util/List;", "getRecommendation", "()Lcom/aliexpress/aer/reviews/product/data/plain/request/Recommendation;", "getReviewId", "()J", "getProductId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DetailizationBody {
    private final long productId;

    @NotNull
    private final List<Property> properties;

    @NotNull
    private final Recommendation recommendation;
    private final long reviewId;

    public DetailizationBody(@NotNull List<Property> properties, @NotNull Recommendation recommendation, long j11, long j12) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(recommendation, "recommendation");
        this.properties = properties;
        this.recommendation = recommendation;
        this.reviewId = j11;
        this.productId = j12;
    }

    public static /* synthetic */ DetailizationBody copy$default(DetailizationBody detailizationBody, List list, Recommendation recommendation, long j11, long j12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = detailizationBody.properties;
        }
        if ((i11 & 2) != 0) {
            recommendation = detailizationBody.recommendation;
        }
        if ((i11 & 4) != 0) {
            j11 = detailizationBody.reviewId;
        }
        if ((i11 & 8) != 0) {
            j12 = detailizationBody.productId;
        }
        long j13 = j12;
        return detailizationBody.copy(list, recommendation, j11, j13);
    }

    @NotNull
    public final List<Property> component1() {
        return this.properties;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Recommendation getRecommendation() {
        return this.recommendation;
    }

    /* renamed from: component3, reason: from getter */
    public final long getReviewId() {
        return this.reviewId;
    }

    /* renamed from: component4, reason: from getter */
    public final long getProductId() {
        return this.productId;
    }

    @NotNull
    public final DetailizationBody copy(@NotNull List<Property> properties, @NotNull Recommendation recommendation, long reviewId, long productId) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(recommendation, "recommendation");
        return new DetailizationBody(properties, recommendation, reviewId, productId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailizationBody)) {
            return false;
        }
        DetailizationBody detailizationBody = (DetailizationBody) other;
        return Intrinsics.areEqual(this.properties, detailizationBody.properties) && this.recommendation == detailizationBody.recommendation && this.reviewId == detailizationBody.reviewId && this.productId == detailizationBody.productId;
    }

    public final long getProductId() {
        return this.productId;
    }

    @NotNull
    public final List<Property> getProperties() {
        return this.properties;
    }

    @NotNull
    public final Recommendation getRecommendation() {
        return this.recommendation;
    }

    public final long getReviewId() {
        return this.reviewId;
    }

    public int hashCode() {
        return (((((this.properties.hashCode() * 31) + this.recommendation.hashCode()) * 31) + AbstractC0051k.m126a(this.reviewId)) * 31) + AbstractC0051k.m126a(this.productId);
    }

    @NotNull
    public String toString() {
        return "DetailizationBody(properties=" + this.properties + ", recommendation=" + this.recommendation + ", reviewId=" + this.reviewId + ", productId=" + this.productId + ")";
    }
}
