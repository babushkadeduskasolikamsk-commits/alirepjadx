package com.p130vk.sdk.api.notes.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014JV\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\r¨\u0006%"}, m57991d2 = {"Lcom/vk/sdk/api/notes/dto/NotesNoteComment;", "", "date", "", "id", "message", "", "nid", "oid", "uid", "replyTo", "(IILjava/lang/String;IIILjava/lang/Integer;)V", "getDate", "()I", "getId", "getMessage", "()Ljava/lang/String;", "getNid", "getOid", "getReplyTo", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(IILjava/lang/String;IIILjava/lang/Integer;)Lcom/vk/sdk/api/notes/dto/NotesNoteComment;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class NotesNoteComment {

    @SerializedName("date")
    private final int date;

    @SerializedName("id")
    private final int id;

    @SerializedName("message")
    @NotNull
    private final String message;

    @SerializedName("nid")
    private final int nid;

    @SerializedName("oid")
    private final int oid;

    @SerializedName("reply_to")
    @Nullable
    private final Integer replyTo;

    @SerializedName("uid")
    private final int uid;

    public NotesNoteComment(int i11, int i12, @NotNull String message, int i13, int i14, int i15, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.date = i11;
        this.id = i12;
        this.message = message;
        this.nid = i13;
        this.oid = i14;
        this.uid = i15;
        this.replyTo = num;
    }

    public static /* synthetic */ NotesNoteComment copy$default(NotesNoteComment notesNoteComment, int i11, int i12, String str, int i13, int i14, int i15, Integer num, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i11 = notesNoteComment.date;
        }
        if ((i16 & 2) != 0) {
            i12 = notesNoteComment.id;
        }
        if ((i16 & 4) != 0) {
            str = notesNoteComment.message;
        }
        if ((i16 & 8) != 0) {
            i13 = notesNoteComment.nid;
        }
        if ((i16 & 16) != 0) {
            i14 = notesNoteComment.oid;
        }
        if ((i16 & 32) != 0) {
            i15 = notesNoteComment.uid;
        }
        if ((i16 & 64) != 0) {
            num = notesNoteComment.replyTo;
        }
        int i17 = i15;
        Integer num2 = num;
        int i18 = i14;
        String str2 = str;
        return notesNoteComment.copy(i11, i12, str2, i13, i18, i17, num2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getDate() {
        return this.date;
    }

    /* renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component4, reason: from getter */
    public final int getNid() {
        return this.nid;
    }

    /* renamed from: component5, reason: from getter */
    public final int getOid() {
        return this.oid;
    }

    /* renamed from: component6, reason: from getter */
    public final int getUid() {
        return this.uid;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getReplyTo() {
        return this.replyTo;
    }

    @NotNull
    public final NotesNoteComment copy(int date, int id2, @NotNull String message, int nid, int oid, int uid, @Nullable Integer replyTo) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new NotesNoteComment(date, id2, message, nid, oid, uid, replyTo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotesNoteComment)) {
            return false;
        }
        NotesNoteComment notesNoteComment = (NotesNoteComment) other;
        return this.date == notesNoteComment.date && this.id == notesNoteComment.id && Intrinsics.areEqual(this.message, notesNoteComment.message) && this.nid == notesNoteComment.nid && this.oid == notesNoteComment.oid && this.uid == notesNoteComment.uid && Intrinsics.areEqual(this.replyTo, notesNoteComment.replyTo);
    }

    public final int getDate() {
        return this.date;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final int getNid() {
        return this.nid;
    }

    public final int getOid() {
        return this.oid;
    }

    @Nullable
    public final Integer getReplyTo() {
        return this.replyTo;
    }

    public final int getUid() {
        return this.uid;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.date * 31) + this.id) * 31) + this.message.hashCode()) * 31) + this.nid) * 31) + this.oid) * 31) + this.uid) * 31;
        Integer num = this.replyTo;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "NotesNoteComment(date=" + this.date + ", id=" + this.id + ", message=" + this.message + ", nid=" + this.nid + ", oid=" + this.oid + ", uid=" + this.uid + ", replyTo=" + this.replyTo + ")";
    }

    public /* synthetic */ NotesNoteComment(int i11, int i12, String str, int i13, int i14, int i15, Integer num, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, str, i13, i14, i15, (i16 & 64) != 0 ? null : num);
    }
}
