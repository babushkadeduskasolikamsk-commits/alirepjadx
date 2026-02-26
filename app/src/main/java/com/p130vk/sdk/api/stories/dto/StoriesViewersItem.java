package com.p130vk.sdk.api.stories.dto;

import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.users.dto.UsersUserFull;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m57991d2 = {"Lcom/vk/sdk/api/stories/dto/StoriesViewersItem;", "", "isLiked", "", "userId", "Lcom/vk/dto/common/id/UserId;", DictionaryKeys.V2_USER, "Lcom/vk/sdk/api/users/dto/UsersUserFull;", "(ZLcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/users/dto/UsersUserFull;)V", "()Z", "getUser", "()Lcom/vk/sdk/api/users/dto/UsersUserFull;", "getUserId", "()Lcom/vk/dto/common/id/UserId;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StoriesViewersItem {

    @SerializedName("is_liked")
    private final boolean isLiked;

    @SerializedName(DictionaryKeys.V2_USER)
    @Nullable
    private final UsersUserFull user;

    @SerializedName(InsAccessToken.USER_ID)
    @NotNull
    private final UserId userId;

    public StoriesViewersItem(boolean z11, @NotNull UserId userId, @Nullable UsersUserFull usersUserFull) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.isLiked = z11;
        this.userId = userId;
        this.user = usersUserFull;
    }

    public static /* synthetic */ StoriesViewersItem copy$default(StoriesViewersItem storiesViewersItem, boolean z11, UserId userId, UsersUserFull usersUserFull, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = storiesViewersItem.isLiked;
        }
        if ((i11 & 2) != 0) {
            userId = storiesViewersItem.userId;
        }
        if ((i11 & 4) != 0) {
            usersUserFull = storiesViewersItem.user;
        }
        return storiesViewersItem.copy(z11, userId, usersUserFull);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsLiked() {
        return this.isLiked;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final UserId getUserId() {
        return this.userId;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final UsersUserFull getUser() {
        return this.user;
    }

    @NotNull
    public final StoriesViewersItem copy(boolean isLiked, @NotNull UserId userId, @Nullable UsersUserFull user) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return new StoriesViewersItem(isLiked, userId, user);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoriesViewersItem)) {
            return false;
        }
        StoriesViewersItem storiesViewersItem = (StoriesViewersItem) other;
        return this.isLiked == storiesViewersItem.isLiked && Intrinsics.areEqual(this.userId, storiesViewersItem.userId) && Intrinsics.areEqual(this.user, storiesViewersItem.user);
    }

    @Nullable
    public final UsersUserFull getUser() {
        return this.user;
    }

    @NotNull
    public final UserId getUserId() {
        return this.userId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z11 = this.isLiked;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int iHashCode = ((r02 * 31) + this.userId.hashCode()) * 31;
        UsersUserFull usersUserFull = this.user;
        return iHashCode + (usersUserFull == null ? 0 : usersUserFull.hashCode());
    }

    public final boolean isLiked() {
        return this.isLiked;
    }

    @NotNull
    public String toString() {
        return "StoriesViewersItem(isLiked=" + this.isLiked + ", userId=" + this.userId + ", user=" + this.user + ")";
    }

    public /* synthetic */ StoriesViewersItem(boolean z11, UserId userId, UsersUserFull usersUserFull, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, userId, (i11 & 4) != 0 ? null : usersUserFull);
    }
}
