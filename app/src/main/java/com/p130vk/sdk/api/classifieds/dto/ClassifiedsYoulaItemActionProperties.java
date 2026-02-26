package com.p130vk.sdk.api.classifieds.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\rJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010JZ\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u000bHÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\f\u0010\u0010R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016¨\u0006("}, m57991d2 = {"Lcom/vk/sdk/api/classifieds/dto/ClassifiedsYoulaItemActionProperties;", "", "ownerId", "Lcom/vk/dto/common/id/UserId;", "hash", "", "phoneEnabled", "", "messageEnabled", "messageWallitemId", "messageChatId", "", "isIncomplete", "(Lcom/vk/dto/common/id/UserId;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getHash", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMessageChatId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMessageEnabled", "()Z", "getMessageWallitemId", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getPhoneEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/vk/dto/common/id/UserId;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/vk/sdk/api/classifieds/dto/ClassifiedsYoulaItemActionProperties;", "equals", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ClassifiedsYoulaItemActionProperties {

    @SerializedName("hash")
    @NotNull
    private final String hash;

    @SerializedName("is_incomplete")
    @Nullable
    private final Boolean isIncomplete;

    @SerializedName("message_chat_id")
    @Nullable
    private final Integer messageChatId;

    @SerializedName("message_enabled")
    private final boolean messageEnabled;

    @SerializedName("message_wallitem_id")
    @Nullable
    private final String messageWallitemId;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @NotNull
    private final UserId ownerId;

    @SerializedName("phone_enabled")
    private final boolean phoneEnabled;

    public ClassifiedsYoulaItemActionProperties(@NotNull UserId ownerId, @NotNull String hash, boolean z11, boolean z12, @Nullable String str, @Nullable Integer num, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(hash, "hash");
        this.ownerId = ownerId;
        this.hash = hash;
        this.phoneEnabled = z11;
        this.messageEnabled = z12;
        this.messageWallitemId = str;
        this.messageChatId = num;
        this.isIncomplete = bool;
    }

    public static /* synthetic */ ClassifiedsYoulaItemActionProperties copy$default(ClassifiedsYoulaItemActionProperties classifiedsYoulaItemActionProperties, UserId userId, String str, boolean z11, boolean z12, String str2, Integer num, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            userId = classifiedsYoulaItemActionProperties.ownerId;
        }
        if ((i11 & 2) != 0) {
            str = classifiedsYoulaItemActionProperties.hash;
        }
        if ((i11 & 4) != 0) {
            z11 = classifiedsYoulaItemActionProperties.phoneEnabled;
        }
        if ((i11 & 8) != 0) {
            z12 = classifiedsYoulaItemActionProperties.messageEnabled;
        }
        if ((i11 & 16) != 0) {
            str2 = classifiedsYoulaItemActionProperties.messageWallitemId;
        }
        if ((i11 & 32) != 0) {
            num = classifiedsYoulaItemActionProperties.messageChatId;
        }
        if ((i11 & 64) != 0) {
            bool = classifiedsYoulaItemActionProperties.isIncomplete;
        }
        Integer num2 = num;
        Boolean bool2 = bool;
        String str3 = str2;
        boolean z13 = z11;
        return classifiedsYoulaItemActionProperties.copy(userId, str, z13, z12, str3, num2, bool2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getHash() {
        return this.hash;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getPhoneEnabled() {
        return this.phoneEnabled;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getMessageEnabled() {
        return this.messageEnabled;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getMessageWallitemId() {
        return this.messageWallitemId;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getMessageChatId() {
        return this.messageChatId;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Boolean getIsIncomplete() {
        return this.isIncomplete;
    }

    @NotNull
    public final ClassifiedsYoulaItemActionProperties copy(@NotNull UserId ownerId, @NotNull String hash, boolean phoneEnabled, boolean messageEnabled, @Nullable String messageWallitemId, @Nullable Integer messageChatId, @Nullable Boolean isIncomplete) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(hash, "hash");
        return new ClassifiedsYoulaItemActionProperties(ownerId, hash, phoneEnabled, messageEnabled, messageWallitemId, messageChatId, isIncomplete);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClassifiedsYoulaItemActionProperties)) {
            return false;
        }
        ClassifiedsYoulaItemActionProperties classifiedsYoulaItemActionProperties = (ClassifiedsYoulaItemActionProperties) other;
        return Intrinsics.areEqual(this.ownerId, classifiedsYoulaItemActionProperties.ownerId) && Intrinsics.areEqual(this.hash, classifiedsYoulaItemActionProperties.hash) && this.phoneEnabled == classifiedsYoulaItemActionProperties.phoneEnabled && this.messageEnabled == classifiedsYoulaItemActionProperties.messageEnabled && Intrinsics.areEqual(this.messageWallitemId, classifiedsYoulaItemActionProperties.messageWallitemId) && Intrinsics.areEqual(this.messageChatId, classifiedsYoulaItemActionProperties.messageChatId) && Intrinsics.areEqual(this.isIncomplete, classifiedsYoulaItemActionProperties.isIncomplete);
    }

    @NotNull
    public final String getHash() {
        return this.hash;
    }

    @Nullable
    public final Integer getMessageChatId() {
        return this.messageChatId;
    }

    public final boolean getMessageEnabled() {
        return this.messageEnabled;
    }

    @Nullable
    public final String getMessageWallitemId() {
        return this.messageWallitemId;
    }

    @NotNull
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    public final boolean getPhoneEnabled() {
        return this.phoneEnabled;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((this.ownerId.hashCode() * 31) + this.hash.hashCode()) * 31;
        boolean z11 = this.phoneEnabled;
        int i11 = z11;
        if (z11 != 0) {
            i11 = 1;
        }
        int i12 = (iHashCode + i11) * 31;
        boolean z12 = this.messageEnabled;
        int i13 = (i12 + (z12 ? 1 : z12 ? 1 : 0)) * 31;
        String str = this.messageWallitemId;
        int iHashCode2 = (i13 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.messageChatId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.isIncomplete;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    @Nullable
    public final Boolean isIncomplete() {
        return this.isIncomplete;
    }

    @NotNull
    public String toString() {
        return "ClassifiedsYoulaItemActionProperties(ownerId=" + this.ownerId + ", hash=" + this.hash + ", phoneEnabled=" + this.phoneEnabled + ", messageEnabled=" + this.messageEnabled + ", messageWallitemId=" + this.messageWallitemId + ", messageChatId=" + this.messageChatId + ", isIncomplete=" + this.isIncomplete + ")";
    }

    public /* synthetic */ ClassifiedsYoulaItemActionProperties(UserId userId, String str, boolean z11, boolean z12, String str2, Integer num, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(userId, str, z11, z12, (i11 & 16) != 0 ? null : str2, (i11 & 32) != 0 ? null : num, (i11 & 64) != 0 ? null : bool);
    }
}
