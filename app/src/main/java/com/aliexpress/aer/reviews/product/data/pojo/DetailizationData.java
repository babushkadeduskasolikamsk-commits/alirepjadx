package com.aliexpress.aer.reviews.product.data.pojo;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001:\u0002\u001f B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006!"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/pojo/DetailizationData;", "", "properties", "", "Lcom/aliexpress/aer/reviews/product/data/pojo/DetailizationData$Property;", "recommendation", "Lcom/aliexpress/aer/reviews/product/data/pojo/DetailizationData$Recommendation;", "reviewId", "", "productId", "<init>", "(Ljava/util/List;Lcom/aliexpress/aer/reviews/product/data/pojo/DetailizationData$Recommendation;JJ)V", "getProperties", "()Ljava/util/List;", "getRecommendation", "()Lcom/aliexpress/aer/reviews/product/data/pojo/DetailizationData$Recommendation;", "getReviewId", "()J", "getProductId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Property", "Recommendation", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DetailizationData {
    private final long productId;

    @NotNull
    private final List<Property> properties;

    @NotNull
    private final Recommendation recommendation;
    private final long reviewId;

    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/pojo/DetailizationData$Property;", "", "id", "", "rating", "", "<init>", "(JI)V", "getId", "()J", "getRating", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Property {
        private final long id;
        private final int rating;

        public Property(long j11, int i11) {
            this.id = j11;
            this.rating = i11;
        }

        public static /* synthetic */ Property copy$default(Property property, long j11, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                j11 = property.id;
            }
            if ((i12 & 2) != 0) {
                i11 = property.rating;
            }
            return property.copy(j11, i11);
        }

        /* renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final int getRating() {
            return this.rating;
        }

        @NotNull
        public final Property copy(long id2, int rating) {
            return new Property(id2, rating);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Property)) {
                return false;
            }
            Property property = (Property) other;
            return this.id == property.id && this.rating == property.rating;
        }

        public final long getId() {
            return this.id;
        }

        public final int getRating() {
            return this.rating;
        }

        public int hashCode() {
            return (AbstractC0051k.m126a(this.id) * 31) + this.rating;
        }

        @NotNull
        public String toString() {
            return "Property(id=" + this.id + ", rating=" + this.rating + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/pojo/DetailizationData$Recommendation;", "", "<init>", "(Ljava/lang/String;I)V", "UNDEFINED", "AGREE", "DISAGREE", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Recommendation {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Recommendation[] $VALUES;
        public static final Recommendation UNDEFINED = new Recommendation("UNDEFINED", 0);
        public static final Recommendation AGREE = new Recommendation("AGREE", 1);
        public static final Recommendation DISAGREE = new Recommendation("DISAGREE", 2);

        private static final /* synthetic */ Recommendation[] $values() {
            return new Recommendation[]{UNDEFINED, AGREE, DISAGREE};
        }

        static {
            Recommendation[] recommendationArr$values = $values();
            $VALUES = recommendationArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(recommendationArr$values);
        }

        private Recommendation(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<Recommendation> getEntries() {
            return $ENTRIES;
        }

        public static Recommendation valueOf(String str) {
            return (Recommendation) Enum.valueOf(Recommendation.class, str);
        }

        public static Recommendation[] values() {
            return (Recommendation[]) $VALUES.clone();
        }
    }

    public DetailizationData(@NotNull List<Property> properties, @NotNull Recommendation recommendation, long j11, long j12) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(recommendation, "recommendation");
        this.properties = properties;
        this.recommendation = recommendation;
        this.reviewId = j11;
        this.productId = j12;
    }

    public static /* synthetic */ DetailizationData copy$default(DetailizationData detailizationData, List list, Recommendation recommendation, long j11, long j12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = detailizationData.properties;
        }
        if ((i11 & 2) != 0) {
            recommendation = detailizationData.recommendation;
        }
        if ((i11 & 4) != 0) {
            j11 = detailizationData.reviewId;
        }
        if ((i11 & 8) != 0) {
            j12 = detailizationData.productId;
        }
        long j13 = j12;
        return detailizationData.copy(list, recommendation, j11, j13);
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
    public final DetailizationData copy(@NotNull List<Property> properties, @NotNull Recommendation recommendation, long reviewId, long productId) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(recommendation, "recommendation");
        return new DetailizationData(properties, recommendation, reviewId, productId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailizationData)) {
            return false;
        }
        DetailizationData detailizationData = (DetailizationData) other;
        return Intrinsics.areEqual(this.properties, detailizationData.properties) && this.recommendation == detailizationData.recommendation && this.reviewId == detailizationData.reviewId && this.productId == detailizationData.productId;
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
        return "DetailizationData(properties=" + this.properties + ", recommendation=" + this.recommendation + ", reviewId=" + this.reviewId + ", productId=" + this.productId + ")";
    }
}
