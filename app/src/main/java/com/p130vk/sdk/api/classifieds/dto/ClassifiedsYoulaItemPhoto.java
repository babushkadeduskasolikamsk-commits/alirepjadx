package com.p130vk.sdk.api.classifieds.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.photos.dto.PhotosPhoto;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m57991d2 = {"Lcom/vk/sdk/api/classifieds/dto/ClassifiedsYoulaItemPhoto;", "", "photo", "Lcom/vk/sdk/api/photos/dto/PhotosPhoto;", "url", "", "(Lcom/vk/sdk/api/photos/dto/PhotosPhoto;Ljava/lang/String;)V", "getPhoto", "()Lcom/vk/sdk/api/photos/dto/PhotosPhoto;", "getUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ClassifiedsYoulaItemPhoto {

    @SerializedName("photo")
    @Nullable
    private final PhotosPhoto photo;

    @SerializedName("url")
    @Nullable
    private final String url;

    public ClassifiedsYoulaItemPhoto() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ClassifiedsYoulaItemPhoto copy$default(ClassifiedsYoulaItemPhoto classifiedsYoulaItemPhoto, PhotosPhoto photosPhoto, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            photosPhoto = classifiedsYoulaItemPhoto.photo;
        }
        if ((i11 & 2) != 0) {
            str = classifiedsYoulaItemPhoto.url;
        }
        return classifiedsYoulaItemPhoto.copy(photosPhoto, str);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final PhotosPhoto getPhoto() {
        return this.photo;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final ClassifiedsYoulaItemPhoto copy(@Nullable PhotosPhoto photo, @Nullable String url) {
        return new ClassifiedsYoulaItemPhoto(photo, url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClassifiedsYoulaItemPhoto)) {
            return false;
        }
        ClassifiedsYoulaItemPhoto classifiedsYoulaItemPhoto = (ClassifiedsYoulaItemPhoto) other;
        return Intrinsics.areEqual(this.photo, classifiedsYoulaItemPhoto.photo) && Intrinsics.areEqual(this.url, classifiedsYoulaItemPhoto.url);
    }

    @Nullable
    public final PhotosPhoto getPhoto() {
        return this.photo;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        PhotosPhoto photosPhoto = this.photo;
        int iHashCode = (photosPhoto == null ? 0 : photosPhoto.hashCode()) * 31;
        String str = this.url;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ClassifiedsYoulaItemPhoto(photo=" + this.photo + ", url=" + this.url + ")";
    }

    public ClassifiedsYoulaItemPhoto(@Nullable PhotosPhoto photosPhoto, @Nullable String str) {
        this.photo = photosPhoto;
        this.url = str;
    }

    public /* synthetic */ ClassifiedsYoulaItemPhoto(PhotosPhoto photosPhoto, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : photosPhoto, (i11 & 2) != 0 ? null : str);
    }
}
