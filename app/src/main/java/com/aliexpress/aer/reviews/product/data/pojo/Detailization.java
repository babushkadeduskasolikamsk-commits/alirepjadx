package com.aliexpress.aer.reviews.product.data.pojo;

import androidx.annotation.Keep;
import com.aliexpress.module.share.service.ShareConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Keep
@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/pojo/Detailization;", "", ShareConstants.SHARE_TITLE, "", "properties", "", "Lcom/aliexpress/aer/reviews/product/data/pojo/Detailization$Property;", "recommendation", "Lcom/aliexpress/aer/reviews/product/data/pojo/Detailization$Recommendation;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/aliexpress/aer/reviews/product/data/pojo/Detailization$Recommendation;)V", "getTitle", "()Ljava/lang/String;", "getProperties", "()Ljava/util/List;", "getRecommendation", "()Lcom/aliexpress/aer/reviews/product/data/pojo/Detailization$Recommendation;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Property", "Recommendation", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Detailization {

    @NotNull
    private final List<Property> properties;

    @NotNull
    private final Recommendation recommendation;

    @NotNull
    private final String title;

    @Keep
    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/pojo/Detailization$Property;", "", "id", "", ShareConstants.SHARE_TITLE, "", "<init>", "(JLjava/lang/String;)V", "getId", "()J", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Property {
        private final long id;

        @NotNull
        private final String title;

        public Property(long j11, @NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.id = j11;
            this.title = title;
        }

        public static /* synthetic */ Property copy$default(Property property, long j11, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                j11 = property.id;
            }
            if ((i11 & 2) != 0) {
                str = property.title;
            }
            return property.copy(j11, str);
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
        public final Property copy(long id2, @NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new Property(id2, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Property)) {
                return false;
            }
            Property property = (Property) other;
            return this.id == property.id && Intrinsics.areEqual(this.title, property.title);
        }

        public final long getId() {
            return this.id;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (AbstractC0051k.m126a(this.id) * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "Property(id=" + this.id + ", title=" + this.title + ")";
        }
    }

    @Keep
    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/pojo/Detailization$Recommendation;", "", ShareConstants.SHARE_TITLE, "", "buttonTitleAgree", "buttonTitleDisagree", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getButtonTitleAgree", "getButtonTitleDisagree", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Recommendation {

        @NotNull
        private final String buttonTitleAgree;

        @NotNull
        private final String buttonTitleDisagree;

        @NotNull
        private final String title;

        public Recommendation(@NotNull String title, @NotNull String buttonTitleAgree, @NotNull String buttonTitleDisagree) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(buttonTitleAgree, "buttonTitleAgree");
            Intrinsics.checkNotNullParameter(buttonTitleDisagree, "buttonTitleDisagree");
            this.title = title;
            this.buttonTitleAgree = buttonTitleAgree;
            this.buttonTitleDisagree = buttonTitleDisagree;
        }

        public static /* synthetic */ Recommendation copy$default(Recommendation recommendation, String str, String str2, String str3, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = recommendation.title;
            }
            if ((i11 & 2) != 0) {
                str2 = recommendation.buttonTitleAgree;
            }
            if ((i11 & 4) != 0) {
                str3 = recommendation.buttonTitleDisagree;
            }
            return recommendation.copy(str, str2, str3);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getButtonTitleAgree() {
            return this.buttonTitleAgree;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getButtonTitleDisagree() {
            return this.buttonTitleDisagree;
        }

        @NotNull
        public final Recommendation copy(@NotNull String title, @NotNull String buttonTitleAgree, @NotNull String buttonTitleDisagree) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(buttonTitleAgree, "buttonTitleAgree");
            Intrinsics.checkNotNullParameter(buttonTitleDisagree, "buttonTitleDisagree");
            return new Recommendation(title, buttonTitleAgree, buttonTitleDisagree);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Recommendation)) {
                return false;
            }
            Recommendation recommendation = (Recommendation) other;
            return Intrinsics.areEqual(this.title, recommendation.title) && Intrinsics.areEqual(this.buttonTitleAgree, recommendation.buttonTitleAgree) && Intrinsics.areEqual(this.buttonTitleDisagree, recommendation.buttonTitleDisagree);
        }

        @NotNull
        public final String getButtonTitleAgree() {
            return this.buttonTitleAgree;
        }

        @NotNull
        public final String getButtonTitleDisagree() {
            return this.buttonTitleDisagree;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.buttonTitleAgree.hashCode()) * 31) + this.buttonTitleDisagree.hashCode();
        }

        @NotNull
        public String toString() {
            return "Recommendation(title=" + this.title + ", buttonTitleAgree=" + this.buttonTitleAgree + ", buttonTitleDisagree=" + this.buttonTitleDisagree + ")";
        }
    }

    public Detailization(@NotNull String title, @NotNull List<Property> properties, @NotNull Recommendation recommendation) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(recommendation, "recommendation");
        this.title = title;
        this.properties = properties;
        this.recommendation = recommendation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Detailization copy$default(Detailization detailization, String str, List list, Recommendation recommendation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = detailization.title;
        }
        if ((i11 & 2) != 0) {
            list = detailization.properties;
        }
        if ((i11 & 4) != 0) {
            recommendation = detailization.recommendation;
        }
        return detailization.copy(str, list, recommendation);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<Property> component2() {
        return this.properties;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Recommendation getRecommendation() {
        return this.recommendation;
    }

    @NotNull
    public final Detailization copy(@NotNull String title, @NotNull List<Property> properties, @NotNull Recommendation recommendation) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(recommendation, "recommendation");
        return new Detailization(title, properties, recommendation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Detailization)) {
            return false;
        }
        Detailization detailization = (Detailization) other;
        return Intrinsics.areEqual(this.title, detailization.title) && Intrinsics.areEqual(this.properties, detailization.properties) && Intrinsics.areEqual(this.recommendation, detailization.recommendation);
    }

    @NotNull
    public final List<Property> getProperties() {
        return this.properties;
    }

    @NotNull
    public final Recommendation getRecommendation() {
        return this.recommendation;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.properties.hashCode()) * 31) + this.recommendation.hashCode();
    }

    @NotNull
    public String toString() {
        return "Detailization(title=" + this.title + ", properties=" + this.properties + ", recommendation=" + this.recommendation + ")";
    }
}
