package com.p130vk.sdk.api.docs.dto;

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

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0091\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0003HÖ\u0001J\t\u00107\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u001bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016¨\u00068"}, m57991d2 = {"Lcom/vk/sdk/api/docs/dto/DocsDoc;", "", "id", "", "ownerId", "Lcom/vk/dto/common/id/UserId;", ShareConstants.SHARE_TITLE, "", "size", "ext", "date", "type", "url", "preview", "Lcom/vk/sdk/api/docs/dto/DocsDocPreview;", "isLicensed", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "accessKey", "tags", "", "(ILcom/vk/dto/common/id/UserId;Ljava/lang/String;ILjava/lang/String;IILjava/lang/String;Lcom/vk/sdk/api/docs/dto/DocsDocPreview;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Ljava/util/List;)V", "getAccessKey", "()Ljava/lang/String;", "getDate", "()I", "getExt", "getId", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getPreview", "()Lcom/vk/sdk/api/docs/dto/DocsDocPreview;", "getSize", "getTags", "()Ljava/util/List;", "getTitle", "getType", "getUrl", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DocsDoc {

    @SerializedName("access_key")
    @Nullable
    private final String accessKey;

    @SerializedName("date")
    private final int date;

    @SerializedName("ext")
    @NotNull
    private final String ext;

    @SerializedName("id")
    private final int id;

    @SerializedName("is_licensed")
    @Nullable
    private final BaseBoolInt isLicensed;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @NotNull
    private final UserId ownerId;

    @SerializedName("preview")
    @Nullable
    private final DocsDocPreview preview;

    @SerializedName("size")
    private final int size;

    @SerializedName("tags")
    @Nullable
    private final List<String> tags;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    @SerializedName("type")
    private final int type;

    @SerializedName("url")
    @Nullable
    private final String url;

    public DocsDoc(int i11, @NotNull UserId ownerId, @NotNull String title, int i12, @NotNull String ext, int i13, int i14, @Nullable String str, @Nullable DocsDocPreview docsDocPreview, @Nullable BaseBoolInt baseBoolInt, @Nullable String str2, @Nullable List<String> list) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(ext, "ext");
        this.id = i11;
        this.ownerId = ownerId;
        this.title = title;
        this.size = i12;
        this.ext = ext;
        this.date = i13;
        this.type = i14;
        this.url = str;
        this.preview = docsDocPreview;
        this.isLicensed = baseBoolInt;
        this.accessKey = str2;
        this.tags = list;
    }

    public static /* synthetic */ DocsDoc copy$default(DocsDoc docsDoc, int i11, UserId userId, String str, int i12, String str2, int i13, int i14, String str3, DocsDocPreview docsDocPreview, BaseBoolInt baseBoolInt, String str4, List list, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i11 = docsDoc.id;
        }
        if ((i15 & 2) != 0) {
            userId = docsDoc.ownerId;
        }
        if ((i15 & 4) != 0) {
            str = docsDoc.title;
        }
        if ((i15 & 8) != 0) {
            i12 = docsDoc.size;
        }
        if ((i15 & 16) != 0) {
            str2 = docsDoc.ext;
        }
        if ((i15 & 32) != 0) {
            i13 = docsDoc.date;
        }
        if ((i15 & 64) != 0) {
            i14 = docsDoc.type;
        }
        if ((i15 & 128) != 0) {
            str3 = docsDoc.url;
        }
        if ((i15 & 256) != 0) {
            docsDocPreview = docsDoc.preview;
        }
        if ((i15 & 512) != 0) {
            baseBoolInt = docsDoc.isLicensed;
        }
        if ((i15 & 1024) != 0) {
            str4 = docsDoc.accessKey;
        }
        if ((i15 & 2048) != 0) {
            list = docsDoc.tags;
        }
        String str5 = str4;
        List list2 = list;
        DocsDocPreview docsDocPreview2 = docsDocPreview;
        BaseBoolInt baseBoolInt2 = baseBoolInt;
        int i16 = i14;
        String str6 = str3;
        String str7 = str2;
        int i17 = i13;
        return docsDoc.copy(i11, userId, str, i12, str7, i17, i16, str6, docsDocPreview2, baseBoolInt2, str5, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final BaseBoolInt getIsLicensed() {
        return this.isLicensed;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getAccessKey() {
        return this.accessKey;
    }

    @Nullable
    public final List<String> component12() {
        return this.tags;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component4, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getExt() {
        return this.ext;
    }

    /* renamed from: component6, reason: from getter */
    public final int getDate() {
        return this.date;
    }

    /* renamed from: component7, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final DocsDocPreview getPreview() {
        return this.preview;
    }

    @NotNull
    public final DocsDoc copy(int id2, @NotNull UserId ownerId, @NotNull String title, int size, @NotNull String ext, int date, int type, @Nullable String url, @Nullable DocsDocPreview preview, @Nullable BaseBoolInt isLicensed, @Nullable String accessKey, @Nullable List<String> tags) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(ext, "ext");
        return new DocsDoc(id2, ownerId, title, size, ext, date, type, url, preview, isLicensed, accessKey, tags);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DocsDoc)) {
            return false;
        }
        DocsDoc docsDoc = (DocsDoc) other;
        return this.id == docsDoc.id && Intrinsics.areEqual(this.ownerId, docsDoc.ownerId) && Intrinsics.areEqual(this.title, docsDoc.title) && this.size == docsDoc.size && Intrinsics.areEqual(this.ext, docsDoc.ext) && this.date == docsDoc.date && this.type == docsDoc.type && Intrinsics.areEqual(this.url, docsDoc.url) && Intrinsics.areEqual(this.preview, docsDoc.preview) && this.isLicensed == docsDoc.isLicensed && Intrinsics.areEqual(this.accessKey, docsDoc.accessKey) && Intrinsics.areEqual(this.tags, docsDoc.tags);
    }

    @Nullable
    public final String getAccessKey() {
        return this.accessKey;
    }

    public final int getDate() {
        return this.date;
    }

    @NotNull
    public final String getExt() {
        return this.ext;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    public final DocsDocPreview getPreview() {
        return this.preview;
    }

    public final int getSize() {
        return this.size;
    }

    @Nullable
    public final List<String> getTags() {
        return this.tags;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.id * 31) + this.ownerId.hashCode()) * 31) + this.title.hashCode()) * 31) + this.size) * 31) + this.ext.hashCode()) * 31) + this.date) * 31) + this.type) * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        DocsDocPreview docsDocPreview = this.preview;
        int iHashCode3 = (iHashCode2 + (docsDocPreview == null ? 0 : docsDocPreview.hashCode())) * 31;
        BaseBoolInt baseBoolInt = this.isLicensed;
        int iHashCode4 = (iHashCode3 + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
        String str2 = this.accessKey;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.tags;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    @Nullable
    public final BaseBoolInt isLicensed() {
        return this.isLicensed;
    }

    @NotNull
    public String toString() {
        return "DocsDoc(id=" + this.id + ", ownerId=" + this.ownerId + ", title=" + this.title + ", size=" + this.size + ", ext=" + this.ext + ", date=" + this.date + ", type=" + this.type + ", url=" + this.url + ", preview=" + this.preview + ", isLicensed=" + this.isLicensed + ", accessKey=" + this.accessKey + ", tags=" + this.tags + ")";
    }

    public /* synthetic */ DocsDoc(int i11, UserId userId, String str, int i12, String str2, int i13, int i14, String str3, DocsDocPreview docsDocPreview, BaseBoolInt baseBoolInt, String str4, List list, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, userId, str, i12, str2, i13, i14, (i15 & 128) != 0 ? null : str3, (i15 & 256) != 0 ? null : docsDocPreview, (i15 & 512) != 0 ? null : baseBoolInt, (i15 & 1024) != 0 ? null : str4, (i15 & 2048) != 0 ? null : list);
    }
}
