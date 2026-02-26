package com.aliexpress.aer.reviews.product.viewmodel.model;

import androidx.annotation.Keep;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/viewmodel/model/ReviewBroadcastButton;", "", "eventName", "", ShareConstants.SHARE_TITLE, "style", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "getTitle", "getStyle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ReviewBroadcastButton {

    @NotNull
    private final String eventName;

    @NotNull
    private final String style;

    @NotNull
    private final String title;

    public ReviewBroadcastButton(@NotNull String eventName, @NotNull String title, @NotNull String style) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(style, "style");
        this.eventName = eventName;
        this.title = title;
        this.style = style;
    }

    public static /* synthetic */ ReviewBroadcastButton copy$default(ReviewBroadcastButton reviewBroadcastButton, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = reviewBroadcastButton.eventName;
        }
        if ((i11 & 2) != 0) {
            str2 = reviewBroadcastButton.title;
        }
        if ((i11 & 4) != 0) {
            str3 = reviewBroadcastButton.style;
        }
        return reviewBroadcastButton.copy(str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getStyle() {
        return this.style;
    }

    @NotNull
    public final ReviewBroadcastButton copy(@NotNull String eventName, @NotNull String title, @NotNull String style) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(style, "style");
        return new ReviewBroadcastButton(eventName, title, style);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewBroadcastButton)) {
            return false;
        }
        ReviewBroadcastButton reviewBroadcastButton = (ReviewBroadcastButton) other;
        return Intrinsics.areEqual(this.eventName, reviewBroadcastButton.eventName) && Intrinsics.areEqual(this.title, reviewBroadcastButton.title) && Intrinsics.areEqual(this.style, reviewBroadcastButton.style);
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    public final String getStyle() {
        return this.style;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.eventName.hashCode() * 31) + this.title.hashCode()) * 31) + this.style.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReviewBroadcastButton(eventName=" + this.eventName + ", title=" + this.title + ", style=" + this.style + ")";
    }
}
