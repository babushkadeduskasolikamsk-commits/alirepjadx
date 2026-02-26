package com.aliexpress.aer.reviews.product.data.pojo;

import androidx.annotation.Keep;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\bO\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0081\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jµ\u0002\u0010Q\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010R\u001a\u00020S2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020VHÖ\u0001J\t\u0010W\u001a\u00020XHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001fR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001fR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001fR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001fR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001fR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001fR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001fR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001fR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001fR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u001f¨\u0006Y"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/pojo/ConfigTrackInfo;", "", "snippetExposure", "Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;", "starClick", "textInputClick", "addPhotoButtonClick", "makePhotoButtonClick", "openGalleryButtonClick", "someImagesNotUploadedSheetExposure", "someImagesNotUploadedSheetPublishButtonClick", "someImagesNotUploadedSheetReturnButtonClick", "toastPhotosLimitExposure", "badPhotoSheetReasonBadFormatExposure", "badPhotoSheetReasonManyPhotosAndBadFormatExposure", "toastPublishFailedExposure", "textLimitExceededErrorExposure", "toastPartiallyFailedImageUploadExposure", "waitForImageUploadToastExposure", "closeReviewSheetExposure", "closeReviewSheetExposureContinueButtonClick", "closeReviewSheetExposureCloseButtonClick", "publishButtonClick", "publishExposure", "anonymousCheckboxClick", "uploadedImagesExposure", "addedImagesExposure", "deleteImagesClick", "<init>", "(Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;)V", "getSnippetExposure", "()Lcom/aliexpress/aer/reviews/product/data/pojo/AnalyticsEventDto;", "getStarClick", "getTextInputClick", "getAddPhotoButtonClick", "getMakePhotoButtonClick", "getOpenGalleryButtonClick", "getSomeImagesNotUploadedSheetExposure", "getSomeImagesNotUploadedSheetPublishButtonClick", "getSomeImagesNotUploadedSheetReturnButtonClick", "getToastPhotosLimitExposure", "getBadPhotoSheetReasonBadFormatExposure", "getBadPhotoSheetReasonManyPhotosAndBadFormatExposure", "getToastPublishFailedExposure", "getTextLimitExceededErrorExposure", "getToastPartiallyFailedImageUploadExposure", "getWaitForImageUploadToastExposure", "getCloseReviewSheetExposure", "getCloseReviewSheetExposureContinueButtonClick", "getCloseReviewSheetExposureCloseButtonClick", "getPublishButtonClick", "getPublishExposure", "getAnonymousCheckboxClick", "getUploadedImagesExposure", "getAddedImagesExposure", "getDeleteImagesClick", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ConfigTrackInfo {

    @Nullable
    private final AnalyticsEventDto addPhotoButtonClick;

    @Nullable
    private final AnalyticsEventDto addedImagesExposure;

    @Nullable
    private final AnalyticsEventDto anonymousCheckboxClick;

    @Nullable
    private final AnalyticsEventDto badPhotoSheetReasonBadFormatExposure;

    @Nullable
    private final AnalyticsEventDto badPhotoSheetReasonManyPhotosAndBadFormatExposure;

    @Nullable
    private final AnalyticsEventDto closeReviewSheetExposure;

    @Nullable
    private final AnalyticsEventDto closeReviewSheetExposureCloseButtonClick;

    @Nullable
    private final AnalyticsEventDto closeReviewSheetExposureContinueButtonClick;

    @Nullable
    private final AnalyticsEventDto deleteImagesClick;

    @Nullable
    private final AnalyticsEventDto makePhotoButtonClick;

    @Nullable
    private final AnalyticsEventDto openGalleryButtonClick;

    @Nullable
    private final AnalyticsEventDto publishButtonClick;

    @Nullable
    private final AnalyticsEventDto publishExposure;

    @Nullable
    private final AnalyticsEventDto snippetExposure;

    @Nullable
    private final AnalyticsEventDto someImagesNotUploadedSheetExposure;

    @Nullable
    private final AnalyticsEventDto someImagesNotUploadedSheetPublishButtonClick;

    @Nullable
    private final AnalyticsEventDto someImagesNotUploadedSheetReturnButtonClick;

    @Nullable
    private final AnalyticsEventDto starClick;

    @Nullable
    private final AnalyticsEventDto textInputClick;

    @Nullable
    private final AnalyticsEventDto textLimitExceededErrorExposure;

    @Nullable
    private final AnalyticsEventDto toastPartiallyFailedImageUploadExposure;

    @Nullable
    private final AnalyticsEventDto toastPhotosLimitExposure;

    @Nullable
    private final AnalyticsEventDto toastPublishFailedExposure;

    @Nullable
    private final AnalyticsEventDto uploadedImagesExposure;

    @Nullable
    private final AnalyticsEventDto waitForImageUploadToastExposure;

    public ConfigTrackInfo(@Nullable AnalyticsEventDto analyticsEventDto, @Nullable AnalyticsEventDto analyticsEventDto2, @Nullable AnalyticsEventDto analyticsEventDto3, @Nullable AnalyticsEventDto analyticsEventDto4, @Nullable AnalyticsEventDto analyticsEventDto5, @Nullable AnalyticsEventDto analyticsEventDto6, @Nullable AnalyticsEventDto analyticsEventDto7, @Nullable AnalyticsEventDto analyticsEventDto8, @Nullable AnalyticsEventDto analyticsEventDto9, @Nullable AnalyticsEventDto analyticsEventDto10, @Nullable AnalyticsEventDto analyticsEventDto11, @Nullable AnalyticsEventDto analyticsEventDto12, @Nullable AnalyticsEventDto analyticsEventDto13, @Nullable AnalyticsEventDto analyticsEventDto14, @Nullable AnalyticsEventDto analyticsEventDto15, @Nullable AnalyticsEventDto analyticsEventDto16, @Nullable AnalyticsEventDto analyticsEventDto17, @Nullable AnalyticsEventDto analyticsEventDto18, @Nullable AnalyticsEventDto analyticsEventDto19, @Nullable AnalyticsEventDto analyticsEventDto20, @Nullable AnalyticsEventDto analyticsEventDto21, @Nullable AnalyticsEventDto analyticsEventDto22, @Nullable AnalyticsEventDto analyticsEventDto23, @Nullable AnalyticsEventDto analyticsEventDto24, @Nullable AnalyticsEventDto analyticsEventDto25) {
        this.snippetExposure = analyticsEventDto;
        this.starClick = analyticsEventDto2;
        this.textInputClick = analyticsEventDto3;
        this.addPhotoButtonClick = analyticsEventDto4;
        this.makePhotoButtonClick = analyticsEventDto5;
        this.openGalleryButtonClick = analyticsEventDto6;
        this.someImagesNotUploadedSheetExposure = analyticsEventDto7;
        this.someImagesNotUploadedSheetPublishButtonClick = analyticsEventDto8;
        this.someImagesNotUploadedSheetReturnButtonClick = analyticsEventDto9;
        this.toastPhotosLimitExposure = analyticsEventDto10;
        this.badPhotoSheetReasonBadFormatExposure = analyticsEventDto11;
        this.badPhotoSheetReasonManyPhotosAndBadFormatExposure = analyticsEventDto12;
        this.toastPublishFailedExposure = analyticsEventDto13;
        this.textLimitExceededErrorExposure = analyticsEventDto14;
        this.toastPartiallyFailedImageUploadExposure = analyticsEventDto15;
        this.waitForImageUploadToastExposure = analyticsEventDto16;
        this.closeReviewSheetExposure = analyticsEventDto17;
        this.closeReviewSheetExposureContinueButtonClick = analyticsEventDto18;
        this.closeReviewSheetExposureCloseButtonClick = analyticsEventDto19;
        this.publishButtonClick = analyticsEventDto20;
        this.publishExposure = analyticsEventDto21;
        this.anonymousCheckboxClick = analyticsEventDto22;
        this.uploadedImagesExposure = analyticsEventDto23;
        this.addedImagesExposure = analyticsEventDto24;
        this.deleteImagesClick = analyticsEventDto25;
    }

    public static /* synthetic */ ConfigTrackInfo copy$default(ConfigTrackInfo configTrackInfo, AnalyticsEventDto analyticsEventDto, AnalyticsEventDto analyticsEventDto2, AnalyticsEventDto analyticsEventDto3, AnalyticsEventDto analyticsEventDto4, AnalyticsEventDto analyticsEventDto5, AnalyticsEventDto analyticsEventDto6, AnalyticsEventDto analyticsEventDto7, AnalyticsEventDto analyticsEventDto8, AnalyticsEventDto analyticsEventDto9, AnalyticsEventDto analyticsEventDto10, AnalyticsEventDto analyticsEventDto11, AnalyticsEventDto analyticsEventDto12, AnalyticsEventDto analyticsEventDto13, AnalyticsEventDto analyticsEventDto14, AnalyticsEventDto analyticsEventDto15, AnalyticsEventDto analyticsEventDto16, AnalyticsEventDto analyticsEventDto17, AnalyticsEventDto analyticsEventDto18, AnalyticsEventDto analyticsEventDto19, AnalyticsEventDto analyticsEventDto20, AnalyticsEventDto analyticsEventDto21, AnalyticsEventDto analyticsEventDto22, AnalyticsEventDto analyticsEventDto23, AnalyticsEventDto analyticsEventDto24, AnalyticsEventDto analyticsEventDto25, int i11, Object obj) {
        AnalyticsEventDto analyticsEventDto26;
        AnalyticsEventDto analyticsEventDto27;
        AnalyticsEventDto analyticsEventDto28 = (i11 & 1) != 0 ? configTrackInfo.snippetExposure : analyticsEventDto;
        AnalyticsEventDto analyticsEventDto29 = (i11 & 2) != 0 ? configTrackInfo.starClick : analyticsEventDto2;
        AnalyticsEventDto analyticsEventDto30 = (i11 & 4) != 0 ? configTrackInfo.textInputClick : analyticsEventDto3;
        AnalyticsEventDto analyticsEventDto31 = (i11 & 8) != 0 ? configTrackInfo.addPhotoButtonClick : analyticsEventDto4;
        AnalyticsEventDto analyticsEventDto32 = (i11 & 16) != 0 ? configTrackInfo.makePhotoButtonClick : analyticsEventDto5;
        AnalyticsEventDto analyticsEventDto33 = (i11 & 32) != 0 ? configTrackInfo.openGalleryButtonClick : analyticsEventDto6;
        AnalyticsEventDto analyticsEventDto34 = (i11 & 64) != 0 ? configTrackInfo.someImagesNotUploadedSheetExposure : analyticsEventDto7;
        AnalyticsEventDto analyticsEventDto35 = (i11 & 128) != 0 ? configTrackInfo.someImagesNotUploadedSheetPublishButtonClick : analyticsEventDto8;
        AnalyticsEventDto analyticsEventDto36 = (i11 & 256) != 0 ? configTrackInfo.someImagesNotUploadedSheetReturnButtonClick : analyticsEventDto9;
        AnalyticsEventDto analyticsEventDto37 = (i11 & 512) != 0 ? configTrackInfo.toastPhotosLimitExposure : analyticsEventDto10;
        AnalyticsEventDto analyticsEventDto38 = (i11 & 1024) != 0 ? configTrackInfo.badPhotoSheetReasonBadFormatExposure : analyticsEventDto11;
        AnalyticsEventDto analyticsEventDto39 = (i11 & 2048) != 0 ? configTrackInfo.badPhotoSheetReasonManyPhotosAndBadFormatExposure : analyticsEventDto12;
        AnalyticsEventDto analyticsEventDto40 = (i11 & 4096) != 0 ? configTrackInfo.toastPublishFailedExposure : analyticsEventDto13;
        AnalyticsEventDto analyticsEventDto41 = (i11 & 8192) != 0 ? configTrackInfo.textLimitExceededErrorExposure : analyticsEventDto14;
        AnalyticsEventDto analyticsEventDto42 = analyticsEventDto28;
        AnalyticsEventDto analyticsEventDto43 = (i11 & 16384) != 0 ? configTrackInfo.toastPartiallyFailedImageUploadExposure : analyticsEventDto15;
        AnalyticsEventDto analyticsEventDto44 = (i11 & 32768) != 0 ? configTrackInfo.waitForImageUploadToastExposure : analyticsEventDto16;
        AnalyticsEventDto analyticsEventDto45 = (i11 & 65536) != 0 ? configTrackInfo.closeReviewSheetExposure : analyticsEventDto17;
        AnalyticsEventDto analyticsEventDto46 = (i11 & 131072) != 0 ? configTrackInfo.closeReviewSheetExposureContinueButtonClick : analyticsEventDto18;
        AnalyticsEventDto analyticsEventDto47 = (i11 & 262144) != 0 ? configTrackInfo.closeReviewSheetExposureCloseButtonClick : analyticsEventDto19;
        AnalyticsEventDto analyticsEventDto48 = (i11 & 524288) != 0 ? configTrackInfo.publishButtonClick : analyticsEventDto20;
        AnalyticsEventDto analyticsEventDto49 = (i11 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? configTrackInfo.publishExposure : analyticsEventDto21;
        AnalyticsEventDto analyticsEventDto50 = (i11 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? configTrackInfo.anonymousCheckboxClick : analyticsEventDto22;
        AnalyticsEventDto analyticsEventDto51 = (i11 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? configTrackInfo.uploadedImagesExposure : analyticsEventDto23;
        AnalyticsEventDto analyticsEventDto52 = (i11 & 8388608) != 0 ? configTrackInfo.addedImagesExposure : analyticsEventDto24;
        if ((i11 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0) {
            analyticsEventDto27 = analyticsEventDto52;
            analyticsEventDto26 = configTrackInfo.deleteImagesClick;
        } else {
            analyticsEventDto26 = analyticsEventDto25;
            analyticsEventDto27 = analyticsEventDto52;
        }
        return configTrackInfo.copy(analyticsEventDto42, analyticsEventDto29, analyticsEventDto30, analyticsEventDto31, analyticsEventDto32, analyticsEventDto33, analyticsEventDto34, analyticsEventDto35, analyticsEventDto36, analyticsEventDto37, analyticsEventDto38, analyticsEventDto39, analyticsEventDto40, analyticsEventDto41, analyticsEventDto43, analyticsEventDto44, analyticsEventDto45, analyticsEventDto46, analyticsEventDto47, analyticsEventDto48, analyticsEventDto49, analyticsEventDto50, analyticsEventDto51, analyticsEventDto27, analyticsEventDto26);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final AnalyticsEventDto getSnippetExposure() {
        return this.snippetExposure;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final AnalyticsEventDto getToastPhotosLimitExposure() {
        return this.toastPhotosLimitExposure;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final AnalyticsEventDto getBadPhotoSheetReasonBadFormatExposure() {
        return this.badPhotoSheetReasonBadFormatExposure;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final AnalyticsEventDto getBadPhotoSheetReasonManyPhotosAndBadFormatExposure() {
        return this.badPhotoSheetReasonManyPhotosAndBadFormatExposure;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final AnalyticsEventDto getToastPublishFailedExposure() {
        return this.toastPublishFailedExposure;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final AnalyticsEventDto getTextLimitExceededErrorExposure() {
        return this.textLimitExceededErrorExposure;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final AnalyticsEventDto getToastPartiallyFailedImageUploadExposure() {
        return this.toastPartiallyFailedImageUploadExposure;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final AnalyticsEventDto getWaitForImageUploadToastExposure() {
        return this.waitForImageUploadToastExposure;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final AnalyticsEventDto getCloseReviewSheetExposure() {
        return this.closeReviewSheetExposure;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final AnalyticsEventDto getCloseReviewSheetExposureContinueButtonClick() {
        return this.closeReviewSheetExposureContinueButtonClick;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final AnalyticsEventDto getCloseReviewSheetExposureCloseButtonClick() {
        return this.closeReviewSheetExposureCloseButtonClick;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final AnalyticsEventDto getStarClick() {
        return this.starClick;
    }

    @Nullable
    /* renamed from: component20, reason: from getter */
    public final AnalyticsEventDto getPublishButtonClick() {
        return this.publishButtonClick;
    }

    @Nullable
    /* renamed from: component21, reason: from getter */
    public final AnalyticsEventDto getPublishExposure() {
        return this.publishExposure;
    }

    @Nullable
    /* renamed from: component22, reason: from getter */
    public final AnalyticsEventDto getAnonymousCheckboxClick() {
        return this.anonymousCheckboxClick;
    }

    @Nullable
    /* renamed from: component23, reason: from getter */
    public final AnalyticsEventDto getUploadedImagesExposure() {
        return this.uploadedImagesExposure;
    }

    @Nullable
    /* renamed from: component24, reason: from getter */
    public final AnalyticsEventDto getAddedImagesExposure() {
        return this.addedImagesExposure;
    }

    @Nullable
    /* renamed from: component25, reason: from getter */
    public final AnalyticsEventDto getDeleteImagesClick() {
        return this.deleteImagesClick;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final AnalyticsEventDto getTextInputClick() {
        return this.textInputClick;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final AnalyticsEventDto getAddPhotoButtonClick() {
        return this.addPhotoButtonClick;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final AnalyticsEventDto getMakePhotoButtonClick() {
        return this.makePhotoButtonClick;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final AnalyticsEventDto getOpenGalleryButtonClick() {
        return this.openGalleryButtonClick;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final AnalyticsEventDto getSomeImagesNotUploadedSheetExposure() {
        return this.someImagesNotUploadedSheetExposure;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final AnalyticsEventDto getSomeImagesNotUploadedSheetPublishButtonClick() {
        return this.someImagesNotUploadedSheetPublishButtonClick;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final AnalyticsEventDto getSomeImagesNotUploadedSheetReturnButtonClick() {
        return this.someImagesNotUploadedSheetReturnButtonClick;
    }

    @NotNull
    public final ConfigTrackInfo copy(@Nullable AnalyticsEventDto snippetExposure, @Nullable AnalyticsEventDto starClick, @Nullable AnalyticsEventDto textInputClick, @Nullable AnalyticsEventDto addPhotoButtonClick, @Nullable AnalyticsEventDto makePhotoButtonClick, @Nullable AnalyticsEventDto openGalleryButtonClick, @Nullable AnalyticsEventDto someImagesNotUploadedSheetExposure, @Nullable AnalyticsEventDto someImagesNotUploadedSheetPublishButtonClick, @Nullable AnalyticsEventDto someImagesNotUploadedSheetReturnButtonClick, @Nullable AnalyticsEventDto toastPhotosLimitExposure, @Nullable AnalyticsEventDto badPhotoSheetReasonBadFormatExposure, @Nullable AnalyticsEventDto badPhotoSheetReasonManyPhotosAndBadFormatExposure, @Nullable AnalyticsEventDto toastPublishFailedExposure, @Nullable AnalyticsEventDto textLimitExceededErrorExposure, @Nullable AnalyticsEventDto toastPartiallyFailedImageUploadExposure, @Nullable AnalyticsEventDto waitForImageUploadToastExposure, @Nullable AnalyticsEventDto closeReviewSheetExposure, @Nullable AnalyticsEventDto closeReviewSheetExposureContinueButtonClick, @Nullable AnalyticsEventDto closeReviewSheetExposureCloseButtonClick, @Nullable AnalyticsEventDto publishButtonClick, @Nullable AnalyticsEventDto publishExposure, @Nullable AnalyticsEventDto anonymousCheckboxClick, @Nullable AnalyticsEventDto uploadedImagesExposure, @Nullable AnalyticsEventDto addedImagesExposure, @Nullable AnalyticsEventDto deleteImagesClick) {
        return new ConfigTrackInfo(snippetExposure, starClick, textInputClick, addPhotoButtonClick, makePhotoButtonClick, openGalleryButtonClick, someImagesNotUploadedSheetExposure, someImagesNotUploadedSheetPublishButtonClick, someImagesNotUploadedSheetReturnButtonClick, toastPhotosLimitExposure, badPhotoSheetReasonBadFormatExposure, badPhotoSheetReasonManyPhotosAndBadFormatExposure, toastPublishFailedExposure, textLimitExceededErrorExposure, toastPartiallyFailedImageUploadExposure, waitForImageUploadToastExposure, closeReviewSheetExposure, closeReviewSheetExposureContinueButtonClick, closeReviewSheetExposureCloseButtonClick, publishButtonClick, publishExposure, anonymousCheckboxClick, uploadedImagesExposure, addedImagesExposure, deleteImagesClick);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigTrackInfo)) {
            return false;
        }
        ConfigTrackInfo configTrackInfo = (ConfigTrackInfo) other;
        return Intrinsics.areEqual(this.snippetExposure, configTrackInfo.snippetExposure) && Intrinsics.areEqual(this.starClick, configTrackInfo.starClick) && Intrinsics.areEqual(this.textInputClick, configTrackInfo.textInputClick) && Intrinsics.areEqual(this.addPhotoButtonClick, configTrackInfo.addPhotoButtonClick) && Intrinsics.areEqual(this.makePhotoButtonClick, configTrackInfo.makePhotoButtonClick) && Intrinsics.areEqual(this.openGalleryButtonClick, configTrackInfo.openGalleryButtonClick) && Intrinsics.areEqual(this.someImagesNotUploadedSheetExposure, configTrackInfo.someImagesNotUploadedSheetExposure) && Intrinsics.areEqual(this.someImagesNotUploadedSheetPublishButtonClick, configTrackInfo.someImagesNotUploadedSheetPublishButtonClick) && Intrinsics.areEqual(this.someImagesNotUploadedSheetReturnButtonClick, configTrackInfo.someImagesNotUploadedSheetReturnButtonClick) && Intrinsics.areEqual(this.toastPhotosLimitExposure, configTrackInfo.toastPhotosLimitExposure) && Intrinsics.areEqual(this.badPhotoSheetReasonBadFormatExposure, configTrackInfo.badPhotoSheetReasonBadFormatExposure) && Intrinsics.areEqual(this.badPhotoSheetReasonManyPhotosAndBadFormatExposure, configTrackInfo.badPhotoSheetReasonManyPhotosAndBadFormatExposure) && Intrinsics.areEqual(this.toastPublishFailedExposure, configTrackInfo.toastPublishFailedExposure) && Intrinsics.areEqual(this.textLimitExceededErrorExposure, configTrackInfo.textLimitExceededErrorExposure) && Intrinsics.areEqual(this.toastPartiallyFailedImageUploadExposure, configTrackInfo.toastPartiallyFailedImageUploadExposure) && Intrinsics.areEqual(this.waitForImageUploadToastExposure, configTrackInfo.waitForImageUploadToastExposure) && Intrinsics.areEqual(this.closeReviewSheetExposure, configTrackInfo.closeReviewSheetExposure) && Intrinsics.areEqual(this.closeReviewSheetExposureContinueButtonClick, configTrackInfo.closeReviewSheetExposureContinueButtonClick) && Intrinsics.areEqual(this.closeReviewSheetExposureCloseButtonClick, configTrackInfo.closeReviewSheetExposureCloseButtonClick) && Intrinsics.areEqual(this.publishButtonClick, configTrackInfo.publishButtonClick) && Intrinsics.areEqual(this.publishExposure, configTrackInfo.publishExposure) && Intrinsics.areEqual(this.anonymousCheckboxClick, configTrackInfo.anonymousCheckboxClick) && Intrinsics.areEqual(this.uploadedImagesExposure, configTrackInfo.uploadedImagesExposure) && Intrinsics.areEqual(this.addedImagesExposure, configTrackInfo.addedImagesExposure) && Intrinsics.areEqual(this.deleteImagesClick, configTrackInfo.deleteImagesClick);
    }

    @Nullable
    public final AnalyticsEventDto getAddPhotoButtonClick() {
        return this.addPhotoButtonClick;
    }

    @Nullable
    public final AnalyticsEventDto getAddedImagesExposure() {
        return this.addedImagesExposure;
    }

    @Nullable
    public final AnalyticsEventDto getAnonymousCheckboxClick() {
        return this.anonymousCheckboxClick;
    }

    @Nullable
    public final AnalyticsEventDto getBadPhotoSheetReasonBadFormatExposure() {
        return this.badPhotoSheetReasonBadFormatExposure;
    }

    @Nullable
    public final AnalyticsEventDto getBadPhotoSheetReasonManyPhotosAndBadFormatExposure() {
        return this.badPhotoSheetReasonManyPhotosAndBadFormatExposure;
    }

    @Nullable
    public final AnalyticsEventDto getCloseReviewSheetExposure() {
        return this.closeReviewSheetExposure;
    }

    @Nullable
    public final AnalyticsEventDto getCloseReviewSheetExposureCloseButtonClick() {
        return this.closeReviewSheetExposureCloseButtonClick;
    }

    @Nullable
    public final AnalyticsEventDto getCloseReviewSheetExposureContinueButtonClick() {
        return this.closeReviewSheetExposureContinueButtonClick;
    }

    @Nullable
    public final AnalyticsEventDto getDeleteImagesClick() {
        return this.deleteImagesClick;
    }

    @Nullable
    public final AnalyticsEventDto getMakePhotoButtonClick() {
        return this.makePhotoButtonClick;
    }

    @Nullable
    public final AnalyticsEventDto getOpenGalleryButtonClick() {
        return this.openGalleryButtonClick;
    }

    @Nullable
    public final AnalyticsEventDto getPublishButtonClick() {
        return this.publishButtonClick;
    }

    @Nullable
    public final AnalyticsEventDto getPublishExposure() {
        return this.publishExposure;
    }

    @Nullable
    public final AnalyticsEventDto getSnippetExposure() {
        return this.snippetExposure;
    }

    @Nullable
    public final AnalyticsEventDto getSomeImagesNotUploadedSheetExposure() {
        return this.someImagesNotUploadedSheetExposure;
    }

    @Nullable
    public final AnalyticsEventDto getSomeImagesNotUploadedSheetPublishButtonClick() {
        return this.someImagesNotUploadedSheetPublishButtonClick;
    }

    @Nullable
    public final AnalyticsEventDto getSomeImagesNotUploadedSheetReturnButtonClick() {
        return this.someImagesNotUploadedSheetReturnButtonClick;
    }

    @Nullable
    public final AnalyticsEventDto getStarClick() {
        return this.starClick;
    }

    @Nullable
    public final AnalyticsEventDto getTextInputClick() {
        return this.textInputClick;
    }

    @Nullable
    public final AnalyticsEventDto getTextLimitExceededErrorExposure() {
        return this.textLimitExceededErrorExposure;
    }

    @Nullable
    public final AnalyticsEventDto getToastPartiallyFailedImageUploadExposure() {
        return this.toastPartiallyFailedImageUploadExposure;
    }

    @Nullable
    public final AnalyticsEventDto getToastPhotosLimitExposure() {
        return this.toastPhotosLimitExposure;
    }

    @Nullable
    public final AnalyticsEventDto getToastPublishFailedExposure() {
        return this.toastPublishFailedExposure;
    }

    @Nullable
    public final AnalyticsEventDto getUploadedImagesExposure() {
        return this.uploadedImagesExposure;
    }

    @Nullable
    public final AnalyticsEventDto getWaitForImageUploadToastExposure() {
        return this.waitForImageUploadToastExposure;
    }

    public int hashCode() {
        AnalyticsEventDto analyticsEventDto = this.snippetExposure;
        int iHashCode = (analyticsEventDto == null ? 0 : analyticsEventDto.hashCode()) * 31;
        AnalyticsEventDto analyticsEventDto2 = this.starClick;
        int iHashCode2 = (iHashCode + (analyticsEventDto2 == null ? 0 : analyticsEventDto2.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto3 = this.textInputClick;
        int iHashCode3 = (iHashCode2 + (analyticsEventDto3 == null ? 0 : analyticsEventDto3.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto4 = this.addPhotoButtonClick;
        int iHashCode4 = (iHashCode3 + (analyticsEventDto4 == null ? 0 : analyticsEventDto4.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto5 = this.makePhotoButtonClick;
        int iHashCode5 = (iHashCode4 + (analyticsEventDto5 == null ? 0 : analyticsEventDto5.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto6 = this.openGalleryButtonClick;
        int iHashCode6 = (iHashCode5 + (analyticsEventDto6 == null ? 0 : analyticsEventDto6.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto7 = this.someImagesNotUploadedSheetExposure;
        int iHashCode7 = (iHashCode6 + (analyticsEventDto7 == null ? 0 : analyticsEventDto7.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto8 = this.someImagesNotUploadedSheetPublishButtonClick;
        int iHashCode8 = (iHashCode7 + (analyticsEventDto8 == null ? 0 : analyticsEventDto8.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto9 = this.someImagesNotUploadedSheetReturnButtonClick;
        int iHashCode9 = (iHashCode8 + (analyticsEventDto9 == null ? 0 : analyticsEventDto9.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto10 = this.toastPhotosLimitExposure;
        int iHashCode10 = (iHashCode9 + (analyticsEventDto10 == null ? 0 : analyticsEventDto10.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto11 = this.badPhotoSheetReasonBadFormatExposure;
        int iHashCode11 = (iHashCode10 + (analyticsEventDto11 == null ? 0 : analyticsEventDto11.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto12 = this.badPhotoSheetReasonManyPhotosAndBadFormatExposure;
        int iHashCode12 = (iHashCode11 + (analyticsEventDto12 == null ? 0 : analyticsEventDto12.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto13 = this.toastPublishFailedExposure;
        int iHashCode13 = (iHashCode12 + (analyticsEventDto13 == null ? 0 : analyticsEventDto13.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto14 = this.textLimitExceededErrorExposure;
        int iHashCode14 = (iHashCode13 + (analyticsEventDto14 == null ? 0 : analyticsEventDto14.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto15 = this.toastPartiallyFailedImageUploadExposure;
        int iHashCode15 = (iHashCode14 + (analyticsEventDto15 == null ? 0 : analyticsEventDto15.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto16 = this.waitForImageUploadToastExposure;
        int iHashCode16 = (iHashCode15 + (analyticsEventDto16 == null ? 0 : analyticsEventDto16.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto17 = this.closeReviewSheetExposure;
        int iHashCode17 = (iHashCode16 + (analyticsEventDto17 == null ? 0 : analyticsEventDto17.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto18 = this.closeReviewSheetExposureContinueButtonClick;
        int iHashCode18 = (iHashCode17 + (analyticsEventDto18 == null ? 0 : analyticsEventDto18.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto19 = this.closeReviewSheetExposureCloseButtonClick;
        int iHashCode19 = (iHashCode18 + (analyticsEventDto19 == null ? 0 : analyticsEventDto19.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto20 = this.publishButtonClick;
        int iHashCode20 = (iHashCode19 + (analyticsEventDto20 == null ? 0 : analyticsEventDto20.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto21 = this.publishExposure;
        int iHashCode21 = (iHashCode20 + (analyticsEventDto21 == null ? 0 : analyticsEventDto21.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto22 = this.anonymousCheckboxClick;
        int iHashCode22 = (iHashCode21 + (analyticsEventDto22 == null ? 0 : analyticsEventDto22.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto23 = this.uploadedImagesExposure;
        int iHashCode23 = (iHashCode22 + (analyticsEventDto23 == null ? 0 : analyticsEventDto23.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto24 = this.addedImagesExposure;
        int iHashCode24 = (iHashCode23 + (analyticsEventDto24 == null ? 0 : analyticsEventDto24.hashCode())) * 31;
        AnalyticsEventDto analyticsEventDto25 = this.deleteImagesClick;
        return iHashCode24 + (analyticsEventDto25 != null ? analyticsEventDto25.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ConfigTrackInfo(snippetExposure=" + this.snippetExposure + ", starClick=" + this.starClick + ", textInputClick=" + this.textInputClick + ", addPhotoButtonClick=" + this.addPhotoButtonClick + ", makePhotoButtonClick=" + this.makePhotoButtonClick + ", openGalleryButtonClick=" + this.openGalleryButtonClick + ", someImagesNotUploadedSheetExposure=" + this.someImagesNotUploadedSheetExposure + ", someImagesNotUploadedSheetPublishButtonClick=" + this.someImagesNotUploadedSheetPublishButtonClick + ", someImagesNotUploadedSheetReturnButtonClick=" + this.someImagesNotUploadedSheetReturnButtonClick + ", toastPhotosLimitExposure=" + this.toastPhotosLimitExposure + ", badPhotoSheetReasonBadFormatExposure=" + this.badPhotoSheetReasonBadFormatExposure + ", badPhotoSheetReasonManyPhotosAndBadFormatExposure=" + this.badPhotoSheetReasonManyPhotosAndBadFormatExposure + ", toastPublishFailedExposure=" + this.toastPublishFailedExposure + ", textLimitExceededErrorExposure=" + this.textLimitExceededErrorExposure + ", toastPartiallyFailedImageUploadExposure=" + this.toastPartiallyFailedImageUploadExposure + ", waitForImageUploadToastExposure=" + this.waitForImageUploadToastExposure + ", closeReviewSheetExposure=" + this.closeReviewSheetExposure + ", closeReviewSheetExposureContinueButtonClick=" + this.closeReviewSheetExposureContinueButtonClick + ", closeReviewSheetExposureCloseButtonClick=" + this.closeReviewSheetExposureCloseButtonClick + ", publishButtonClick=" + this.publishButtonClick + ", publishExposure=" + this.publishExposure + ", anonymousCheckboxClick=" + this.anonymousCheckboxClick + ", uploadedImagesExposure=" + this.uploadedImagesExposure + ", addedImagesExposure=" + this.addedImagesExposure + ", deleteImagesClick=" + this.deleteImagesClick + ")";
    }
}
