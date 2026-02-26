package com.p130vk.sdk.api.photos.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003J]\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\tHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u0006)"}, m57991d2 = {"Lcom/vk/sdk/api/photos/dto/PhotosPhotoAlbum;", "", InsAccessToken.CREATED, "", "id", "ownerId", "Lcom/vk/dto/common/id/UserId;", "size", ShareConstants.SHARE_TITLE, "", "updated", "description", "thumb", "Lcom/vk/sdk/api/photos/dto/PhotosPhoto;", "(IILcom/vk/dto/common/id/UserId;ILjava/lang/String;ILjava/lang/String;Lcom/vk/sdk/api/photos/dto/PhotosPhoto;)V", "getCreated", "()I", "getDescription", "()Ljava/lang/String;", "getId", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getSize", "getThumb", "()Lcom/vk/sdk/api/photos/dto/PhotosPhoto;", "getTitle", "getUpdated", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PhotosPhotoAlbum {

    @SerializedName(InsAccessToken.CREATED)
    private final int created;

    @SerializedName("description")
    @Nullable
    private final String description;

    @SerializedName("id")
    private final int id;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @NotNull
    private final UserId ownerId;

    @SerializedName("size")
    private final int size;

    @SerializedName("thumb")
    @Nullable
    private final PhotosPhoto thumb;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    @SerializedName("updated")
    private final int updated;

    public PhotosPhotoAlbum(int i11, int i12, @NotNull UserId ownerId, int i13, @NotNull String title, int i14, @Nullable String str, @Nullable PhotosPhoto photosPhoto) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(title, "title");
        this.created = i11;
        this.id = i12;
        this.ownerId = ownerId;
        this.size = i13;
        this.title = title;
        this.updated = i14;
        this.description = str;
        this.thumb = photosPhoto;
    }

    public static /* synthetic */ PhotosPhotoAlbum copy$default(PhotosPhotoAlbum photosPhotoAlbum, int i11, int i12, UserId userId, int i13, String str, int i14, String str2, PhotosPhoto photosPhoto, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i11 = photosPhotoAlbum.created;
        }
        if ((i15 & 2) != 0) {
            i12 = photosPhotoAlbum.id;
        }
        if ((i15 & 4) != 0) {
            userId = photosPhotoAlbum.ownerId;
        }
        if ((i15 & 8) != 0) {
            i13 = photosPhotoAlbum.size;
        }
        if ((i15 & 16) != 0) {
            str = photosPhotoAlbum.title;
        }
        if ((i15 & 32) != 0) {
            i14 = photosPhotoAlbum.updated;
        }
        if ((i15 & 64) != 0) {
            str2 = photosPhotoAlbum.description;
        }
        if ((i15 & 128) != 0) {
            photosPhoto = photosPhotoAlbum.thumb;
        }
        String str3 = str2;
        PhotosPhoto photosPhoto2 = photosPhoto;
        String str4 = str;
        int i16 = i14;
        return photosPhotoAlbum.copy(i11, i12, userId, i13, str4, i16, str3, photosPhoto2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCreated() {
        return this.created;
    }

    /* renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    /* renamed from: component4, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component6, reason: from getter */
    public final int getUpdated() {
        return this.updated;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final PhotosPhoto getThumb() {
        return this.thumb;
    }

    @NotNull
    public final PhotosPhotoAlbum copy(int created, int id2, @NotNull UserId ownerId, int size, @NotNull String title, int updated, @Nullable String description, @Nullable PhotosPhoto thumb) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(title, "title");
        return new PhotosPhotoAlbum(created, id2, ownerId, size, title, updated, description, thumb);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotosPhotoAlbum)) {
            return false;
        }
        PhotosPhotoAlbum photosPhotoAlbum = (PhotosPhotoAlbum) other;
        return this.created == photosPhotoAlbum.created && this.id == photosPhotoAlbum.id && Intrinsics.areEqual(this.ownerId, photosPhotoAlbum.ownerId) && this.size == photosPhotoAlbum.size && Intrinsics.areEqual(this.title, photosPhotoAlbum.title) && this.updated == photosPhotoAlbum.updated && Intrinsics.areEqual(this.description, photosPhotoAlbum.description) && Intrinsics.areEqual(this.thumb, photosPhotoAlbum.thumb);
    }

    public final int getCreated() {
        return this.created;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    public final int getSize() {
        return this.size;
    }

    @Nullable
    public final PhotosPhoto getThumb() {
        return this.thumb;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getUpdated() {
        return this.updated;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.created * 31) + this.id) * 31) + this.ownerId.hashCode()) * 31) + this.size) * 31) + this.title.hashCode()) * 31) + this.updated) * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        PhotosPhoto photosPhoto = this.thumb;
        return iHashCode2 + (photosPhoto != null ? photosPhoto.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PhotosPhotoAlbum(created=" + this.created + ", id=" + this.id + ", ownerId=" + this.ownerId + ", size=" + this.size + ", title=" + this.title + ", updated=" + this.updated + ", description=" + this.description + ", thumb=" + this.thumb + ")";
    }

    public /* synthetic */ PhotosPhotoAlbum(int i11, int i12, UserId userId, int i13, String str, int i14, String str2, PhotosPhoto photosPhoto, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, userId, i13, str, i14, (i15 & 64) != 0 ? null : str2, (i15 & 128) != 0 ? null : photosPhoto);
    }
}
