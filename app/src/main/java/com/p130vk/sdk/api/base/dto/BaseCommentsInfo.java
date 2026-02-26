package com.p130vk.sdk.api.base.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.wall.dto.WallWallpostCommentsDonut;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003JV\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0007HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, m57991d2 = {"Lcom/vk/sdk/api/base/dto/BaseCommentsInfo;", "", "canPost", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "canOpen", "canClose", "count", "", "groupsCanPost", "", "donut", "Lcom/vk/sdk/api/wall/dto/WallWallpostCommentsDonut;", "(Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/vk/sdk/api/wall/dto/WallWallpostCommentsDonut;)V", "getCanClose", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getCanOpen", "getCanPost", "getCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDonut", "()Lcom/vk/sdk/api/wall/dto/WallWallpostCommentsDonut;", "getGroupsCanPost", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/vk/sdk/api/wall/dto/WallWallpostCommentsDonut;)Lcom/vk/sdk/api/base/dto/BaseCommentsInfo;", "equals", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BaseCommentsInfo {

    @SerializedName("can_close")
    @Nullable
    private final BaseBoolInt canClose;

    @SerializedName("can_open")
    @Nullable
    private final BaseBoolInt canOpen;

    @SerializedName("can_post")
    @Nullable
    private final BaseBoolInt canPost;

    @SerializedName("count")
    @Nullable
    private final Integer count;

    @SerializedName("donut")
    @Nullable
    private final WallWallpostCommentsDonut donut;

    @SerializedName("groups_can_post")
    @Nullable
    private final Boolean groupsCanPost;

    public BaseCommentsInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ BaseCommentsInfo copy$default(BaseCommentsInfo baseCommentsInfo, BaseBoolInt baseBoolInt, BaseBoolInt baseBoolInt2, BaseBoolInt baseBoolInt3, Integer num, Boolean bool, WallWallpostCommentsDonut wallWallpostCommentsDonut, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            baseBoolInt = baseCommentsInfo.canPost;
        }
        if ((i11 & 2) != 0) {
            baseBoolInt2 = baseCommentsInfo.canOpen;
        }
        if ((i11 & 4) != 0) {
            baseBoolInt3 = baseCommentsInfo.canClose;
        }
        if ((i11 & 8) != 0) {
            num = baseCommentsInfo.count;
        }
        if ((i11 & 16) != 0) {
            bool = baseCommentsInfo.groupsCanPost;
        }
        if ((i11 & 32) != 0) {
            wallWallpostCommentsDonut = baseCommentsInfo.donut;
        }
        Boolean bool2 = bool;
        WallWallpostCommentsDonut wallWallpostCommentsDonut2 = wallWallpostCommentsDonut;
        return baseCommentsInfo.copy(baseBoolInt, baseBoolInt2, baseBoolInt3, num, bool2, wallWallpostCommentsDonut2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final BaseBoolInt getCanPost() {
        return this.canPost;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final BaseBoolInt getCanOpen() {
        return this.canOpen;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final BaseBoolInt getCanClose() {
        return this.canClose;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getCount() {
        return this.count;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Boolean getGroupsCanPost() {
        return this.groupsCanPost;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final WallWallpostCommentsDonut getDonut() {
        return this.donut;
    }

    @NotNull
    public final BaseCommentsInfo copy(@Nullable BaseBoolInt canPost, @Nullable BaseBoolInt canOpen, @Nullable BaseBoolInt canClose, @Nullable Integer count, @Nullable Boolean groupsCanPost, @Nullable WallWallpostCommentsDonut donut) {
        return new BaseCommentsInfo(canPost, canOpen, canClose, count, groupsCanPost, donut);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseCommentsInfo)) {
            return false;
        }
        BaseCommentsInfo baseCommentsInfo = (BaseCommentsInfo) other;
        return this.canPost == baseCommentsInfo.canPost && this.canOpen == baseCommentsInfo.canOpen && this.canClose == baseCommentsInfo.canClose && Intrinsics.areEqual(this.count, baseCommentsInfo.count) && Intrinsics.areEqual(this.groupsCanPost, baseCommentsInfo.groupsCanPost) && Intrinsics.areEqual(this.donut, baseCommentsInfo.donut);
    }

    @Nullable
    public final BaseBoolInt getCanClose() {
        return this.canClose;
    }

    @Nullable
    public final BaseBoolInt getCanOpen() {
        return this.canOpen;
    }

    @Nullable
    public final BaseBoolInt getCanPost() {
        return this.canPost;
    }

    @Nullable
    public final Integer getCount() {
        return this.count;
    }

    @Nullable
    public final WallWallpostCommentsDonut getDonut() {
        return this.donut;
    }

    @Nullable
    public final Boolean getGroupsCanPost() {
        return this.groupsCanPost;
    }

    public int hashCode() {
        BaseBoolInt baseBoolInt = this.canPost;
        int iHashCode = (baseBoolInt == null ? 0 : baseBoolInt.hashCode()) * 31;
        BaseBoolInt baseBoolInt2 = this.canOpen;
        int iHashCode2 = (iHashCode + (baseBoolInt2 == null ? 0 : baseBoolInt2.hashCode())) * 31;
        BaseBoolInt baseBoolInt3 = this.canClose;
        int iHashCode3 = (iHashCode2 + (baseBoolInt3 == null ? 0 : baseBoolInt3.hashCode())) * 31;
        Integer num = this.count;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.groupsCanPost;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        WallWallpostCommentsDonut wallWallpostCommentsDonut = this.donut;
        return iHashCode5 + (wallWallpostCommentsDonut != null ? wallWallpostCommentsDonut.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BaseCommentsInfo(canPost=" + this.canPost + ", canOpen=" + this.canOpen + ", canClose=" + this.canClose + ", count=" + this.count + ", groupsCanPost=" + this.groupsCanPost + ", donut=" + this.donut + ")";
    }

    public BaseCommentsInfo(@Nullable BaseBoolInt baseBoolInt, @Nullable BaseBoolInt baseBoolInt2, @Nullable BaseBoolInt baseBoolInt3, @Nullable Integer num, @Nullable Boolean bool, @Nullable WallWallpostCommentsDonut wallWallpostCommentsDonut) {
        this.canPost = baseBoolInt;
        this.canOpen = baseBoolInt2;
        this.canClose = baseBoolInt3;
        this.count = num;
        this.groupsCanPost = bool;
        this.donut = wallWallpostCommentsDonut;
    }

    public /* synthetic */ BaseCommentsInfo(BaseBoolInt baseBoolInt, BaseBoolInt baseBoolInt2, BaseBoolInt baseBoolInt3, Integer num, Boolean bool, WallWallpostCommentsDonut wallWallpostCommentsDonut, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : baseBoolInt, (i11 & 2) != 0 ? null : baseBoolInt2, (i11 & 4) != 0 ? null : baseBoolInt3, (i11 & 8) != 0 ? null : num, (i11 & 16) != 0 ? null : bool, (i11 & 32) != 0 ? null : wallWallpostCommentsDonut);
    }
}
