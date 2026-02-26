package com.p130vk.sdk.api.podcast.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.photos.dto.PhotosPhotoSizes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m57991d2 = {"Lcom/vk/sdk/api/podcast/dto/PodcastCover;", "", "sizes", "", "Lcom/vk/sdk/api/photos/dto/PhotosPhotoSizes;", "(Ljava/util/List;)V", "getSizes", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PodcastCover {

    @SerializedName("sizes")
    @Nullable
    private final List<PhotosPhotoSizes> sizes;

    public PodcastCover() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PodcastCover copy$default(PodcastCover podcastCover, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = podcastCover.sizes;
        }
        return podcastCover.copy(list);
    }

    @Nullable
    public final List<PhotosPhotoSizes> component1() {
        return this.sizes;
    }

    @NotNull
    public final PodcastCover copy(@Nullable List<PhotosPhotoSizes> sizes) {
        return new PodcastCover(sizes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PodcastCover) && Intrinsics.areEqual(this.sizes, ((PodcastCover) other).sizes);
    }

    @Nullable
    public final List<PhotosPhotoSizes> getSizes() {
        return this.sizes;
    }

    public int hashCode() {
        List<PhotosPhotoSizes> list = this.sizes;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "PodcastCover(sizes=" + this.sizes + ")";
    }

    public PodcastCover(@Nullable List<PhotosPhotoSizes> list) {
        this.sizes = list;
    }

    public /* synthetic */ PodcastCover(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list);
    }
}
