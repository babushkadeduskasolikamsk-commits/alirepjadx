package com.p130vk.sdk.api.widgets.dto;

import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.base.dto.BaseObjectCount;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003Jz\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0005HÖ\u0001J\t\u0010+\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0016\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u0006,"}, m57991d2 = {"Lcom/vk/sdk/api/widgets/dto/WidgetsWidgetPage;", "", "comments", "Lcom/vk/sdk/api/base/dto/BaseObjectCount;", "date", "", "description", "", "id", "likes", "pageId", "photo", ShareConstants.SHARE_TITLE, "url", "(Lcom/vk/sdk/api/base/dto/BaseObjectCount;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseObjectCount;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getComments", "()Lcom/vk/sdk/api/base/dto/BaseObjectCount;", "getDate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDescription", "()Ljava/lang/String;", "getId", "getLikes", "getPageId", "getPhoto", "getTitle", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/vk/sdk/api/base/dto/BaseObjectCount;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseObjectCount;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/vk/sdk/api/widgets/dto/WidgetsWidgetPage;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WidgetsWidgetPage {

    @SerializedName("comments")
    @Nullable
    private final BaseObjectCount comments;

    @SerializedName("date")
    @Nullable
    private final Integer date;

    @SerializedName("description")
    @Nullable
    private final String description;

    @SerializedName("id")
    @Nullable
    private final Integer id;

    @SerializedName("likes")
    @Nullable
    private final BaseObjectCount likes;

    @SerializedName("page_id")
    @Nullable
    private final String pageId;

    @SerializedName("photo")
    @Nullable
    private final String photo;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @Nullable
    private final String title;

    @SerializedName("url")
    @Nullable
    private final String url;

    public WidgetsWidgetPage() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ WidgetsWidgetPage copy$default(WidgetsWidgetPage widgetsWidgetPage, BaseObjectCount baseObjectCount, Integer num, String str, Integer num2, BaseObjectCount baseObjectCount2, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            baseObjectCount = widgetsWidgetPage.comments;
        }
        if ((i11 & 2) != 0) {
            num = widgetsWidgetPage.date;
        }
        if ((i11 & 4) != 0) {
            str = widgetsWidgetPage.description;
        }
        if ((i11 & 8) != 0) {
            num2 = widgetsWidgetPage.id;
        }
        if ((i11 & 16) != 0) {
            baseObjectCount2 = widgetsWidgetPage.likes;
        }
        if ((i11 & 32) != 0) {
            str2 = widgetsWidgetPage.pageId;
        }
        if ((i11 & 64) != 0) {
            str3 = widgetsWidgetPage.photo;
        }
        if ((i11 & 128) != 0) {
            str4 = widgetsWidgetPage.title;
        }
        if ((i11 & 256) != 0) {
            str5 = widgetsWidgetPage.url;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str2;
        String str9 = str3;
        BaseObjectCount baseObjectCount3 = baseObjectCount2;
        String str10 = str;
        return widgetsWidgetPage.copy(baseObjectCount, num, str10, num2, baseObjectCount3, str8, str9, str6, str7);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final BaseObjectCount getComments() {
        return this.comments;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getDate() {
        return this.date;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final BaseObjectCount getLikes() {
        return this.likes;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getPhoto() {
        return this.photo;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final WidgetsWidgetPage copy(@Nullable BaseObjectCount comments, @Nullable Integer date, @Nullable String description, @Nullable Integer id2, @Nullable BaseObjectCount likes, @Nullable String pageId, @Nullable String photo, @Nullable String title, @Nullable String url) {
        return new WidgetsWidgetPage(comments, date, description, id2, likes, pageId, photo, title, url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetsWidgetPage)) {
            return false;
        }
        WidgetsWidgetPage widgetsWidgetPage = (WidgetsWidgetPage) other;
        return Intrinsics.areEqual(this.comments, widgetsWidgetPage.comments) && Intrinsics.areEqual(this.date, widgetsWidgetPage.date) && Intrinsics.areEqual(this.description, widgetsWidgetPage.description) && Intrinsics.areEqual(this.id, widgetsWidgetPage.id) && Intrinsics.areEqual(this.likes, widgetsWidgetPage.likes) && Intrinsics.areEqual(this.pageId, widgetsWidgetPage.pageId) && Intrinsics.areEqual(this.photo, widgetsWidgetPage.photo) && Intrinsics.areEqual(this.title, widgetsWidgetPage.title) && Intrinsics.areEqual(this.url, widgetsWidgetPage.url);
    }

    @Nullable
    public final BaseObjectCount getComments() {
        return this.comments;
    }

    @Nullable
    public final Integer getDate() {
        return this.date;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    public final BaseObjectCount getLikes() {
        return this.likes;
    }

    @Nullable
    public final String getPageId() {
        return this.pageId;
    }

    @Nullable
    public final String getPhoto() {
        return this.photo;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        BaseObjectCount baseObjectCount = this.comments;
        int iHashCode = (baseObjectCount == null ? 0 : baseObjectCount.hashCode()) * 31;
        Integer num = this.date;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.description;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.id;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        BaseObjectCount baseObjectCount2 = this.likes;
        int iHashCode5 = (iHashCode4 + (baseObjectCount2 == null ? 0 : baseObjectCount2.hashCode())) * 31;
        String str2 = this.pageId;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.photo;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.url;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WidgetsWidgetPage(comments=" + this.comments + ", date=" + this.date + ", description=" + this.description + ", id=" + this.id + ", likes=" + this.likes + ", pageId=" + this.pageId + ", photo=" + this.photo + ", title=" + this.title + ", url=" + this.url + ")";
    }

    public WidgetsWidgetPage(@Nullable BaseObjectCount baseObjectCount, @Nullable Integer num, @Nullable String str, @Nullable Integer num2, @Nullable BaseObjectCount baseObjectCount2, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.comments = baseObjectCount;
        this.date = num;
        this.description = str;
        this.id = num2;
        this.likes = baseObjectCount2;
        this.pageId = str2;
        this.photo = str3;
        this.title = str4;
        this.url = str5;
    }

    public /* synthetic */ WidgetsWidgetPage(BaseObjectCount baseObjectCount, Integer num, String str, Integer num2, BaseObjectCount baseObjectCount2, String str2, String str3, String str4, String str5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : baseObjectCount, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : num2, (i11 & 16) != 0 ? null : baseObjectCount2, (i11 & 32) != 0 ? null : str2, (i11 & 64) != 0 ? null : str3, (i11 & 128) != 0 ? null : str4, (i11 & 256) != 0 ? null : str5);
    }
}
