package com.aliexpress.aer.module.reviews.gallery.data.model;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21830d;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22082b0;
import ua0.C22180v2;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJF\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b,\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b-\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u001f¨\u00062"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/data/model/MediaItem;", "", "", "mediaUrl", "mediaType", "thumbnailUrl", "reviewId", "", "currentPlaybackTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "write$Self$module_reviews_gallery_release", "(Lcom/aliexpress/aer/module/reviews/gallery/data/model/MediaItem;Lta0/d;Lsa0/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Double;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/aliexpress/aer/module/reviews/gallery/data/model/MediaItem;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMediaUrl", "getMediaType", "getThumbnailUrl", "getReviewId", "Ljava/lang/Double;", "getCurrentPlaybackTime", "Companion", "$serializer", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class MediaItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final Double currentPlaybackTime;

    @NotNull
    private final String mediaType;

    @NotNull
    private final String mediaUrl;

    @Nullable
    private final String reviewId;

    @NotNull
    private final String thumbnailUrl;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/data/model/MediaItem$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/aer/module/reviews/gallery/data/model/MediaItem;", "serializer", "()Lqa0/b;", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return MediaItem$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ MediaItem(int i11, String str, String str2, String str3, String str4, Double d11, AbstractC22159q2 abstractC22159q2) {
        if (7 != (i11 & 7)) {
            AbstractC22084b2.m70440a(i11, 7, MediaItem$$serializer.INSTANCE.getDescriptor());
        }
        this.mediaUrl = str;
        this.mediaType = str2;
        this.thumbnailUrl = str3;
        if ((i11 & 8) == 0) {
            this.reviewId = null;
        } else {
            this.reviewId = str4;
        }
        if ((i11 & 16) == 0) {
            this.currentPlaybackTime = null;
        } else {
            this.currentPlaybackTime = d11;
        }
    }

    public static /* synthetic */ MediaItem copy$default(MediaItem mediaItem, String str, String str2, String str3, String str4, Double d11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = mediaItem.mediaUrl;
        }
        if ((i11 & 2) != 0) {
            str2 = mediaItem.mediaType;
        }
        if ((i11 & 4) != 0) {
            str3 = mediaItem.thumbnailUrl;
        }
        if ((i11 & 8) != 0) {
            str4 = mediaItem.reviewId;
        }
        if ((i11 & 16) != 0) {
            d11 = mediaItem.currentPlaybackTime;
        }
        Double d12 = d11;
        String str5 = str3;
        return mediaItem.copy(str, str2, str5, str4, d12);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$module_reviews_gallery_release(MediaItem self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.mediaUrl);
        output.mo69759s(serialDesc, 1, self.mediaType);
        output.mo69759s(serialDesc, 2, self.thumbnailUrl);
        if (output.mo60133u(serialDesc, 3) || self.reviewId != null) {
            output.mo60156D(serialDesc, 3, C22180v2.f65818a, self.reviewId);
        }
        if (!output.mo60133u(serialDesc, 4) && self.currentPlaybackTime == null) {
            return;
        }
        output.mo60156D(serialDesc, 4, C22082b0.f65661a, self.currentPlaybackTime);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getMediaType() {
        return this.mediaType;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getReviewId() {
        return this.reviewId;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Double getCurrentPlaybackTime() {
        return this.currentPlaybackTime;
    }

    @NotNull
    public final MediaItem copy(@NotNull String mediaUrl, @NotNull String mediaType, @NotNull String thumbnailUrl, @Nullable String reviewId, @Nullable Double currentPlaybackTime) {
        Intrinsics.checkNotNullParameter(mediaUrl, "mediaUrl");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        return new MediaItem(mediaUrl, mediaType, thumbnailUrl, reviewId, currentPlaybackTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaItem)) {
            return false;
        }
        MediaItem mediaItem = (MediaItem) other;
        return Intrinsics.areEqual(this.mediaUrl, mediaItem.mediaUrl) && Intrinsics.areEqual(this.mediaType, mediaItem.mediaType) && Intrinsics.areEqual(this.thumbnailUrl, mediaItem.thumbnailUrl) && Intrinsics.areEqual(this.reviewId, mediaItem.reviewId) && Intrinsics.areEqual((Object) this.currentPlaybackTime, (Object) mediaItem.currentPlaybackTime);
    }

    @Nullable
    public final Double getCurrentPlaybackTime() {
        return this.currentPlaybackTime;
    }

    @NotNull
    public final String getMediaType() {
        return this.mediaType;
    }

    @NotNull
    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    @Nullable
    public final String getReviewId() {
        return this.reviewId;
    }

    @NotNull
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public int hashCode() {
        int iHashCode = ((((this.mediaUrl.hashCode() * 31) + this.mediaType.hashCode()) * 31) + this.thumbnailUrl.hashCode()) * 31;
        String str = this.reviewId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d11 = this.currentPlaybackTime;
        return iHashCode2 + (d11 != null ? d11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MediaItem(mediaUrl=" + this.mediaUrl + ", mediaType=" + this.mediaType + ", thumbnailUrl=" + this.thumbnailUrl + ", reviewId=" + this.reviewId + ", currentPlaybackTime=" + this.currentPlaybackTime + ")";
    }

    public MediaItem(@NotNull String mediaUrl, @NotNull String mediaType, @NotNull String thumbnailUrl, @Nullable String str, @Nullable Double d11) {
        Intrinsics.checkNotNullParameter(mediaUrl, "mediaUrl");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        this.mediaUrl = mediaUrl;
        this.mediaType = mediaType;
        this.thumbnailUrl = thumbnailUrl;
        this.reviewId = str;
        this.currentPlaybackTime = d11;
    }

    public /* synthetic */ MediaItem(String str, String str2, String str3, String str4, Double d11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : d11);
    }
}
