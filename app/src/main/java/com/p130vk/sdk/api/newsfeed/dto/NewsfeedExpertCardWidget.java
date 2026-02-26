package com.p130vk.sdk.api.newsfeed.dto;

import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.base.dto.BaseLinkButtonAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedExpertCardWidget;", "", "rating", "Lcom/vk/sdk/api/newsfeed/dto/NewsfeedExpertCardWidgetRating;", ShareConstants.SHARE_TITLE, "", "subtitle", "action", "Lcom/vk/sdk/api/base/dto/BaseLinkButtonAction;", "(Lcom/vk/sdk/api/newsfeed/dto/NewsfeedExpertCardWidgetRating;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseLinkButtonAction;)V", "getAction", "()Lcom/vk/sdk/api/base/dto/BaseLinkButtonAction;", "getRating", "()Lcom/vk/sdk/api/newsfeed/dto/NewsfeedExpertCardWidgetRating;", "getSubtitle", "()Ljava/lang/String;", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class NewsfeedExpertCardWidget {

    @SerializedName("action")
    @Nullable
    private final BaseLinkButtonAction action;

    @SerializedName("rating")
    @Nullable
    private final NewsfeedExpertCardWidgetRating rating;

    @SerializedName("subtitle")
    @Nullable
    private final String subtitle;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @Nullable
    private final String title;

    public NewsfeedExpertCardWidget() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ NewsfeedExpertCardWidget copy$default(NewsfeedExpertCardWidget newsfeedExpertCardWidget, NewsfeedExpertCardWidgetRating newsfeedExpertCardWidgetRating, String str, String str2, BaseLinkButtonAction baseLinkButtonAction, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            newsfeedExpertCardWidgetRating = newsfeedExpertCardWidget.rating;
        }
        if ((i11 & 2) != 0) {
            str = newsfeedExpertCardWidget.title;
        }
        if ((i11 & 4) != 0) {
            str2 = newsfeedExpertCardWidget.subtitle;
        }
        if ((i11 & 8) != 0) {
            baseLinkButtonAction = newsfeedExpertCardWidget.action;
        }
        return newsfeedExpertCardWidget.copy(newsfeedExpertCardWidgetRating, str, str2, baseLinkButtonAction);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final NewsfeedExpertCardWidgetRating getRating() {
        return this.rating;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final BaseLinkButtonAction getAction() {
        return this.action;
    }

    @NotNull
    public final NewsfeedExpertCardWidget copy(@Nullable NewsfeedExpertCardWidgetRating rating, @Nullable String title, @Nullable String subtitle, @Nullable BaseLinkButtonAction action) {
        return new NewsfeedExpertCardWidget(rating, title, subtitle, action);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewsfeedExpertCardWidget)) {
            return false;
        }
        NewsfeedExpertCardWidget newsfeedExpertCardWidget = (NewsfeedExpertCardWidget) other;
        return Intrinsics.areEqual(this.rating, newsfeedExpertCardWidget.rating) && Intrinsics.areEqual(this.title, newsfeedExpertCardWidget.title) && Intrinsics.areEqual(this.subtitle, newsfeedExpertCardWidget.subtitle) && Intrinsics.areEqual(this.action, newsfeedExpertCardWidget.action);
    }

    @Nullable
    public final BaseLinkButtonAction getAction() {
        return this.action;
    }

    @Nullable
    public final NewsfeedExpertCardWidgetRating getRating() {
        return this.rating;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        NewsfeedExpertCardWidgetRating newsfeedExpertCardWidgetRating = this.rating;
        int iHashCode = (newsfeedExpertCardWidgetRating == null ? 0 : newsfeedExpertCardWidgetRating.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        BaseLinkButtonAction baseLinkButtonAction = this.action;
        return iHashCode3 + (baseLinkButtonAction != null ? baseLinkButtonAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NewsfeedExpertCardWidget(rating=" + this.rating + ", title=" + this.title + ", subtitle=" + this.subtitle + ", action=" + this.action + ")";
    }

    public NewsfeedExpertCardWidget(@Nullable NewsfeedExpertCardWidgetRating newsfeedExpertCardWidgetRating, @Nullable String str, @Nullable String str2, @Nullable BaseLinkButtonAction baseLinkButtonAction) {
        this.rating = newsfeedExpertCardWidgetRating;
        this.title = str;
        this.subtitle = str2;
        this.action = baseLinkButtonAction;
    }

    public /* synthetic */ NewsfeedExpertCardWidget(NewsfeedExpertCardWidgetRating newsfeedExpertCardWidgetRating, String str, String str2, BaseLinkButtonAction baseLinkButtonAction, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : newsfeedExpertCardWidgetRating, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : baseLinkButtonAction);
    }
}
