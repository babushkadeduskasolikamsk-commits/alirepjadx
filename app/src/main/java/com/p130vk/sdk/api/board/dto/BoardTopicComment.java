package com.p130vk.sdk.api.board.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import com.p130vk.sdk.api.base.dto.BaseLikesInfo;
import com.p130vk.sdk.api.wall.dto.WallCommentAttachment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jl\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\t\u0010.\u001a\u00020\u0007HÖ\u0001R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, m57991d2 = {"Lcom/vk/sdk/api/board/dto/BoardTopicComment;", "", "date", "", "fromId", "id", "text", "", "attachments", "", "Lcom/vk/sdk/api/wall/dto/WallCommentAttachment;", "realOffset", "canEdit", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "likes", "Lcom/vk/sdk/api/base/dto/BaseLikesInfo;", "(IIILjava/lang/String;Ljava/util/List;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseLikesInfo;)V", "getAttachments", "()Ljava/util/List;", "getCanEdit", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getDate", "()I", "getFromId", "getId", "getLikes", "()Lcom/vk/sdk/api/base/dto/BaseLikesInfo;", "getRealOffset", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getText", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(IIILjava/lang/String;Ljava/util/List;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseLikesInfo;)Lcom/vk/sdk/api/board/dto/BoardTopicComment;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BoardTopicComment {

    @SerializedName("attachments")
    @Nullable
    private final List<WallCommentAttachment> attachments;

    @SerializedName("can_edit")
    @Nullable
    private final BaseBoolInt canEdit;

    @SerializedName("date")
    private final int date;

    @SerializedName("from_id")
    private final int fromId;

    @SerializedName("id")
    private final int id;

    @SerializedName("likes")
    @Nullable
    private final BaseLikesInfo likes;

    @SerializedName("real_offset")
    @Nullable
    private final Integer realOffset;

    @SerializedName("text")
    @NotNull
    private final String text;

    public BoardTopicComment(int i11, int i12, int i13, @NotNull String text, @Nullable List<WallCommentAttachment> list, @Nullable Integer num, @Nullable BaseBoolInt baseBoolInt, @Nullable BaseLikesInfo baseLikesInfo) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.date = i11;
        this.fromId = i12;
        this.id = i13;
        this.text = text;
        this.attachments = list;
        this.realOffset = num;
        this.canEdit = baseBoolInt;
        this.likes = baseLikesInfo;
    }

    public static /* synthetic */ BoardTopicComment copy$default(BoardTopicComment boardTopicComment, int i11, int i12, int i13, String str, List list, Integer num, BaseBoolInt baseBoolInt, BaseLikesInfo baseLikesInfo, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = boardTopicComment.date;
        }
        if ((i14 & 2) != 0) {
            i12 = boardTopicComment.fromId;
        }
        if ((i14 & 4) != 0) {
            i13 = boardTopicComment.id;
        }
        if ((i14 & 8) != 0) {
            str = boardTopicComment.text;
        }
        if ((i14 & 16) != 0) {
            list = boardTopicComment.attachments;
        }
        if ((i14 & 32) != 0) {
            num = boardTopicComment.realOffset;
        }
        if ((i14 & 64) != 0) {
            baseBoolInt = boardTopicComment.canEdit;
        }
        if ((i14 & 128) != 0) {
            baseLikesInfo = boardTopicComment.likes;
        }
        BaseBoolInt baseBoolInt2 = baseBoolInt;
        BaseLikesInfo baseLikesInfo2 = baseLikesInfo;
        List list2 = list;
        Integer num2 = num;
        return boardTopicComment.copy(i11, i12, i13, str, list2, num2, baseBoolInt2, baseLikesInfo2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getDate() {
        return this.date;
    }

    /* renamed from: component2, reason: from getter */
    public final int getFromId() {
        return this.fromId;
    }

    /* renamed from: component3, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final List<WallCommentAttachment> component5() {
        return this.attachments;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getRealOffset() {
        return this.realOffset;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final BaseBoolInt getCanEdit() {
        return this.canEdit;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final BaseLikesInfo getLikes() {
        return this.likes;
    }

    @NotNull
    public final BoardTopicComment copy(int date, int fromId, int id2, @NotNull String text, @Nullable List<WallCommentAttachment> attachments, @Nullable Integer realOffset, @Nullable BaseBoolInt canEdit, @Nullable BaseLikesInfo likes) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new BoardTopicComment(date, fromId, id2, text, attachments, realOffset, canEdit, likes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoardTopicComment)) {
            return false;
        }
        BoardTopicComment boardTopicComment = (BoardTopicComment) other;
        return this.date == boardTopicComment.date && this.fromId == boardTopicComment.fromId && this.id == boardTopicComment.id && Intrinsics.areEqual(this.text, boardTopicComment.text) && Intrinsics.areEqual(this.attachments, boardTopicComment.attachments) && Intrinsics.areEqual(this.realOffset, boardTopicComment.realOffset) && this.canEdit == boardTopicComment.canEdit && Intrinsics.areEqual(this.likes, boardTopicComment.likes);
    }

    @Nullable
    public final List<WallCommentAttachment> getAttachments() {
        return this.attachments;
    }

    @Nullable
    public final BaseBoolInt getCanEdit() {
        return this.canEdit;
    }

    public final int getDate() {
        return this.date;
    }

    public final int getFromId() {
        return this.fromId;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final BaseLikesInfo getLikes() {
        return this.likes;
    }

    @Nullable
    public final Integer getRealOffset() {
        return this.realOffset;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = ((((((this.date * 31) + this.fromId) * 31) + this.id) * 31) + this.text.hashCode()) * 31;
        List<WallCommentAttachment> list = this.attachments;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.realOffset;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        BaseBoolInt baseBoolInt = this.canEdit;
        int iHashCode4 = (iHashCode3 + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
        BaseLikesInfo baseLikesInfo = this.likes;
        return iHashCode4 + (baseLikesInfo != null ? baseLikesInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BoardTopicComment(date=" + this.date + ", fromId=" + this.fromId + ", id=" + this.id + ", text=" + this.text + ", attachments=" + this.attachments + ", realOffset=" + this.realOffset + ", canEdit=" + this.canEdit + ", likes=" + this.likes + ")";
    }

    public /* synthetic */ BoardTopicComment(int i11, int i12, int i13, String str, List list, Integer num, BaseBoolInt baseBoolInt, BaseLikesInfo baseLikesInfo, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, i13, str, (i14 & 16) != 0 ? null : list, (i14 & 32) != 0 ? null : num, (i14 & 64) != 0 ? null : baseBoolInt, (i14 & 128) != 0 ? null : baseLikesInfo);
    }
}
