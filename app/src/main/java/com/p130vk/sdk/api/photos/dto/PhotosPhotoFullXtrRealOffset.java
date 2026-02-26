package com.p130vk.sdk.api.photos.dto;

import com.adjust.sdk.Constants;
import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import com.p130vk.sdk.api.base.dto.BaseLikes;
import com.p130vk.sdk.api.base.dto.BaseObjectCount;
import com.p130vk.sdk.api.base.dto.BasePropertyExists;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bH\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B³\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010&J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\u0010\u0010N\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00107J\u000b\u0010O\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00107J\u000b\u0010Q\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00101J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\u0010\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00101J\u000b\u0010Z\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0011\u0010[\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00101J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00101J\u000b\u0010f\u001a\u0004\u0018\u00010\u0010HÆ\u0003JÄ\u0002\u0010g\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010hJ\u0013\u0010i\u001a\u00020j2\b\u0010k\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010l\u001a\u00020\u0003HÖ\u0001J\t\u0010m\u001a\u00020\tHÖ\u0001R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010*R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00108\u001a\u0004\b6\u00107R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00108\u001a\u0004\b;\u00107R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010(R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010(R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010(R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010(R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010(R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010(R\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00102\u001a\u0004\bD\u00101R\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00102\u001a\u0004\bE\u00101R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010.R\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0018\u0010\"\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010.R\u0018\u0010#\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010(R\u0018\u0010$\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010=R\u001a\u0010%\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00102\u001a\u0004\bL\u00101¨\u0006n"}, m57991d2 = {"Lcom/vk/sdk/api/photos/dto/PhotosPhotoFullXtrRealOffset;", "", "albumId", "", "date", "id", "ownerId", "Lcom/vk/dto/common/id/UserId;", "accessKey", "", "canComment", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "comments", "Lcom/vk/sdk/api/base/dto/BaseObjectCount;", "height", "hidden", "Lcom/vk/sdk/api/base/dto/BasePropertyExists;", AddressConverterKt.EXTRA_LATITUDE, "", "likes", "Lcom/vk/sdk/api/base/dto/BaseLikes;", Constants.LONG, "photo1280", "photo130", "photo2560", "photo604", "photo75", "photo807", "postId", "realOffset", "reposts", "sizes", "", "Lcom/vk/sdk/api/photos/dto/PhotosPhotoSizes;", "tags", "text", "userId", "width", "(IIILcom/vk/dto/common/id/UserId;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseObjectCount;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BasePropertyExists;Ljava/lang/Float;Lcom/vk/sdk/api/base/dto/BaseLikes;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseObjectCount;Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseObjectCount;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;Ljava/lang/Integer;)V", "getAccessKey", "()Ljava/lang/String;", "getAlbumId", "()I", "getCanComment", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getComments", "()Lcom/vk/sdk/api/base/dto/BaseObjectCount;", "getDate", "getHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHidden", "()Lcom/vk/sdk/api/base/dto/BasePropertyExists;", "getId", "getLat", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getLikes", "()Lcom/vk/sdk/api/base/dto/BaseLikes;", "getLong", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getPhoto1280", "getPhoto130", "getPhoto2560", "getPhoto604", "getPhoto75", "getPhoto807", "getPostId", "getRealOffset", "getReposts", "getSizes", "()Ljava/util/List;", "getTags", "getText", "getUserId", "getWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IIILcom/vk/dto/common/id/UserId;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseObjectCount;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BasePropertyExists;Ljava/lang/Float;Lcom/vk/sdk/api/base/dto/BaseLikes;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseObjectCount;Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseObjectCount;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;Ljava/lang/Integer;)Lcom/vk/sdk/api/photos/dto/PhotosPhotoFullXtrRealOffset;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PhotosPhotoFullXtrRealOffset {

    @SerializedName("access_key")
    @Nullable
    private final String accessKey;

    @SerializedName("album_id")
    private final int albumId;

    @SerializedName("can_comment")
    @Nullable
    private final BaseBoolInt canComment;

    @SerializedName("comments")
    @Nullable
    private final BaseObjectCount comments;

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

    @SerializedName("likes")
    @Nullable
    private final BaseLikes likes;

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

    @SerializedName("reposts")
    @Nullable
    private final BaseObjectCount reposts;

    @SerializedName("sizes")
    @Nullable
    private final List<PhotosPhotoSizes> sizes;

    @SerializedName("tags")
    @Nullable
    private final BaseObjectCount tags;

    @SerializedName("text")
    @Nullable
    private final String text;

    @SerializedName(InsAccessToken.USER_ID)
    @Nullable
    private final UserId userId;

    @SerializedName("width")
    @Nullable
    private final Integer width;

    public PhotosPhotoFullXtrRealOffset(int i11, int i12, int i13, @NotNull UserId ownerId, @Nullable String str, @Nullable BaseBoolInt baseBoolInt, @Nullable BaseObjectCount baseObjectCount, @Nullable Integer num, @Nullable BasePropertyExists basePropertyExists, @Nullable Float f11, @Nullable BaseLikes baseLikes, @Nullable Float f12, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable Integer num2, @Nullable Integer num3, @Nullable BaseObjectCount baseObjectCount2, @Nullable List<PhotosPhotoSizes> list, @Nullable BaseObjectCount baseObjectCount3, @Nullable String str8, @Nullable UserId userId, @Nullable Integer num4) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        this.albumId = i11;
        this.date = i12;
        this.id = i13;
        this.ownerId = ownerId;
        this.accessKey = str;
        this.canComment = baseBoolInt;
        this.comments = baseObjectCount;
        this.height = num;
        this.hidden = basePropertyExists;
        this.lat = f11;
        this.likes = baseLikes;
        this.long = f12;
        this.photo1280 = str2;
        this.photo130 = str3;
        this.photo2560 = str4;
        this.photo604 = str5;
        this.photo75 = str6;
        this.photo807 = str7;
        this.postId = num2;
        this.realOffset = num3;
        this.reposts = baseObjectCount2;
        this.sizes = list;
        this.tags = baseObjectCount3;
        this.text = str8;
        this.userId = userId;
        this.width = num4;
    }

    public static /* synthetic */ PhotosPhotoFullXtrRealOffset copy$default(PhotosPhotoFullXtrRealOffset photosPhotoFullXtrRealOffset, int i11, int i12, int i13, UserId userId, String str, BaseBoolInt baseBoolInt, BaseObjectCount baseObjectCount, Integer num, BasePropertyExists basePropertyExists, Float f11, BaseLikes baseLikes, Float f12, String str2, String str3, String str4, String str5, String str6, String str7, Integer num2, Integer num3, BaseObjectCount baseObjectCount2, List list, BaseObjectCount baseObjectCount3, String str8, UserId userId2, Integer num4, int i14, Object obj) {
        Integer num5;
        UserId userId3;
        int i15 = (i14 & 1) != 0 ? photosPhotoFullXtrRealOffset.albumId : i11;
        int i16 = (i14 & 2) != 0 ? photosPhotoFullXtrRealOffset.date : i12;
        int i17 = (i14 & 4) != 0 ? photosPhotoFullXtrRealOffset.id : i13;
        UserId userId4 = (i14 & 8) != 0 ? photosPhotoFullXtrRealOffset.ownerId : userId;
        String str9 = (i14 & 16) != 0 ? photosPhotoFullXtrRealOffset.accessKey : str;
        BaseBoolInt baseBoolInt2 = (i14 & 32) != 0 ? photosPhotoFullXtrRealOffset.canComment : baseBoolInt;
        BaseObjectCount baseObjectCount4 = (i14 & 64) != 0 ? photosPhotoFullXtrRealOffset.comments : baseObjectCount;
        Integer num6 = (i14 & 128) != 0 ? photosPhotoFullXtrRealOffset.height : num;
        BasePropertyExists basePropertyExists2 = (i14 & 256) != 0 ? photosPhotoFullXtrRealOffset.hidden : basePropertyExists;
        Float f13 = (i14 & 512) != 0 ? photosPhotoFullXtrRealOffset.lat : f11;
        BaseLikes baseLikes2 = (i14 & 1024) != 0 ? photosPhotoFullXtrRealOffset.likes : baseLikes;
        Float f14 = (i14 & 2048) != 0 ? photosPhotoFullXtrRealOffset.long : f12;
        String str10 = (i14 & 4096) != 0 ? photosPhotoFullXtrRealOffset.photo1280 : str2;
        String str11 = (i14 & 8192) != 0 ? photosPhotoFullXtrRealOffset.photo130 : str3;
        int i18 = i15;
        String str12 = (i14 & 16384) != 0 ? photosPhotoFullXtrRealOffset.photo2560 : str4;
        String str13 = (i14 & 32768) != 0 ? photosPhotoFullXtrRealOffset.photo604 : str5;
        String str14 = (i14 & 65536) != 0 ? photosPhotoFullXtrRealOffset.photo75 : str6;
        String str15 = (i14 & 131072) != 0 ? photosPhotoFullXtrRealOffset.photo807 : str7;
        Integer num7 = (i14 & 262144) != 0 ? photosPhotoFullXtrRealOffset.postId : num2;
        Integer num8 = (i14 & 524288) != 0 ? photosPhotoFullXtrRealOffset.realOffset : num3;
        BaseObjectCount baseObjectCount5 = (i14 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? photosPhotoFullXtrRealOffset.reposts : baseObjectCount2;
        List list2 = (i14 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? photosPhotoFullXtrRealOffset.sizes : list;
        BaseObjectCount baseObjectCount6 = (i14 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? photosPhotoFullXtrRealOffset.tags : baseObjectCount3;
        String str16 = (i14 & 8388608) != 0 ? photosPhotoFullXtrRealOffset.text : str8;
        UserId userId5 = (i14 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0 ? photosPhotoFullXtrRealOffset.userId : userId2;
        if ((i14 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0) {
            userId3 = userId5;
            num5 = photosPhotoFullXtrRealOffset.width;
        } else {
            num5 = num4;
            userId3 = userId5;
        }
        return photosPhotoFullXtrRealOffset.copy(i18, i16, i17, userId4, str9, baseBoolInt2, baseObjectCount4, num6, basePropertyExists2, f13, baseLikes2, f14, str10, str11, str12, str13, str14, str15, num7, num8, baseObjectCount5, list2, baseObjectCount6, str16, userId3, num5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAlbumId() {
        return this.albumId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Float getLat() {
        return this.lat;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final BaseLikes getLikes() {
        return this.likes;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final Float getLong() {
        return this.long;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getPhoto1280() {
        return this.photo1280;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getPhoto130() {
        return this.photo130;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final String getPhoto2560() {
        return this.photo2560;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getPhoto604() {
        return this.photo604;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final String getPhoto75() {
        return this.photo75;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final String getPhoto807() {
        return this.photo807;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final Integer getPostId() {
        return this.postId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDate() {
        return this.date;
    }

    @Nullable
    /* renamed from: component20, reason: from getter */
    public final Integer getRealOffset() {
        return this.realOffset;
    }

    @Nullable
    /* renamed from: component21, reason: from getter */
    public final BaseObjectCount getReposts() {
        return this.reposts;
    }

    @Nullable
    public final List<PhotosPhotoSizes> component22() {
        return this.sizes;
    }

    @Nullable
    /* renamed from: component23, reason: from getter */
    public final BaseObjectCount getTags() {
        return this.tags;
    }

    @Nullable
    /* renamed from: component24, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* renamed from: component25, reason: from getter */
    public final UserId getUserId() {
        return this.userId;
    }

    @Nullable
    /* renamed from: component26, reason: from getter */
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
    public final BaseBoolInt getCanComment() {
        return this.canComment;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final BaseObjectCount getComments() {
        return this.comments;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final BasePropertyExists getHidden() {
        return this.hidden;
    }

    @NotNull
    public final PhotosPhotoFullXtrRealOffset copy(int albumId, int date, int id2, @NotNull UserId ownerId, @Nullable String accessKey, @Nullable BaseBoolInt canComment, @Nullable BaseObjectCount comments, @Nullable Integer height, @Nullable BasePropertyExists hidden, @Nullable Float lat, @Nullable BaseLikes likes, @Nullable Float f11, @Nullable String photo1280, @Nullable String photo130, @Nullable String photo2560, @Nullable String photo604, @Nullable String photo75, @Nullable String photo807, @Nullable Integer postId, @Nullable Integer realOffset, @Nullable BaseObjectCount reposts, @Nullable List<PhotosPhotoSizes> sizes, @Nullable BaseObjectCount tags, @Nullable String text, @Nullable UserId userId, @Nullable Integer width) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        return new PhotosPhotoFullXtrRealOffset(albumId, date, id2, ownerId, accessKey, canComment, comments, height, hidden, lat, likes, f11, photo1280, photo130, photo2560, photo604, photo75, photo807, postId, realOffset, reposts, sizes, tags, text, userId, width);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotosPhotoFullXtrRealOffset)) {
            return false;
        }
        PhotosPhotoFullXtrRealOffset photosPhotoFullXtrRealOffset = (PhotosPhotoFullXtrRealOffset) other;
        return this.albumId == photosPhotoFullXtrRealOffset.albumId && this.date == photosPhotoFullXtrRealOffset.date && this.id == photosPhotoFullXtrRealOffset.id && Intrinsics.areEqual(this.ownerId, photosPhotoFullXtrRealOffset.ownerId) && Intrinsics.areEqual(this.accessKey, photosPhotoFullXtrRealOffset.accessKey) && this.canComment == photosPhotoFullXtrRealOffset.canComment && Intrinsics.areEqual(this.comments, photosPhotoFullXtrRealOffset.comments) && Intrinsics.areEqual(this.height, photosPhotoFullXtrRealOffset.height) && this.hidden == photosPhotoFullXtrRealOffset.hidden && Intrinsics.areEqual((Object) this.lat, (Object) photosPhotoFullXtrRealOffset.lat) && Intrinsics.areEqual(this.likes, photosPhotoFullXtrRealOffset.likes) && Intrinsics.areEqual((Object) this.long, (Object) photosPhotoFullXtrRealOffset.long) && Intrinsics.areEqual(this.photo1280, photosPhotoFullXtrRealOffset.photo1280) && Intrinsics.areEqual(this.photo130, photosPhotoFullXtrRealOffset.photo130) && Intrinsics.areEqual(this.photo2560, photosPhotoFullXtrRealOffset.photo2560) && Intrinsics.areEqual(this.photo604, photosPhotoFullXtrRealOffset.photo604) && Intrinsics.areEqual(this.photo75, photosPhotoFullXtrRealOffset.photo75) && Intrinsics.areEqual(this.photo807, photosPhotoFullXtrRealOffset.photo807) && Intrinsics.areEqual(this.postId, photosPhotoFullXtrRealOffset.postId) && Intrinsics.areEqual(this.realOffset, photosPhotoFullXtrRealOffset.realOffset) && Intrinsics.areEqual(this.reposts, photosPhotoFullXtrRealOffset.reposts) && Intrinsics.areEqual(this.sizes, photosPhotoFullXtrRealOffset.sizes) && Intrinsics.areEqual(this.tags, photosPhotoFullXtrRealOffset.tags) && Intrinsics.areEqual(this.text, photosPhotoFullXtrRealOffset.text) && Intrinsics.areEqual(this.userId, photosPhotoFullXtrRealOffset.userId) && Intrinsics.areEqual(this.width, photosPhotoFullXtrRealOffset.width);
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

    @Nullable
    public final BaseObjectCount getComments() {
        return this.comments;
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
    public final BaseLikes getLikes() {
        return this.likes;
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
    public final BaseObjectCount getReposts() {
        return this.reposts;
    }

    @Nullable
    public final List<PhotosPhotoSizes> getSizes() {
        return this.sizes;
    }

    @Nullable
    public final BaseObjectCount getTags() {
        return this.tags;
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
        BaseBoolInt baseBoolInt = this.canComment;
        int iHashCode3 = (iHashCode2 + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
        BaseObjectCount baseObjectCount = this.comments;
        int iHashCode4 = (iHashCode3 + (baseObjectCount == null ? 0 : baseObjectCount.hashCode())) * 31;
        Integer num = this.height;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        BasePropertyExists basePropertyExists = this.hidden;
        int iHashCode6 = (iHashCode5 + (basePropertyExists == null ? 0 : basePropertyExists.hashCode())) * 31;
        Float f11 = this.lat;
        int iHashCode7 = (iHashCode6 + (f11 == null ? 0 : f11.hashCode())) * 31;
        BaseLikes baseLikes = this.likes;
        int iHashCode8 = (iHashCode7 + (baseLikes == null ? 0 : baseLikes.hashCode())) * 31;
        Float f12 = this.long;
        int iHashCode9 = (iHashCode8 + (f12 == null ? 0 : f12.hashCode())) * 31;
        String str2 = this.photo1280;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.photo130;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.photo2560;
        int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.photo604;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.photo75;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.photo807;
        int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num2 = this.postId;
        int iHashCode16 = (iHashCode15 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.realOffset;
        int iHashCode17 = (iHashCode16 + (num3 == null ? 0 : num3.hashCode())) * 31;
        BaseObjectCount baseObjectCount2 = this.reposts;
        int iHashCode18 = (iHashCode17 + (baseObjectCount2 == null ? 0 : baseObjectCount2.hashCode())) * 31;
        List<PhotosPhotoSizes> list = this.sizes;
        int iHashCode19 = (iHashCode18 + (list == null ? 0 : list.hashCode())) * 31;
        BaseObjectCount baseObjectCount3 = this.tags;
        int iHashCode20 = (iHashCode19 + (baseObjectCount3 == null ? 0 : baseObjectCount3.hashCode())) * 31;
        String str8 = this.text;
        int iHashCode21 = (iHashCode20 + (str8 == null ? 0 : str8.hashCode())) * 31;
        UserId userId = this.userId;
        int iHashCode22 = (iHashCode21 + (userId == null ? 0 : userId.hashCode())) * 31;
        Integer num4 = this.width;
        return iHashCode22 + (num4 != null ? num4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PhotosPhotoFullXtrRealOffset(albumId=" + this.albumId + ", date=" + this.date + ", id=" + this.id + ", ownerId=" + this.ownerId + ", accessKey=" + this.accessKey + ", canComment=" + this.canComment + ", comments=" + this.comments + ", height=" + this.height + ", hidden=" + this.hidden + ", lat=" + this.lat + ", likes=" + this.likes + ", long=" + this.long + ", photo1280=" + this.photo1280 + ", photo130=" + this.photo130 + ", photo2560=" + this.photo2560 + ", photo604=" + this.photo604 + ", photo75=" + this.photo75 + ", photo807=" + this.photo807 + ", postId=" + this.postId + ", realOffset=" + this.realOffset + ", reposts=" + this.reposts + ", sizes=" + this.sizes + ", tags=" + this.tags + ", text=" + this.text + ", userId=" + this.userId + ", width=" + this.width + ")";
    }

    public /* synthetic */ PhotosPhotoFullXtrRealOffset(int i11, int i12, int i13, UserId userId, String str, BaseBoolInt baseBoolInt, BaseObjectCount baseObjectCount, Integer num, BasePropertyExists basePropertyExists, Float f11, BaseLikes baseLikes, Float f12, String str2, String str3, String str4, String str5, String str6, String str7, Integer num2, Integer num3, BaseObjectCount baseObjectCount2, List list, BaseObjectCount baseObjectCount3, String str8, UserId userId2, Integer num4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, i13, userId, (i14 & 16) != 0 ? null : str, (i14 & 32) != 0 ? null : baseBoolInt, (i14 & 64) != 0 ? null : baseObjectCount, (i14 & 128) != 0 ? null : num, (i14 & 256) != 0 ? null : basePropertyExists, (i14 & 512) != 0 ? null : f11, (i14 & 1024) != 0 ? null : baseLikes, (i14 & 2048) != 0 ? null : f12, (i14 & 4096) != 0 ? null : str2, (i14 & 8192) != 0 ? null : str3, (i14 & 16384) != 0 ? null : str4, (32768 & i14) != 0 ? null : str5, (65536 & i14) != 0 ? null : str6, (131072 & i14) != 0 ? null : str7, (262144 & i14) != 0 ? null : num2, (524288 & i14) != 0 ? null : num3, (1048576 & i14) != 0 ? null : baseObjectCount2, (2097152 & i14) != 0 ? null : list, (4194304 & i14) != 0 ? null : baseObjectCount3, (8388608 & i14) != 0 ? null : str8, (16777216 & i14) != 0 ? null : userId2, (i14 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? null : num4);
    }
}
