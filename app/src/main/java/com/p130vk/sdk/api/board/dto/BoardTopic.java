package com.p130vk.sdk.api.board.dto;

import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010Jz\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u000bHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0015R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0018\u0010\u0010R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0019\u0010\u0010¨\u0006*"}, m57991d2 = {"Lcom/vk/sdk/api/board/dto/BoardTopic;", "", "comments", "", InsAccessToken.CREATED, "createdBy", "id", "isClosed", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "isFixed", ShareConstants.SHARE_TITLE, "", "updated", "updatedBy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getComments", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCreated", "getCreatedBy", "getId", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getTitle", "()Ljava/lang/String;", "getUpdated", "getUpdatedBy", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/vk/sdk/api/board/dto/BoardTopic;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BoardTopic {

    @SerializedName("comments")
    @Nullable
    private final Integer comments;

    @SerializedName(InsAccessToken.CREATED)
    @Nullable
    private final Integer created;

    @SerializedName("created_by")
    @Nullable
    private final Integer createdBy;

    @SerializedName("id")
    @Nullable
    private final Integer id;

    @SerializedName("is_closed")
    @Nullable
    private final BaseBoolInt isClosed;

    @SerializedName("is_fixed")
    @Nullable
    private final BaseBoolInt isFixed;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @Nullable
    private final String title;

    @SerializedName("updated")
    @Nullable
    private final Integer updated;

    @SerializedName("updated_by")
    @Nullable
    private final Integer updatedBy;

    public BoardTopic() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ BoardTopic copy$default(BoardTopic boardTopic, Integer num, Integer num2, Integer num3, Integer num4, BaseBoolInt baseBoolInt, BaseBoolInt baseBoolInt2, String str, Integer num5, Integer num6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = boardTopic.comments;
        }
        if ((i11 & 2) != 0) {
            num2 = boardTopic.created;
        }
        if ((i11 & 4) != 0) {
            num3 = boardTopic.createdBy;
        }
        if ((i11 & 8) != 0) {
            num4 = boardTopic.id;
        }
        if ((i11 & 16) != 0) {
            baseBoolInt = boardTopic.isClosed;
        }
        if ((i11 & 32) != 0) {
            baseBoolInt2 = boardTopic.isFixed;
        }
        if ((i11 & 64) != 0) {
            str = boardTopic.title;
        }
        if ((i11 & 128) != 0) {
            num5 = boardTopic.updated;
        }
        if ((i11 & 256) != 0) {
            num6 = boardTopic.updatedBy;
        }
        Integer num7 = num5;
        Integer num8 = num6;
        BaseBoolInt baseBoolInt3 = baseBoolInt2;
        String str2 = str;
        BaseBoolInt baseBoolInt4 = baseBoolInt;
        Integer num9 = num3;
        return boardTopic.copy(num, num2, num9, num4, baseBoolInt4, baseBoolInt3, str2, num7, num8);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getComments() {
        return this.comments;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getCreated() {
        return this.created;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getCreatedBy() {
        return this.createdBy;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final BaseBoolInt getIsClosed() {
        return this.isClosed;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final BaseBoolInt getIsFixed() {
        return this.isFixed;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Integer getUpdated() {
        return this.updated;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Integer getUpdatedBy() {
        return this.updatedBy;
    }

    @NotNull
    public final BoardTopic copy(@Nullable Integer comments, @Nullable Integer created, @Nullable Integer createdBy, @Nullable Integer id2, @Nullable BaseBoolInt isClosed, @Nullable BaseBoolInt isFixed, @Nullable String title, @Nullable Integer updated, @Nullable Integer updatedBy) {
        return new BoardTopic(comments, created, createdBy, id2, isClosed, isFixed, title, updated, updatedBy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoardTopic)) {
            return false;
        }
        BoardTopic boardTopic = (BoardTopic) other;
        return Intrinsics.areEqual(this.comments, boardTopic.comments) && Intrinsics.areEqual(this.created, boardTopic.created) && Intrinsics.areEqual(this.createdBy, boardTopic.createdBy) && Intrinsics.areEqual(this.id, boardTopic.id) && this.isClosed == boardTopic.isClosed && this.isFixed == boardTopic.isFixed && Intrinsics.areEqual(this.title, boardTopic.title) && Intrinsics.areEqual(this.updated, boardTopic.updated) && Intrinsics.areEqual(this.updatedBy, boardTopic.updatedBy);
    }

    @Nullable
    public final Integer getComments() {
        return this.comments;
    }

    @Nullable
    public final Integer getCreated() {
        return this.created;
    }

    @Nullable
    public final Integer getCreatedBy() {
        return this.createdBy;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final Integer getUpdated() {
        return this.updated;
    }

    @Nullable
    public final Integer getUpdatedBy() {
        return this.updatedBy;
    }

    public int hashCode() {
        Integer num = this.comments;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.created;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.createdBy;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.id;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        BaseBoolInt baseBoolInt = this.isClosed;
        int iHashCode5 = (iHashCode4 + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
        BaseBoolInt baseBoolInt2 = this.isFixed;
        int iHashCode6 = (iHashCode5 + (baseBoolInt2 == null ? 0 : baseBoolInt2.hashCode())) * 31;
        String str = this.title;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num5 = this.updated;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.updatedBy;
        return iHashCode8 + (num6 != null ? num6.hashCode() : 0);
    }

    @Nullable
    public final BaseBoolInt isClosed() {
        return this.isClosed;
    }

    @Nullable
    public final BaseBoolInt isFixed() {
        return this.isFixed;
    }

    @NotNull
    public String toString() {
        return "BoardTopic(comments=" + this.comments + ", created=" + this.created + ", createdBy=" + this.createdBy + ", id=" + this.id + ", isClosed=" + this.isClosed + ", isFixed=" + this.isFixed + ", title=" + this.title + ", updated=" + this.updated + ", updatedBy=" + this.updatedBy + ")";
    }

    public BoardTopic(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable BaseBoolInt baseBoolInt, @Nullable BaseBoolInt baseBoolInt2, @Nullable String str, @Nullable Integer num5, @Nullable Integer num6) {
        this.comments = num;
        this.created = num2;
        this.createdBy = num3;
        this.id = num4;
        this.isClosed = baseBoolInt;
        this.isFixed = baseBoolInt2;
        this.title = str;
        this.updated = num5;
        this.updatedBy = num6;
    }

    public /* synthetic */ BoardTopic(Integer num, Integer num2, Integer num3, Integer num4, BaseBoolInt baseBoolInt, BaseBoolInt baseBoolInt2, String str, Integer num5, Integer num6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : num2, (i11 & 4) != 0 ? null : num3, (i11 & 8) != 0 ? null : num4, (i11 & 16) != 0 ? null : baseBoolInt, (i11 & 32) != 0 ? null : baseBoolInt2, (i11 & 64) != 0 ? null : str, (i11 & 128) != 0 ? null : num5, (i11 & 256) != 0 ? null : num6);
    }
}
