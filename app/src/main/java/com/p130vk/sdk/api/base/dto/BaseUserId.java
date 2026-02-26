package com.p130vk.sdk.api.base.dto;

import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m57991d2 = {"Lcom/vk/sdk/api/base/dto/BaseUserId;", "", "userId", "Lcom/vk/dto/common/id/UserId;", "(Lcom/vk/dto/common/id/UserId;)V", "getUserId", "()Lcom/vk/dto/common/id/UserId;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BaseUserId {

    @SerializedName(InsAccessToken.USER_ID)
    @Nullable
    private final UserId userId;

    public BaseUserId() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ BaseUserId copy$default(BaseUserId baseUserId, UserId userId, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            userId = baseUserId.userId;
        }
        return baseUserId.copy(userId);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final UserId getUserId() {
        return this.userId;
    }

    @NotNull
    public final BaseUserId copy(@Nullable UserId userId) {
        return new BaseUserId(userId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BaseUserId) && Intrinsics.areEqual(this.userId, ((BaseUserId) other).userId);
    }

    @Nullable
    public final UserId getUserId() {
        return this.userId;
    }

    public int hashCode() {
        UserId userId = this.userId;
        if (userId == null) {
            return 0;
        }
        return userId.hashCode();
    }

    @NotNull
    public String toString() {
        return "BaseUserId(userId=" + this.userId + ")";
    }

    public BaseUserId(@Nullable UserId userId) {
        this.userId = userId;
    }

    public /* synthetic */ BaseUserId(UserId userId, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : userId);
    }
}
