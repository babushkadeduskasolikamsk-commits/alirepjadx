package com.p130vk.sdk.api.messages.dto;

import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.extension.UCCore;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.base.dto.BaseLinkButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010(\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010/\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0098\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\u00052\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0007HÖ\u0001J\t\u00106\u001a\u00020\fHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0010\u0010\u0019R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0011\u0010\u0019R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\r\u0010\u0019R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b!\u0010\u001dR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00067"}, m57991d2 = {"Lcom/vk/sdk/api/messages/dto/MessagesChatPreview;", "", "adminId", "Lcom/vk/dto/common/id/UserId;", "joined", "", "localId", "", "members", "", "membersCount", ShareConstants.SHARE_TITLE, "", "isMember", "photo", "Lcom/vk/sdk/api/messages/dto/MessagesChatSettingsPhoto;", "isDon", "isGroupChannel", "button", "Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "(Lcom/vk/dto/common/id/UserId;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lcom/vk/sdk/api/messages/dto/MessagesChatSettingsPhoto;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/vk/sdk/api/base/dto/BaseLinkButton;)V", "getAdminId", "()Lcom/vk/dto/common/id/UserId;", "getButton", "()Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getJoined", "getLocalId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMembers", "()Ljava/util/List;", "getMembersCount", "getPhoto", "()Lcom/vk/sdk/api/messages/dto/MessagesChatSettingsPhoto;", "getTitle", "()Ljava/lang/String;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/vk/dto/common/id/UserId;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lcom/vk/sdk/api/messages/dto/MessagesChatSettingsPhoto;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/vk/sdk/api/base/dto/BaseLinkButton;)Lcom/vk/sdk/api/messages/dto/MessagesChatPreview;", "equals", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MessagesChatPreview {

    @SerializedName("admin_id")
    @Nullable
    private final UserId adminId;

    @SerializedName("button")
    @Nullable
    private final BaseLinkButton button;

    @SerializedName("is_don")
    @Nullable
    private final Boolean isDon;

    @SerializedName("is_group_channel")
    @Nullable
    private final Boolean isGroupChannel;

    @SerializedName("is_member")
    @Nullable
    private final Boolean isMember;

    @SerializedName("joined")
    @Nullable
    private final Boolean joined;

    @SerializedName("local_id")
    @Nullable
    private final Integer localId;

    @SerializedName("members")
    @Nullable
    private final List<UserId> members;

    @SerializedName("members_count")
    @Nullable
    private final Integer membersCount;

    @SerializedName("photo")
    @Nullable
    private final MessagesChatSettingsPhoto photo;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @Nullable
    private final String title;

    public MessagesChatPreview() {
        this(null, null, null, null, null, null, null, null, null, null, null, UCCore.SPEEDUP_DEXOPT_POLICY_ALL, null);
    }

    public static /* synthetic */ MessagesChatPreview copy$default(MessagesChatPreview messagesChatPreview, UserId userId, Boolean bool, Integer num, List list, Integer num2, String str, Boolean bool2, MessagesChatSettingsPhoto messagesChatSettingsPhoto, Boolean bool3, Boolean bool4, BaseLinkButton baseLinkButton, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            userId = messagesChatPreview.adminId;
        }
        if ((i11 & 2) != 0) {
            bool = messagesChatPreview.joined;
        }
        if ((i11 & 4) != 0) {
            num = messagesChatPreview.localId;
        }
        if ((i11 & 8) != 0) {
            list = messagesChatPreview.members;
        }
        if ((i11 & 16) != 0) {
            num2 = messagesChatPreview.membersCount;
        }
        if ((i11 & 32) != 0) {
            str = messagesChatPreview.title;
        }
        if ((i11 & 64) != 0) {
            bool2 = messagesChatPreview.isMember;
        }
        if ((i11 & 128) != 0) {
            messagesChatSettingsPhoto = messagesChatPreview.photo;
        }
        if ((i11 & 256) != 0) {
            bool3 = messagesChatPreview.isDon;
        }
        if ((i11 & 512) != 0) {
            bool4 = messagesChatPreview.isGroupChannel;
        }
        if ((i11 & 1024) != 0) {
            baseLinkButton = messagesChatPreview.button;
        }
        Boolean bool5 = bool4;
        BaseLinkButton baseLinkButton2 = baseLinkButton;
        MessagesChatSettingsPhoto messagesChatSettingsPhoto2 = messagesChatSettingsPhoto;
        Boolean bool6 = bool3;
        String str2 = str;
        Boolean bool7 = bool2;
        Integer num3 = num2;
        Integer num4 = num;
        return messagesChatPreview.copy(userId, bool, num4, list, num3, str2, bool7, messagesChatSettingsPhoto2, bool6, bool5, baseLinkButton2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final UserId getAdminId() {
        return this.adminId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Boolean getIsGroupChannel() {
        return this.isGroupChannel;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final BaseLinkButton getButton() {
        return this.button;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Boolean getJoined() {
        return this.joined;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getLocalId() {
        return this.localId;
    }

    @Nullable
    public final List<UserId> component4() {
        return this.members;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Integer getMembersCount() {
        return this.membersCount;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Boolean getIsMember() {
        return this.isMember;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final MessagesChatSettingsPhoto getPhoto() {
        return this.photo;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Boolean getIsDon() {
        return this.isDon;
    }

    @NotNull
    public final MessagesChatPreview copy(@Nullable UserId adminId, @Nullable Boolean joined, @Nullable Integer localId, @Nullable List<UserId> members, @Nullable Integer membersCount, @Nullable String title, @Nullable Boolean isMember, @Nullable MessagesChatSettingsPhoto photo, @Nullable Boolean isDon, @Nullable Boolean isGroupChannel, @Nullable BaseLinkButton button) {
        return new MessagesChatPreview(adminId, joined, localId, members, membersCount, title, isMember, photo, isDon, isGroupChannel, button);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagesChatPreview)) {
            return false;
        }
        MessagesChatPreview messagesChatPreview = (MessagesChatPreview) other;
        return Intrinsics.areEqual(this.adminId, messagesChatPreview.adminId) && Intrinsics.areEqual(this.joined, messagesChatPreview.joined) && Intrinsics.areEqual(this.localId, messagesChatPreview.localId) && Intrinsics.areEqual(this.members, messagesChatPreview.members) && Intrinsics.areEqual(this.membersCount, messagesChatPreview.membersCount) && Intrinsics.areEqual(this.title, messagesChatPreview.title) && Intrinsics.areEqual(this.isMember, messagesChatPreview.isMember) && Intrinsics.areEqual(this.photo, messagesChatPreview.photo) && Intrinsics.areEqual(this.isDon, messagesChatPreview.isDon) && Intrinsics.areEqual(this.isGroupChannel, messagesChatPreview.isGroupChannel) && Intrinsics.areEqual(this.button, messagesChatPreview.button);
    }

    @Nullable
    public final UserId getAdminId() {
        return this.adminId;
    }

    @Nullable
    public final BaseLinkButton getButton() {
        return this.button;
    }

    @Nullable
    public final Boolean getJoined() {
        return this.joined;
    }

    @Nullable
    public final Integer getLocalId() {
        return this.localId;
    }

    @Nullable
    public final List<UserId> getMembers() {
        return this.members;
    }

    @Nullable
    public final Integer getMembersCount() {
        return this.membersCount;
    }

    @Nullable
    public final MessagesChatSettingsPhoto getPhoto() {
        return this.photo;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        UserId userId = this.adminId;
        int iHashCode = (userId == null ? 0 : userId.hashCode()) * 31;
        Boolean bool = this.joined;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.localId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<UserId> list = this.members;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.membersCount;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.title;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.isMember;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        MessagesChatSettingsPhoto messagesChatSettingsPhoto = this.photo;
        int iHashCode8 = (iHashCode7 + (messagesChatSettingsPhoto == null ? 0 : messagesChatSettingsPhoto.hashCode())) * 31;
        Boolean bool3 = this.isDon;
        int iHashCode9 = (iHashCode8 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isGroupChannel;
        int iHashCode10 = (iHashCode9 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        BaseLinkButton baseLinkButton = this.button;
        return iHashCode10 + (baseLinkButton != null ? baseLinkButton.hashCode() : 0);
    }

    @Nullable
    public final Boolean isDon() {
        return this.isDon;
    }

    @Nullable
    public final Boolean isGroupChannel() {
        return this.isGroupChannel;
    }

    @Nullable
    public final Boolean isMember() {
        return this.isMember;
    }

    @NotNull
    public String toString() {
        return "MessagesChatPreview(adminId=" + this.adminId + ", joined=" + this.joined + ", localId=" + this.localId + ", members=" + this.members + ", membersCount=" + this.membersCount + ", title=" + this.title + ", isMember=" + this.isMember + ", photo=" + this.photo + ", isDon=" + this.isDon + ", isGroupChannel=" + this.isGroupChannel + ", button=" + this.button + ")";
    }

    public MessagesChatPreview(@Nullable UserId userId, @Nullable Boolean bool, @Nullable Integer num, @Nullable List<UserId> list, @Nullable Integer num2, @Nullable String str, @Nullable Boolean bool2, @Nullable MessagesChatSettingsPhoto messagesChatSettingsPhoto, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable BaseLinkButton baseLinkButton) {
        this.adminId = userId;
        this.joined = bool;
        this.localId = num;
        this.members = list;
        this.membersCount = num2;
        this.title = str;
        this.isMember = bool2;
        this.photo = messagesChatSettingsPhoto;
        this.isDon = bool3;
        this.isGroupChannel = bool4;
        this.button = baseLinkButton;
    }

    public /* synthetic */ MessagesChatPreview(UserId userId, Boolean bool, Integer num, List list, Integer num2, String str, Boolean bool2, MessagesChatSettingsPhoto messagesChatSettingsPhoto, Boolean bool3, Boolean bool4, BaseLinkButton baseLinkButton, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : userId, (i11 & 2) != 0 ? null : bool, (i11 & 4) != 0 ? null : num, (i11 & 8) != 0 ? null : list, (i11 & 16) != 0 ? null : num2, (i11 & 32) != 0 ? null : str, (i11 & 64) != 0 ? null : bool2, (i11 & 128) != 0 ? null : messagesChatSettingsPhoto, (i11 & 256) != 0 ? null : bool3, (i11 & 512) != 0 ? null : bool4, (i11 & 1024) != 0 ? null : baseLinkButton);
    }
}
