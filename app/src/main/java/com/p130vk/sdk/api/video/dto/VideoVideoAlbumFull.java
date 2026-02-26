package com.p130vk.sdk.api.video.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.base.dto.BasePropertyExists;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003Je\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\tHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0017R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u0006+"}, m57991d2 = {"Lcom/vk/sdk/api/video/dto/VideoVideoAlbumFull;", "", "count", "", "updatedTime", "id", "ownerId", "Lcom/vk/dto/common/id/UserId;", ShareConstants.SHARE_TITLE, "", "image", "", "Lcom/vk/sdk/api/video/dto/VideoVideoImage;", "imageBlur", "Lcom/vk/sdk/api/base/dto/BasePropertyExists;", "isSystem", "(IIILcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/util/List;Lcom/vk/sdk/api/base/dto/BasePropertyExists;Lcom/vk/sdk/api/base/dto/BasePropertyExists;)V", "getCount", "()I", "getId", "getImage", "()Ljava/util/List;", "getImageBlur", "()Lcom/vk/sdk/api/base/dto/BasePropertyExists;", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getTitle", "()Ljava/lang/String;", "getUpdatedTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class VideoVideoAlbumFull {

    @SerializedName("count")
    private final int count;

    @SerializedName("id")
    private final int id;

    @SerializedName("image")
    @Nullable
    private final List<VideoVideoImage> image;

    @SerializedName("image_blur")
    @Nullable
    private final BasePropertyExists imageBlur;

    @SerializedName("is_system")
    @Nullable
    private final BasePropertyExists isSystem;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @NotNull
    private final UserId ownerId;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    @SerializedName("updated_time")
    private final int updatedTime;

    public VideoVideoAlbumFull(int i11, int i12, int i13, @NotNull UserId ownerId, @NotNull String title, @Nullable List<VideoVideoImage> list, @Nullable BasePropertyExists basePropertyExists, @Nullable BasePropertyExists basePropertyExists2) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(title, "title");
        this.count = i11;
        this.updatedTime = i12;
        this.id = i13;
        this.ownerId = ownerId;
        this.title = title;
        this.image = list;
        this.imageBlur = basePropertyExists;
        this.isSystem = basePropertyExists2;
    }

    public static /* synthetic */ VideoVideoAlbumFull copy$default(VideoVideoAlbumFull videoVideoAlbumFull, int i11, int i12, int i13, UserId userId, String str, List list, BasePropertyExists basePropertyExists, BasePropertyExists basePropertyExists2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = videoVideoAlbumFull.count;
        }
        if ((i14 & 2) != 0) {
            i12 = videoVideoAlbumFull.updatedTime;
        }
        if ((i14 & 4) != 0) {
            i13 = videoVideoAlbumFull.id;
        }
        if ((i14 & 8) != 0) {
            userId = videoVideoAlbumFull.ownerId;
        }
        if ((i14 & 16) != 0) {
            str = videoVideoAlbumFull.title;
        }
        if ((i14 & 32) != 0) {
            list = videoVideoAlbumFull.image;
        }
        if ((i14 & 64) != 0) {
            basePropertyExists = videoVideoAlbumFull.imageBlur;
        }
        if ((i14 & 128) != 0) {
            basePropertyExists2 = videoVideoAlbumFull.isSystem;
        }
        BasePropertyExists basePropertyExists3 = basePropertyExists;
        BasePropertyExists basePropertyExists4 = basePropertyExists2;
        String str2 = str;
        List list2 = list;
        return videoVideoAlbumFull.copy(i11, i12, i13, userId, str2, list2, basePropertyExists3, basePropertyExists4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* renamed from: component2, reason: from getter */
    public final int getUpdatedTime() {
        return this.updatedTime;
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

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final List<VideoVideoImage> component6() {
        return this.image;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final BasePropertyExists getImageBlur() {
        return this.imageBlur;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final BasePropertyExists getIsSystem() {
        return this.isSystem;
    }

    @NotNull
    public final VideoVideoAlbumFull copy(int count, int updatedTime, int id2, @NotNull UserId ownerId, @NotNull String title, @Nullable List<VideoVideoImage> image, @Nullable BasePropertyExists imageBlur, @Nullable BasePropertyExists isSystem) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(title, "title");
        return new VideoVideoAlbumFull(count, updatedTime, id2, ownerId, title, image, imageBlur, isSystem);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoVideoAlbumFull)) {
            return false;
        }
        VideoVideoAlbumFull videoVideoAlbumFull = (VideoVideoAlbumFull) other;
        return this.count == videoVideoAlbumFull.count && this.updatedTime == videoVideoAlbumFull.updatedTime && this.id == videoVideoAlbumFull.id && Intrinsics.areEqual(this.ownerId, videoVideoAlbumFull.ownerId) && Intrinsics.areEqual(this.title, videoVideoAlbumFull.title) && Intrinsics.areEqual(this.image, videoVideoAlbumFull.image) && this.imageBlur == videoVideoAlbumFull.imageBlur && this.isSystem == videoVideoAlbumFull.isSystem;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final List<VideoVideoImage> getImage() {
        return this.image;
    }

    @Nullable
    public final BasePropertyExists getImageBlur() {
        return this.imageBlur;
    }

    @NotNull
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getUpdatedTime() {
        return this.updatedTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.count * 31) + this.updatedTime) * 31) + this.id) * 31) + this.ownerId.hashCode()) * 31) + this.title.hashCode()) * 31;
        List<VideoVideoImage> list = this.image;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        BasePropertyExists basePropertyExists = this.imageBlur;
        int iHashCode3 = (iHashCode2 + (basePropertyExists == null ? 0 : basePropertyExists.hashCode())) * 31;
        BasePropertyExists basePropertyExists2 = this.isSystem;
        return iHashCode3 + (basePropertyExists2 != null ? basePropertyExists2.hashCode() : 0);
    }

    @Nullable
    public final BasePropertyExists isSystem() {
        return this.isSystem;
    }

    @NotNull
    public String toString() {
        return "VideoVideoAlbumFull(count=" + this.count + ", updatedTime=" + this.updatedTime + ", id=" + this.id + ", ownerId=" + this.ownerId + ", title=" + this.title + ", image=" + this.image + ", imageBlur=" + this.imageBlur + ", isSystem=" + this.isSystem + ")";
    }

    public /* synthetic */ VideoVideoAlbumFull(int i11, int i12, int i13, UserId userId, String str, List list, BasePropertyExists basePropertyExists, BasePropertyExists basePropertyExists2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, i13, userId, str, (i14 & 32) != 0 ? null : list, (i14 & 64) != 0 ? null : basePropertyExists, (i14 & 128) != 0 ? null : basePropertyExists2);
    }
}
