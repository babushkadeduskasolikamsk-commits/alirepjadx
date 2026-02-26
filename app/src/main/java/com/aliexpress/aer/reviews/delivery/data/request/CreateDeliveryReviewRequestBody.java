package com.aliexpress.aer.reviews.delivery.data.request;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Keep
@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/delivery/data/request/CreateDeliveryReviewRequestBody;", "", "orderId", "", "grade", "", "reasonIds", "", "", "comment", "<init>", "(JILjava/util/List;Ljava/lang/String;)V", "getOrderId", "()J", "getGrade", "()I", "getReasonIds", "()Ljava/util/List;", "getComment", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CreateDeliveryReviewRequestBody {

    @NotNull
    private final String comment;
    private final int grade;
    private final long orderId;

    @NotNull
    private final List<String> reasonIds;

    public CreateDeliveryReviewRequestBody(long j11, int i11, @NotNull List<String> reasonIds, @NotNull String comment) {
        Intrinsics.checkNotNullParameter(reasonIds, "reasonIds");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.orderId = j11;
        this.grade = i11;
        this.reasonIds = reasonIds;
        this.comment = comment;
    }

    public static /* synthetic */ CreateDeliveryReviewRequestBody copy$default(CreateDeliveryReviewRequestBody createDeliveryReviewRequestBody, long j11, int i11, List list, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            j11 = createDeliveryReviewRequestBody.orderId;
        }
        long j12 = j11;
        if ((i12 & 2) != 0) {
            i11 = createDeliveryReviewRequestBody.grade;
        }
        int i13 = i11;
        if ((i12 & 4) != 0) {
            list = createDeliveryReviewRequestBody.reasonIds;
        }
        List list2 = list;
        if ((i12 & 8) != 0) {
            str = createDeliveryReviewRequestBody.comment;
        }
        return createDeliveryReviewRequestBody.copy(j12, i13, list2, str);
    }

    /* renamed from: component1, reason: from getter */
    public final long getOrderId() {
        return this.orderId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getGrade() {
        return this.grade;
    }

    @NotNull
    public final List<String> component3() {
        return this.reasonIds;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    @NotNull
    public final CreateDeliveryReviewRequestBody copy(long orderId, int grade, @NotNull List<String> reasonIds, @NotNull String comment) {
        Intrinsics.checkNotNullParameter(reasonIds, "reasonIds");
        Intrinsics.checkNotNullParameter(comment, "comment");
        return new CreateDeliveryReviewRequestBody(orderId, grade, reasonIds, comment);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateDeliveryReviewRequestBody)) {
            return false;
        }
        CreateDeliveryReviewRequestBody createDeliveryReviewRequestBody = (CreateDeliveryReviewRequestBody) other;
        return this.orderId == createDeliveryReviewRequestBody.orderId && this.grade == createDeliveryReviewRequestBody.grade && Intrinsics.areEqual(this.reasonIds, createDeliveryReviewRequestBody.reasonIds) && Intrinsics.areEqual(this.comment, createDeliveryReviewRequestBody.comment);
    }

    @NotNull
    public final String getComment() {
        return this.comment;
    }

    public final int getGrade() {
        return this.grade;
    }

    public final long getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final List<String> getReasonIds() {
        return this.reasonIds;
    }

    public int hashCode() {
        return (((((AbstractC0051k.m126a(this.orderId) * 31) + this.grade) * 31) + this.reasonIds.hashCode()) * 31) + this.comment.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreateDeliveryReviewRequestBody(orderId=" + this.orderId + ", grade=" + this.grade + ", reasonIds=" + this.reasonIds + ", comment=" + this.comment + ")";
    }
}
