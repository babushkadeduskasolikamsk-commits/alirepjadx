package com.p130vk.sdk.api.classifieds.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\rJP\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\nHÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006#"}, m57991d2 = {"Lcom/vk/sdk/api/classifieds/dto/ClassifiedsYoulaItemVkAuthor;", "", "id", "Lcom/vk/dto/common/id/UserId;", "name", "", "profileLink", "sellerProfileUrl", "photoUrl", "activeItemsCount", "", "(Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getActiveItemsCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getId", "()Lcom/vk/dto/common/id/UserId;", "getName", "()Ljava/lang/String;", "getPhotoUrl", "getProfileLink", "getSellerProfileUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/vk/sdk/api/classifieds/dto/ClassifiedsYoulaItemVkAuthor;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ClassifiedsYoulaItemVkAuthor {

    @SerializedName("active_items_count")
    @Nullable
    private final Integer activeItemsCount;

    @SerializedName("id")
    @NotNull
    private final UserId id;

    @SerializedName("name")
    @NotNull
    private final String name;

    @SerializedName("photo_url")
    @Nullable
    private final String photoUrl;

    @SerializedName("profile_link")
    @NotNull
    private final String profileLink;

    @SerializedName("seller_profile_url")
    @Nullable
    private final String sellerProfileUrl;

    public ClassifiedsYoulaItemVkAuthor(@NotNull UserId id2, @NotNull String name, @NotNull String profileLink, @Nullable String str, @Nullable String str2, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(profileLink, "profileLink");
        this.id = id2;
        this.name = name;
        this.profileLink = profileLink;
        this.sellerProfileUrl = str;
        this.photoUrl = str2;
        this.activeItemsCount = num;
    }

    public static /* synthetic */ ClassifiedsYoulaItemVkAuthor copy$default(ClassifiedsYoulaItemVkAuthor classifiedsYoulaItemVkAuthor, UserId userId, String str, String str2, String str3, String str4, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            userId = classifiedsYoulaItemVkAuthor.id;
        }
        if ((i11 & 2) != 0) {
            str = classifiedsYoulaItemVkAuthor.name;
        }
        if ((i11 & 4) != 0) {
            str2 = classifiedsYoulaItemVkAuthor.profileLink;
        }
        if ((i11 & 8) != 0) {
            str3 = classifiedsYoulaItemVkAuthor.sellerProfileUrl;
        }
        if ((i11 & 16) != 0) {
            str4 = classifiedsYoulaItemVkAuthor.photoUrl;
        }
        if ((i11 & 32) != 0) {
            num = classifiedsYoulaItemVkAuthor.activeItemsCount;
        }
        String str5 = str4;
        Integer num2 = num;
        return classifiedsYoulaItemVkAuthor.copy(userId, str, str2, str3, str5, num2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final UserId getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getProfileLink() {
        return this.profileLink;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getSellerProfileUrl() {
        return this.sellerProfileUrl;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getPhotoUrl() {
        return this.photoUrl;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getActiveItemsCount() {
        return this.activeItemsCount;
    }

    @NotNull
    public final ClassifiedsYoulaItemVkAuthor copy(@NotNull UserId id2, @NotNull String name, @NotNull String profileLink, @Nullable String sellerProfileUrl, @Nullable String photoUrl, @Nullable Integer activeItemsCount) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(profileLink, "profileLink");
        return new ClassifiedsYoulaItemVkAuthor(id2, name, profileLink, sellerProfileUrl, photoUrl, activeItemsCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClassifiedsYoulaItemVkAuthor)) {
            return false;
        }
        ClassifiedsYoulaItemVkAuthor classifiedsYoulaItemVkAuthor = (ClassifiedsYoulaItemVkAuthor) other;
        return Intrinsics.areEqual(this.id, classifiedsYoulaItemVkAuthor.id) && Intrinsics.areEqual(this.name, classifiedsYoulaItemVkAuthor.name) && Intrinsics.areEqual(this.profileLink, classifiedsYoulaItemVkAuthor.profileLink) && Intrinsics.areEqual(this.sellerProfileUrl, classifiedsYoulaItemVkAuthor.sellerProfileUrl) && Intrinsics.areEqual(this.photoUrl, classifiedsYoulaItemVkAuthor.photoUrl) && Intrinsics.areEqual(this.activeItemsCount, classifiedsYoulaItemVkAuthor.activeItemsCount);
    }

    @Nullable
    public final Integer getActiveItemsCount() {
        return this.activeItemsCount;
    }

    @NotNull
    public final UserId getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getPhotoUrl() {
        return this.photoUrl;
    }

    @NotNull
    public final String getProfileLink() {
        return this.profileLink;
    }

    @Nullable
    public final String getSellerProfileUrl() {
        return this.sellerProfileUrl;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.profileLink.hashCode()) * 31;
        String str = this.sellerProfileUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.photoUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.activeItemsCount;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ClassifiedsYoulaItemVkAuthor(id=" + this.id + ", name=" + this.name + ", profileLink=" + this.profileLink + ", sellerProfileUrl=" + this.sellerProfileUrl + ", photoUrl=" + this.photoUrl + ", activeItemsCount=" + this.activeItemsCount + ")";
    }

    public /* synthetic */ ClassifiedsYoulaItemVkAuthor(UserId userId, String str, String str2, String str3, String str4, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(userId, str, str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : num);
    }
}
