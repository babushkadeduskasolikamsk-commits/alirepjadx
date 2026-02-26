package com.p130vk.sdk.api.photos.dto;

import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001e"}, m57991d2 = {"Lcom/vk/sdk/api/photos/dto/PhotosPhotoUpload;", "", "albumId", "", "uploadUrl", "", "userId", "Lcom/vk/dto/common/id/UserId;", "fallbackUploadUrl", "groupId", "(ILjava/lang/String;Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;)V", "getAlbumId", "()I", "getFallbackUploadUrl", "()Ljava/lang/String;", "getGroupId", "()Lcom/vk/dto/common/id/UserId;", "getUploadUrl", "getUserId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PhotosPhotoUpload {

    @SerializedName("album_id")
    private final int albumId;

    @SerializedName("fallback_upload_url")
    @Nullable
    private final String fallbackUploadUrl;

    @SerializedName("group_id")
    @Nullable
    private final UserId groupId;

    @SerializedName("upload_url")
    @NotNull
    private final String uploadUrl;

    @SerializedName(InsAccessToken.USER_ID)
    @NotNull
    private final UserId userId;

    public PhotosPhotoUpload(int i11, @NotNull String uploadUrl, @NotNull UserId userId, @Nullable String str, @Nullable UserId userId2) {
        Intrinsics.checkNotNullParameter(uploadUrl, "uploadUrl");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.albumId = i11;
        this.uploadUrl = uploadUrl;
        this.userId = userId;
        this.fallbackUploadUrl = str;
        this.groupId = userId2;
    }

    public static /* synthetic */ PhotosPhotoUpload copy$default(PhotosPhotoUpload photosPhotoUpload, int i11, String str, UserId userId, String str2, UserId userId2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = photosPhotoUpload.albumId;
        }
        if ((i12 & 2) != 0) {
            str = photosPhotoUpload.uploadUrl;
        }
        if ((i12 & 4) != 0) {
            userId = photosPhotoUpload.userId;
        }
        if ((i12 & 8) != 0) {
            str2 = photosPhotoUpload.fallbackUploadUrl;
        }
        if ((i12 & 16) != 0) {
            userId2 = photosPhotoUpload.groupId;
        }
        UserId userId3 = userId2;
        UserId userId4 = userId;
        return photosPhotoUpload.copy(i11, str, userId4, str2, userId3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAlbumId() {
        return this.albumId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final UserId getUserId() {
        return this.userId;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getFallbackUploadUrl() {
        return this.fallbackUploadUrl;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final UserId getGroupId() {
        return this.groupId;
    }

    @NotNull
    public final PhotosPhotoUpload copy(int albumId, @NotNull String uploadUrl, @NotNull UserId userId, @Nullable String fallbackUploadUrl, @Nullable UserId groupId) {
        Intrinsics.checkNotNullParameter(uploadUrl, "uploadUrl");
        Intrinsics.checkNotNullParameter(userId, "userId");
        return new PhotosPhotoUpload(albumId, uploadUrl, userId, fallbackUploadUrl, groupId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotosPhotoUpload)) {
            return false;
        }
        PhotosPhotoUpload photosPhotoUpload = (PhotosPhotoUpload) other;
        return this.albumId == photosPhotoUpload.albumId && Intrinsics.areEqual(this.uploadUrl, photosPhotoUpload.uploadUrl) && Intrinsics.areEqual(this.userId, photosPhotoUpload.userId) && Intrinsics.areEqual(this.fallbackUploadUrl, photosPhotoUpload.fallbackUploadUrl) && Intrinsics.areEqual(this.groupId, photosPhotoUpload.groupId);
    }

    public final int getAlbumId() {
        return this.albumId;
    }

    @Nullable
    public final String getFallbackUploadUrl() {
        return this.fallbackUploadUrl;
    }

    @Nullable
    public final UserId getGroupId() {
        return this.groupId;
    }

    @NotNull
    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    @NotNull
    public final UserId getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iHashCode = ((((this.albumId * 31) + this.uploadUrl.hashCode()) * 31) + this.userId.hashCode()) * 31;
        String str = this.fallbackUploadUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UserId userId = this.groupId;
        return iHashCode2 + (userId != null ? userId.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PhotosPhotoUpload(albumId=" + this.albumId + ", uploadUrl=" + this.uploadUrl + ", userId=" + this.userId + ", fallbackUploadUrl=" + this.fallbackUploadUrl + ", groupId=" + this.groupId + ")";
    }

    public /* synthetic */ PhotosPhotoUpload(int i11, String str, UserId userId, String str2, UserId userId2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, str, userId, (i12 & 8) != 0 ? null : str2, (i12 & 16) != 0 ? null : userId2);
    }
}
