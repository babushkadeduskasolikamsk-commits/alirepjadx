package com.aliexpress.aer.reviews.product.data.pojo;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006#"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/pojo/ImageParams;", "", "uploadParams", "Lcom/aliexpress/aer/reviews/product/data/pojo/ImageUploadParams;", "smallSideMinSizePx", "", "bigSideMaxSizePx", "aspectRatio", "", "imagesCountLimit", "compressionRatio", "<init>", "(Lcom/aliexpress/aer/reviews/product/data/pojo/ImageUploadParams;IIFII)V", "getUploadParams", "()Lcom/aliexpress/aer/reviews/product/data/pojo/ImageUploadParams;", "getSmallSideMinSizePx", "()I", "getBigSideMaxSizePx", "getAspectRatio", "()F", "getImagesCountLimit", "getCompressionRatio", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ImageParams {
    private final float aspectRatio;
    private final int bigSideMaxSizePx;
    private final int compressionRatio;
    private final int imagesCountLimit;
    private final int smallSideMinSizePx;

    @NotNull
    private final ImageUploadParams uploadParams;

    public ImageParams(@NotNull ImageUploadParams uploadParams, int i11, int i12, float f11, int i13, int i14) {
        Intrinsics.checkNotNullParameter(uploadParams, "uploadParams");
        this.uploadParams = uploadParams;
        this.smallSideMinSizePx = i11;
        this.bigSideMaxSizePx = i12;
        this.aspectRatio = f11;
        this.imagesCountLimit = i13;
        this.compressionRatio = i14;
    }

    public static /* synthetic */ ImageParams copy$default(ImageParams imageParams, ImageUploadParams imageUploadParams, int i11, int i12, float f11, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            imageUploadParams = imageParams.uploadParams;
        }
        if ((i15 & 2) != 0) {
            i11 = imageParams.smallSideMinSizePx;
        }
        if ((i15 & 4) != 0) {
            i12 = imageParams.bigSideMaxSizePx;
        }
        if ((i15 & 8) != 0) {
            f11 = imageParams.aspectRatio;
        }
        if ((i15 & 16) != 0) {
            i13 = imageParams.imagesCountLimit;
        }
        if ((i15 & 32) != 0) {
            i14 = imageParams.compressionRatio;
        }
        int i16 = i13;
        int i17 = i14;
        return imageParams.copy(imageUploadParams, i11, i12, f11, i16, i17);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ImageUploadParams getUploadParams() {
        return this.uploadParams;
    }

    /* renamed from: component2, reason: from getter */
    public final int getSmallSideMinSizePx() {
        return this.smallSideMinSizePx;
    }

    /* renamed from: component3, reason: from getter */
    public final int getBigSideMaxSizePx() {
        return this.bigSideMaxSizePx;
    }

    /* renamed from: component4, reason: from getter */
    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    /* renamed from: component5, reason: from getter */
    public final int getImagesCountLimit() {
        return this.imagesCountLimit;
    }

    /* renamed from: component6, reason: from getter */
    public final int getCompressionRatio() {
        return this.compressionRatio;
    }

    @NotNull
    public final ImageParams copy(@NotNull ImageUploadParams uploadParams, int smallSideMinSizePx, int bigSideMaxSizePx, float aspectRatio, int imagesCountLimit, int compressionRatio) {
        Intrinsics.checkNotNullParameter(uploadParams, "uploadParams");
        return new ImageParams(uploadParams, smallSideMinSizePx, bigSideMaxSizePx, aspectRatio, imagesCountLimit, compressionRatio);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageParams)) {
            return false;
        }
        ImageParams imageParams = (ImageParams) other;
        return Intrinsics.areEqual(this.uploadParams, imageParams.uploadParams) && this.smallSideMinSizePx == imageParams.smallSideMinSizePx && this.bigSideMaxSizePx == imageParams.bigSideMaxSizePx && Float.compare(this.aspectRatio, imageParams.aspectRatio) == 0 && this.imagesCountLimit == imageParams.imagesCountLimit && this.compressionRatio == imageParams.compressionRatio;
    }

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    public final int getBigSideMaxSizePx() {
        return this.bigSideMaxSizePx;
    }

    public final int getCompressionRatio() {
        return this.compressionRatio;
    }

    public final int getImagesCountLimit() {
        return this.imagesCountLimit;
    }

    public final int getSmallSideMinSizePx() {
        return this.smallSideMinSizePx;
    }

    @NotNull
    public final ImageUploadParams getUploadParams() {
        return this.uploadParams;
    }

    public int hashCode() {
        return (((((((((this.uploadParams.hashCode() * 31) + this.smallSideMinSizePx) * 31) + this.bigSideMaxSizePx) * 31) + Float.floatToIntBits(this.aspectRatio)) * 31) + this.imagesCountLimit) * 31) + this.compressionRatio;
    }

    @NotNull
    public String toString() {
        return "ImageParams(uploadParams=" + this.uploadParams + ", smallSideMinSizePx=" + this.smallSideMinSizePx + ", bigSideMaxSizePx=" + this.bigSideMaxSizePx + ", aspectRatio=" + this.aspectRatio + ", imagesCountLimit=" + this.imagesCountLimit + ", compressionRatio=" + this.compressionRatio + ")";
    }
}
