package com.aliexpress.aer.reviews.product.data.pojo;

import com.aliexpress.module.share.service.ShareConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/pojo/PublishReviewResult;", "", "review", "Lcom/aliexpress/aer/reviews/product/data/pojo/PublishReviewResult$Review;", "<init>", "(Lcom/aliexpress/aer/reviews/product/data/pojo/PublishReviewResult$Review;)V", "getReview", "()Lcom/aliexpress/aer/reviews/product/data/pojo/PublishReviewResult$Review;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Review", "ReviewProduct", "SkuProperty", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PublishReviewResult {

    @NotNull
    private final Review review;

    @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/pojo/PublishReviewResult$Review;", "", "id", "", "product", "Lcom/aliexpress/aer/reviews/product/data/pojo/PublishReviewResult$ReviewProduct;", "moderationStatus", "", "<init>", "(JLcom/aliexpress/aer/reviews/product/data/pojo/PublishReviewResult$ReviewProduct;Ljava/lang/String;)V", "getId", "()J", "getProduct", "()Lcom/aliexpress/aer/reviews/product/data/pojo/PublishReviewResult$ReviewProduct;", "getModerationStatus", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Review {
        private final long id;

        @Nullable
        private final String moderationStatus;

        @NotNull
        private final ReviewProduct product;

        public Review(long j11, @NotNull ReviewProduct product, @Nullable String str) {
            Intrinsics.checkNotNullParameter(product, "product");
            this.id = j11;
            this.product = product;
            this.moderationStatus = str;
        }

        public static /* synthetic */ Review copy$default(Review review, long j11, ReviewProduct reviewProduct, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                j11 = review.id;
            }
            if ((i11 & 2) != 0) {
                reviewProduct = review.product;
            }
            if ((i11 & 4) != 0) {
                str = review.moderationStatus;
            }
            return review.copy(j11, reviewProduct, str);
        }

        /* renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final ReviewProduct getProduct() {
            return this.product;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final String getModerationStatus() {
            return this.moderationStatus;
        }

        @NotNull
        public final Review copy(long id2, @NotNull ReviewProduct product, @Nullable String moderationStatus) {
            Intrinsics.checkNotNullParameter(product, "product");
            return new Review(id2, product, moderationStatus);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Review)) {
                return false;
            }
            Review review = (Review) other;
            return this.id == review.id && Intrinsics.areEqual(this.product, review.product) && Intrinsics.areEqual(this.moderationStatus, review.moderationStatus);
        }

        public final long getId() {
            return this.id;
        }

        @Nullable
        public final String getModerationStatus() {
            return this.moderationStatus;
        }

        @NotNull
        public final ReviewProduct getProduct() {
            return this.product;
        }

        public int hashCode() {
            int iM126a = ((AbstractC0051k.m126a(this.id) * 31) + this.product.hashCode()) * 31;
            String str = this.moderationStatus;
            return iM126a + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Review(id=" + this.id + ", product=" + this.product + ", moderationStatus=" + this.moderationStatus + ")";
        }
    }

    @Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006!"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/pojo/PublishReviewResult$ReviewProduct;", "", "id", "", ShareConstants.SHARE_TITLE, "", "skuProperties", "", "Lcom/aliexpress/aer/reviews/product/data/pojo/PublishReviewResult$SkuProperty;", "orderLineId", "orderId", "<init>", "(JLjava/lang/String;Ljava/util/List;JJ)V", "getId", "()J", "getTitle", "()Ljava/lang/String;", "getSkuProperties", "()Ljava/util/List;", "getOrderLineId", "getOrderId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ReviewProduct {
        private final long id;
        private final long orderId;
        private final long orderLineId;

        @NotNull
        private final List<SkuProperty> skuProperties;

        @NotNull
        private final String title;

        public ReviewProduct(long j11, @NotNull String title, @NotNull List<SkuProperty> skuProperties, long j12, long j13) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(skuProperties, "skuProperties");
            this.id = j11;
            this.title = title;
            this.skuProperties = skuProperties;
            this.orderLineId = j12;
            this.orderId = j13;
        }

        public static /* synthetic */ ReviewProduct copy$default(ReviewProduct reviewProduct, long j11, String str, List list, long j12, long j13, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                j11 = reviewProduct.id;
            }
            long j14 = j11;
            if ((i11 & 2) != 0) {
                str = reviewProduct.title;
            }
            String str2 = str;
            if ((i11 & 4) != 0) {
                list = reviewProduct.skuProperties;
            }
            List list2 = list;
            if ((i11 & 8) != 0) {
                j12 = reviewProduct.orderLineId;
            }
            return reviewProduct.copy(j14, str2, list2, j12, (i11 & 16) != 0 ? reviewProduct.orderId : j13);
        }

        /* renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final List<SkuProperty> component3() {
            return this.skuProperties;
        }

        /* renamed from: component4, reason: from getter */
        public final long getOrderLineId() {
            return this.orderLineId;
        }

        /* renamed from: component5, reason: from getter */
        public final long getOrderId() {
            return this.orderId;
        }

        @NotNull
        public final ReviewProduct copy(long id2, @NotNull String title, @NotNull List<SkuProperty> skuProperties, long orderLineId, long orderId) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(skuProperties, "skuProperties");
            return new ReviewProduct(id2, title, skuProperties, orderLineId, orderId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewProduct)) {
                return false;
            }
            ReviewProduct reviewProduct = (ReviewProduct) other;
            return this.id == reviewProduct.id && Intrinsics.areEqual(this.title, reviewProduct.title) && Intrinsics.areEqual(this.skuProperties, reviewProduct.skuProperties) && this.orderLineId == reviewProduct.orderLineId && this.orderId == reviewProduct.orderId;
        }

        public final long getId() {
            return this.id;
        }

        public final long getOrderId() {
            return this.orderId;
        }

        public final long getOrderLineId() {
            return this.orderLineId;
        }

        @NotNull
        public final List<SkuProperty> getSkuProperties() {
            return this.skuProperties;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((((AbstractC0051k.m126a(this.id) * 31) + this.title.hashCode()) * 31) + this.skuProperties.hashCode()) * 31) + AbstractC0051k.m126a(this.orderLineId)) * 31) + AbstractC0051k.m126a(this.orderId);
        }

        @NotNull
        public String toString() {
            return "ReviewProduct(id=" + this.id + ", title=" + this.title + ", skuProperties=" + this.skuProperties + ", orderLineId=" + this.orderLineId + ", orderId=" + this.orderId + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/pojo/PublishReviewResult$SkuProperty;", "", "name", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class SkuProperty {

        @NotNull
        private final String name;

        @NotNull
        private final String value;

        public SkuProperty(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.name = name;
            this.value = value;
        }

        public static /* synthetic */ SkuProperty copy$default(SkuProperty skuProperty, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = skuProperty.name;
            }
            if ((i11 & 2) != 0) {
                str2 = skuProperty.value;
            }
            return skuProperty.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final SkuProperty copy(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            return new SkuProperty(name, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SkuProperty)) {
                return false;
            }
            SkuProperty skuProperty = (SkuProperty) other;
            return Intrinsics.areEqual(this.name, skuProperty.name) && Intrinsics.areEqual(this.value, skuProperty.value);
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "SkuProperty(name=" + this.name + ", value=" + this.value + ")";
        }
    }

    public PublishReviewResult(@NotNull Review review) {
        Intrinsics.checkNotNullParameter(review, "review");
        this.review = review;
    }

    public static /* synthetic */ PublishReviewResult copy$default(PublishReviewResult publishReviewResult, Review review, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            review = publishReviewResult.review;
        }
        return publishReviewResult.copy(review);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Review getReview() {
        return this.review;
    }

    @NotNull
    public final PublishReviewResult copy(@NotNull Review review) {
        Intrinsics.checkNotNullParameter(review, "review");
        return new PublishReviewResult(review);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PublishReviewResult) && Intrinsics.areEqual(this.review, ((PublishReviewResult) other).review);
    }

    @NotNull
    public final Review getReview() {
        return this.review;
    }

    public int hashCode() {
        return this.review.hashCode();
    }

    @NotNull
    public String toString() {
        return "PublishReviewResult(review=" + this.review + ")";
    }
}
