package com.p130vk.sdk.api.widgets.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J>\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m57991d2 = {"Lcom/vk/sdk/api/widgets/dto/WidgetsCommentMedia;", "", "itemId", "", "ownerId", "Lcom/vk/dto/common/id/UserId;", "thumbSrc", "", "type", "Lcom/vk/sdk/api/widgets/dto/WidgetsCommentMediaType;", "(Ljava/lang/Integer;Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Lcom/vk/sdk/api/widgets/dto/WidgetsCommentMediaType;)V", "getItemId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getThumbSrc", "()Ljava/lang/String;", "getType", "()Lcom/vk/sdk/api/widgets/dto/WidgetsCommentMediaType;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Lcom/vk/sdk/api/widgets/dto/WidgetsCommentMediaType;)Lcom/vk/sdk/api/widgets/dto/WidgetsCommentMedia;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WidgetsCommentMedia {

    @SerializedName("item_id")
    @Nullable
    private final Integer itemId;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @Nullable
    private final UserId ownerId;

    @SerializedName("thumb_src")
    @Nullable
    private final String thumbSrc;

    @SerializedName("type")
    @Nullable
    private final WidgetsCommentMediaType type;

    public WidgetsCommentMedia() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ WidgetsCommentMedia copy$default(WidgetsCommentMedia widgetsCommentMedia, Integer num, UserId userId, String str, WidgetsCommentMediaType widgetsCommentMediaType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = widgetsCommentMedia.itemId;
        }
        if ((i11 & 2) != 0) {
            userId = widgetsCommentMedia.ownerId;
        }
        if ((i11 & 4) != 0) {
            str = widgetsCommentMedia.thumbSrc;
        }
        if ((i11 & 8) != 0) {
            widgetsCommentMediaType = widgetsCommentMedia.type;
        }
        return widgetsCommentMedia.copy(num, userId, str, widgetsCommentMediaType);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getItemId() {
        return this.itemId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getThumbSrc() {
        return this.thumbSrc;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final WidgetsCommentMediaType getType() {
        return this.type;
    }

    @NotNull
    public final WidgetsCommentMedia copy(@Nullable Integer itemId, @Nullable UserId ownerId, @Nullable String thumbSrc, @Nullable WidgetsCommentMediaType type) {
        return new WidgetsCommentMedia(itemId, ownerId, thumbSrc, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetsCommentMedia)) {
            return false;
        }
        WidgetsCommentMedia widgetsCommentMedia = (WidgetsCommentMedia) other;
        return Intrinsics.areEqual(this.itemId, widgetsCommentMedia.itemId) && Intrinsics.areEqual(this.ownerId, widgetsCommentMedia.ownerId) && Intrinsics.areEqual(this.thumbSrc, widgetsCommentMedia.thumbSrc) && this.type == widgetsCommentMedia.type;
    }

    @Nullable
    public final Integer getItemId() {
        return this.itemId;
    }

    @Nullable
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    public final String getThumbSrc() {
        return this.thumbSrc;
    }

    @Nullable
    public final WidgetsCommentMediaType getType() {
        return this.type;
    }

    public int hashCode() {
        Integer num = this.itemId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        UserId userId = this.ownerId;
        int iHashCode2 = (iHashCode + (userId == null ? 0 : userId.hashCode())) * 31;
        String str = this.thumbSrc;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        WidgetsCommentMediaType widgetsCommentMediaType = this.type;
        return iHashCode3 + (widgetsCommentMediaType != null ? widgetsCommentMediaType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WidgetsCommentMedia(itemId=" + this.itemId + ", ownerId=" + this.ownerId + ", thumbSrc=" + this.thumbSrc + ", type=" + this.type + ")";
    }

    public WidgetsCommentMedia(@Nullable Integer num, @Nullable UserId userId, @Nullable String str, @Nullable WidgetsCommentMediaType widgetsCommentMediaType) {
        this.itemId = num;
        this.ownerId = userId;
        this.thumbSrc = str;
        this.type = widgetsCommentMediaType;
    }

    public /* synthetic */ WidgetsCommentMedia(Integer num, UserId userId, String str, WidgetsCommentMediaType widgetsCommentMediaType, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : userId, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : widgetsCommentMediaType);
    }
}
