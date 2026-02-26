package com.aliexpress.aer.module.reviews.gallery.p080ui.model;

import com.aliexpress.aer.module.reviews.gallery.data.pojo.AnalyticsEventDto;
import com.aliexpress.module.productdesc.service.pojo.Block;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem;", "", "id", "", Block.BLOCK_TYPE_MEDIA, "Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Media;", "description", "Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Description;", "<init>", "(ILcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Media;Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Description;)V", "getId", "()I", "getMedia", "()Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Media;", "getDescription", "()Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Description;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Media", "Description", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class GalleryItem {

    @NotNull
    private final Description description;
    private final int id;

    @NotNull
    private final Media media;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Description;", "", "<init>", "()V", "Data", "Error", "Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Description$Data;", "Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Description$Error;", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static abstract class Description {

        @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003JW\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Description$Data;", "Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Description;", "content", "", "grade", "", "userName", "profileImage", "countryImage", "reviewUrl", "galleryItemExposure", "Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/AnalyticsEventDto;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/AnalyticsEventDto;)V", "getContent", "()Ljava/lang/String;", "getGrade", "()I", "getUserName", "getProfileImage", "getCountryImage", "getReviewUrl", "getGalleryItemExposure", "()Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/AnalyticsEventDto;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class Data extends Description {

            @Nullable
            private final String content;

            @Nullable
            private final String countryImage;

            @Nullable
            private final AnalyticsEventDto galleryItemExposure;
            private final int grade;

            @NotNull
            private final String profileImage;

            @NotNull
            private final String reviewUrl;

            @Nullable
            private final String userName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Data(@Nullable String str, int i11, @Nullable String str2, @NotNull String profileImage, @Nullable String str3, @NotNull String reviewUrl, @Nullable AnalyticsEventDto analyticsEventDto) {
                super(null);
                Intrinsics.checkNotNullParameter(profileImage, "profileImage");
                Intrinsics.checkNotNullParameter(reviewUrl, "reviewUrl");
                this.content = str;
                this.grade = i11;
                this.userName = str2;
                this.profileImage = profileImage;
                this.countryImage = str3;
                this.reviewUrl = reviewUrl;
                this.galleryItemExposure = analyticsEventDto;
            }

            public static /* synthetic */ Data copy$default(Data data, String str, int i11, String str2, String str3, String str4, String str5, AnalyticsEventDto analyticsEventDto, int i12, Object obj) {
                if ((i12 & 1) != 0) {
                    str = data.content;
                }
                if ((i12 & 2) != 0) {
                    i11 = data.grade;
                }
                if ((i12 & 4) != 0) {
                    str2 = data.userName;
                }
                if ((i12 & 8) != 0) {
                    str3 = data.profileImage;
                }
                if ((i12 & 16) != 0) {
                    str4 = data.countryImage;
                }
                if ((i12 & 32) != 0) {
                    str5 = data.reviewUrl;
                }
                if ((i12 & 64) != 0) {
                    analyticsEventDto = data.galleryItemExposure;
                }
                String str6 = str5;
                AnalyticsEventDto analyticsEventDto2 = analyticsEventDto;
                String str7 = str4;
                String str8 = str2;
                return data.copy(str, i11, str8, str3, str7, str6, analyticsEventDto2);
            }

            @Nullable
            /* renamed from: component1, reason: from getter */
            public final String getContent() {
                return this.content;
            }

            /* renamed from: component2, reason: from getter */
            public final int getGrade() {
                return this.grade;
            }

            @Nullable
            /* renamed from: component3, reason: from getter */
            public final String getUserName() {
                return this.userName;
            }

            @NotNull
            /* renamed from: component4, reason: from getter */
            public final String getProfileImage() {
                return this.profileImage;
            }

            @Nullable
            /* renamed from: component5, reason: from getter */
            public final String getCountryImage() {
                return this.countryImage;
            }

            @NotNull
            /* renamed from: component6, reason: from getter */
            public final String getReviewUrl() {
                return this.reviewUrl;
            }

            @Nullable
            /* renamed from: component7, reason: from getter */
            public final AnalyticsEventDto getGalleryItemExposure() {
                return this.galleryItemExposure;
            }

            @NotNull
            public final Data copy(@Nullable String content, int grade, @Nullable String userName, @NotNull String profileImage, @Nullable String countryImage, @NotNull String reviewUrl, @Nullable AnalyticsEventDto galleryItemExposure) {
                Intrinsics.checkNotNullParameter(profileImage, "profileImage");
                Intrinsics.checkNotNullParameter(reviewUrl, "reviewUrl");
                return new Data(content, grade, userName, profileImage, countryImage, reviewUrl, galleryItemExposure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Data)) {
                    return false;
                }
                Data data = (Data) other;
                return Intrinsics.areEqual(this.content, data.content) && this.grade == data.grade && Intrinsics.areEqual(this.userName, data.userName) && Intrinsics.areEqual(this.profileImage, data.profileImage) && Intrinsics.areEqual(this.countryImage, data.countryImage) && Intrinsics.areEqual(this.reviewUrl, data.reviewUrl) && Intrinsics.areEqual(this.galleryItemExposure, data.galleryItemExposure);
            }

            @Nullable
            public final String getContent() {
                return this.content;
            }

            @Nullable
            public final String getCountryImage() {
                return this.countryImage;
            }

            @Nullable
            public final AnalyticsEventDto getGalleryItemExposure() {
                return this.galleryItemExposure;
            }

            public final int getGrade() {
                return this.grade;
            }

            @NotNull
            public final String getProfileImage() {
                return this.profileImage;
            }

            @NotNull
            public final String getReviewUrl() {
                return this.reviewUrl;
            }

            @Nullable
            public final String getUserName() {
                return this.userName;
            }

            public int hashCode() {
                String str = this.content;
                int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.grade) * 31;
                String str2 = this.userName;
                int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.profileImage.hashCode()) * 31;
                String str3 = this.countryImage;
                int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.reviewUrl.hashCode()) * 31;
                AnalyticsEventDto analyticsEventDto = this.galleryItemExposure;
                return iHashCode3 + (analyticsEventDto != null ? analyticsEventDto.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Data(content=" + this.content + ", grade=" + this.grade + ", userName=" + this.userName + ", profileImage=" + this.profileImage + ", countryImage=" + this.countryImage + ", reviewUrl=" + this.reviewUrl + ", galleryItemExposure=" + this.galleryItemExposure + ")";
            }
        }

        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Description$Error;", "Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Description;", "<init>", "()V", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class Error extends Description {

            @NotNull
            public static final Error INSTANCE = new Error();

            private Error() {
                super(null);
            }
        }

        public /* synthetic */ Description(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Description() {
        }
    }

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Media;", "", "url", "", "type", "thumbnail", "currentPlaybackTime", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getUrl", "()Ljava/lang/String;", "getType", "getThumbnail", "getCurrentPlaybackTime", "()Ljava/lang/Double;", "setCurrentPlaybackTime", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Media;", "equals", "", "other", "hashCode", "", "toString", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Media {

        @Nullable
        private Double currentPlaybackTime;

        @NotNull
        private final String thumbnail;

        @NotNull
        private final String type;

        @NotNull
        private final String url;

        public Media(@NotNull String url, @NotNull String type, @NotNull String thumbnail, @Nullable Double d11) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
            this.url = url;
            this.type = type;
            this.thumbnail = thumbnail;
            this.currentPlaybackTime = d11;
        }

        public static /* synthetic */ Media copy$default(Media media, String str, String str2, String str3, Double d11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = media.url;
            }
            if ((i11 & 2) != 0) {
                str2 = media.type;
            }
            if ((i11 & 4) != 0) {
                str3 = media.thumbnail;
            }
            if ((i11 & 8) != 0) {
                d11 = media.currentPlaybackTime;
            }
            return media.copy(str, str2, str3, d11);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getThumbnail() {
            return this.thumbnail;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final Double getCurrentPlaybackTime() {
            return this.currentPlaybackTime;
        }

        @NotNull
        public final Media copy(@NotNull String url, @NotNull String type, @NotNull String thumbnail, @Nullable Double currentPlaybackTime) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
            return new Media(url, type, thumbnail, currentPlaybackTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Media)) {
                return false;
            }
            Media media = (Media) other;
            return Intrinsics.areEqual(this.url, media.url) && Intrinsics.areEqual(this.type, media.type) && Intrinsics.areEqual(this.thumbnail, media.thumbnail) && Intrinsics.areEqual((Object) this.currentPlaybackTime, (Object) media.currentPlaybackTime);
        }

        @Nullable
        public final Double getCurrentPlaybackTime() {
            return this.currentPlaybackTime;
        }

        @NotNull
        public final String getThumbnail() {
            return this.thumbnail;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = ((((this.url.hashCode() * 31) + this.type.hashCode()) * 31) + this.thumbnail.hashCode()) * 31;
            Double d11 = this.currentPlaybackTime;
            return iHashCode + (d11 == null ? 0 : d11.hashCode());
        }

        public final void setCurrentPlaybackTime(@Nullable Double d11) {
            this.currentPlaybackTime = d11;
        }

        @NotNull
        public String toString() {
            return "Media(url=" + this.url + ", type=" + this.type + ", thumbnail=" + this.thumbnail + ", currentPlaybackTime=" + this.currentPlaybackTime + ")";
        }
    }

    public GalleryItem(int i11, @NotNull Media media, @NotNull Description description) {
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(description, "description");
        this.id = i11;
        this.media = media;
        this.description = description;
    }

    public static /* synthetic */ GalleryItem copy$default(GalleryItem galleryItem, int i11, Media media, Description description, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = galleryItem.id;
        }
        if ((i12 & 2) != 0) {
            media = galleryItem.media;
        }
        if ((i12 & 4) != 0) {
            description = galleryItem.description;
        }
        return galleryItem.copy(i11, media, description);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Media getMedia() {
        return this.media;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Description getDescription() {
        return this.description;
    }

    @NotNull
    public final GalleryItem copy(int id2, @NotNull Media media, @NotNull Description description) {
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(description, "description");
        return new GalleryItem(id2, media, description);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GalleryItem)) {
            return false;
        }
        GalleryItem galleryItem = (GalleryItem) other;
        return this.id == galleryItem.id && Intrinsics.areEqual(this.media, galleryItem.media) && Intrinsics.areEqual(this.description, galleryItem.description);
    }

    @NotNull
    public final Description getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final Media getMedia() {
        return this.media;
    }

    public int hashCode() {
        return (((this.id * 31) + this.media.hashCode()) * 31) + this.description.hashCode();
    }

    @NotNull
    public String toString() {
        return "GalleryItem(id=" + this.id + ", media=" + this.media + ", description=" + this.description + ")";
    }
}
