package com.aliexpress.aer.module.reviews.gallery.data.pojo;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/ReviewDescription;", "", "reviewId", "", "reviewGrade", "", "reviewContent", "reviewDetailUrl", "reviewer", "Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/ReviewDescription$Reviewer;", "trackInfo", "Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/ReviewDescription$GalleryItemTrackInfo;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/ReviewDescription$Reviewer;Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/ReviewDescription$GalleryItemTrackInfo;)V", "getReviewId", "()Ljava/lang/String;", "getReviewGrade", "()I", "getReviewContent", "getReviewDetailUrl", "getReviewer", "()Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/ReviewDescription$Reviewer;", "getTrackInfo", "()Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/ReviewDescription$GalleryItemTrackInfo;", "Reviewer", "GalleryItemTrackInfo", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ReviewDescription {

    @Nullable
    private final String reviewContent;

    @NotNull
    private final String reviewDetailUrl;
    private final int reviewGrade;

    @NotNull
    private final String reviewId;

    @NotNull
    private final Reviewer reviewer;

    @Nullable
    private final GalleryItemTrackInfo trackInfo;

    @Keep
    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/ReviewDescription$GalleryItemTrackInfo;", "", "galleryItemExposure", "Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/AnalyticsEventDto;", "<init>", "(Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/AnalyticsEventDto;)V", "getGalleryItemExposure", "()Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/AnalyticsEventDto;", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class GalleryItemTrackInfo {

        @Nullable
        private final AnalyticsEventDto galleryItemExposure;

        public GalleryItemTrackInfo(@Nullable AnalyticsEventDto analyticsEventDto) {
            this.galleryItemExposure = analyticsEventDto;
        }

        @Nullable
        public final AnalyticsEventDto getGalleryItemExposure() {
            return this.galleryItemExposure;
        }
    }

    @Keep
    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/ReviewDescription$Reviewer;", "", "userName", "", "profileImageUrl", "countryImageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUserName", "()Ljava/lang/String;", "getProfileImageUrl", "getCountryImageUrl", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Reviewer {

        @Nullable
        private final String countryImageUrl;

        @NotNull
        private final String profileImageUrl;

        @NotNull
        private final String userName;

        public Reviewer(@NotNull String userName, @NotNull String profileImageUrl, @Nullable String str) {
            Intrinsics.checkNotNullParameter(userName, "userName");
            Intrinsics.checkNotNullParameter(profileImageUrl, "profileImageUrl");
            this.userName = userName;
            this.profileImageUrl = profileImageUrl;
            this.countryImageUrl = str;
        }

        @Nullable
        public final String getCountryImageUrl() {
            return this.countryImageUrl;
        }

        @NotNull
        public final String getProfileImageUrl() {
            return this.profileImageUrl;
        }

        @NotNull
        public final String getUserName() {
            return this.userName;
        }
    }

    public ReviewDescription(@NotNull String reviewId, int i11, @Nullable String str, @NotNull String reviewDetailUrl, @NotNull Reviewer reviewer, @Nullable GalleryItemTrackInfo galleryItemTrackInfo) {
        Intrinsics.checkNotNullParameter(reviewId, "reviewId");
        Intrinsics.checkNotNullParameter(reviewDetailUrl, "reviewDetailUrl");
        Intrinsics.checkNotNullParameter(reviewer, "reviewer");
        this.reviewId = reviewId;
        this.reviewGrade = i11;
        this.reviewContent = str;
        this.reviewDetailUrl = reviewDetailUrl;
        this.reviewer = reviewer;
        this.trackInfo = galleryItemTrackInfo;
    }

    @Nullable
    public final String getReviewContent() {
        return this.reviewContent;
    }

    @NotNull
    public final String getReviewDetailUrl() {
        return this.reviewDetailUrl;
    }

    public final int getReviewGrade() {
        return this.reviewGrade;
    }

    @NotNull
    public final String getReviewId() {
        return this.reviewId;
    }

    @NotNull
    public final Reviewer getReviewer() {
        return this.reviewer;
    }

    @Nullable
    public final GalleryItemTrackInfo getTrackInfo() {
        return this.trackInfo;
    }
}
