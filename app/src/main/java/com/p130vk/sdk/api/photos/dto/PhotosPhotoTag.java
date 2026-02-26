package com.p130vk.sdk.api.photos.dto;

import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\rHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003Jy\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0003HÖ\u0001J\t\u00103\u001a\u00020\u0007HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0016\u0010\u000f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0016\u0010\u0010\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001f¨\u00064"}, m57991d2 = {"Lcom/vk/sdk/api/photos/dto/PhotosPhotoTag;", "", "date", "", "id", "placerId", "taggedName", "", "userId", "Lcom/vk/dto/common/id/UserId;", "viewed", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "x", "", "x2", "y", "y2", "description", "(IIILjava/lang/String;Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/base/dto/BaseBoolInt;FFFFLjava/lang/String;)V", "getDate", "()I", "getDescription", "()Ljava/lang/String;", "getId", "getPlacerId", "getTaggedName", "getUserId", "()Lcom/vk/dto/common/id/UserId;", "getViewed", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getX", "()F", "getX2", "getY", "getY2", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PhotosPhotoTag {

    @SerializedName("date")
    private final int date;

    @SerializedName("description")
    @Nullable
    private final String description;

    @SerializedName("id")
    private final int id;

    @SerializedName("placer_id")
    private final int placerId;

    @SerializedName("tagged_name")
    @NotNull
    private final String taggedName;

    @SerializedName(InsAccessToken.USER_ID)
    @NotNull
    private final UserId userId;

    @SerializedName("viewed")
    @NotNull
    private final BaseBoolInt viewed;

    @SerializedName("x")
    private final float x;

    @SerializedName("x2")
    private final float x2;

    @SerializedName("y")
    private final float y;

    @SerializedName("y2")
    private final float y2;

    public PhotosPhotoTag(int i11, int i12, int i13, @NotNull String taggedName, @NotNull UserId userId, @NotNull BaseBoolInt viewed, float f11, float f12, float f13, float f14, @Nullable String str) {
        Intrinsics.checkNotNullParameter(taggedName, "taggedName");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(viewed, "viewed");
        this.date = i11;
        this.id = i12;
        this.placerId = i13;
        this.taggedName = taggedName;
        this.userId = userId;
        this.viewed = viewed;
        this.x = f11;
        this.x2 = f12;
        this.y = f13;
        this.y2 = f14;
        this.description = str;
    }

    public static /* synthetic */ PhotosPhotoTag copy$default(PhotosPhotoTag photosPhotoTag, int i11, int i12, int i13, String str, UserId userId, BaseBoolInt baseBoolInt, float f11, float f12, float f13, float f14, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = photosPhotoTag.date;
        }
        if ((i14 & 2) != 0) {
            i12 = photosPhotoTag.id;
        }
        if ((i14 & 4) != 0) {
            i13 = photosPhotoTag.placerId;
        }
        if ((i14 & 8) != 0) {
            str = photosPhotoTag.taggedName;
        }
        if ((i14 & 16) != 0) {
            userId = photosPhotoTag.userId;
        }
        if ((i14 & 32) != 0) {
            baseBoolInt = photosPhotoTag.viewed;
        }
        if ((i14 & 64) != 0) {
            f11 = photosPhotoTag.x;
        }
        if ((i14 & 128) != 0) {
            f12 = photosPhotoTag.x2;
        }
        if ((i14 & 256) != 0) {
            f13 = photosPhotoTag.y;
        }
        if ((i14 & 512) != 0) {
            f14 = photosPhotoTag.y2;
        }
        if ((i14 & 1024) != 0) {
            str2 = photosPhotoTag.description;
        }
        float f15 = f14;
        String str3 = str2;
        float f16 = f12;
        float f17 = f13;
        BaseBoolInt baseBoolInt2 = baseBoolInt;
        float f18 = f11;
        UserId userId2 = userId;
        int i15 = i13;
        return photosPhotoTag.copy(i11, i12, i15, str, userId2, baseBoolInt2, f18, f16, f17, f15, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getDate() {
        return this.date;
    }

    /* renamed from: component10, reason: from getter */
    public final float getY2() {
        return this.y2;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPlacerId() {
        return this.placerId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTaggedName() {
        return this.taggedName;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final UserId getUserId() {
        return this.userId;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final BaseBoolInt getViewed() {
        return this.viewed;
    }

    /* renamed from: component7, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* renamed from: component8, reason: from getter */
    public final float getX2() {
        return this.x2;
    }

    /* renamed from: component9, reason: from getter */
    public final float getY() {
        return this.y;
    }

    @NotNull
    public final PhotosPhotoTag copy(int date, int id2, int placerId, @NotNull String taggedName, @NotNull UserId userId, @NotNull BaseBoolInt viewed, float x11, float x22, float y11, float y22, @Nullable String description) {
        Intrinsics.checkNotNullParameter(taggedName, "taggedName");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(viewed, "viewed");
        return new PhotosPhotoTag(date, id2, placerId, taggedName, userId, viewed, x11, x22, y11, y22, description);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotosPhotoTag)) {
            return false;
        }
        PhotosPhotoTag photosPhotoTag = (PhotosPhotoTag) other;
        return this.date == photosPhotoTag.date && this.id == photosPhotoTag.id && this.placerId == photosPhotoTag.placerId && Intrinsics.areEqual(this.taggedName, photosPhotoTag.taggedName) && Intrinsics.areEqual(this.userId, photosPhotoTag.userId) && this.viewed == photosPhotoTag.viewed && Intrinsics.areEqual((Object) Float.valueOf(this.x), (Object) Float.valueOf(photosPhotoTag.x)) && Intrinsics.areEqual((Object) Float.valueOf(this.x2), (Object) Float.valueOf(photosPhotoTag.x2)) && Intrinsics.areEqual((Object) Float.valueOf(this.y), (Object) Float.valueOf(photosPhotoTag.y)) && Intrinsics.areEqual((Object) Float.valueOf(this.y2), (Object) Float.valueOf(photosPhotoTag.y2)) && Intrinsics.areEqual(this.description, photosPhotoTag.description);
    }

    public final int getDate() {
        return this.date;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.id;
    }

    public final int getPlacerId() {
        return this.placerId;
    }

    @NotNull
    public final String getTaggedName() {
        return this.taggedName;
    }

    @NotNull
    public final UserId getUserId() {
        return this.userId;
    }

    @NotNull
    public final BaseBoolInt getViewed() {
        return this.viewed;
    }

    public final float getX() {
        return this.x;
    }

    public final float getX2() {
        return this.x2;
    }

    public final float getY() {
        return this.y;
    }

    public final float getY2() {
        return this.y2;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.date * 31) + this.id) * 31) + this.placerId) * 31) + this.taggedName.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.viewed.hashCode()) * 31) + Float.floatToIntBits(this.x)) * 31) + Float.floatToIntBits(this.x2)) * 31) + Float.floatToIntBits(this.y)) * 31) + Float.floatToIntBits(this.y2)) * 31;
        String str = this.description;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "PhotosPhotoTag(date=" + this.date + ", id=" + this.id + ", placerId=" + this.placerId + ", taggedName=" + this.taggedName + ", userId=" + this.userId + ", viewed=" + this.viewed + ", x=" + this.x + ", x2=" + this.x2 + ", y=" + this.y + ", y2=" + this.y2 + ", description=" + this.description + ")";
    }

    public /* synthetic */ PhotosPhotoTag(int i11, int i12, int i13, String str, UserId userId, BaseBoolInt baseBoolInt, float f11, float f12, float f13, float f14, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, i13, str, userId, baseBoolInt, f11, f12, f13, f14, (i14 & 1024) != 0 ? null : str2);
    }
}
