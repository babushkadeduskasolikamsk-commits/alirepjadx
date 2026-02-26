package com.p130vk.sdk.api.base.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ<\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001b"}, m57991d2 = {"Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;", "", "count", "", "wallCount", "mailCount", "userReposted", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCount", "()I", "getMailCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUserReposted", "getWallCount", "component1", "component2", "component3", "component4", "copy", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BaseRepostsInfo {

    @SerializedName("count")
    private final int count;

    @SerializedName("mail_count")
    @Nullable
    private final Integer mailCount;

    @SerializedName("user_reposted")
    @Nullable
    private final Integer userReposted;

    @SerializedName("wall_count")
    @Nullable
    private final Integer wallCount;

    public BaseRepostsInfo(int i11, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3) {
        this.count = i11;
        this.wallCount = num;
        this.mailCount = num2;
        this.userReposted = num3;
    }

    public static /* synthetic */ BaseRepostsInfo copy$default(BaseRepostsInfo baseRepostsInfo, int i11, Integer num, Integer num2, Integer num3, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = baseRepostsInfo.count;
        }
        if ((i12 & 2) != 0) {
            num = baseRepostsInfo.wallCount;
        }
        if ((i12 & 4) != 0) {
            num2 = baseRepostsInfo.mailCount;
        }
        if ((i12 & 8) != 0) {
            num3 = baseRepostsInfo.userReposted;
        }
        return baseRepostsInfo.copy(i11, num, num2, num3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getWallCount() {
        return this.wallCount;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getMailCount() {
        return this.mailCount;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getUserReposted() {
        return this.userReposted;
    }

    @NotNull
    public final BaseRepostsInfo copy(int count, @Nullable Integer wallCount, @Nullable Integer mailCount, @Nullable Integer userReposted) {
        return new BaseRepostsInfo(count, wallCount, mailCount, userReposted);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseRepostsInfo)) {
            return false;
        }
        BaseRepostsInfo baseRepostsInfo = (BaseRepostsInfo) other;
        return this.count == baseRepostsInfo.count && Intrinsics.areEqual(this.wallCount, baseRepostsInfo.wallCount) && Intrinsics.areEqual(this.mailCount, baseRepostsInfo.mailCount) && Intrinsics.areEqual(this.userReposted, baseRepostsInfo.userReposted);
    }

    public final int getCount() {
        return this.count;
    }

    @Nullable
    public final Integer getMailCount() {
        return this.mailCount;
    }

    @Nullable
    public final Integer getUserReposted() {
        return this.userReposted;
    }

    @Nullable
    public final Integer getWallCount() {
        return this.wallCount;
    }

    public int hashCode() {
        int i11 = this.count * 31;
        Integer num = this.wallCount;
        int iHashCode = (i11 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.mailCount;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.userReposted;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BaseRepostsInfo(count=" + this.count + ", wallCount=" + this.wallCount + ", mailCount=" + this.mailCount + ", userReposted=" + this.userReposted + ")";
    }

    public /* synthetic */ BaseRepostsInfo(int i11, Integer num, Integer num2, Integer num3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, (i12 & 2) != 0 ? null : num, (i12 & 4) != 0 ? null : num2, (i12 & 8) != 0 ? null : num3);
    }
}
