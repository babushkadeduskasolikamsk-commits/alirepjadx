package com.p130vk.sdk.api.notes.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011¢\u0006\u0002\u0010\u0013J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011HÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\tHÆ\u0003J\u009e\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u0003HÖ\u0001J\t\u00109\u001a\u00020\tHÖ\u0001R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0016\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#¨\u0006:"}, m57991d2 = {"Lcom/vk/sdk/api/notes/dto/NotesNote;", "", "comments", "", "date", "id", "ownerId", "Lcom/vk/dto/common/id/UserId;", ShareConstants.SHARE_TITLE, "", "viewUrl", "readComments", "canComment", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "text", "textWiki", "privacyView", "", "privacyComment", "(IIILcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getCanComment", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getComments", "()I", "getDate", "getId", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getPrivacyComment", "()Ljava/util/List;", "getPrivacyView", "getReadComments", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getText", "()Ljava/lang/String;", "getTextWiki", "getTitle", "getViewUrl", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IIILcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/vk/sdk/api/notes/dto/NotesNote;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class NotesNote {

    @SerializedName("can_comment")
    @Nullable
    private final BaseBoolInt canComment;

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
    @Nullable
    private final Integer readComments;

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

    public NotesNote(int i11, int i12, int i13, @NotNull UserId ownerId, @NotNull String title, @NotNull String viewUrl, @Nullable Integer num, @Nullable BaseBoolInt baseBoolInt, @Nullable String str, @Nullable String str2, @Nullable List<String> list, @Nullable List<String> list2) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(viewUrl, "viewUrl");
        this.comments = i11;
        this.date = i12;
        this.id = i13;
        this.ownerId = ownerId;
        this.title = title;
        this.viewUrl = viewUrl;
        this.readComments = num;
        this.canComment = baseBoolInt;
        this.text = str;
        this.textWiki = str2;
        this.privacyView = list;
        this.privacyComment = list2;
    }

    public static /* synthetic */ NotesNote copy$default(NotesNote notesNote, int i11, int i12, int i13, UserId userId, String str, String str2, Integer num, BaseBoolInt baseBoolInt, String str3, String str4, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = notesNote.comments;
        }
        if ((i14 & 2) != 0) {
            i12 = notesNote.date;
        }
        if ((i14 & 4) != 0) {
            i13 = notesNote.id;
        }
        if ((i14 & 8) != 0) {
            userId = notesNote.ownerId;
        }
        if ((i14 & 16) != 0) {
            str = notesNote.title;
        }
        if ((i14 & 32) != 0) {
            str2 = notesNote.viewUrl;
        }
        if ((i14 & 64) != 0) {
            num = notesNote.readComments;
        }
        if ((i14 & 128) != 0) {
            baseBoolInt = notesNote.canComment;
        }
        if ((i14 & 256) != 0) {
            str3 = notesNote.text;
        }
        if ((i14 & 512) != 0) {
            str4 = notesNote.textWiki;
        }
        if ((i14 & 1024) != 0) {
            list = notesNote.privacyView;
        }
        if ((i14 & 2048) != 0) {
            list2 = notesNote.privacyComment;
        }
        List list3 = list;
        List list4 = list2;
        String str5 = str3;
        String str6 = str4;
        Integer num2 = num;
        BaseBoolInt baseBoolInt2 = baseBoolInt;
        String str7 = str;
        String str8 = str2;
        return notesNote.copy(i11, i12, i13, userId, str7, str8, num2, baseBoolInt2, str5, str6, list3, list4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getComments() {
        return this.comments;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getTextWiki() {
        return this.textWiki;
    }

    @Nullable
    public final List<String> component11() {
        return this.privacyView;
    }

    @Nullable
    public final List<String> component12() {
        return this.privacyComment;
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

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getViewUrl() {
        return this.viewUrl;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getReadComments() {
        return this.readComments;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final BaseBoolInt getCanComment() {
        return this.canComment;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final NotesNote copy(int comments, int date, int id2, @NotNull UserId ownerId, @NotNull String title, @NotNull String viewUrl, @Nullable Integer readComments, @Nullable BaseBoolInt canComment, @Nullable String text, @Nullable String textWiki, @Nullable List<String> privacyView, @Nullable List<String> privacyComment) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(viewUrl, "viewUrl");
        return new NotesNote(comments, date, id2, ownerId, title, viewUrl, readComments, canComment, text, textWiki, privacyView, privacyComment);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotesNote)) {
            return false;
        }
        NotesNote notesNote = (NotesNote) other;
        return this.comments == notesNote.comments && this.date == notesNote.date && this.id == notesNote.id && Intrinsics.areEqual(this.ownerId, notesNote.ownerId) && Intrinsics.areEqual(this.title, notesNote.title) && Intrinsics.areEqual(this.viewUrl, notesNote.viewUrl) && Intrinsics.areEqual(this.readComments, notesNote.readComments) && this.canComment == notesNote.canComment && Intrinsics.areEqual(this.text, notesNote.text) && Intrinsics.areEqual(this.textWiki, notesNote.textWiki) && Intrinsics.areEqual(this.privacyView, notesNote.privacyView) && Intrinsics.areEqual(this.privacyComment, notesNote.privacyComment);
    }

    @Nullable
    public final BaseBoolInt getCanComment() {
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

    @Nullable
    public final Integer getReadComments() {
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
        int iHashCode = ((((((((((this.comments * 31) + this.date) * 31) + this.id) * 31) + this.ownerId.hashCode()) * 31) + this.title.hashCode()) * 31) + this.viewUrl.hashCode()) * 31;
        Integer num = this.readComments;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        BaseBoolInt baseBoolInt = this.canComment;
        int iHashCode3 = (iHashCode2 + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
        String str = this.text;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.textWiki;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.privacyView;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.privacyComment;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NotesNote(comments=" + this.comments + ", date=" + this.date + ", id=" + this.id + ", ownerId=" + this.ownerId + ", title=" + this.title + ", viewUrl=" + this.viewUrl + ", readComments=" + this.readComments + ", canComment=" + this.canComment + ", text=" + this.text + ", textWiki=" + this.textWiki + ", privacyView=" + this.privacyView + ", privacyComment=" + this.privacyComment + ")";
    }

    public /* synthetic */ NotesNote(int i11, int i12, int i13, UserId userId, String str, String str2, Integer num, BaseBoolInt baseBoolInt, String str3, String str4, List list, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, i13, userId, str, str2, (i14 & 64) != 0 ? null : num, (i14 & 128) != 0 ? null : baseBoolInt, (i14 & 256) != 0 ? null : str3, (i14 & 512) != 0 ? null : str4, (i14 & 1024) != 0 ? null : list, (i14 & 2048) != 0 ? null : list2);
    }
}
