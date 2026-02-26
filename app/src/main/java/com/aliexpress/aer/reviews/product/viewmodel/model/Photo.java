package com.aliexpress.aer.reviews.product.viewmodel.model;

import android.net.Uri;
import com.aliexpress.aer.core.mediapicker.model.MediaFile;
import com.aliexpress.aer.core.mediapicker.model.MediaSource;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006#"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/viewmodel/model/Photo;", "", "id", "", "status", "Lcom/aliexpress/aer/reviews/product/viewmodel/model/Status;", "mediaFile", "Lcom/aliexpress/aer/core/mediapicker/model/MediaFile;", "mediaSource", "Lcom/aliexpress/aer/core/mediapicker/model/MediaSource;", "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/reviews/product/viewmodel/model/Status;Lcom/aliexpress/aer/core/mediapicker/model/MediaFile;Lcom/aliexpress/aer/core/mediapicker/model/MediaSource;)V", "getId", "()Ljava/lang/String;", "getStatus", "()Lcom/aliexpress/aer/reviews/product/viewmodel/model/Status;", "getMediaFile", "()Lcom/aliexpress/aer/core/mediapicker/model/MediaFile;", "getMediaSource", "()Lcom/aliexpress/aer/core/mediapicker/model/MediaSource;", "uri", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Photo {

    @NotNull
    private final String id;

    @NotNull
    private final MediaFile mediaFile;

    @NotNull
    private final MediaSource mediaSource;

    @NotNull
    private final Status status;

    public Photo(@NotNull String id2, @NotNull Status status, @NotNull MediaFile mediaFile, @NotNull MediaSource mediaSource) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        this.id = id2;
        this.status = status;
        this.mediaFile = mediaFile;
        this.mediaSource = mediaSource;
    }

    public static /* synthetic */ Photo copy$default(Photo photo, String str, Status status, MediaFile mediaFile, MediaSource mediaSource, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = photo.id;
        }
        if ((i11 & 2) != 0) {
            status = photo.status;
        }
        if ((i11 & 4) != 0) {
            mediaFile = photo.mediaFile;
        }
        if ((i11 & 8) != 0) {
            mediaSource = photo.mediaSource;
        }
        return photo.copy(str, status, mediaFile, mediaSource);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final MediaFile getMediaFile() {
        return this.mediaFile;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final MediaSource getMediaSource() {
        return this.mediaSource;
    }

    @NotNull
    public final Photo copy(@NotNull String id2, @NotNull Status status, @NotNull MediaFile mediaFile, @NotNull MediaSource mediaSource) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        return new Photo(id2, status, mediaFile, mediaSource);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Photo)) {
            return false;
        }
        Photo photo = (Photo) other;
        return Intrinsics.areEqual(this.id, photo.id) && Intrinsics.areEqual(this.status, photo.status) && Intrinsics.areEqual(this.mediaFile, photo.mediaFile) && this.mediaSource == photo.mediaSource;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final MediaFile getMediaFile() {
        return this.mediaFile;
    }

    @NotNull
    public final MediaSource getMediaSource() {
        return this.mediaSource;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    @NotNull
    public final Uri getUri() {
        return this.mediaFile.getUri();
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.status.hashCode()) * 31) + this.mediaFile.hashCode()) * 31) + this.mediaSource.hashCode();
    }

    @NotNull
    public String toString() {
        return "Photo(id=" + this.id + ", status=" + this.status + ", mediaFile=" + this.mediaFile + ", mediaSource=" + this.mediaSource + ")";
    }

    public /* synthetic */ Photo(String str, Status status, MediaFile mediaFile, MediaSource mediaSource, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? UUID.randomUUID().toString() : str, status, mediaFile, mediaSource);
    }
}
