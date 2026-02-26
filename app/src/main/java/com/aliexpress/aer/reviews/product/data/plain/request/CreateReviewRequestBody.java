package com.aliexpress.aer.reviews.product.data.plain.request;

import androidx.annotation.Keep;
import androidx.paging.AbstractC2394o;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Keep
@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0081\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\""}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/plain/request/CreateReviewRequestBody;", "", "orderLineId", "", "grade", "", "text", "", "images", "", "anonymously", "", "<init>", "(JILjava/lang/String;Ljava/util/List;Z)V", "getOrderLineId", "()J", "getGrade", "()I", "getText", "()Ljava/lang/String;", "getImages", "()Ljava/util/List;", "getAnonymously", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CreateReviewRequestBody {
    private final boolean anonymously;
    private final int grade;

    @NotNull
    private final List<String> images;
    private final long orderLineId;

    @NotNull
    private final String text;

    public CreateReviewRequestBody(long j11, int i11, @NotNull String text, @NotNull List<String> images, boolean z11) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(images, "images");
        this.orderLineId = j11;
        this.grade = i11;
        this.text = text;
        this.images = images;
        this.anonymously = z11;
    }

    public static /* synthetic */ CreateReviewRequestBody copy$default(CreateReviewRequestBody createReviewRequestBody, long j11, int i11, String str, List list, boolean z11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            j11 = createReviewRequestBody.orderLineId;
        }
        long j12 = j11;
        if ((i12 & 2) != 0) {
            i11 = createReviewRequestBody.grade;
        }
        int i13 = i11;
        if ((i12 & 4) != 0) {
            str = createReviewRequestBody.text;
        }
        String str2 = str;
        if ((i12 & 8) != 0) {
            list = createReviewRequestBody.images;
        }
        List list2 = list;
        if ((i12 & 16) != 0) {
            z11 = createReviewRequestBody.anonymously;
        }
        return createReviewRequestBody.copy(j12, i13, str2, list2, z11);
    }

    /* renamed from: component1, reason: from getter */
    public final long getOrderLineId() {
        return this.orderLineId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getGrade() {
        return this.grade;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final List<String> component4() {
        return this.images;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getAnonymously() {
        return this.anonymously;
    }

    @NotNull
    public final CreateReviewRequestBody copy(long orderLineId, int grade, @NotNull String text, @NotNull List<String> images, boolean anonymously) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(images, "images");
        return new CreateReviewRequestBody(orderLineId, grade, text, images, anonymously);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateReviewRequestBody)) {
            return false;
        }
        CreateReviewRequestBody createReviewRequestBody = (CreateReviewRequestBody) other;
        return this.orderLineId == createReviewRequestBody.orderLineId && this.grade == createReviewRequestBody.grade && Intrinsics.areEqual(this.text, createReviewRequestBody.text) && Intrinsics.areEqual(this.images, createReviewRequestBody.images) && this.anonymously == createReviewRequestBody.anonymously;
    }

    public final boolean getAnonymously() {
        return this.anonymously;
    }

    public final int getGrade() {
        return this.grade;
    }

    @NotNull
    public final List<String> getImages() {
        return this.images;
    }

    public final long getOrderLineId() {
        return this.orderLineId;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (((((((AbstractC0051k.m126a(this.orderLineId) * 31) + this.grade) * 31) + this.text.hashCode()) * 31) + this.images.hashCode()) * 31) + AbstractC2394o.m11299a(this.anonymously);
    }

    @NotNull
    public String toString() {
        return "CreateReviewRequestBody(orderLineId=" + this.orderLineId + ", grade=" + this.grade + ", text=" + this.text + ", images=" + this.images + ", anonymously=" + this.anonymously + ")";
    }
}
