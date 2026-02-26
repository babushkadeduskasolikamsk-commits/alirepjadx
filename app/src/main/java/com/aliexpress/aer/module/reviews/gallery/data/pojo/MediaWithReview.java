package com.aliexpress.aer.module.reviews.gallery.data.pojo;

import androidx.annotation.Keep;
import com.aliexpress.module.productdesc.service.pojo.Block;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/MediaWithReview;", "", "description", "Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/ReviewDescription;", Block.BLOCK_TYPE_MEDIA, "Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/MediaWithReview$Media;", "<init>", "(Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/ReviewDescription;Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/MediaWithReview$Media;)V", "getDescription", "()Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/ReviewDescription;", "getMedia", "()Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/MediaWithReview$Media;", "Media", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class MediaWithReview {

    @NotNull
    private final ReviewDescription description;

    @NotNull
    private final Media media;

    public MediaWithReview(@NotNull ReviewDescription description, @NotNull Media media) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(media, "media");
        this.description = description;
        this.media = media;
    }

    @NotNull
    public final ReviewDescription getDescription() {
        return this.description;
    }

    @NotNull
    public final Media getMedia() {
        return this.media;
    }

    @Keep
    @Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/MediaWithReview$Media;", "", "url", "", "thumbnailUrl", "type", "currentPlaybackTime", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getUrl", "()Ljava/lang/String;", "getThumbnailUrl", "getType", "getCurrentPlaybackTime", "()Ljava/lang/Double;", "Ljava/lang/Double;", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Media {

        @Nullable
        private final Double currentPlaybackTime;

        @NotNull
        private final String thumbnailUrl;

        @NotNull
        private final String type;

        @NotNull
        private final String url;

        public Media(@NotNull String url, @NotNull String thumbnailUrl, @NotNull String type, @Nullable Double d11) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
            Intrinsics.checkNotNullParameter(type, "type");
            this.url = url;
            this.thumbnailUrl = thumbnailUrl;
            this.type = type;
            this.currentPlaybackTime = d11;
        }

        @Nullable
        public final Double getCurrentPlaybackTime() {
            return this.currentPlaybackTime;
        }

        @NotNull
        public final String getThumbnailUrl() {
            return this.thumbnailUrl;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public /* synthetic */ Media(String str, String str2, String str3, Double d11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i11 & 8) != 0 ? null : d11);
        }
    }
}
