package com.p130vk.sdk.api.classifieds.dto;

import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010-\u001a\u00020\fHÆ\u0003J\t\u0010.\u001a\u00020\u000eHÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\u0089\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u00102\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u000eHÖ\u0001J\t\u00105\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0012\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0018R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0016\u0010\u0011\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0016\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001a¨\u00066"}, m57991d2 = {"Lcom/vk/sdk/api/classifieds/dto/ClassifiedsYoulaGroupsBlockItem;", "", "groupId", "Lcom/vk/dto/common/id/UserId;", ShareConstants.SHARE_TITLE, "", "subtitle", "url", "products", "", "Lcom/vk/sdk/api/classifieds/dto/ClassifiedsYoulaGroupsBlockProduct;", "hasNew", "", "newCount", "", "photo50", "photo100", "photo200", "isSubscribed", "lastPhotoText", "(Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getGroupId", "()Lcom/vk/dto/common/id/UserId;", "getHasNew", "()Z", "getLastPhotoText", "()Ljava/lang/String;", "getNewCount", "()I", "getPhoto100", "getPhoto200", "getPhoto50", "getProducts", "()Ljava/util/List;", "getSubtitle", "getTitle", "getUrl", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ClassifiedsYoulaGroupsBlockItem {

    @SerializedName("group_id")
    @NotNull
    private final UserId groupId;

    @SerializedName("has_new")
    private final boolean hasNew;

    @SerializedName("is_subscribed")
    private final boolean isSubscribed;

    @SerializedName("last_photo_text")
    @Nullable
    private final String lastPhotoText;

    @SerializedName("new_count")
    private final int newCount;

    @SerializedName("photo_100")
    @NotNull
    private final String photo100;

    @SerializedName("photo_200")
    @NotNull
    private final String photo200;

    @SerializedName("photo_50")
    @NotNull
    private final String photo50;

    @SerializedName("products")
    @NotNull
    private final List<ClassifiedsYoulaGroupsBlockProduct> products;

    @SerializedName("subtitle")
    @NotNull
    private final String subtitle;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    @SerializedName("url")
    @NotNull
    private final String url;

    public ClassifiedsYoulaGroupsBlockItem(@NotNull UserId groupId, @NotNull String title, @NotNull String subtitle, @NotNull String url, @NotNull List<ClassifiedsYoulaGroupsBlockProduct> products, boolean z11, int i11, @NotNull String photo50, @NotNull String photo100, @NotNull String photo200, boolean z12, @Nullable String str) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(photo50, "photo50");
        Intrinsics.checkNotNullParameter(photo100, "photo100");
        Intrinsics.checkNotNullParameter(photo200, "photo200");
        this.groupId = groupId;
        this.title = title;
        this.subtitle = subtitle;
        this.url = url;
        this.products = products;
        this.hasNew = z11;
        this.newCount = i11;
        this.photo50 = photo50;
        this.photo100 = photo100;
        this.photo200 = photo200;
        this.isSubscribed = z12;
        this.lastPhotoText = str;
    }

    public static /* synthetic */ ClassifiedsYoulaGroupsBlockItem copy$default(ClassifiedsYoulaGroupsBlockItem classifiedsYoulaGroupsBlockItem, UserId userId, String str, String str2, String str3, List list, boolean z11, int i11, String str4, String str5, String str6, boolean z12, String str7, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            userId = classifiedsYoulaGroupsBlockItem.groupId;
        }
        if ((i12 & 2) != 0) {
            str = classifiedsYoulaGroupsBlockItem.title;
        }
        if ((i12 & 4) != 0) {
            str2 = classifiedsYoulaGroupsBlockItem.subtitle;
        }
        if ((i12 & 8) != 0) {
            str3 = classifiedsYoulaGroupsBlockItem.url;
        }
        if ((i12 & 16) != 0) {
            list = classifiedsYoulaGroupsBlockItem.products;
        }
        if ((i12 & 32) != 0) {
            z11 = classifiedsYoulaGroupsBlockItem.hasNew;
        }
        if ((i12 & 64) != 0) {
            i11 = classifiedsYoulaGroupsBlockItem.newCount;
        }
        if ((i12 & 128) != 0) {
            str4 = classifiedsYoulaGroupsBlockItem.photo50;
        }
        if ((i12 & 256) != 0) {
            str5 = classifiedsYoulaGroupsBlockItem.photo100;
        }
        if ((i12 & 512) != 0) {
            str6 = classifiedsYoulaGroupsBlockItem.photo200;
        }
        if ((i12 & 1024) != 0) {
            z12 = classifiedsYoulaGroupsBlockItem.isSubscribed;
        }
        if ((i12 & 2048) != 0) {
            str7 = classifiedsYoulaGroupsBlockItem.lastPhotoText;
        }
        boolean z13 = z12;
        String str8 = str7;
        String str9 = str5;
        String str10 = str6;
        int i13 = i11;
        String str11 = str4;
        List list2 = list;
        boolean z14 = z11;
        return classifiedsYoulaGroupsBlockItem.copy(userId, str, str2, str3, list2, z14, i13, str11, str9, str10, z13, str8);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final UserId getGroupId() {
        return this.groupId;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getPhoto200() {
        return this.photo200;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getIsSubscribed() {
        return this.isSubscribed;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getLastPhotoText() {
        return this.lastPhotoText;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final List<ClassifiedsYoulaGroupsBlockProduct> component5() {
        return this.products;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getHasNew() {
        return this.hasNew;
    }

    /* renamed from: component7, reason: from getter */
    public final int getNewCount() {
        return this.newCount;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getPhoto50() {
        return this.photo50;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getPhoto100() {
        return this.photo100;
    }

    @NotNull
    public final ClassifiedsYoulaGroupsBlockItem copy(@NotNull UserId groupId, @NotNull String title, @NotNull String subtitle, @NotNull String url, @NotNull List<ClassifiedsYoulaGroupsBlockProduct> products, boolean hasNew, int newCount, @NotNull String photo50, @NotNull String photo100, @NotNull String photo200, boolean isSubscribed, @Nullable String lastPhotoText) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(photo50, "photo50");
        Intrinsics.checkNotNullParameter(photo100, "photo100");
        Intrinsics.checkNotNullParameter(photo200, "photo200");
        return new ClassifiedsYoulaGroupsBlockItem(groupId, title, subtitle, url, products, hasNew, newCount, photo50, photo100, photo200, isSubscribed, lastPhotoText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClassifiedsYoulaGroupsBlockItem)) {
            return false;
        }
        ClassifiedsYoulaGroupsBlockItem classifiedsYoulaGroupsBlockItem = (ClassifiedsYoulaGroupsBlockItem) other;
        return Intrinsics.areEqual(this.groupId, classifiedsYoulaGroupsBlockItem.groupId) && Intrinsics.areEqual(this.title, classifiedsYoulaGroupsBlockItem.title) && Intrinsics.areEqual(this.subtitle, classifiedsYoulaGroupsBlockItem.subtitle) && Intrinsics.areEqual(this.url, classifiedsYoulaGroupsBlockItem.url) && Intrinsics.areEqual(this.products, classifiedsYoulaGroupsBlockItem.products) && this.hasNew == classifiedsYoulaGroupsBlockItem.hasNew && this.newCount == classifiedsYoulaGroupsBlockItem.newCount && Intrinsics.areEqual(this.photo50, classifiedsYoulaGroupsBlockItem.photo50) && Intrinsics.areEqual(this.photo100, classifiedsYoulaGroupsBlockItem.photo100) && Intrinsics.areEqual(this.photo200, classifiedsYoulaGroupsBlockItem.photo200) && this.isSubscribed == classifiedsYoulaGroupsBlockItem.isSubscribed && Intrinsics.areEqual(this.lastPhotoText, classifiedsYoulaGroupsBlockItem.lastPhotoText);
    }

    @NotNull
    public final UserId getGroupId() {
        return this.groupId;
    }

    public final boolean getHasNew() {
        return this.hasNew;
    }

    @Nullable
    public final String getLastPhotoText() {
        return this.lastPhotoText;
    }

    public final int getNewCount() {
        return this.newCount;
    }

    @NotNull
    public final String getPhoto100() {
        return this.photo100;
    }

    @NotNull
    public final String getPhoto200() {
        return this.photo200;
    }

    @NotNull
    public final String getPhoto50() {
        return this.photo50;
    }

    @NotNull
    public final List<ClassifiedsYoulaGroupsBlockProduct> getProducts() {
        return this.products;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((((((this.groupId.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.url.hashCode()) * 31) + this.products.hashCode()) * 31;
        boolean z11 = this.hasNew;
        int i11 = z11;
        if (z11 != 0) {
            i11 = 1;
        }
        int iHashCode2 = (((((((((iHashCode + i11) * 31) + this.newCount) * 31) + this.photo50.hashCode()) * 31) + this.photo100.hashCode()) * 31) + this.photo200.hashCode()) * 31;
        boolean z12 = this.isSubscribed;
        int i12 = (iHashCode2 + (z12 ? 1 : z12 ? 1 : 0)) * 31;
        String str = this.lastPhotoText;
        return i12 + (str == null ? 0 : str.hashCode());
    }

    public final boolean isSubscribed() {
        return this.isSubscribed;
    }

    @NotNull
    public String toString() {
        return "ClassifiedsYoulaGroupsBlockItem(groupId=" + this.groupId + ", title=" + this.title + ", subtitle=" + this.subtitle + ", url=" + this.url + ", products=" + this.products + ", hasNew=" + this.hasNew + ", newCount=" + this.newCount + ", photo50=" + this.photo50 + ", photo100=" + this.photo100 + ", photo200=" + this.photo200 + ", isSubscribed=" + this.isSubscribed + ", lastPhotoText=" + this.lastPhotoText + ")";
    }

    public /* synthetic */ ClassifiedsYoulaGroupsBlockItem(UserId userId, String str, String str2, String str3, List list, boolean z11, int i11, String str4, String str5, String str6, boolean z12, String str7, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(userId, str, str2, str3, list, z11, i11, str4, str5, str6, z12, (i12 & 2048) != 0 ? null : str7);
    }
}
