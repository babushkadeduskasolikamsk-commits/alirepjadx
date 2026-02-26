package com.p130vk.sdk.api.photos.dto;

import com.adjust.sdk.Constants;
import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.extension.UCCore;
import com.p130vk.dto.common.p132id.UserId;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001eJ\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0011\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017HÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0007HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010P\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010Q\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010R\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0094\u0002\u0010S\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010TJ\u0013\u0010U\u001a\u00020V2\b\u0010W\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010X\u001a\u00020\u0003HÖ\u0001J\t\u0010Y\u001a\u00020\tHÖ\u0001R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u001a\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\b+\u0010)R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010 R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010 R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b4\u0010%R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b5\u0010%R\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b8\u0010%R\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b9\u0010%R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010 R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010-R\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b<\u0010%¨\u0006Z"}, m57991d2 = {"Lcom/vk/sdk/api/photos/dto/PhotosPhotoXtrTagInfo;", "", "albumId", "", "date", "id", "ownerId", "Lcom/vk/dto/common/id/UserId;", "accessKey", "", "height", AddressConverterKt.EXTRA_LATITUDE, "", Constants.LONG, "photo1280", "photo130", "photo2560", "photo604", "photo75", "photo807", "placerId", "postId", "sizes", "", "Lcom/vk/sdk/api/photos/dto/PhotosPhotoSizes;", "tagCreated", "tagId", "text", "userId", "width", "(IIILcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;Ljava/lang/Integer;)V", "getAccessKey", "()Ljava/lang/String;", "getAlbumId", "()I", "getDate", "getHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getId", "getLat", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getLong", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getPhoto1280", "getPhoto130", "getPhoto2560", "getPhoto604", "getPhoto75", "getPhoto807", "getPlacerId", "getPostId", "getSizes", "()Ljava/util/List;", "getTagCreated", "getTagId", "getText", "getUserId", "getWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IIILcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;Ljava/lang/Integer;)Lcom/vk/sdk/api/photos/dto/PhotosPhotoXtrTagInfo;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PhotosPhotoXtrTagInfo {

    @SerializedName("access_key")
    @Nullable
    private final String accessKey;

    @SerializedName("album_id")
    private final int albumId;

    @SerializedName("date")
    private final int date;

    @SerializedName("height")
    @Nullable
    private final Integer height;

    @SerializedName("id")
    private final int id;

    @SerializedName(AddressConverterKt.EXTRA_LATITUDE)
    @Nullable
    private final Float lat;

    @SerializedName(Constants.LONG)
    @Nullable
    private final Float long;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @NotNull
    private final UserId ownerId;

    @SerializedName("photo_1280")
    @Nullable
    private final String photo1280;

    @SerializedName("photo_130")
    @Nullable
    private final String photo130;

    @SerializedName("photo_2560")
    @Nullable
    private final String photo2560;

    @SerializedName("photo_604")
    @Nullable
    private final String photo604;

    @SerializedName("photo_75")
    @Nullable
    private final String photo75;

    @SerializedName("photo_807")
    @Nullable
    private final String photo807;

    @SerializedName("placer_id")
    @Nullable
    private final Integer placerId;

    @SerializedName("post_id")
    @Nullable
    private final Integer postId;

    @SerializedName("sizes")
    @Nullable
    private final List<PhotosPhotoSizes> sizes;

    @SerializedName("tag_created")
    @Nullable
    private final Integer tagCreated;

    @SerializedName("tag_id")
    @Nullable
    private final Integer tagId;

    @SerializedName("text")
    @Nullable
    private final String text;

    @SerializedName(InsAccessToken.USER_ID)
    @Nullable
    private final UserId userId;

    @SerializedName("width")
    @Nullable
    private final Integer width;

    public PhotosPhotoXtrTagInfo(int i11, int i12, int i13, @NotNull UserId ownerId, @Nullable String str, @Nullable Integer num, @Nullable Float f11, @Nullable Float f12, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable Integer num2, @Nullable Integer num3, @Nullable List<PhotosPhotoSizes> list, @Nullable Integer num4, @Nullable Integer num5, @Nullable String str8, @Nullable UserId userId, @Nullable Integer num6) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        this.albumId = i11;
        this.date = i12;
        this.id = i13;
        this.ownerId = ownerId;
        this.accessKey = str;
        this.height = num;
        this.lat = f11;
        this.long = f12;
        this.photo1280 = str2;
        this.photo130 = str3;
        this.photo2560 = str4;
        this.photo604 = str5;
        this.photo75 = str6;
        this.photo807 = str7;
        this.placerId = num2;
        this.postId = num3;
        this.sizes = list;
        this.tagCreated = num4;
        this.tagId = num5;
        this.text = str8;
        this.userId = userId;
        this.width = num6;
    }

    public static /* synthetic */ PhotosPhotoXtrTagInfo copy$default(PhotosPhotoXtrTagInfo photosPhotoXtrTagInfo, int i11, int i12, int i13, UserId userId, String str, Integer num, Float f11, Float f12, String str2, String str3, String str4, String str5, String str6, String str7, Integer num2, Integer num3, List list, Integer num4, Integer num5, String str8, UserId userId2, Integer num6, int i14, Object obj) {
        Integer num7;
        UserId userId3;
        int i15 = (i14 & 1) != 0 ? photosPhotoXtrTagInfo.albumId : i11;
        int i16 = (i14 & 2) != 0 ? photosPhotoXtrTagInfo.date : i12;
        int i17 = (i14 & 4) != 0 ? photosPhotoXtrTagInfo.id : i13;
        UserId userId4 = (i14 & 8) != 0 ? photosPhotoXtrTagInfo.ownerId : userId;
        String str9 = (i14 & 16) != 0 ? photosPhotoXtrTagInfo.accessKey : str;
        Integer num8 = (i14 & 32) != 0 ? photosPhotoXtrTagInfo.height : num;
        Float f13 = (i14 & 64) != 0 ? photosPhotoXtrTagInfo.lat : f11;
        Float f14 = (i14 & 128) != 0 ? photosPhotoXtrTagInfo.long : f12;
        String str10 = (i14 & 256) != 0 ? photosPhotoXtrTagInfo.photo1280 : str2;
        String str11 = (i14 & 512) != 0 ? photosPhotoXtrTagInfo.photo130 : str3;
        String str12 = (i14 & 1024) != 0 ? photosPhotoXtrTagInfo.photo2560 : str4;
        String str13 = (i14 & 2048) != 0 ? photosPhotoXtrTagInfo.photo604 : str5;
        String str14 = (i14 & 4096) != 0 ? photosPhotoXtrTagInfo.photo75 : str6;
        String str15 = (i14 & 8192) != 0 ? photosPhotoXtrTagInfo.photo807 : str7;
        int i18 = i15;
        Integer num9 = (i14 & 16384) != 0 ? photosPhotoXtrTagInfo.placerId : num2;
        Integer num10 = (i14 & 32768) != 0 ? photosPhotoXtrTagInfo.postId : num3;
        List list2 = (i14 & 65536) != 0 ? photosPhotoXtrTagInfo.sizes : list;
        Integer num11 = (i14 & 131072) != 0 ? photosPhotoXtrTagInfo.tagCreated : num4;
        Integer num12 = (i14 & 262144) != 0 ? photosPhotoXtrTagInfo.tagId : num5;
        String str16 = (i14 & 524288) != 0 ? photosPhotoXtrTagInfo.text : str8;
        UserId userId5 = (i14 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? photosPhotoXtrTagInfo.userId : userId2;
        if ((i14 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0) {
            userId3 = userId5;
            num7 = photosPhotoXtrTagInfo.width;
        } else {
            num7 = num6;
            userId3 = userId5;
        }
        return photosPhotoXtrTagInfo.copy(i18, i16, i17, userId4, str9, num8, f13, f14, str10, str11, str12, str13, str14, str15, num9, num10, list2, num11, num12, str16, userId3, num7);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAlbumId() {
        return this.albumId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getPhoto130() {
        return this.photo130;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getPhoto2560() {
        return this.photo2560;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getPhoto604() {
        return this.photo604;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getPhoto75() {
        return this.photo75;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getPhoto807() {
        return this.photo807;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final Integer getPlacerId() {
        return this.placerId;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final Integer getPostId() {
        return this.postId;
    }

    @Nullable
    public final List<PhotosPhotoSizes> component17() {
        return this.sizes;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final Integer getTagCreated() {
        return this.tagCreated;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final Integer getTagId() {
        return this.tagId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDate() {
        return this.date;
    }

    @Nullable
    /* renamed from: component20, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* renamed from: component21, reason: from getter */
    public final UserId getUserId() {
        return this.userId;
    }

    @Nullable
    /* renamed from: component22, reason: from getter */
    public final Integer getWidth() {
        return this.width;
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

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getAccessKey() {
        return this.accessKey;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Float getLat() {
        return this.lat;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Float getLong() {
        return this.long;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getPhoto1280() {
        return this.photo1280;
    }

    @NotNull
    public final PhotosPhotoXtrTagInfo copy(int albumId, int date, int id2, @NotNull UserId ownerId, @Nullable String accessKey, @Nullable Integer height, @Nullable Float lat, @Nullable Float f11, @Nullable String photo1280, @Nullable String photo130, @Nullable String photo2560, @Nullable String photo604, @Nullable String photo75, @Nullable String photo807, @Nullable Integer placerId, @Nullable Integer postId, @Nullable List<PhotosPhotoSizes> sizes, @Nullable Integer tagCreated, @Nullable Integer tagId, @Nullable String text, @Nullable UserId userId, @Nullable Integer width) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        return new PhotosPhotoXtrTagInfo(albumId, date, id2, ownerId, accessKey, height, lat, f11, photo1280, photo130, photo2560, photo604, photo75, photo807, placerId, postId, sizes, tagCreated, tagId, text, userId, width);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotosPhotoXtrTagInfo)) {
            return false;
        }
        PhotosPhotoXtrTagInfo photosPhotoXtrTagInfo = (PhotosPhotoXtrTagInfo) other;
        return this.albumId == photosPhotoXtrTagInfo.albumId && this.date == photosPhotoXtrTagInfo.date && this.id == photosPhotoXtrTagInfo.id && Intrinsics.areEqual(this.ownerId, photosPhotoXtrTagInfo.ownerId) && Intrinsics.areEqual(this.accessKey, photosPhotoXtrTagInfo.accessKey) && Intrinsics.areEqual(this.height, photosPhotoXtrTagInfo.height) && Intrinsics.areEqual((Object) this.lat, (Object) photosPhotoXtrTagInfo.lat) && Intrinsics.areEqual((Object) this.long, (Object) photosPhotoXtrTagInfo.long) && Intrinsics.areEqual(this.photo1280, photosPhotoXtrTagInfo.photo1280) && Intrinsics.areEqual(this.photo130, photosPhotoXtrTagInfo.photo130) && Intrinsics.areEqual(this.photo2560, photosPhotoXtrTagInfo.photo2560) && Intrinsics.areEqual(this.photo604, photosPhotoXtrTagInfo.photo604) && Intrinsics.areEqual(this.photo75, photosPhotoXtrTagInfo.photo75) && Intrinsics.areEqual(this.photo807, photosPhotoXtrTagInfo.photo807) && Intrinsics.areEqual(this.placerId, photosPhotoXtrTagInfo.placerId) && Intrinsics.areEqual(this.postId, photosPhotoXtrTagInfo.postId) && Intrinsics.areEqual(this.sizes, photosPhotoXtrTagInfo.sizes) && Intrinsics.areEqual(this.tagCreated, photosPhotoXtrTagInfo.tagCreated) && Intrinsics.areEqual(this.tagId, photosPhotoXtrTagInfo.tagId) && Intrinsics.areEqual(this.text, photosPhotoXtrTagInfo.text) && Intrinsics.areEqual(this.userId, photosPhotoXtrTagInfo.userId) && Intrinsics.areEqual(this.width, photosPhotoXtrTagInfo.width);
    }

    @Nullable
    public final String getAccessKey() {
        return this.accessKey;
    }

    public final int getAlbumId() {
        return this.albumId;
    }

    public final int getDate() {
        return this.date;
    }

    @Nullable
    public final Integer getHeight() {
        return this.height;
    }

    public final int getId() {
        return this.id;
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
    public final String getPhoto1280() {
        return this.photo1280;
    }

    @Nullable
    public final String getPhoto130() {
        return this.photo130;
    }

    @Nullable
    public final String getPhoto2560() {
        return this.photo2560;
    }

    @Nullable
    public final String getPhoto604() {
        return this.photo604;
    }

    @Nullable
    public final String getPhoto75() {
        return this.photo75;
    }

    @Nullable
    public final String getPhoto807() {
        return this.photo807;
    }

    @Nullable
    public final Integer getPlacerId() {
        return this.placerId;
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
    public final Integer getTagCreated() {
        return this.tagCreated;
    }

    @Nullable
    public final Integer getTagId() {
        return this.tagId;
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

    public int hashCode() {
        int iHashCode = ((((((this.albumId * 31) + this.date) * 31) + this.id) * 31) + this.ownerId.hashCode()) * 31;
        String str = this.accessKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.height;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Float f11 = this.lat;
        int iHashCode4 = (iHashCode3 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Float f12 = this.long;
        int iHashCode5 = (iHashCode4 + (f12 == null ? 0 : f12.hashCode())) * 31;
        String str2 = this.photo1280;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.photo130;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.photo2560;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.photo604;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.photo75;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.photo807;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num2 = this.placerId;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.postId;
        int iHashCode13 = (iHashCode12 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<PhotosPhotoSizes> list = this.sizes;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num4 = this.tagCreated;
        int iHashCode15 = (iHashCode14 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.tagId;
        int iHashCode16 = (iHashCode15 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str8 = this.text;
        int iHashCode17 = (iHashCode16 + (str8 == null ? 0 : str8.hashCode())) * 31;
        UserId userId = this.userId;
        int iHashCode18 = (iHashCode17 + (userId == null ? 0 : userId.hashCode())) * 31;
        Integer num6 = this.width;
        return iHashCode18 + (num6 != null ? num6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PhotosPhotoXtrTagInfo(albumId=" + this.albumId + ", date=" + this.date + ", id=" + this.id + ", ownerId=" + this.ownerId + ", accessKey=" + this.accessKey + ", height=" + this.height + ", lat=" + this.lat + ", long=" + this.long + ", photo1280=" + this.photo1280 + ", photo130=" + this.photo130 + ", photo2560=" + this.photo2560 + ", photo604=" + this.photo604 + ", photo75=" + this.photo75 + ", photo807=" + this.photo807 + ", placerId=" + this.placerId + ", postId=" + this.postId + ", sizes=" + this.sizes + ", tagCreated=" + this.tagCreated + ", tagId=" + this.tagId + ", text=" + this.text + ", userId=" + this.userId + ", width=" + this.width + ")";
    }

    public /* synthetic */ PhotosPhotoXtrTagInfo(int i11, int i12, int i13, UserId userId, String str, Integer num, Float f11, Float f12, String str2, String str3, String str4, String str5, String str6, String str7, Integer num2, Integer num3, List list, Integer num4, Integer num5, String str8, UserId userId2, Integer num6, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, i13, userId, (i14 & 16) != 0 ? null : str, (i14 & 32) != 0 ? null : num, (i14 & 64) != 0 ? null : f11, (i14 & 128) != 0 ? null : f12, (i14 & 256) != 0 ? null : str2, (i14 & 512) != 0 ? null : str3, (i14 & 1024) != 0 ? null : str4, (i14 & 2048) != 0 ? null : str5, (i14 & 4096) != 0 ? null : str6, (i14 & 8192) != 0 ? null : str7, (i14 & 16384) != 0 ? null : num2, (32768 & i14) != 0 ? null : num3, (65536 & i14) != 0 ? null : list, (131072 & i14) != 0 ? null : num4, (262144 & i14) != 0 ? null : num5, (524288 & i14) != 0 ? null : str8, (1048576 & i14) != 0 ? null : userId2, (i14 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? null : num6);
    }
}
