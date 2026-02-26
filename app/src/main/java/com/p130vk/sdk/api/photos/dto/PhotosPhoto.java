package com.p130vk.sdk.api.photos.dto;

import com.adjust.sdk.Constants;
import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b9\b\u0086\b\u0018\u00002\u00020\u0001BÕ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001dJ\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010<\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010(J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000eHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010(J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0007HÆ\u0003J\t\u0010G\u001a\u00020\tHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010(J\u0011\u0010J\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010.Jè\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000e2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010MJ\u0013\u0010N\u001a\u00020\t2\b\u0010O\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010P\u001a\u00020\u0003HÖ\u0001J\t\u0010Q\u001a\u00020\u000bHÖ\u0001R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001a\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010/\u001a\u0004\b0\u0010.R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001fR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001fR\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b5\u0010(R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010,R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u001fR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00102R\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b9\u0010(¨\u0006R"}, m57991d2 = {"Lcom/vk/sdk/api/photos/dto/PhotosPhoto;", "", "albumId", "", "date", "id", "ownerId", "Lcom/vk/dto/common/id/UserId;", "hasTags", "", "accessKey", "", "height", "images", "", "Lcom/vk/sdk/api/photos/dto/PhotosImage;", AddressConverterKt.EXTRA_LATITUDE, "", Constants.LONG, "photo256", "canComment", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "place", "postId", "sizes", "Lcom/vk/sdk/api/photos/dto/PhotosPhotoSizes;", "text", "userId", "width", "(IIILcom/vk/dto/common/id/UserId;ZLjava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;Ljava/lang/Integer;)V", "getAccessKey", "()Ljava/lang/String;", "getAlbumId", "()I", "getCanComment", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getDate", "getHasTags", "()Z", "getHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getId", "getImages", "()Ljava/util/List;", "getLat", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getLong", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getPhoto256", "getPlace", "getPostId", "getSizes", "getText", "getUserId", "getWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IIILcom/vk/dto/common/id/UserId;ZLjava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;Ljava/lang/Integer;)Lcom/vk/sdk/api/photos/dto/PhotosPhoto;", "equals", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PhotosPhoto {

    @SerializedName("access_key")
    @Nullable
    private final String accessKey;

    @SerializedName("album_id")
    private final int albumId;

    @SerializedName("can_comment")
    @Nullable
    private final BaseBoolInt canComment;

    @SerializedName("date")
    private final int date;

    @SerializedName("has_tags")
    private final boolean hasTags;

    @SerializedName("height")
    @Nullable
    private final Integer height;

    @SerializedName("id")
    private final int id;

    @SerializedName("images")
    @Nullable
    private final List<PhotosImage> images;

    @SerializedName(AddressConverterKt.EXTRA_LATITUDE)
    @Nullable
    private final Float lat;

    @SerializedName(Constants.LONG)
    @Nullable
    private final Float long;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @NotNull
    private final UserId ownerId;

    @SerializedName("photo_256")
    @Nullable
    private final String photo256;

    @SerializedName("place")
    @Nullable
    private final String place;

    @SerializedName("post_id")
    @Nullable
    private final Integer postId;

    @SerializedName("sizes")
    @Nullable
    private final List<PhotosPhotoSizes> sizes;

    @SerializedName("text")
    @Nullable
    private final String text;

    @SerializedName(InsAccessToken.USER_ID)
    @Nullable
    private final UserId userId;

    @SerializedName("width")
    @Nullable
    private final Integer width;

    public PhotosPhoto(int i11, int i12, int i13, @NotNull UserId ownerId, boolean z11, @Nullable String str, @Nullable Integer num, @Nullable List<PhotosImage> list, @Nullable Float f11, @Nullable Float f12, @Nullable String str2, @Nullable BaseBoolInt baseBoolInt, @Nullable String str3, @Nullable Integer num2, @Nullable List<PhotosPhotoSizes> list2, @Nullable String str4, @Nullable UserId userId, @Nullable Integer num3) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        this.albumId = i11;
        this.date = i12;
        this.id = i13;
        this.ownerId = ownerId;
        this.hasTags = z11;
        this.accessKey = str;
        this.height = num;
        this.images = list;
        this.lat = f11;
        this.long = f12;
        this.photo256 = str2;
        this.canComment = baseBoolInt;
        this.place = str3;
        this.postId = num2;
        this.sizes = list2;
        this.text = str4;
        this.userId = userId;
        this.width = num3;
    }

    public static /* synthetic */ PhotosPhoto copy$default(PhotosPhoto photosPhoto, int i11, int i12, int i13, UserId userId, boolean z11, String str, Integer num, List list, Float f11, Float f12, String str2, BaseBoolInt baseBoolInt, String str3, Integer num2, List list2, String str4, UserId userId2, Integer num3, int i14, Object obj) {
        Integer num4;
        UserId userId3;
        int i15 = (i14 & 1) != 0 ? photosPhoto.albumId : i11;
        int i16 = (i14 & 2) != 0 ? photosPhoto.date : i12;
        int i17 = (i14 & 4) != 0 ? photosPhoto.id : i13;
        UserId userId4 = (i14 & 8) != 0 ? photosPhoto.ownerId : userId;
        boolean z12 = (i14 & 16) != 0 ? photosPhoto.hasTags : z11;
        String str5 = (i14 & 32) != 0 ? photosPhoto.accessKey : str;
        Integer num5 = (i14 & 64) != 0 ? photosPhoto.height : num;
        List list3 = (i14 & 128) != 0 ? photosPhoto.images : list;
        Float f13 = (i14 & 256) != 0 ? photosPhoto.lat : f11;
        Float f14 = (i14 & 512) != 0 ? photosPhoto.long : f12;
        String str6 = (i14 & 1024) != 0 ? photosPhoto.photo256 : str2;
        BaseBoolInt baseBoolInt2 = (i14 & 2048) != 0 ? photosPhoto.canComment : baseBoolInt;
        String str7 = (i14 & 4096) != 0 ? photosPhoto.place : str3;
        Integer num6 = (i14 & 8192) != 0 ? photosPhoto.postId : num2;
        int i18 = i15;
        List list4 = (i14 & 16384) != 0 ? photosPhoto.sizes : list2;
        String str8 = (i14 & 32768) != 0 ? photosPhoto.text : str4;
        UserId userId5 = (i14 & 65536) != 0 ? photosPhoto.userId : userId2;
        if ((i14 & 131072) != 0) {
            userId3 = userId5;
            num4 = photosPhoto.width;
        } else {
            num4 = num3;
            userId3 = userId5;
        }
        return photosPhoto.copy(i18, i16, i17, userId4, z12, str5, num5, list3, f13, f14, str6, baseBoolInt2, str7, num6, list4, str8, userId3, num4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAlbumId() {
        return this.albumId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Float getLong() {
        return this.long;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getPhoto256() {
        return this.photo256;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final BaseBoolInt getCanComment() {
        return this.canComment;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getPlace() {
        return this.place;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final Integer getPostId() {
        return this.postId;
    }

    @Nullable
    public final List<PhotosPhotoSizes> component15() {
        return this.sizes;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final UserId getUserId() {
        return this.userId;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDate() {
        return this.date;
    }

    /* renamed from: component3, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getHasTags() {
        return this.hasTags;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getAccessKey() {
        return this.accessKey;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    @Nullable
    public final List<PhotosImage> component8() {
        return this.images;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Float getLat() {
        return this.lat;
    }

    @NotNull
    public final PhotosPhoto copy(int albumId, int date, int id2, @NotNull UserId ownerId, boolean hasTags, @Nullable String accessKey, @Nullable Integer height, @Nullable List<PhotosImage> images, @Nullable Float lat, @Nullable Float f11, @Nullable String photo256, @Nullable BaseBoolInt canComment, @Nullable String place, @Nullable Integer postId, @Nullable List<PhotosPhotoSizes> sizes, @Nullable String text, @Nullable UserId userId, @Nullable Integer width) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        return new PhotosPhoto(albumId, date, id2, ownerId, hasTags, accessKey, height, images, lat, f11, photo256, canComment, place, postId, sizes, text, userId, width);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotosPhoto)) {
            return false;
        }
        PhotosPhoto photosPhoto = (PhotosPhoto) other;
        return this.albumId == photosPhoto.albumId && this.date == photosPhoto.date && this.id == photosPhoto.id && Intrinsics.areEqual(this.ownerId, photosPhoto.ownerId) && this.hasTags == photosPhoto.hasTags && Intrinsics.areEqual(this.accessKey, photosPhoto.accessKey) && Intrinsics.areEqual(this.height, photosPhoto.height) && Intrinsics.areEqual(this.images, photosPhoto.images) && Intrinsics.areEqual((Object) this.lat, (Object) photosPhoto.lat) && Intrinsics.areEqual((Object) this.long, (Object) photosPhoto.long) && Intrinsics.areEqual(this.photo256, photosPhoto.photo256) && this.canComment == photosPhoto.canComment && Intrinsics.areEqual(this.place, photosPhoto.place) && Intrinsics.areEqual(this.postId, photosPhoto.postId) && Intrinsics.areEqual(this.sizes, photosPhoto.sizes) && Intrinsics.areEqual(this.text, photosPhoto.text) && Intrinsics.areEqual(this.userId, photosPhoto.userId) && Intrinsics.areEqual(this.width, photosPhoto.width);
    }

    @Nullable
    public final String getAccessKey() {
        return this.accessKey;
    }

    public final int getAlbumId() {
        return this.albumId;
    }

    @Nullable
    public final BaseBoolInt getCanComment() {
        return this.canComment;
    }

    public final int getDate() {
        return this.date;
    }

    public final boolean getHasTags() {
        return this.hasTags;
    }

    @Nullable
    public final Integer getHeight() {
        return this.height;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final List<PhotosImage> getImages() {
        return this.images;
    }

    @Nullable
    public final Float getLat() {
        return this.lat;
    }

    @Nullable
    public final Float getLong() {
        return this.long;
    }

    @NotNull
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    public final String getPhoto256() {
        return this.photo256;
    }

    @Nullable
    public final String getPlace() {
        return this.place;
    }

    @Nullable
    public final Integer getPostId() {
        return this.postId;
    }

    @Nullable
    public final List<PhotosPhotoSizes> getSizes() {
        return this.sizes;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final UserId getUserId() {
        return this.userId;
    }

    @Nullable
    public final Integer getWidth() {
        return this.width;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((((this.albumId * 31) + this.date) * 31) + this.id) * 31) + this.ownerId.hashCode()) * 31;
        boolean z11 = this.hasTags;
        int i11 = z11;
        if (z11 != 0) {
            i11 = 1;
        }
        int i12 = (iHashCode + i11) * 31;
        String str = this.accessKey;
        int iHashCode2 = (i12 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.height;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<PhotosImage> list = this.images;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Float f11 = this.lat;
        int iHashCode5 = (iHashCode4 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Float f12 = this.long;
        int iHashCode6 = (iHashCode5 + (f12 == null ? 0 : f12.hashCode())) * 31;
        String str2 = this.photo256;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        BaseBoolInt baseBoolInt = this.canComment;
        int iHashCode8 = (iHashCode7 + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
        String str3 = this.place;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.postId;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<PhotosPhotoSizes> list2 = this.sizes;
        int iHashCode11 = (iHashCode10 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.text;
        int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        UserId userId = this.userId;
        int iHashCode13 = (iHashCode12 + (userId == null ? 0 : userId.hashCode())) * 31;
        Integer num3 = this.width;
        return iHashCode13 + (num3 != null ? num3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PhotosPhoto(albumId=" + this.albumId + ", date=" + this.date + ", id=" + this.id + ", ownerId=" + this.ownerId + ", hasTags=" + this.hasTags + ", accessKey=" + this.accessKey + ", height=" + this.height + ", images=" + this.images + ", lat=" + this.lat + ", long=" + this.long + ", photo256=" + this.photo256 + ", canComment=" + this.canComment + ", place=" + this.place + ", postId=" + this.postId + ", sizes=" + this.sizes + ", text=" + this.text + ", userId=" + this.userId + ", width=" + this.width + ")";
    }

    public /* synthetic */ PhotosPhoto(int i11, int i12, int i13, UserId userId, boolean z11, String str, Integer num, List list, Float f11, Float f12, String str2, BaseBoolInt baseBoolInt, String str3, Integer num2, List list2, String str4, UserId userId2, Integer num3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, i13, userId, z11, (i14 & 32) != 0 ? null : str, (i14 & 64) != 0 ? null : num, (i14 & 128) != 0 ? null : list, (i14 & 256) != 0 ? null : f11, (i14 & 512) != 0 ? null : f12, (i14 & 1024) != 0 ? null : str2, (i14 & 2048) != 0 ? null : baseBoolInt, (i14 & 4096) != 0 ? null : str3, (i14 & 8192) != 0 ? null : num2, (i14 & 16384) != 0 ? null : list2, (32768 & i14) != 0 ? null : str4, (65536 & i14) != 0 ? null : userId2, (i14 & 131072) != 0 ? null : num3);
    }
}
