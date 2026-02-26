package com.p130vk.sdk.api.messages.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J~\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010¨\u00060"}, m57991d2 = {"Lcom/vk/sdk/api/messages/dto/MessagesChatSettingsAcl;", "", "canChangeInfo", "", "canChangeInviteLink", "canChangePin", "canInvite", "canPromoteUsers", "canSeeInviteLink", "canModerate", "canCopyChat", "canCall", "canUseMassMentions", "canChangeServiceType", "(ZZZZZZZZZZLjava/lang/Boolean;)V", "getCanCall", "()Z", "getCanChangeInfo", "getCanChangeInviteLink", "getCanChangePin", "getCanChangeServiceType", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCanCopyChat", "getCanInvite", "getCanModerate", "getCanPromoteUsers", "getCanSeeInviteLink", "getCanUseMassMentions", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ZZZZZZZZZZLjava/lang/Boolean;)Lcom/vk/sdk/api/messages/dto/MessagesChatSettingsAcl;", "equals", "other", "hashCode", "", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MessagesChatSettingsAcl {

    @SerializedName("can_call")
    private final boolean canCall;

    @SerializedName("can_change_info")
    private final boolean canChangeInfo;

    @SerializedName("can_change_invite_link")
    private final boolean canChangeInviteLink;

    @SerializedName("can_change_pin")
    private final boolean canChangePin;

    @SerializedName("can_change_service_type")
    @Nullable
    private final Boolean canChangeServiceType;

    @SerializedName("can_copy_chat")
    private final boolean canCopyChat;

    @SerializedName("can_invite")
    private final boolean canInvite;

    @SerializedName("can_moderate")
    private final boolean canModerate;

    @SerializedName("can_promote_users")
    private final boolean canPromoteUsers;

    @SerializedName("can_see_invite_link")
    private final boolean canSeeInviteLink;

    @SerializedName("can_use_mass_mentions")
    private final boolean canUseMassMentions;

    public MessagesChatSettingsAcl(boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z21, @Nullable Boolean bool) {
        this.canChangeInfo = z11;
        this.canChangeInviteLink = z12;
        this.canChangePin = z13;
        this.canInvite = z14;
        this.canPromoteUsers = z15;
        this.canSeeInviteLink = z16;
        this.canModerate = z17;
        this.canCopyChat = z18;
        this.canCall = z19;
        this.canUseMassMentions = z21;
        this.canChangeServiceType = bool;
    }

    public static /* synthetic */ MessagesChatSettingsAcl copy$default(MessagesChatSettingsAcl messagesChatSettingsAcl, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z21, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = messagesChatSettingsAcl.canChangeInfo;
        }
        if ((i11 & 2) != 0) {
            z12 = messagesChatSettingsAcl.canChangeInviteLink;
        }
        if ((i11 & 4) != 0) {
            z13 = messagesChatSettingsAcl.canChangePin;
        }
        if ((i11 & 8) != 0) {
            z14 = messagesChatSettingsAcl.canInvite;
        }
        if ((i11 & 16) != 0) {
            z15 = messagesChatSettingsAcl.canPromoteUsers;
        }
        if ((i11 & 32) != 0) {
            z16 = messagesChatSettingsAcl.canSeeInviteLink;
        }
        if ((i11 & 64) != 0) {
            z17 = messagesChatSettingsAcl.canModerate;
        }
        if ((i11 & 128) != 0) {
            z18 = messagesChatSettingsAcl.canCopyChat;
        }
        if ((i11 & 256) != 0) {
            z19 = messagesChatSettingsAcl.canCall;
        }
        if ((i11 & 512) != 0) {
            z21 = messagesChatSettingsAcl.canUseMassMentions;
        }
        if ((i11 & 1024) != 0) {
            bool = messagesChatSettingsAcl.canChangeServiceType;
        }
        boolean z22 = z21;
        Boolean bool2 = bool;
        boolean z23 = z18;
        boolean z24 = z19;
        boolean z25 = z16;
        boolean z26 = z17;
        boolean z27 = z15;
        boolean z28 = z13;
        return messagesChatSettingsAcl.copy(z11, z12, z28, z14, z27, z25, z26, z23, z24, z22, bool2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getCanChangeInfo() {
        return this.canChangeInfo;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getCanUseMassMentions() {
        return this.canUseMassMentions;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Boolean getCanChangeServiceType() {
        return this.canChangeServiceType;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getCanChangeInviteLink() {
        return this.canChangeInviteLink;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getCanChangePin() {
        return this.canChangePin;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getCanInvite() {
        return this.canInvite;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getCanPromoteUsers() {
        return this.canPromoteUsers;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getCanSeeInviteLink() {
        return this.canSeeInviteLink;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getCanModerate() {
        return this.canModerate;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getCanCopyChat() {
        return this.canCopyChat;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getCanCall() {
        return this.canCall;
    }

    @NotNull
    public final MessagesChatSettingsAcl copy(boolean canChangeInfo, boolean canChangeInviteLink, boolean canChangePin, boolean canInvite, boolean canPromoteUsers, boolean canSeeInviteLink, boolean canModerate, boolean canCopyChat, boolean canCall, boolean canUseMassMentions, @Nullable Boolean canChangeServiceType) {
        return new MessagesChatSettingsAcl(canChangeInfo, canChangeInviteLink, canChangePin, canInvite, canPromoteUsers, canSeeInviteLink, canModerate, canCopyChat, canCall, canUseMassMentions, canChangeServiceType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagesChatSettingsAcl)) {
            return false;
        }
        MessagesChatSettingsAcl messagesChatSettingsAcl = (MessagesChatSettingsAcl) other;
        return this.canChangeInfo == messagesChatSettingsAcl.canChangeInfo && this.canChangeInviteLink == messagesChatSettingsAcl.canChangeInviteLink && this.canChangePin == messagesChatSettingsAcl.canChangePin && this.canInvite == messagesChatSettingsAcl.canInvite && this.canPromoteUsers == messagesChatSettingsAcl.canPromoteUsers && this.canSeeInviteLink == messagesChatSettingsAcl.canSeeInviteLink && this.canModerate == messagesChatSettingsAcl.canModerate && this.canCopyChat == messagesChatSettingsAcl.canCopyChat && this.canCall == messagesChatSettingsAcl.canCall && this.canUseMassMentions == messagesChatSettingsAcl.canUseMassMentions && Intrinsics.areEqual(this.canChangeServiceType, messagesChatSettingsAcl.canChangeServiceType);
    }

    public final boolean getCanCall() {
        return this.canCall;
    }

    public final boolean getCanChangeInfo() {
        return this.canChangeInfo;
    }

    public final boolean getCanChangeInviteLink() {
        return this.canChangeInviteLink;
    }

    public final boolean getCanChangePin() {
        return this.canChangePin;
    }

    @Nullable
    public final Boolean getCanChangeServiceType() {
        return this.canChangeServiceType;
    }

    public final boolean getCanCopyChat() {
        return this.canCopyChat;
    }

    public final boolean getCanInvite() {
        return this.canInvite;
    }

    public final boolean getCanModerate() {
        return this.canModerate;
    }

    public final boolean getCanPromoteUsers() {
        return this.canPromoteUsers;
    }

    public final boolean getCanSeeInviteLink() {
        return this.canSeeInviteLink;
    }

    public final boolean getCanUseMassMentions() {
        return this.canUseMassMentions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v8, types: [boolean] */
    public int hashCode() {
        boolean z11 = this.canChangeInfo;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        ?? r22 = this.canChangeInviteLink;
        int i12 = r22;
        if (r22 != 0) {
            i12 = 1;
        }
        int i13 = (i11 + i12) * 31;
        ?? r23 = this.canChangePin;
        int i14 = r23;
        if (r23 != 0) {
            i14 = 1;
        }
        int i15 = (i13 + i14) * 31;
        ?? r24 = this.canInvite;
        int i16 = r24;
        if (r24 != 0) {
            i16 = 1;
        }
        int i17 = (i15 + i16) * 31;
        ?? r25 = this.canPromoteUsers;
        int i18 = r25;
        if (r25 != 0) {
            i18 = 1;
        }
        int i19 = (i17 + i18) * 31;
        ?? r26 = this.canSeeInviteLink;
        int i21 = r26;
        if (r26 != 0) {
            i21 = 1;
        }
        int i22 = (i19 + i21) * 31;
        ?? r27 = this.canModerate;
        int i23 = r27;
        if (r27 != 0) {
            i23 = 1;
        }
        int i24 = (i22 + i23) * 31;
        ?? r28 = this.canCopyChat;
        int i25 = r28;
        if (r28 != 0) {
            i25 = 1;
        }
        int i26 = (i24 + i25) * 31;
        ?? r29 = this.canCall;
        int i27 = r29;
        if (r29 != 0) {
            i27 = 1;
        }
        int i28 = (i26 + i27) * 31;
        boolean z12 = this.canUseMassMentions;
        int i29 = (i28 + (z12 ? 1 : z12 ? 1 : 0)) * 31;
        Boolean bool = this.canChangeServiceType;
        return i29 + (bool == null ? 0 : bool.hashCode());
    }

    @NotNull
    public String toString() {
        return "MessagesChatSettingsAcl(canChangeInfo=" + this.canChangeInfo + ", canChangeInviteLink=" + this.canChangeInviteLink + ", canChangePin=" + this.canChangePin + ", canInvite=" + this.canInvite + ", canPromoteUsers=" + this.canPromoteUsers + ", canSeeInviteLink=" + this.canSeeInviteLink + ", canModerate=" + this.canModerate + ", canCopyChat=" + this.canCopyChat + ", canCall=" + this.canCall + ", canUseMassMentions=" + this.canUseMassMentions + ", canChangeServiceType=" + this.canChangeServiceType + ")";
    }

    public /* synthetic */ MessagesChatSettingsAcl(boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z21, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, z12, z13, z14, z15, z16, z17, z18, z19, z21, (i11 & 1024) != 0 ? null : bool);
    }
}
