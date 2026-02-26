package com.p130vk.sdk.api.video.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.base.dto.BasePropertyExists;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, m57991d2 = {"Lcom/vk/sdk/api/video/dto/VideoVideoImage;", "", "url", "", "width", "", "height", "withPadding", "Lcom/vk/sdk/api/base/dto/BasePropertyExists;", "id", "(Ljava/lang/String;IILcom/vk/sdk/api/base/dto/BasePropertyExists;Ljava/lang/String;)V", "getHeight", "()I", "getId", "()Ljava/lang/String;", "getUrl", "getWidth", "getWithPadding", "()Lcom/vk/sdk/api/base/dto/BasePropertyExists;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class VideoVideoImage {

    @SerializedName("height")
    private final int height;

    @SerializedName("id")
    @Nullable
    private final String id;

    @SerializedName("url")
    @NotNull
    private final String url;

    @SerializedName("width")
    private final int width;

    @SerializedName("with_padding")
    @Nullable
    private final BasePropertyExists withPadding;

    public VideoVideoImage(@NotNull String url, int i11, int i12, @Nullable BasePropertyExists basePropertyExists, @Nullable String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.width = i11;
        this.height = i12;
        this.withPadding = basePropertyExists;
        this.id = str;
    }

    public static /* synthetic */ VideoVideoImage copy$default(VideoVideoImage videoVideoImage, String str, int i11, int i12, BasePropertyExists basePropertyExists, String str2, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = videoVideoImage.url;
        }
        if ((i13 & 2) != 0) {
            i11 = videoVideoImage.width;
        }
        if ((i13 & 4) != 0) {
            i12 = videoVideoImage.height;
        }
        if ((i13 & 8) != 0) {
            basePropertyExists = videoVideoImage.withPadding;
        }
        if ((i13 & 16) != 0) {
            str2 = videoVideoImage.id;
        }
        String str3 = str2;
        int i14 = i12;
        return videoVideoImage.copy(str, i11, i14, basePropertyExists, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component2, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* renamed from: component3, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final BasePropertyExists getWithPadding() {
        return this.withPadding;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final VideoVideoImage copy(@NotNull String url, int width, int height, @Nullable BasePropertyExists withPadding, @Nullable String id2) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new VideoVideoImage(url, width, height, withPadding, id2);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoVideoImage)) {
            return false;
        }
        VideoVideoImage videoVideoImage = (VideoVideoImage) other;
        return Intrinsics.areEqual(this.url, videoVideoImage.url) && this.width == videoVideoImage.width && this.height == videoVideoImage.height && this.withPadding == videoVideoImage.withPadding && Intrinsics.areEqual(this.id, videoVideoImage.id);
    }

    public final int getHeight() {
        return this.height;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    @Nullable
    public final BasePropertyExists getWithPadding() {
        return this.withPadding;
    }

    public int hashCode() {
        int iHashCode = ((((this.url.hashCode() * 31) + this.width) * 31) + this.height) * 31;
        BasePropertyExists basePropertyExists = this.withPadding;
        int iHashCode2 = (iHashCode + (basePropertyExists == null ? 0 : basePropertyExists.hashCode())) * 31;
        String str = this.id;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VideoVideoImage(url=" + this.url + ", width=" + this.width + ", height=" + this.height + ", withPadding=" + this.withPadding + ", id=" + this.id + ")";
    }

    public /* synthetic */ VideoVideoImage(String str, int i11, int i12, BasePropertyExists basePropertyExists, String str2, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i11, i12, (i13 & 8) != 0 ? null : basePropertyExists, (i13 & 16) != 0 ? null : str2);
    }
}
