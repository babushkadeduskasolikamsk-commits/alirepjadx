package com.p130vk.sdk.api.photos.dto;

import com.adjust.sdk.Constants;
import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.extension.UCCore;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.base.dto.BasePropertyExists;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B÷\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001eJ\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0011\u0010F\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0007HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u000b\u0010O\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010Q\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010+J\u0088\u0002\u0010R\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010SJ\u0013\u0010T\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010W\u001a\u00020\u0003HÖ\u0001J\t\u0010X\u001a\u00020\tHÖ\u0001R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010,\u001a\u0004\b-\u0010+R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010 R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010 R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010 R\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b6\u0010%R\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b7\u0010%R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010 R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010/R\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b<\u0010%¨\u0006Y"}, m57991d2 = {"Lcom/vk/sdk/api/photos/dto/PhotosPhotoXtrRealOffset;", "", "albumId", "", "date", "id", "ownerId", "Lcom/vk/dto/common/id/UserId;", "accessKey", "", "height", "hidden", "Lcom/vk/sdk/api/base/dto/BasePropertyExists;", AddressConverterKt.EXTRA_LATITUDE, "", Constants.LONG, "photo1280", "photo130", "photo2560", "photo604", "photo75", "photo807", "postId", "realOffset", "sizes", "", "Lcom/vk/sdk/api/photos/dto/PhotosPhotoSizes;", "text", "userId", "width", "(IIILcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BasePropertyExists;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;Ljava/lang/Integer;)V", "getAccessKey", "()Ljava/lang/String;", "getAlbumId", "()I", "getDate", "getHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHidden", "()Lcom/vk/sdk/api/base/dto/BasePropertyExists;", "getId", "getLat", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getLong", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getPhoto1280", "getPhoto130", "getPhoto2560", "getPhoto604", "getPhoto75", "getPhoto807", "getPostId", "getRealOffset", "getSizes", "()Ljava/util/List;", "getText", "getUserId", "getWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IIILcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BasePropertyExists;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;Ljava/lang/Integer;)Lcom/vk/sdk/api/photos/dto/PhotosPhotoXtrRealOffset;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PhotosPhotoXtrRealOffset {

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

    @SerializedName("hidden")
    @Nullable
    private final BasePropertyExists hidden;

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

    @SerializedName("post_id")
    @Nullable
    private final Integer postId;

    @SerializedName("real_offset")
    @Nullable
    private final Integer realOffset;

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

    public PhotosPhotoXtrRealOffset(int i11, int i12, int i13, @NotNull UserId ownerId, @Nullable String str, @Nullable Integer num, @Nullable BasePropertyExists basePropertyExists, @Nullable Float f11, @Nullable Float f12, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable Integer num2, @Nullable Integer num3, @Nullable List<PhotosPhotoSizes> list, @Nullable String str8, @Nullable UserId userId, @Nullable Integer num4) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        this.albumId = i11;
        this.date = i12;
        this.id = i13;
        this.ownerId = ownerId;
        this.accessKey = str;
        this.height = num;
        this.hidden = basePropertyExists;
        this.lat = f11;
        this.long = f12;
        this.photo1280 = str2;
        this.photo130 = str3;
        this.photo2560 = str4;
        this.photo604 = str5;
        this.photo75 = str6;
        this.photo807 = str7;
        this.postId = num2;
        this.realOffset = num3;
        this.sizes = list;
        this.text = str8;
        this.userId = userId;
        this.width = num4;
    }

    public static /* synthetic */ PhotosPhotoXtrRealOffset copy$default(PhotosPhotoXtrRealOffset photosPhotoXtrRealOffset, int i11, int i12, int i13, UserId userId, String str, Integer num, BasePropertyExists basePropertyExists, Float f11, Float f12, String str2, String str3, String str4, String str5, String str6, String str7, Integer num2, Integer num3, List list, String str8, UserId userId2, Integer num4, int i14, Object obj) {
        Integer num5;
        UserId userId3;
        int i15 = (i14 & 1) != 0 ? photosPhotoXtrRealOffset.albumId : i11;
        int i16 = (i14 & 2) != 0 ? photosPhotoXtrRealOffset.date : i12;
        int i17 = (i14 & 4) != 0 ? photosPhotoXtrRealOffset.id : i13;
        UserId userId4 = (i14 & 8) != 0 ? photosPhotoXtrRealOffset.ownerId : userId;
        String str9 = (i14 & 16) != 0 ? photosPhotoXtrRealOffset.accessKey : str;
        Integer num6 = (i14 & 32) != 0 ? photosPhotoXtrRealOffset.height : num;
        BasePropertyExists basePropertyExists2 = (i14 & 64) != 0 ? photosPhotoXtrRealOffset.hidden : basePropertyExists;
        Float f13 = (i14 & 128) != 0 ? photosPhotoXtrRealOffset.lat : f11;
        Float f14 = (i14 & 256) != 0 ? photosPhotoXtrRealOffset.long : f12;
        String str10 = (i14 & 512) != 0 ? photosPhotoXtrRealOffset.photo1280 : str2;
        String str11 = (i14 & 1024) != 0 ? photosPhotoXtrRealOffset.photo130 : str3;
        String str12 = (i14 & 2048) != 0 ? photosPhotoXtrRealOffset.photo2560 : str4;
        String str13 = (i14 & 4096) != 0 ? photosPhotoXtrRealOffset.photo604 : str5;
        String str14 = (i14 & 8192) != 0 ? photosPhotoXtrRealOffset.photo75 : str6;
        int i18 = i15;
        String str15 = (i14 & 16384) != 0 ? photosPhotoXtrRealOffset.photo807 : str7;
        Integer num7 = (i14 & 32768) != 0 ? photosPhotoXtrRealOffset.postId : num2;
        Integer num8 = (i14 & 65536) != 0 ? photosPhotoXtrRealOffset.realOffset : num3;
        List list2 = (i14 & 131072) != 0 ? photosPhotoXtrRealOffset.sizes : list;
        String str16 = (i14 & 262144) != 0 ? photosPhotoXtrRealOffset.text : str8;
        UserId userId5 = (i14 & 524288) != 0 ? photosPhotoXtrRealOffset.userId : userId2;
        if ((i14 & UCCore.VERIFY_POLICY_WITH_MD5) != 0) {
            userId3 = userId5;
            num5 = photosPhotoXtrRealOffset.width;
        } else {
            num5 = num4;
            userId3 = userId5;
        }
        return photosPhotoXtrRealOffset.copy(i18, i16, i17, userId4, str9, num6, basePropertyExists2, f13, f14, str10, str11, str12, str13, str14, str15, num7, num8, list2, str16, userId3, num5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAlbumId() {
        return this.albumId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getPhoto1280() {
        return this.photo1280;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getPhoto130() {
        return this.photo130;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getPhoto2560() {
        return this.photo2560;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getPhoto604() {
        return this.photo604;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getPhoto75() {
        return this.photo75;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final String getPhoto807() {
        return this.photo807;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final Integer getPostId() {
        return this.postId;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final Integer getRealOffset() {
        return this.realOffset;
    }

    @Nullable
    public final List<PhotosPhotoSizes> component18() {
        return this.sizes;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDate() {
        return this.date;
    }

    @Nullable
    /* renamed from: component20, reason: from getter */
    public final UserId getUserId() {
        return this.userId;
    }

    @Nullable
    /* renamed from: component21, reason: from getter */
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
    public final BasePropertyExists getHidden() {
        return this.hidden;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Float getLat() {
        return this.lat;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Float getLong() {
        return this.long;
    }

    @NotNull
    public final PhotosPhotoXtrRealOffset copy(int albumId, int date, int id2, @NotNull UserId ownerId, @Nullable String accessKey, @Nullable Integer height, @Nullable BasePropertyExists hidden, @Nullable Float lat, @Nullable Float f11, @Nullable String photo1280, @Nullable String photo130, @Nullable String photo2560, @Nullable String photo604, @Nullable String photo75, @Nullable String photo807, @Nullable Integer postId, @Nullable Integer realOffset, @Nullable List<PhotosPhotoSizes> sizes, @Nullable String text, @Nullable UserId userId, @Nullable Integer width) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        return new PhotosPhotoXtrRealOffset(albumId, date, id2, ownerId, accessKey, height, hidden, lat, f11, photo1280, photo130, photo2560, photo604, photo75, photo807, postId, realOffset, sizes, text, userId, width);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotosPhotoXtrRealOffset)) {
            return false;
        }
        PhotosPhotoXtrRealOffset photosPhotoXtrRealOffset = (PhotosPhotoXtrRealOffset) other;
        return this.albumId == photosPhotoXtrRealOffset.albumId && this.date == photosPhotoXtrRealOffset.date && this.id == photosPhotoXtrRealOffset.id && Intrinsics.areEqual(this.ownerId, photosPhotoXtrRealOffset.ownerId) && Intrinsics.areEqual(this.accessKey, photosPhotoXtrRealOffset.accessKey) && Intrinsics.areEqual(this.height, photosPhotoXtrRealOffset.height) && this.hidden == photosPhotoXtrRealOffset.hidden && Intrinsics.areEqual((Object) this.lat, (Object) photosPhotoXtrRealOffset.lat) && Intrinsics.areEqual((Object) this.long, (Object) photosPhotoXtrRealOffset.long) && Intrinsics.areEqual(this.photo1280, photosPhotoXtrRealOffset.photo1280) && Intrinsics.areEqual(this.photo130, photosPhotoXtrRealOffset.photo130) && Intrinsics.areEqual(this.photo2560, photosPhotoXtrRealOffset.photo2560) && Intrinsics.areEqual(this.photo604, photosPhotoXtrRealOffset.photo604) && Intrinsics.areEqual(this.photo75, photosPhotoXtrRealOffset.photo75) && Intrinsics.areEqual(this.photo807, photosPhotoXtrRealOffset.photo807) && Intrinsics.areEqual(this.postId, photosPhotoXtrRealOffset.postId) && Intrinsics.areEqual(this.realOffset, photosPhotoXtrRealOffset.realOffset) && Intrinsics.areEqual(this.sizes, photosPhotoXtrRealOffset.sizes) && Intrinsics.areEqual(this.text, photosPhotoXtrRealOffset.text) && Intrinsics.areEqual(this.userId, photosPhotoXtrRealOffset.userId) && Intrinsics.areEqual(this.width, photosPhotoXtrRealOffset.width);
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

    @Nullable
    public final BasePropertyExists getHidden() {
        return this.hidden;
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
    public final Integer getPostId() {
        return this.postId;
    }

    @Nullable
    public final Integer getRealOffset() {
        return this.realOffset;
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

    public int hashCode() {
        int iHashCode = ((((((this.albumId * 31) + this.date) * 31) + this.id) * 31) + this.ownerId.hashCode()) * 31;
        String str = this.accessKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.height;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        BasePropertyExists basePropertyExists = this.hidden;
        int iHashCode4 = (iHashCode3 + (basePropertyExists == null ? 0 : basePropertyExists.hashCode())) * 31;
        Float f11 = this.lat;
        int iHashCode5 = (iHashCode4 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Float f12 = this.long;
        int iHashCode6 = (iHashCode5 + (f12 == null ? 0 : f12.hashCode())) * 31;
        String str2 = this.photo1280;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.photo130;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.photo2560;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.photo604;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.photo75;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.photo807;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num2 = this.postId;
        int iHashCode13 = (iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.realOffset;
        int iHashCode14 = (iHashCode13 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<PhotosPhotoSizes> list = this.sizes;
        int iHashCode15 = (iHashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        String str8 = this.text;
        int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
        UserId userId = this.userId;
        int iHashCode17 = (iHashCode16 + (userId == null ? 0 : userId.hashCode())) * 31;
        Integer num4 = this.width;
        return iHashCode17 + (num4 != null ? num4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PhotosPhotoXtrRealOffset(albumId=" + this.albumId + ", date=" + this.date + ", id=" + this.id + ", ownerId=" + this.ownerId + ", accessKey=" + this.accessKey + ", height=" + this.height + ", hidden=" + this.hidden + ", lat=" + this.lat + ", long=" + this.long + ", photo1280=" + this.photo1280 + ", photo130=" + this.photo130 + ", photo2560=" + this.photo2560 + ", photo604=" + this.photo604 + ", photo75=" + this.photo75 + ", photo807=" + this.photo807 + ", postId=" + this.postId + ", realOffset=" + this.realOffset + ", sizes=" + this.sizes + ", text=" + this.text + ", userId=" + this.userId + ", width=" + this.width + ")";
    }

    public /* synthetic */ PhotosPhotoXtrRealOffset(int i11, int i12, int i13, UserId userId, String str, Integer num, BasePropertyExists basePropertyExists, Float f11, Float f12, String str2, String str3, String str4, String str5, String str6, String str7, Integer num2, Integer num3, List list, String str8, UserId userId2, Integer num4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, i13, userId, (i14 & 16) != 0 ? null : str, (i14 & 32) != 0 ? null : num, (i14 & 64) != 0 ? null : basePropertyExists, (i14 & 128) != 0 ? null : f11, (i14 & 256) != 0 ? null : f12, (i14 & 512) != 0 ? null : str2, (i14 & 1024) != 0 ? null : str3, (i14 & 2048) != 0 ? null : str4, (i14 & 4096) != 0 ? null : str5, (i14 & 8192) != 0 ? null : str6, (i14 & 16384) != 0 ? null : str7, (32768 & i14) != 0 ? null : num2, (65536 & i14) != 0 ? null : num3, (131072 & i14) != 0 ? null : list, (262144 & i14) != 0 ? null : str8, (524288 & i14) != 0 ? null : userId2, (i14 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? null : num4);
    }
}
