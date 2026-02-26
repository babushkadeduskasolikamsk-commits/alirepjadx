package com.p130vk.sdk.api.photos.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J8\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, m57991d2 = {"Lcom/vk/sdk/api/photos/dto/PhotosGetAllExtendedResponse;", "", "count", "", "items", "", "Lcom/vk/sdk/api/photos/dto/PhotosPhotoFullXtrRealOffset;", "more", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "(Ljava/lang/Integer;Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseBoolInt;)V", "getCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getItems", "()Ljava/util/List;", "getMore", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseBoolInt;)Lcom/vk/sdk/api/photos/dto/PhotosGetAllExtendedResponse;", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PhotosGetAllExtendedResponse {

    @SerializedName("count")
    @Nullable
    private final Integer count;

    @SerializedName("items")
    @Nullable
    private final List<PhotosPhotoFullXtrRealOffset> items;

    @SerializedName("more")
    @Nullable
    private final BaseBoolInt more;

    public PhotosGetAllExtendedResponse() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotosGetAllExtendedResponse copy$default(PhotosGetAllExtendedResponse photosGetAllExtendedResponse, Integer num, List list, BaseBoolInt baseBoolInt, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = photosGetAllExtendedResponse.count;
        }
        if ((i11 & 2) != 0) {
            list = photosGetAllExtendedResponse.items;
        }
        if ((i11 & 4) != 0) {
            baseBoolInt = photosGetAllExtendedResponse.more;
        }
        return photosGetAllExtendedResponse.copy(num, list, baseBoolInt);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getCount() {
        return this.count;
    }

    @Nullable
    public final List<PhotosPhotoFullXtrRealOffset> component2() {
        return this.items;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final BaseBoolInt getMore() {
        return this.more;
    }

    @NotNull
    public final PhotosGetAllExtendedResponse copy(@Nullable Integer count, @Nullable List<PhotosPhotoFullXtrRealOffset> items, @Nullable BaseBoolInt more) {
        return new PhotosGetAllExtendedResponse(count, items, more);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotosGetAllExtendedResponse)) {
            return false;
        }
        PhotosGetAllExtendedResponse photosGetAllExtendedResponse = (PhotosGetAllExtendedResponse) other;
        return Intrinsics.areEqual(this.count, photosGetAllExtendedResponse.count) && Intrinsics.areEqual(this.items, photosGetAllExtendedResponse.items) && this.more == photosGetAllExtendedResponse.more;
    }

    @Nullable
    public final Integer getCount() {
        return this.count;
    }

    @Nullable
    public final List<PhotosPhotoFullXtrRealOffset> getItems() {
        return this.items;
    }

    @Nullable
    public final BaseBoolInt getMore() {
        return this.more;
    }

    public int hashCode() {
        Integer num = this.count;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<PhotosPhotoFullXtrRealOffset> list = this.items;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        BaseBoolInt baseBoolInt = this.more;
        return iHashCode2 + (baseBoolInt != null ? baseBoolInt.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PhotosGetAllExtendedResponse(count=" + this.count + ", items=" + this.items + ", more=" + this.more + ")";
    }

    public PhotosGetAllExtendedResponse(@Nullable Integer num, @Nullable List<PhotosPhotoFullXtrRealOffset> list, @Nullable BaseBoolInt baseBoolInt) {
        this.count = num;
        this.items = list;
        this.more = baseBoolInt;
    }

    public /* synthetic */ PhotosGetAllExtendedResponse(Integer num, List list, BaseBoolInt baseBoolInt, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : list, (i11 & 4) != 0 ? null : baseBoolInt);
    }
}
