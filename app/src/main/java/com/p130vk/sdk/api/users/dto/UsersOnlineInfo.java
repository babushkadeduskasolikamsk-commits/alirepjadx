package com.p130vk.sdk.api.users.dto;

import com.google.gson.annotations.SerializedName;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JT\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\b\u0010\u000fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0006\u0010\u000fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\rR\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, m57991d2 = {"Lcom/vk/sdk/api/users/dto/UsersOnlineInfo;", "", "visible", "", "lastSeen", "", "isOnline", "appId", "isMobile", "status", "Lcom/vk/sdk/api/users/dto/UsersOnlineInfo$Status;", "(ZLjava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/vk/sdk/api/users/dto/UsersOnlineInfo$Status;)V", "getAppId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLastSeen", "getStatus", "()Lcom/vk/sdk/api/users/dto/UsersOnlineInfo$Status;", "getVisible", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ZLjava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/vk/sdk/api/users/dto/UsersOnlineInfo$Status;)Lcom/vk/sdk/api/users/dto/UsersOnlineInfo;", "equals", "other", "hashCode", "toString", "", "Status", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UsersOnlineInfo {

    @SerializedName(CommonUrlParts.APP_ID)
    @Nullable
    private final Integer appId;

    @SerializedName("is_mobile")
    @Nullable
    private final Boolean isMobile;

    @SerializedName("is_online")
    @Nullable
    private final Boolean isOnline;

    @SerializedName("last_seen")
    @Nullable
    private final Integer lastSeen;

    @SerializedName("status")
    @Nullable
    private final Status status;

    @SerializedName("visible")
    private final boolean visible;

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m57991d2 = {"Lcom/vk/sdk/api/users/dto/UsersOnlineInfo$Status;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "RECENTLY", "LAST_WEEK", "LAST_MONTH", "LONG_AGO", "NOT_SHOW", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public enum Status {
        RECENTLY("recently"),
        LAST_WEEK("last_week"),
        LAST_MONTH("last_month"),
        LONG_AGO("long_ago"),
        NOT_SHOW("not_show");


        @NotNull
        private final String value;

        Status(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public UsersOnlineInfo(boolean z11, @Nullable Integer num, @Nullable Boolean bool, @Nullable Integer num2, @Nullable Boolean bool2, @Nullable Status status) {
        this.visible = z11;
        this.lastSeen = num;
        this.isOnline = bool;
        this.appId = num2;
        this.isMobile = bool2;
        this.status = status;
    }

    public static /* synthetic */ UsersOnlineInfo copy$default(UsersOnlineInfo usersOnlineInfo, boolean z11, Integer num, Boolean bool, Integer num2, Boolean bool2, Status status, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = usersOnlineInfo.visible;
        }
        if ((i11 & 2) != 0) {
            num = usersOnlineInfo.lastSeen;
        }
        if ((i11 & 4) != 0) {
            bool = usersOnlineInfo.isOnline;
        }
        if ((i11 & 8) != 0) {
            num2 = usersOnlineInfo.appId;
        }
        if ((i11 & 16) != 0) {
            bool2 = usersOnlineInfo.isMobile;
        }
        if ((i11 & 32) != 0) {
            status = usersOnlineInfo.status;
        }
        Boolean bool3 = bool2;
        Status status2 = status;
        return usersOnlineInfo.copy(z11, num, bool, num2, bool3, status2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getLastSeen() {
        return this.lastSeen;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Boolean getIsOnline() {
        return this.isOnline;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getAppId() {
        return this.appId;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Boolean getIsMobile() {
        return this.isMobile;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    @NotNull
    public final UsersOnlineInfo copy(boolean visible, @Nullable Integer lastSeen, @Nullable Boolean isOnline, @Nullable Integer appId, @Nullable Boolean isMobile, @Nullable Status status) {
        return new UsersOnlineInfo(visible, lastSeen, isOnline, appId, isMobile, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsersOnlineInfo)) {
            return false;
        }
        UsersOnlineInfo usersOnlineInfo = (UsersOnlineInfo) other;
        return this.visible == usersOnlineInfo.visible && Intrinsics.areEqual(this.lastSeen, usersOnlineInfo.lastSeen) && Intrinsics.areEqual(this.isOnline, usersOnlineInfo.isOnline) && Intrinsics.areEqual(this.appId, usersOnlineInfo.appId) && Intrinsics.areEqual(this.isMobile, usersOnlineInfo.isMobile) && this.status == usersOnlineInfo.status;
    }

    @Nullable
    public final Integer getAppId() {
        return this.appId;
    }

    @Nullable
    public final Integer getLastSeen() {
        return this.lastSeen;
    }

    @Nullable
    public final Status getStatus() {
        return this.status;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    public int hashCode() {
        boolean z11 = this.visible;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        Integer num = this.lastSeen;
        int iHashCode = (i11 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.isOnline;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.appId;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool2 = this.isMobile;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Status status = this.status;
        return iHashCode4 + (status != null ? status.hashCode() : 0);
    }

    @Nullable
    public final Boolean isMobile() {
        return this.isMobile;
    }

    @Nullable
    public final Boolean isOnline() {
        return this.isOnline;
    }

    @NotNull
    public String toString() {
        return "UsersOnlineInfo(visible=" + this.visible + ", lastSeen=" + this.lastSeen + ", isOnline=" + this.isOnline + ", appId=" + this.appId + ", isMobile=" + this.isMobile + ", status=" + this.status + ")";
    }

    public /* synthetic */ UsersOnlineInfo(boolean z11, Integer num, Boolean bool, Integer num2, Boolean bool2, Status status, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : bool, (i11 & 8) != 0 ? null : num2, (i11 & 16) != 0 ? null : bool2, (i11 & 32) != 0 ? null : status);
    }
}
