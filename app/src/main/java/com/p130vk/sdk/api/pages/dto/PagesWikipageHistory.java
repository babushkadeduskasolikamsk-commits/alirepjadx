package com.p130vk.sdk.api.pages.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\bHÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001c"}, m57991d2 = {"Lcom/vk/sdk/api/pages/dto/PagesWikipageHistory;", "", "id", "", "length", "date", "editorId", "editorName", "", "(IIIILjava/lang/String;)V", "getDate", "()I", "getEditorId", "getEditorName", "()Ljava/lang/String;", "getId", "getLength", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PagesWikipageHistory {

    @SerializedName("date")
    private final int date;

    @SerializedName("editor_id")
    private final int editorId;

    @SerializedName("editor_name")
    @NotNull
    private final String editorName;

    @SerializedName("id")
    private final int id;

    @SerializedName("length")
    private final int length;

    public PagesWikipageHistory(int i11, int i12, int i13, int i14, @NotNull String editorName) {
        Intrinsics.checkNotNullParameter(editorName, "editorName");
        this.id = i11;
        this.length = i12;
        this.date = i13;
        this.editorId = i14;
        this.editorName = editorName;
    }

    public static /* synthetic */ PagesWikipageHistory copy$default(PagesWikipageHistory pagesWikipageHistory, int i11, int i12, int i13, int i14, String str, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i11 = pagesWikipageHistory.id;
        }
        if ((i15 & 2) != 0) {
            i12 = pagesWikipageHistory.length;
        }
        if ((i15 & 4) != 0) {
            i13 = pagesWikipageHistory.date;
        }
        if ((i15 & 8) != 0) {
            i14 = pagesWikipageHistory.editorId;
        }
        if ((i15 & 16) != 0) {
            str = pagesWikipageHistory.editorName;
        }
        String str2 = str;
        int i16 = i13;
        return pagesWikipageHistory.copy(i11, i12, i16, i14, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final int getLength() {
        return this.length;
    }

    /* renamed from: component3, reason: from getter */
    public final int getDate() {
        return this.date;
    }

    /* renamed from: component4, reason: from getter */
    public final int getEditorId() {
        return this.editorId;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getEditorName() {
        return this.editorName;
    }

    @NotNull
    public final PagesWikipageHistory copy(int id2, int length, int date, int editorId, @NotNull String editorName) {
        Intrinsics.checkNotNullParameter(editorName, "editorName");
        return new PagesWikipageHistory(id2, length, date, editorId, editorName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PagesWikipageHistory)) {
            return false;
        }
        PagesWikipageHistory pagesWikipageHistory = (PagesWikipageHistory) other;
        return this.id == pagesWikipageHistory.id && this.length == pagesWikipageHistory.length && this.date == pagesWikipageHistory.date && this.editorId == pagesWikipageHistory.editorId && Intrinsics.areEqual(this.editorName, pagesWikipageHistory.editorName);
    }

    public final int getDate() {
        return this.date;
    }

    public final int getEditorId() {
        return this.editorId;
    }

    @NotNull
    public final String getEditorName() {
        return this.editorName;
    }

    public final int getId() {
        return this.id;
    }

    public final int getLength() {
        return this.length;
    }

    public int hashCode() {
        return (((((((this.id * 31) + this.length) * 31) + this.date) * 31) + this.editorId) * 31) + this.editorName.hashCode();
    }

    @NotNull
    public String toString() {
        return "PagesWikipageHistory(id=" + this.id + ", length=" + this.length + ", date=" + this.date + ", editorId=" + this.editorId + ", editorName=" + this.editorName + ")";
    }
}
