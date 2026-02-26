package com.p130vk.sdk.api.base.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, m57991d2 = {"Lcom/vk/sdk/api/base/dto/BaseLikesInfo;", "", "canLike", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "count", "", "userLikes", "canPublish", "(Lcom/vk/sdk/api/base/dto/BaseBoolInt;IILcom/vk/sdk/api/base/dto/BaseBoolInt;)V", "getCanLike", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getCanPublish", "getCount", "()I", "getUserLikes", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BaseLikesInfo {

    @SerializedName("can_like")
    @NotNull
    private final BaseBoolInt canLike;

    @SerializedName("can_publish")
    @Nullable
    private final BaseBoolInt canPublish;

    @SerializedName("count")
    private final int count;

    @SerializedName("user_likes")
    private final int userLikes;

    public BaseLikesInfo(@NotNull BaseBoolInt canLike, int i11, int i12, @Nullable BaseBoolInt baseBoolInt) {
        Intrinsics.checkNotNullParameter(canLike, "canLike");
        this.canLike = canLike;
        this.count = i11;
        this.userLikes = i12;
        this.canPublish = baseBoolInt;
    }

    public static /* synthetic */ BaseLikesInfo copy$default(BaseLikesInfo baseLikesInfo, BaseBoolInt baseBoolInt, int i11, int i12, BaseBoolInt baseBoolInt2, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            baseBoolInt = baseLikesInfo.canLike;
        }
        if ((i13 & 2) != 0) {
            i11 = baseLikesInfo.count;
        }
        if ((i13 & 4) != 0) {
            i12 = baseLikesInfo.userLikes;
        }
        if ((i13 & 8) != 0) {
            baseBoolInt2 = baseLikesInfo.canPublish;
        }
        return baseLikesInfo.copy(baseBoolInt, i11, i12, baseBoolInt2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final BaseBoolInt getCanLike() {
        return this.canLike;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* renamed from: component3, reason: from getter */
    public final int getUserLikes() {
        return this.userLikes;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final BaseBoolInt getCanPublish() {
        return this.canPublish;
    }

    @NotNull
    public final BaseLikesInfo copy(@NotNull BaseBoolInt canLike, int count, int userLikes, @Nullable BaseBoolInt canPublish) {
        Intrinsics.checkNotNullParameter(canLike, "canLike");
        return new BaseLikesInfo(canLike, count, userLikes, canPublish);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseLikesInfo)) {
            return false;
        }
        BaseLikesInfo baseLikesInfo = (BaseLikesInfo) other;
        return this.canLike == baseLikesInfo.canLike && this.count == baseLikesInfo.count && this.userLikes == baseLikesInfo.userLikes && this.canPublish == baseLikesInfo.canPublish;
    }

    @NotNull
    public final BaseBoolInt getCanLike() {
        return this.canLike;
    }

    @Nullable
    public final BaseBoolInt getCanPublish() {
        return this.canPublish;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getUserLikes() {
        return this.userLikes;
    }

    public int hashCode() {
        int iHashCode = ((((this.canLike.hashCode() * 31) + this.count) * 31) + this.userLikes) * 31;
        BaseBoolInt baseBoolInt = this.canPublish;
        return iHashCode + (baseBoolInt == null ? 0 : baseBoolInt.hashCode());
    }

    @NotNull
    public String toString() {
        return "BaseLikesInfo(canLike=" + this.canLike + ", count=" + this.count + ", userLikes=" + this.userLikes + ", canPublish=" + this.canPublish + ")";
    }

    public /* synthetic */ BaseLikesInfo(BaseBoolInt baseBoolInt, int i11, int i12, BaseBoolInt baseBoolInt2, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(baseBoolInt, i11, i12, (i13 & 8) != 0 ? null : baseBoolInt2);
    }
}
