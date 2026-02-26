package com.p130vk.sdk.api.photos.dto;

import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006'"}, m57991d2 = {"Lcom/vk/sdk/api/photos/dto/PhotosTagsSuggestionItem;", "", ShareConstants.SHARE_TITLE, "", "caption", "type", "buttons", "", "Lcom/vk/sdk/api/photos/dto/PhotosTagsSuggestionItemButton;", "photo", "Lcom/vk/sdk/api/photos/dto/PhotosPhoto;", "tags", "Lcom/vk/sdk/api/photos/dto/PhotosPhotoTag;", "trackCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/vk/sdk/api/photos/dto/PhotosPhoto;Ljava/util/List;Ljava/lang/String;)V", "getButtons", "()Ljava/util/List;", "getCaption", "()Ljava/lang/String;", "getPhoto", "()Lcom/vk/sdk/api/photos/dto/PhotosPhoto;", "getTags", "getTitle", "getTrackCode", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PhotosTagsSuggestionItem {

    @SerializedName("buttons")
    @Nullable
    private final List<PhotosTagsSuggestionItemButton> buttons;

    @SerializedName("caption")
    @Nullable
    private final String caption;

    @SerializedName("photo")
    @Nullable
    private final PhotosPhoto photo;

    @SerializedName("tags")
    @Nullable
    private final List<PhotosPhotoTag> tags;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @Nullable
    private final String title;

    @SerializedName("track_code")
    @Nullable
    private final String trackCode;

    @SerializedName("type")
    @Nullable
    private final String type;

    public PhotosTagsSuggestionItem() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ PhotosTagsSuggestionItem copy$default(PhotosTagsSuggestionItem photosTagsSuggestionItem, String str, String str2, String str3, List list, PhotosPhoto photosPhoto, List list2, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = photosTagsSuggestionItem.title;
        }
        if ((i11 & 2) != 0) {
            str2 = photosTagsSuggestionItem.caption;
        }
        if ((i11 & 4) != 0) {
            str3 = photosTagsSuggestionItem.type;
        }
        if ((i11 & 8) != 0) {
            list = photosTagsSuggestionItem.buttons;
        }
        if ((i11 & 16) != 0) {
            photosPhoto = photosTagsSuggestionItem.photo;
        }
        if ((i11 & 32) != 0) {
            list2 = photosTagsSuggestionItem.tags;
        }
        if ((i11 & 64) != 0) {
            str4 = photosTagsSuggestionItem.trackCode;
        }
        List list3 = list2;
        String str5 = str4;
        PhotosPhoto photosPhoto2 = photosPhoto;
        String str6 = str3;
        return photosTagsSuggestionItem.copy(str, str2, str6, list, photosPhoto2, list3, str5);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final List<PhotosTagsSuggestionItemButton> component4() {
        return this.buttons;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final PhotosPhoto getPhoto() {
        return this.photo;
    }

    @Nullable
    public final List<PhotosPhotoTag> component6() {
        return this.tags;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getTrackCode() {
        return this.trackCode;
    }

    @NotNull
    public final PhotosTagsSuggestionItem copy(@Nullable String title, @Nullable String caption, @Nullable String type, @Nullable List<PhotosTagsSuggestionItemButton> buttons, @Nullable PhotosPhoto photo, @Nullable List<PhotosPhotoTag> tags, @Nullable String trackCode) {
        return new PhotosTagsSuggestionItem(title, caption, type, buttons, photo, tags, trackCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotosTagsSuggestionItem)) {
            return false;
        }
        PhotosTagsSuggestionItem photosTagsSuggestionItem = (PhotosTagsSuggestionItem) other;
        return Intrinsics.areEqual(this.title, photosTagsSuggestionItem.title) && Intrinsics.areEqual(this.caption, photosTagsSuggestionItem.caption) && Intrinsics.areEqual(this.type, photosTagsSuggestionItem.type) && Intrinsics.areEqual(this.buttons, photosTagsSuggestionItem.buttons) && Intrinsics.areEqual(this.photo, photosTagsSuggestionItem.photo) && Intrinsics.areEqual(this.tags, photosTagsSuggestionItem.tags) && Intrinsics.areEqual(this.trackCode, photosTagsSuggestionItem.trackCode);
    }

    @Nullable
    public final List<PhotosTagsSuggestionItemButton> getButtons() {
        return this.buttons;
    }

    @Nullable
    public final String getCaption() {
        return this.caption;
    }

    @Nullable
    public final PhotosPhoto getPhoto() {
        return this.photo;
    }

    @Nullable
    public final List<PhotosPhotoTag> getTags() {
        return this.tags;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getTrackCode() {
        return this.trackCode;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.caption;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<PhotosTagsSuggestionItemButton> list = this.buttons;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        PhotosPhoto photosPhoto = this.photo;
        int iHashCode5 = (iHashCode4 + (photosPhoto == null ? 0 : photosPhoto.hashCode())) * 31;
        List<PhotosPhotoTag> list2 = this.tags;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.trackCode;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PhotosTagsSuggestionItem(title=" + this.title + ", caption=" + this.caption + ", type=" + this.type + ", buttons=" + this.buttons + ", photo=" + this.photo + ", tags=" + this.tags + ", trackCode=" + this.trackCode + ")";
    }

    public PhotosTagsSuggestionItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<PhotosTagsSuggestionItemButton> list, @Nullable PhotosPhoto photosPhoto, @Nullable List<PhotosPhotoTag> list2, @Nullable String str4) {
        this.title = str;
        this.caption = str2;
        this.type = str3;
        this.buttons = list;
        this.photo = photosPhoto;
        this.tags = list2;
        this.trackCode = str4;
    }

    public /* synthetic */ PhotosTagsSuggestionItem(String str, String str2, String str3, List list, PhotosPhoto photosPhoto, List list2, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : list, (i11 & 16) != 0 ? null : photosPhoto, (i11 & 32) != 0 ? null : list2, (i11 & 64) != 0 ? null : str4);
    }
}
