package com.aliexpress.aer.module.reviews.gallery.p080ui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/ui/GalleryAnalyticOutput;", "", "outputName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getOutputName", "()Ljava/lang/String;", "PDP_REVIEWS", "REVIEW_DETAIL", "ALL_REVIEWS_SCREEN", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class GalleryAnalyticOutput {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GalleryAnalyticOutput[] $VALUES;

    @NotNull
    private final String outputName;
    public static final GalleryAnalyticOutput PDP_REVIEWS = new GalleryAnalyticOutput("PDP_REVIEWS", 0, "pdpReviews");
    public static final GalleryAnalyticOutput REVIEW_DETAIL = new GalleryAnalyticOutput("REVIEW_DETAIL", 1, "reviewDetail");
    public static final GalleryAnalyticOutput ALL_REVIEWS_SCREEN = new GalleryAnalyticOutput("ALL_REVIEWS_SCREEN", 2, "allReviewsScreen");

    private static final /* synthetic */ GalleryAnalyticOutput[] $values() {
        return new GalleryAnalyticOutput[]{PDP_REVIEWS, REVIEW_DETAIL, ALL_REVIEWS_SCREEN};
    }

    static {
        GalleryAnalyticOutput[] galleryAnalyticOutputArr$values = $values();
        $VALUES = galleryAnalyticOutputArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(galleryAnalyticOutputArr$values);
    }

    private GalleryAnalyticOutput(String str, int i11, String str2) {
        this.outputName = str2;
    }

    @NotNull
    public static EnumEntries<GalleryAnalyticOutput> getEntries() {
        return $ENTRIES;
    }

    public static GalleryAnalyticOutput valueOf(String str) {
        return (GalleryAnalyticOutput) Enum.valueOf(GalleryAnalyticOutput.class, str);
    }

    public static GalleryAnalyticOutput[] values() {
        return (GalleryAnalyticOutput[]) $VALUES.clone();
    }

    @NotNull
    public final String getOutputName() {
        return this.outputName;
    }
}
