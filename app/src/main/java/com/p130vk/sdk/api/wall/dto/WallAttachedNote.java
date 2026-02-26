package com.p130vk.sdk.api.wall.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0012J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000eHÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000eHÆ\u0003J\u009c\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0003HÖ\u0001J\t\u00107\u001a\u00020\nHÖ\u0001R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0018\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0016\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!¨\u00068"}, m57991d2 = {"Lcom/vk/sdk/api/wall/dto/WallAttachedNote;", "", "comments", "", "date", "id", "ownerId", "Lcom/vk/dto/common/id/UserId;", "readComments", ShareConstants.SHARE_TITLE, "", "viewUrl", "text", "privacyView", "", "privacyComment", "canComment", "textWiki", "(IIILcom/vk/dto/common/id/UserId;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;)V", "getCanComment", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getComments", "()I", "getDate", "getId", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getPrivacyComment", "()Ljava/util/List;", "getPrivacyView", "getReadComments", "getText", "()Ljava/lang/String;", "getTextWiki", "getTitle", "getViewUrl", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IIILcom/vk/dto/common/id/UserId;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;)Lcom/vk/sdk/api/wall/dto/WallAttachedNote;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WallAttachedNote {

    @SerializedName("can_comment")
    @Nullable
    private final Integer canComment;

    @SerializedName("comments")
    private final int comments;

    @SerializedName("date")
    private final int date;

    @SerializedName("id")
    private final int id;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @NotNull
    private final UserId ownerId;

    @SerializedName("privacy_comment")
    @Nullable
    private final List<String> privacyComment;

    @SerializedName("privacy_view")
    @Nullable
    private final List<String> privacyView;

    @SerializedName("read_comments")
    private final int readComments;

    @SerializedName("text")
    @Nullable
    private final String text;

    @SerializedName("text_wiki")
    @Nullable
    private final String textWiki;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    @SerializedName("view_url")
    @NotNull
    private final String viewUrl;

    public WallAttachedNote(int i11, int i12, int i13, @NotNull UserId ownerId, int i14, @NotNull String title, @NotNull String viewUrl, @Nullable String str, @Nullable List<String> list, @Nullable List<String> list2, @Nullable Integer num, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(viewUrl, "viewUrl");
        this.comments = i11;
        this.date = i12;
        this.id = i13;
        this.ownerId = ownerId;
        this.readComments = i14;
        this.title = title;
        this.viewUrl = viewUrl;
        this.text = str;
        this.privacyView = list;
        this.privacyComment = list2;
        this.canComment = num;
        this.textWiki = str2;
    }

    public static /* synthetic */ WallAttachedNote copy$default(WallAttachedNote wallAttachedNote, int i11, int i12, int i13, UserId userId, int i14, String str, String str2, String str3, List list, List list2, Integer num, String str4, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i11 = wallAttachedNote.comments;
        }
        if ((i15 & 2) != 0) {
            i12 = wallAttachedNote.date;
        }
        if ((i15 & 4) != 0) {
            i13 = wallAttachedNote.id;
        }
        if ((i15 & 8) != 0) {
            userId = wallAttachedNote.ownerId;
        }
        if ((i15 & 16) != 0) {
            i14 = wallAttachedNote.readComments;
        }
        if ((i15 & 32) != 0) {
            str = wallAttachedNote.title;
        }
        if ((i15 & 64) != 0) {
            str2 = wallAttachedNote.viewUrl;
        }
        if ((i15 & 128) != 0) {
            str3 = wallAttachedNote.text;
        }
        if ((i15 & 256) != 0) {
            list = wallAttachedNote.privacyView;
        }
        if ((i15 & 512) != 0) {
            list2 = wallAttachedNote.privacyComment;
        }
        if ((i15 & 1024) != 0) {
            num = wallAttachedNote.canComment;
        }
        if ((i15 & 2048) != 0) {
            str4 = wallAttachedNote.textWiki;
        }
        Integer num2 = num;
        String str5 = str4;
        List list3 = list;
        List list4 = list2;
        String str6 = str2;
        String str7 = str3;
        int i16 = i14;
        String str8 = str;
        return wallAttachedNote.copy(i11, i12, i13, userId, i16, str8, str6, str7, list3, list4, num2, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getComments() {
        return this.comments;
    }

    @Nullable
    public final List<String> component10() {
        return this.privacyComment;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Integer getCanComment() {
        return this.canComment;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getTextWiki() {
        return this.textWiki;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDate() {
        return this.date;
    }

    /* renamed from: component3, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    /* renamed from: component5, reason: from getter */
    public final int getReadComments() {
        return this.readComments;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getViewUrl() {
        return this.viewUrl;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final List<String> component9() {
        return this.privacyView;
    }

    @NotNull
    public final WallAttachedNote copy(int comments, int date, int id2, @NotNull UserId ownerId, int readComments, @NotNull String title, @NotNull String viewUrl, @Nullable String text, @Nullable List<String> privacyView, @Nullable List<String> privacyComment, @Nullable Integer canComment, @Nullable String textWiki) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(viewUrl, "viewUrl");
        return new WallAttachedNote(comments, date, id2, ownerId, readComments, title, viewUrl, text, privacyView, privacyComment, canComment, textWiki);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WallAttachedNote)) {
            return false;
        }
        WallAttachedNote wallAttachedNote = (WallAttachedNote) other;
        return this.comments == wallAttachedNote.comments && this.date == wallAttachedNote.date && this.id == wallAttachedNote.id && Intrinsics.areEqual(this.ownerId, wallAttachedNote.ownerId) && this.readComments == wallAttachedNote.readComments && Intrinsics.areEqual(this.title, wallAttachedNote.title) && Intrinsics.areEqual(this.viewUrl, wallAttachedNote.viewUrl) && Intrinsics.areEqual(this.text, wallAttachedNote.text) && Intrinsics.areEqual(this.privacyView, wallAttachedNote.privacyView) && Intrinsics.areEqual(this.privacyComment, wallAttachedNote.privacyComment) && Intrinsics.areEqual(this.canComment, wallAttachedNote.canComment) && Intrinsics.areEqual(this.textWiki, wallAttachedNote.textWiki);
    }

    @Nullable
    public final Integer getCanComment() {
        return this.canComment;
    }

    public final int getComments() {
        return this.comments;
    }

    public final int getDate() {
        return this.date;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    public final List<String> getPrivacyComment() {
        return this.privacyComment;
    }

    @Nullable
    public final List<String> getPrivacyView() {
        return this.privacyView;
    }

    public final int getReadComments() {
        return this.readComments;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getTextWiki() {
        return this.textWiki;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getViewUrl() {
        return this.viewUrl;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.comments * 31) + this.date) * 31) + this.id) * 31) + this.ownerId.hashCode()) * 31) + this.readComments) * 31) + this.title.hashCode()) * 31) + this.viewUrl.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.privacyView;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.privacyComment;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.canComment;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.textWiki;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WallAttachedNote(comments=" + this.comments + ", date=" + this.date + ", id=" + this.id + ", ownerId=" + this.ownerId + ", readComments=" + this.readComments + ", title=" + this.title + ", viewUrl=" + this.viewUrl + ", text=" + this.text + ", privacyView=" + this.privacyView + ", privacyComment=" + this.privacyComment + ", canComment=" + this.canComment + ", textWiki=" + this.textWiki + ")";
    }

    public /* synthetic */ WallAttachedNote(int i11, int i12, int i13, UserId userId, int i14, String str, String str2, String str3, List list, List list2, Integer num, String str4, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, i13, userId, i14, str, str2, (i15 & 128) != 0 ? null : str3, (i15 & 256) != 0 ? null : list, (i15 & 512) != 0 ? null : list2, (i15 & 1024) != 0 ? null : num, (i15 & 2048) != 0 ? null : str4);
    }
}
