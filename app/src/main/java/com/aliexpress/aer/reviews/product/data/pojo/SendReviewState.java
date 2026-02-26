package com.aliexpress.aer.reviews.product.data.pojo;

import androidx.paging.AbstractC2394o;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/pojo/SendReviewState;", "", "commentLimitExceeded", "", "allPhotosUploaded", "<init>", "(ZZ)V", "getCommentLimitExceeded", "()Z", "getAllPhotosUploaded", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SendReviewState {
    private final boolean allPhotosUploaded;
    private final boolean commentLimitExceeded;

    /* JADX WARN: Illegal instructions before constructor call */
    public SendReviewState() {
        boolean z11 = false;
        this(z11, z11, 3, null);
    }

    public static /* synthetic */ SendReviewState copy$default(SendReviewState sendReviewState, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = sendReviewState.commentLimitExceeded;
        }
        if ((i11 & 2) != 0) {
            z12 = sendReviewState.allPhotosUploaded;
        }
        return sendReviewState.copy(z11, z12);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getCommentLimitExceeded() {
        return this.commentLimitExceeded;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getAllPhotosUploaded() {
        return this.allPhotosUploaded;
    }

    @NotNull
    public final SendReviewState copy(boolean commentLimitExceeded, boolean allPhotosUploaded) {
        return new SendReviewState(commentLimitExceeded, allPhotosUploaded);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendReviewState)) {
            return false;
        }
        SendReviewState sendReviewState = (SendReviewState) other;
        return this.commentLimitExceeded == sendReviewState.commentLimitExceeded && this.allPhotosUploaded == sendReviewState.allPhotosUploaded;
    }

    public final boolean getAllPhotosUploaded() {
        return this.allPhotosUploaded;
    }

    public final boolean getCommentLimitExceeded() {
        return this.commentLimitExceeded;
    }

    public int hashCode() {
        return (AbstractC2394o.m11299a(this.commentLimitExceeded) * 31) + AbstractC2394o.m11299a(this.allPhotosUploaded);
    }

    @NotNull
    public String toString() {
        return "SendReviewState(commentLimitExceeded=" + this.commentLimitExceeded + ", allPhotosUploaded=" + this.allPhotosUploaded + ")";
    }

    public SendReviewState(boolean z11, boolean z12) {
        this.commentLimitExceeded = z11;
        this.allPhotosUploaded = z12;
    }

    public /* synthetic */ SendReviewState(boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? true : z12);
    }
}
