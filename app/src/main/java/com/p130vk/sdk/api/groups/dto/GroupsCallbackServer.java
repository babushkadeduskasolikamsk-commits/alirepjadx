package com.p130vk.sdk.api.groups.dto;

import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001!B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\""}, m57991d2 = {"Lcom/vk/sdk/api/groups/dto/GroupsCallbackServer;", "", "id", "", ShareConstants.SHARE_TITLE, "", "creatorId", "url", "secretKey", "status", "Lcom/vk/sdk/api/groups/dto/GroupsCallbackServer$Status;", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/groups/dto/GroupsCallbackServer$Status;)V", "getCreatorId", "()I", "getId", "getSecretKey", "()Ljava/lang/String;", "getStatus", "()Lcom/vk/sdk/api/groups/dto/GroupsCallbackServer$Status;", "getTitle", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "Status", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GroupsCallbackServer {

    @SerializedName("creator_id")
    private final int creatorId;

    @SerializedName("id")
    private final int id;

    @SerializedName("secret_key")
    @NotNull
    private final String secretKey;

    @SerializedName("status")
    @NotNull
    private final Status status;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    @SerializedName("url")
    @NotNull
    private final String url;

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lcom/vk/sdk/api/groups/dto/GroupsCallbackServer$Status;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "UNCONFIGURED", "FAILED", "WAIT", "OK", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public enum Status {
        UNCONFIGURED("unconfigured"),
        FAILED("failed"),
        WAIT("wait"),
        OK("ok");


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

    public GroupsCallbackServer(int i11, @NotNull String title, int i12, @NotNull String url, @NotNull String secretKey, @NotNull Status status) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = i11;
        this.title = title;
        this.creatorId = i12;
        this.url = url;
        this.secretKey = secretKey;
        this.status = status;
    }

    public static /* synthetic */ GroupsCallbackServer copy$default(GroupsCallbackServer groupsCallbackServer, int i11, String str, int i12, String str2, String str3, Status status, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = groupsCallbackServer.id;
        }
        if ((i13 & 2) != 0) {
            str = groupsCallbackServer.title;
        }
        if ((i13 & 4) != 0) {
            i12 = groupsCallbackServer.creatorId;
        }
        if ((i13 & 8) != 0) {
            str2 = groupsCallbackServer.url;
        }
        if ((i13 & 16) != 0) {
            str3 = groupsCallbackServer.secretKey;
        }
        if ((i13 & 32) != 0) {
            status = groupsCallbackServer.status;
        }
        String str4 = str3;
        Status status2 = status;
        return groupsCallbackServer.copy(i11, str, i12, str2, str4, status2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final int getCreatorId() {
        return this.creatorId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getSecretKey() {
        return this.secretKey;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    @NotNull
    public final GroupsCallbackServer copy(int id2, @NotNull String title, int creatorId, @NotNull String url, @NotNull String secretKey, @NotNull Status status) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(status, "status");
        return new GroupsCallbackServer(id2, title, creatorId, url, secretKey, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupsCallbackServer)) {
            return false;
        }
        GroupsCallbackServer groupsCallbackServer = (GroupsCallbackServer) other;
        return this.id == groupsCallbackServer.id && Intrinsics.areEqual(this.title, groupsCallbackServer.title) && this.creatorId == groupsCallbackServer.creatorId && Intrinsics.areEqual(this.url, groupsCallbackServer.url) && Intrinsics.areEqual(this.secretKey, groupsCallbackServer.secretKey) && this.status == groupsCallbackServer.status;
    }

    public final int getCreatorId() {
        return this.creatorId;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getSecretKey() {
        return this.secretKey;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((((this.id * 31) + this.title.hashCode()) * 31) + this.creatorId) * 31) + this.url.hashCode()) * 31) + this.secretKey.hashCode()) * 31) + this.status.hashCode();
    }

    @NotNull
    public String toString() {
        return "GroupsCallbackServer(id=" + this.id + ", title=" + this.title + ", creatorId=" + this.creatorId + ", url=" + this.url + ", secretKey=" + this.secretKey + ", status=" + this.status + ")";
    }
}
