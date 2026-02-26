package com.p130vk.sdk.api.ads.dto;

import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsUsers;", "", "accesses", "", "Lcom/vk/sdk/api/ads/dto/AdsAccesses;", "userId", "Lcom/vk/dto/common/id/UserId;", "(Ljava/util/List;Lcom/vk/dto/common/id/UserId;)V", "getAccesses", "()Ljava/util/List;", "getUserId", "()Lcom/vk/dto/common/id/UserId;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AdsUsers {

    @SerializedName("accesses")
    @NotNull
    private final List<AdsAccesses> accesses;

    @SerializedName(InsAccessToken.USER_ID)
    @NotNull
    private final UserId userId;

    public AdsUsers(@NotNull List<AdsAccesses> accesses, @NotNull UserId userId) {
        Intrinsics.checkNotNullParameter(accesses, "accesses");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.accesses = accesses;
        this.userId = userId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdsUsers copy$default(AdsUsers adsUsers, List list, UserId userId, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = adsUsers.accesses;
        }
        if ((i11 & 2) != 0) {
            userId = adsUsers.userId;
        }
        return adsUsers.copy(list, userId);
    }

    @NotNull
    public final List<AdsAccesses> component1() {
        return this.accesses;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final UserId getUserId() {
        return this.userId;
    }

    @NotNull
    public final AdsUsers copy(@NotNull List<AdsAccesses> accesses, @NotNull UserId userId) {
        Intrinsics.checkNotNullParameter(accesses, "accesses");
        Intrinsics.checkNotNullParameter(userId, "userId");
        return new AdsUsers(accesses, userId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdsUsers)) {
            return false;
        }
        AdsUsers adsUsers = (AdsUsers) other;
        return Intrinsics.areEqual(this.accesses, adsUsers.accesses) && Intrinsics.areEqual(this.userId, adsUsers.userId);
    }

    @NotNull
    public final List<AdsAccesses> getAccesses() {
        return this.accesses;
    }

    @NotNull
    public final UserId getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return (this.accesses.hashCode() * 31) + this.userId.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdsUsers(accesses=" + this.accesses + ", userId=" + this.userId + ")";
    }
}
