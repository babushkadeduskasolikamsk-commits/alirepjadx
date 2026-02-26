package com.aliexpress.aer.reviews.product.data.pojo;

import androidx.annotation.Keep;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\bm\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B¡\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\u0003¢\u0006\u0004\b&\u0010'J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003Jé\u0002\u0010o\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u0003HÆ\u0001J\u0013\u0010p\u001a\u00020q2\b\u0010r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010s\u001a\u00020tHÖ\u0001J\t\u0010u\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010)R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010)R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010)R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010)R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010)R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010)R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010)R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010)R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010)R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010)R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010)R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010)R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010)R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010)R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010)R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010)R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010)R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010)R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010)R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010)R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010)R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010)R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010)R\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010)R\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010)R\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010)R\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010)R\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010)R\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010)¨\u0006v"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/pojo/Translations;", "", "screenTitle", "", "textInputTitle", "textInputPlaceholder", "publishAsAnonTitle", "buttonTitleAddPhoto", "buttonTitlePublish", "okButton", "someImagesNotUploadedSheetTitle", "someImagesNotUploadedSheetSubtitle", "someImagesNotUploadedSheetButtonTitlePublish", "someImagesNotUploadedSheetButtonTitleReturn", "closeReviewSheetTitle", "closeReviewSheetSubtitle", "closeReviewSheetButtonTitleContinue", "closeReviewSheetButtonTitleClose", "badPhotoSheetTitle", "badPhotoSheetSubtitle", "badPhotoSheetReasonManyPhotos", "badPhotoSheetReasonSmallPhotoInPixels", "badPhotoSheetReasonBadPhotoAspectRatio", "successToast", "toastPhotosLimit", "toastPublishFailed", "toastPartiallyFailedImageUpload", "oneStarDescription", "twoStarsDescription", "threeStarsDescription", "fourStarsDescription", "fiveStarsDescription", "textLimitExceededError", "addPhotoSuggestionText", "takePhotoButton", "photoFromGalleryButton", "fullScreenPhotosTitle", "buttonTitleContinue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenTitle", "()Ljava/lang/String;", "getTextInputTitle", "getTextInputPlaceholder", "getPublishAsAnonTitle", "getButtonTitleAddPhoto", "getButtonTitlePublish", "getOkButton", "getSomeImagesNotUploadedSheetTitle", "getSomeImagesNotUploadedSheetSubtitle", "getSomeImagesNotUploadedSheetButtonTitlePublish", "getSomeImagesNotUploadedSheetButtonTitleReturn", "getCloseReviewSheetTitle", "getCloseReviewSheetSubtitle", "getCloseReviewSheetButtonTitleContinue", "getCloseReviewSheetButtonTitleClose", "getBadPhotoSheetTitle", "getBadPhotoSheetSubtitle", "getBadPhotoSheetReasonManyPhotos", "getBadPhotoSheetReasonSmallPhotoInPixels", "getBadPhotoSheetReasonBadPhotoAspectRatio", "getSuccessToast", "getToastPhotosLimit", "getToastPublishFailed", "getToastPartiallyFailedImageUpload", "getOneStarDescription", "getTwoStarsDescription", "getThreeStarsDescription", "getFourStarsDescription", "getFiveStarsDescription", "getTextLimitExceededError", "getAddPhotoSuggestionText", "getTakePhotoButton", "getPhotoFromGalleryButton", "getFullScreenPhotosTitle", "getButtonTitleContinue", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "copy", "equals", "", "other", "hashCode", "", "toString", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Translations {

    @NotNull
    private final String addPhotoSuggestionText;

    @NotNull
    private final String badPhotoSheetReasonBadPhotoAspectRatio;

    @NotNull
    private final String badPhotoSheetReasonManyPhotos;

    @NotNull
    private final String badPhotoSheetReasonSmallPhotoInPixels;

    @NotNull
    private final String badPhotoSheetSubtitle;

    @NotNull
    private final String badPhotoSheetTitle;

    @NotNull
    private final String buttonTitleAddPhoto;

    @NotNull
    private final String buttonTitleContinue;

    @NotNull
    private final String buttonTitlePublish;

    @NotNull
    private final String closeReviewSheetButtonTitleClose;

    @NotNull
    private final String closeReviewSheetButtonTitleContinue;

    @NotNull
    private final String closeReviewSheetSubtitle;

    @NotNull
    private final String closeReviewSheetTitle;

    @NotNull
    private final String fiveStarsDescription;

    @NotNull
    private final String fourStarsDescription;

    @NotNull
    private final String fullScreenPhotosTitle;

    @NotNull
    private final String okButton;

    @NotNull
    private final String oneStarDescription;

    @NotNull
    private final String photoFromGalleryButton;

    @Nullable
    private final String publishAsAnonTitle;

    @NotNull
    private final String screenTitle;

    @NotNull
    private final String someImagesNotUploadedSheetButtonTitlePublish;

    @NotNull
    private final String someImagesNotUploadedSheetButtonTitleReturn;

    @NotNull
    private final String someImagesNotUploadedSheetSubtitle;

    @NotNull
    private final String someImagesNotUploadedSheetTitle;

    @NotNull
    private final String successToast;

    @NotNull
    private final String takePhotoButton;

    @NotNull
    private final String textInputPlaceholder;

    @NotNull
    private final String textInputTitle;

    @NotNull
    private final String textLimitExceededError;

    @NotNull
    private final String threeStarsDescription;

    @NotNull
    private final String toastPartiallyFailedImageUpload;

    @NotNull
    private final String toastPhotosLimit;

    @NotNull
    private final String toastPublishFailed;

    @NotNull
    private final String twoStarsDescription;

    public Translations(@NotNull String screenTitle, @NotNull String textInputTitle, @NotNull String textInputPlaceholder, @Nullable String str, @NotNull String buttonTitleAddPhoto, @NotNull String buttonTitlePublish, @NotNull String okButton, @NotNull String someImagesNotUploadedSheetTitle, @NotNull String someImagesNotUploadedSheetSubtitle, @NotNull String someImagesNotUploadedSheetButtonTitlePublish, @NotNull String someImagesNotUploadedSheetButtonTitleReturn, @NotNull String closeReviewSheetTitle, @NotNull String closeReviewSheetSubtitle, @NotNull String closeReviewSheetButtonTitleContinue, @NotNull String closeReviewSheetButtonTitleClose, @NotNull String badPhotoSheetTitle, @NotNull String badPhotoSheetSubtitle, @NotNull String badPhotoSheetReasonManyPhotos, @NotNull String badPhotoSheetReasonSmallPhotoInPixels, @NotNull String badPhotoSheetReasonBadPhotoAspectRatio, @NotNull String successToast, @NotNull String toastPhotosLimit, @NotNull String toastPublishFailed, @NotNull String toastPartiallyFailedImageUpload, @NotNull String oneStarDescription, @NotNull String twoStarsDescription, @NotNull String threeStarsDescription, @NotNull String fourStarsDescription, @NotNull String fiveStarsDescription, @NotNull String textLimitExceededError, @NotNull String addPhotoSuggestionText, @NotNull String takePhotoButton, @NotNull String photoFromGalleryButton, @NotNull String fullScreenPhotosTitle, @NotNull String buttonTitleContinue) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(textInputTitle, "textInputTitle");
        Intrinsics.checkNotNullParameter(textInputPlaceholder, "textInputPlaceholder");
        Intrinsics.checkNotNullParameter(buttonTitleAddPhoto, "buttonTitleAddPhoto");
        Intrinsics.checkNotNullParameter(buttonTitlePublish, "buttonTitlePublish");
        Intrinsics.checkNotNullParameter(okButton, "okButton");
        Intrinsics.checkNotNullParameter(someImagesNotUploadedSheetTitle, "someImagesNotUploadedSheetTitle");
        Intrinsics.checkNotNullParameter(someImagesNotUploadedSheetSubtitle, "someImagesNotUploadedSheetSubtitle");
        Intrinsics.checkNotNullParameter(someImagesNotUploadedSheetButtonTitlePublish, "someImagesNotUploadedSheetButtonTitlePublish");
        Intrinsics.checkNotNullParameter(someImagesNotUploadedSheetButtonTitleReturn, "someImagesNotUploadedSheetButtonTitleReturn");
        Intrinsics.checkNotNullParameter(closeReviewSheetTitle, "closeReviewSheetTitle");
        Intrinsics.checkNotNullParameter(closeReviewSheetSubtitle, "closeReviewSheetSubtitle");
        Intrinsics.checkNotNullParameter(closeReviewSheetButtonTitleContinue, "closeReviewSheetButtonTitleContinue");
        Intrinsics.checkNotNullParameter(closeReviewSheetButtonTitleClose, "closeReviewSheetButtonTitleClose");
        Intrinsics.checkNotNullParameter(badPhotoSheetTitle, "badPhotoSheetTitle");
        Intrinsics.checkNotNullParameter(badPhotoSheetSubtitle, "badPhotoSheetSubtitle");
        Intrinsics.checkNotNullParameter(badPhotoSheetReasonManyPhotos, "badPhotoSheetReasonManyPhotos");
        Intrinsics.checkNotNullParameter(badPhotoSheetReasonSmallPhotoInPixels, "badPhotoSheetReasonSmallPhotoInPixels");
        Intrinsics.checkNotNullParameter(badPhotoSheetReasonBadPhotoAspectRatio, "badPhotoSheetReasonBadPhotoAspectRatio");
        Intrinsics.checkNotNullParameter(successToast, "successToast");
        Intrinsics.checkNotNullParameter(toastPhotosLimit, "toastPhotosLimit");
        Intrinsics.checkNotNullParameter(toastPublishFailed, "toastPublishFailed");
        Intrinsics.checkNotNullParameter(toastPartiallyFailedImageUpload, "toastPartiallyFailedImageUpload");
        Intrinsics.checkNotNullParameter(oneStarDescription, "oneStarDescription");
        Intrinsics.checkNotNullParameter(twoStarsDescription, "twoStarsDescription");
        Intrinsics.checkNotNullParameter(threeStarsDescription, "threeStarsDescription");
        Intrinsics.checkNotNullParameter(fourStarsDescription, "fourStarsDescription");
        Intrinsics.checkNotNullParameter(fiveStarsDescription, "fiveStarsDescription");
        Intrinsics.checkNotNullParameter(textLimitExceededError, "textLimitExceededError");
        Intrinsics.checkNotNullParameter(addPhotoSuggestionText, "addPhotoSuggestionText");
        Intrinsics.checkNotNullParameter(takePhotoButton, "takePhotoButton");
        Intrinsics.checkNotNullParameter(photoFromGalleryButton, "photoFromGalleryButton");
        Intrinsics.checkNotNullParameter(fullScreenPhotosTitle, "fullScreenPhotosTitle");
        Intrinsics.checkNotNullParameter(buttonTitleContinue, "buttonTitleContinue");
        this.screenTitle = screenTitle;
        this.textInputTitle = textInputTitle;
        this.textInputPlaceholder = textInputPlaceholder;
        this.publishAsAnonTitle = str;
        this.buttonTitleAddPhoto = buttonTitleAddPhoto;
        this.buttonTitlePublish = buttonTitlePublish;
        this.okButton = okButton;
        this.someImagesNotUploadedSheetTitle = someImagesNotUploadedSheetTitle;
        this.someImagesNotUploadedSheetSubtitle = someImagesNotUploadedSheetSubtitle;
        this.someImagesNotUploadedSheetButtonTitlePublish = someImagesNotUploadedSheetButtonTitlePublish;
        this.someImagesNotUploadedSheetButtonTitleReturn = someImagesNotUploadedSheetButtonTitleReturn;
        this.closeReviewSheetTitle = closeReviewSheetTitle;
        this.closeReviewSheetSubtitle = closeReviewSheetSubtitle;
        this.closeReviewSheetButtonTitleContinue = closeReviewSheetButtonTitleContinue;
        this.closeReviewSheetButtonTitleClose = closeReviewSheetButtonTitleClose;
        this.badPhotoSheetTitle = badPhotoSheetTitle;
        this.badPhotoSheetSubtitle = badPhotoSheetSubtitle;
        this.badPhotoSheetReasonManyPhotos = badPhotoSheetReasonManyPhotos;
        this.badPhotoSheetReasonSmallPhotoInPixels = badPhotoSheetReasonSmallPhotoInPixels;
        this.badPhotoSheetReasonBadPhotoAspectRatio = badPhotoSheetReasonBadPhotoAspectRatio;
        this.successToast = successToast;
        this.toastPhotosLimit = toastPhotosLimit;
        this.toastPublishFailed = toastPublishFailed;
        this.toastPartiallyFailedImageUpload = toastPartiallyFailedImageUpload;
        this.oneStarDescription = oneStarDescription;
        this.twoStarsDescription = twoStarsDescription;
        this.threeStarsDescription = threeStarsDescription;
        this.fourStarsDescription = fourStarsDescription;
        this.fiveStarsDescription = fiveStarsDescription;
        this.textLimitExceededError = textLimitExceededError;
        this.addPhotoSuggestionText = addPhotoSuggestionText;
        this.takePhotoButton = takePhotoButton;
        this.photoFromGalleryButton = photoFromGalleryButton;
        this.fullScreenPhotosTitle = fullScreenPhotosTitle;
        this.buttonTitleContinue = buttonTitleContinue;
    }

    public static /* synthetic */ Translations copy$default(Translations translations, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, int i11, int i12, Object obj) {
        String str36;
        String str37;
        String str38;
        String str39;
        String str40;
        String str41;
        String str42;
        String str43;
        String str44;
        String str45;
        String str46;
        String str47;
        String str48;
        String str49;
        String str50;
        String str51;
        String str52;
        String str53;
        String str54;
        String str55;
        String str56;
        String str57;
        String str58;
        String str59;
        String str60;
        String str61;
        String str62;
        String str63;
        String str64;
        String str65;
        String str66;
        String str67;
        String str68;
        String str69;
        String str70 = (i11 & 1) != 0 ? translations.screenTitle : str;
        String str71 = (i11 & 2) != 0 ? translations.textInputTitle : str2;
        String str72 = (i11 & 4) != 0 ? translations.textInputPlaceholder : str3;
        String str73 = (i11 & 8) != 0 ? translations.publishAsAnonTitle : str4;
        String str74 = (i11 & 16) != 0 ? translations.buttonTitleAddPhoto : str5;
        String str75 = (i11 & 32) != 0 ? translations.buttonTitlePublish : str6;
        String str76 = (i11 & 64) != 0 ? translations.okButton : str7;
        String str77 = (i11 & 128) != 0 ? translations.someImagesNotUploadedSheetTitle : str8;
        String str78 = (i11 & 256) != 0 ? translations.someImagesNotUploadedSheetSubtitle : str9;
        String str79 = (i11 & 512) != 0 ? translations.someImagesNotUploadedSheetButtonTitlePublish : str10;
        String str80 = (i11 & 1024) != 0 ? translations.someImagesNotUploadedSheetButtonTitleReturn : str11;
        String str81 = (i11 & 2048) != 0 ? translations.closeReviewSheetTitle : str12;
        String str82 = (i11 & 4096) != 0 ? translations.closeReviewSheetSubtitle : str13;
        String str83 = (i11 & 8192) != 0 ? translations.closeReviewSheetButtonTitleContinue : str14;
        String str84 = str70;
        String str85 = (i11 & 16384) != 0 ? translations.closeReviewSheetButtonTitleClose : str15;
        String str86 = (i11 & 32768) != 0 ? translations.badPhotoSheetTitle : str16;
        String str87 = (i11 & 65536) != 0 ? translations.badPhotoSheetSubtitle : str17;
        String str88 = (i11 & 131072) != 0 ? translations.badPhotoSheetReasonManyPhotos : str18;
        String str89 = (i11 & 262144) != 0 ? translations.badPhotoSheetReasonSmallPhotoInPixels : str19;
        String str90 = (i11 & 524288) != 0 ? translations.badPhotoSheetReasonBadPhotoAspectRatio : str20;
        String str91 = (i11 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? translations.successToast : str21;
        String str92 = (i11 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? translations.toastPhotosLimit : str22;
        String str93 = (i11 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? translations.toastPublishFailed : str23;
        String str94 = (i11 & 8388608) != 0 ? translations.toastPartiallyFailedImageUpload : str24;
        String str95 = (i11 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0 ? translations.oneStarDescription : str25;
        String str96 = (i11 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? translations.twoStarsDescription : str26;
        String str97 = (i11 & 67108864) != 0 ? translations.threeStarsDescription : str27;
        String str98 = (i11 & 134217728) != 0 ? translations.fourStarsDescription : str28;
        String str99 = (i11 & 268435456) != 0 ? translations.fiveStarsDescription : str29;
        String str100 = (i11 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 ? translations.textLimitExceededError : str30;
        String str101 = (i11 & UCCore.VERIFY_POLICY_QUICK) != 0 ? translations.addPhotoSuggestionText : str31;
        String str102 = (i11 & Integer.MIN_VALUE) != 0 ? translations.takePhotoButton : str32;
        String str103 = (i12 & 1) != 0 ? translations.photoFromGalleryButton : str33;
        String str104 = (i12 & 2) != 0 ? translations.fullScreenPhotosTitle : str34;
        if ((i12 & 4) != 0) {
            str37 = str104;
            str36 = translations.buttonTitleContinue;
            str39 = str90;
            str40 = str91;
            str41 = str92;
            str42 = str93;
            str43 = str94;
            str44 = str95;
            str45 = str96;
            str46 = str97;
            str47 = str98;
            str48 = str99;
            str49 = str100;
            str50 = str101;
            str51 = str102;
            str52 = str103;
            str53 = str85;
            str55 = str74;
            str56 = str75;
            str57 = str76;
            str58 = str77;
            str59 = str78;
            str60 = str79;
            str61 = str80;
            str62 = str81;
            str63 = str82;
            str64 = str83;
            str65 = str86;
            str66 = str87;
            str67 = str88;
            str38 = str89;
            str68 = str71;
            str69 = str72;
            str54 = str73;
        } else {
            str36 = str35;
            str37 = str104;
            str38 = str89;
            str39 = str90;
            str40 = str91;
            str41 = str92;
            str42 = str93;
            str43 = str94;
            str44 = str95;
            str45 = str96;
            str46 = str97;
            str47 = str98;
            str48 = str99;
            str49 = str100;
            str50 = str101;
            str51 = str102;
            str52 = str103;
            str53 = str85;
            str54 = str73;
            str55 = str74;
            str56 = str75;
            str57 = str76;
            str58 = str77;
            str59 = str78;
            str60 = str79;
            str61 = str80;
            str62 = str81;
            str63 = str82;
            str64 = str83;
            str65 = str86;
            str66 = str87;
            str67 = str88;
            str68 = str71;
            str69 = str72;
        }
        return translations.copy(str84, str68, str69, str54, str55, str56, str57, str58, str59, str60, str61, str62, str63, str64, str53, str65, str66, str67, str38, str39, str40, str41, str42, str43, str44, str45, str46, str47, str48, str49, str50, str51, str52, str37, str36);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getSomeImagesNotUploadedSheetButtonTitlePublish() {
        return this.someImagesNotUploadedSheetButtonTitlePublish;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final String getSomeImagesNotUploadedSheetButtonTitleReturn() {
        return this.someImagesNotUploadedSheetButtonTitleReturn;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final String getCloseReviewSheetTitle() {
        return this.closeReviewSheetTitle;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getCloseReviewSheetSubtitle() {
        return this.closeReviewSheetSubtitle;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final String getCloseReviewSheetButtonTitleContinue() {
        return this.closeReviewSheetButtonTitleContinue;
    }

    @NotNull
    /* renamed from: component15, reason: from getter */
    public final String getCloseReviewSheetButtonTitleClose() {
        return this.closeReviewSheetButtonTitleClose;
    }

    @NotNull
    /* renamed from: component16, reason: from getter */
    public final String getBadPhotoSheetTitle() {
        return this.badPhotoSheetTitle;
    }

    @NotNull
    /* renamed from: component17, reason: from getter */
    public final String getBadPhotoSheetSubtitle() {
        return this.badPhotoSheetSubtitle;
    }

    @NotNull
    /* renamed from: component18, reason: from getter */
    public final String getBadPhotoSheetReasonManyPhotos() {
        return this.badPhotoSheetReasonManyPhotos;
    }

    @NotNull
    /* renamed from: component19, reason: from getter */
    public final String getBadPhotoSheetReasonSmallPhotoInPixels() {
        return this.badPhotoSheetReasonSmallPhotoInPixels;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTextInputTitle() {
        return this.textInputTitle;
    }

    @NotNull
    /* renamed from: component20, reason: from getter */
    public final String getBadPhotoSheetReasonBadPhotoAspectRatio() {
        return this.badPhotoSheetReasonBadPhotoAspectRatio;
    }

    @NotNull
    /* renamed from: component21, reason: from getter */
    public final String getSuccessToast() {
        return this.successToast;
    }

    @NotNull
    /* renamed from: component22, reason: from getter */
    public final String getToastPhotosLimit() {
        return this.toastPhotosLimit;
    }

    @NotNull
    /* renamed from: component23, reason: from getter */
    public final String getToastPublishFailed() {
        return this.toastPublishFailed;
    }

    @NotNull
    /* renamed from: component24, reason: from getter */
    public final String getToastPartiallyFailedImageUpload() {
        return this.toastPartiallyFailedImageUpload;
    }

    @NotNull
    /* renamed from: component25, reason: from getter */
    public final String getOneStarDescription() {
        return this.oneStarDescription;
    }

    @NotNull
    /* renamed from: component26, reason: from getter */
    public final String getTwoStarsDescription() {
        return this.twoStarsDescription;
    }

    @NotNull
    /* renamed from: component27, reason: from getter */
    public final String getThreeStarsDescription() {
        return this.threeStarsDescription;
    }

    @NotNull
    /* renamed from: component28, reason: from getter */
    public final String getFourStarsDescription() {
        return this.fourStarsDescription;
    }

    @NotNull
    /* renamed from: component29, reason: from getter */
    public final String getFiveStarsDescription() {
        return this.fiveStarsDescription;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTextInputPlaceholder() {
        return this.textInputPlaceholder;
    }

    @NotNull
    /* renamed from: component30, reason: from getter */
    public final String getTextLimitExceededError() {
        return this.textLimitExceededError;
    }

    @NotNull
    /* renamed from: component31, reason: from getter */
    public final String getAddPhotoSuggestionText() {
        return this.addPhotoSuggestionText;
    }

    @NotNull
    /* renamed from: component32, reason: from getter */
    public final String getTakePhotoButton() {
        return this.takePhotoButton;
    }

    @NotNull
    /* renamed from: component33, reason: from getter */
    public final String getPhotoFromGalleryButton() {
        return this.photoFromGalleryButton;
    }

    @NotNull
    /* renamed from: component34, reason: from getter */
    public final String getFullScreenPhotosTitle() {
        return this.fullScreenPhotosTitle;
    }

    @NotNull
    /* renamed from: component35, reason: from getter */
    public final String getButtonTitleContinue() {
        return this.buttonTitleContinue;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getPublishAsAnonTitle() {
        return this.publishAsAnonTitle;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getButtonTitleAddPhoto() {
        return this.buttonTitleAddPhoto;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getButtonTitlePublish() {
        return this.buttonTitlePublish;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getOkButton() {
        return this.okButton;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getSomeImagesNotUploadedSheetTitle() {
        return this.someImagesNotUploadedSheetTitle;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getSomeImagesNotUploadedSheetSubtitle() {
        return this.someImagesNotUploadedSheetSubtitle;
    }

    @NotNull
    public final Translations copy(@NotNull String screenTitle, @NotNull String textInputTitle, @NotNull String textInputPlaceholder, @Nullable String publishAsAnonTitle, @NotNull String buttonTitleAddPhoto, @NotNull String buttonTitlePublish, @NotNull String okButton, @NotNull String someImagesNotUploadedSheetTitle, @NotNull String someImagesNotUploadedSheetSubtitle, @NotNull String someImagesNotUploadedSheetButtonTitlePublish, @NotNull String someImagesNotUploadedSheetButtonTitleReturn, @NotNull String closeReviewSheetTitle, @NotNull String closeReviewSheetSubtitle, @NotNull String closeReviewSheetButtonTitleContinue, @NotNull String closeReviewSheetButtonTitleClose, @NotNull String badPhotoSheetTitle, @NotNull String badPhotoSheetSubtitle, @NotNull String badPhotoSheetReasonManyPhotos, @NotNull String badPhotoSheetReasonSmallPhotoInPixels, @NotNull String badPhotoSheetReasonBadPhotoAspectRatio, @NotNull String successToast, @NotNull String toastPhotosLimit, @NotNull String toastPublishFailed, @NotNull String toastPartiallyFailedImageUpload, @NotNull String oneStarDescription, @NotNull String twoStarsDescription, @NotNull String threeStarsDescription, @NotNull String fourStarsDescription, @NotNull String fiveStarsDescription, @NotNull String textLimitExceededError, @NotNull String addPhotoSuggestionText, @NotNull String takePhotoButton, @NotNull String photoFromGalleryButton, @NotNull String fullScreenPhotosTitle, @NotNull String buttonTitleContinue) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(textInputTitle, "textInputTitle");
        Intrinsics.checkNotNullParameter(textInputPlaceholder, "textInputPlaceholder");
        Intrinsics.checkNotNullParameter(buttonTitleAddPhoto, "buttonTitleAddPhoto");
        Intrinsics.checkNotNullParameter(buttonTitlePublish, "buttonTitlePublish");
        Intrinsics.checkNotNullParameter(okButton, "okButton");
        Intrinsics.checkNotNullParameter(someImagesNotUploadedSheetTitle, "someImagesNotUploadedSheetTitle");
        Intrinsics.checkNotNullParameter(someImagesNotUploadedSheetSubtitle, "someImagesNotUploadedSheetSubtitle");
        Intrinsics.checkNotNullParameter(someImagesNotUploadedSheetButtonTitlePublish, "someImagesNotUploadedSheetButtonTitlePublish");
        Intrinsics.checkNotNullParameter(someImagesNotUploadedSheetButtonTitleReturn, "someImagesNotUploadedSheetButtonTitleReturn");
        Intrinsics.checkNotNullParameter(closeReviewSheetTitle, "closeReviewSheetTitle");
        Intrinsics.checkNotNullParameter(closeReviewSheetSubtitle, "closeReviewSheetSubtitle");
        Intrinsics.checkNotNullParameter(closeReviewSheetButtonTitleContinue, "closeReviewSheetButtonTitleContinue");
        Intrinsics.checkNotNullParameter(closeReviewSheetButtonTitleClose, "closeReviewSheetButtonTitleClose");
        Intrinsics.checkNotNullParameter(badPhotoSheetTitle, "badPhotoSheetTitle");
        Intrinsics.checkNotNullParameter(badPhotoSheetSubtitle, "badPhotoSheetSubtitle");
        Intrinsics.checkNotNullParameter(badPhotoSheetReasonManyPhotos, "badPhotoSheetReasonManyPhotos");
        Intrinsics.checkNotNullParameter(badPhotoSheetReasonSmallPhotoInPixels, "badPhotoSheetReasonSmallPhotoInPixels");
        Intrinsics.checkNotNullParameter(badPhotoSheetReasonBadPhotoAspectRatio, "badPhotoSheetReasonBadPhotoAspectRatio");
        Intrinsics.checkNotNullParameter(successToast, "successToast");
        Intrinsics.checkNotNullParameter(toastPhotosLimit, "toastPhotosLimit");
        Intrinsics.checkNotNullParameter(toastPublishFailed, "toastPublishFailed");
        Intrinsics.checkNotNullParameter(toastPartiallyFailedImageUpload, "toastPartiallyFailedImageUpload");
        Intrinsics.checkNotNullParameter(oneStarDescription, "oneStarDescription");
        Intrinsics.checkNotNullParameter(twoStarsDescription, "twoStarsDescription");
        Intrinsics.checkNotNullParameter(threeStarsDescription, "threeStarsDescription");
        Intrinsics.checkNotNullParameter(fourStarsDescription, "fourStarsDescription");
        Intrinsics.checkNotNullParameter(fiveStarsDescription, "fiveStarsDescription");
        Intrinsics.checkNotNullParameter(textLimitExceededError, "textLimitExceededError");
        Intrinsics.checkNotNullParameter(addPhotoSuggestionText, "addPhotoSuggestionText");
        Intrinsics.checkNotNullParameter(takePhotoButton, "takePhotoButton");
        Intrinsics.checkNotNullParameter(photoFromGalleryButton, "photoFromGalleryButton");
        Intrinsics.checkNotNullParameter(fullScreenPhotosTitle, "fullScreenPhotosTitle");
        Intrinsics.checkNotNullParameter(buttonTitleContinue, "buttonTitleContinue");
        return new Translations(screenTitle, textInputTitle, textInputPlaceholder, publishAsAnonTitle, buttonTitleAddPhoto, buttonTitlePublish, okButton, someImagesNotUploadedSheetTitle, someImagesNotUploadedSheetSubtitle, someImagesNotUploadedSheetButtonTitlePublish, someImagesNotUploadedSheetButtonTitleReturn, closeReviewSheetTitle, closeReviewSheetSubtitle, closeReviewSheetButtonTitleContinue, closeReviewSheetButtonTitleClose, badPhotoSheetTitle, badPhotoSheetSubtitle, badPhotoSheetReasonManyPhotos, badPhotoSheetReasonSmallPhotoInPixels, badPhotoSheetReasonBadPhotoAspectRatio, successToast, toastPhotosLimit, toastPublishFailed, toastPartiallyFailedImageUpload, oneStarDescription, twoStarsDescription, threeStarsDescription, fourStarsDescription, fiveStarsDescription, textLimitExceededError, addPhotoSuggestionText, takePhotoButton, photoFromGalleryButton, fullScreenPhotosTitle, buttonTitleContinue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Translations)) {
            return false;
        }
        Translations translations = (Translations) other;
        return Intrinsics.areEqual(this.screenTitle, translations.screenTitle) && Intrinsics.areEqual(this.textInputTitle, translations.textInputTitle) && Intrinsics.areEqual(this.textInputPlaceholder, translations.textInputPlaceholder) && Intrinsics.areEqual(this.publishAsAnonTitle, translations.publishAsAnonTitle) && Intrinsics.areEqual(this.buttonTitleAddPhoto, translations.buttonTitleAddPhoto) && Intrinsics.areEqual(this.buttonTitlePublish, translations.buttonTitlePublish) && Intrinsics.areEqual(this.okButton, translations.okButton) && Intrinsics.areEqual(this.someImagesNotUploadedSheetTitle, translations.someImagesNotUploadedSheetTitle) && Intrinsics.areEqual(this.someImagesNotUploadedSheetSubtitle, translations.someImagesNotUploadedSheetSubtitle) && Intrinsics.areEqual(this.someImagesNotUploadedSheetButtonTitlePublish, translations.someImagesNotUploadedSheetButtonTitlePublish) && Intrinsics.areEqual(this.someImagesNotUploadedSheetButtonTitleReturn, translations.someImagesNotUploadedSheetButtonTitleReturn) && Intrinsics.areEqual(this.closeReviewSheetTitle, translations.closeReviewSheetTitle) && Intrinsics.areEqual(this.closeReviewSheetSubtitle, translations.closeReviewSheetSubtitle) && Intrinsics.areEqual(this.closeReviewSheetButtonTitleContinue, translations.closeReviewSheetButtonTitleContinue) && Intrinsics.areEqual(this.closeReviewSheetButtonTitleClose, translations.closeReviewSheetButtonTitleClose) && Intrinsics.areEqual(this.badPhotoSheetTitle, translations.badPhotoSheetTitle) && Intrinsics.areEqual(this.badPhotoSheetSubtitle, translations.badPhotoSheetSubtitle) && Intrinsics.areEqual(this.badPhotoSheetReasonManyPhotos, translations.badPhotoSheetReasonManyPhotos) && Intrinsics.areEqual(this.badPhotoSheetReasonSmallPhotoInPixels, translations.badPhotoSheetReasonSmallPhotoInPixels) && Intrinsics.areEqual(this.badPhotoSheetReasonBadPhotoAspectRatio, translations.badPhotoSheetReasonBadPhotoAspectRatio) && Intrinsics.areEqual(this.successToast, translations.successToast) && Intrinsics.areEqual(this.toastPhotosLimit, translations.toastPhotosLimit) && Intrinsics.areEqual(this.toastPublishFailed, translations.toastPublishFailed) && Intrinsics.areEqual(this.toastPartiallyFailedImageUpload, translations.toastPartiallyFailedImageUpload) && Intrinsics.areEqual(this.oneStarDescription, translations.oneStarDescription) && Intrinsics.areEqual(this.twoStarsDescription, translations.twoStarsDescription) && Intrinsics.areEqual(this.threeStarsDescription, translations.threeStarsDescription) && Intrinsics.areEqual(this.fourStarsDescription, translations.fourStarsDescription) && Intrinsics.areEqual(this.fiveStarsDescription, translations.fiveStarsDescription) && Intrinsics.areEqual(this.textLimitExceededError, translations.textLimitExceededError) && Intrinsics.areEqual(this.addPhotoSuggestionText, translations.addPhotoSuggestionText) && Intrinsics.areEqual(this.takePhotoButton, translations.takePhotoButton) && Intrinsics.areEqual(this.photoFromGalleryButton, translations.photoFromGalleryButton) && Intrinsics.areEqual(this.fullScreenPhotosTitle, translations.fullScreenPhotosTitle) && Intrinsics.areEqual(this.buttonTitleContinue, translations.buttonTitleContinue);
    }

    @NotNull
    public final String getAddPhotoSuggestionText() {
        return this.addPhotoSuggestionText;
    }

    @NotNull
    public final String getBadPhotoSheetReasonBadPhotoAspectRatio() {
        return this.badPhotoSheetReasonBadPhotoAspectRatio;
    }

    @NotNull
    public final String getBadPhotoSheetReasonManyPhotos() {
        return this.badPhotoSheetReasonManyPhotos;
    }

    @NotNull
    public final String getBadPhotoSheetReasonSmallPhotoInPixels() {
        return this.badPhotoSheetReasonSmallPhotoInPixels;
    }

    @NotNull
    public final String getBadPhotoSheetSubtitle() {
        return this.badPhotoSheetSubtitle;
    }

    @NotNull
    public final String getBadPhotoSheetTitle() {
        return this.badPhotoSheetTitle;
    }

    @NotNull
    public final String getButtonTitleAddPhoto() {
        return this.buttonTitleAddPhoto;
    }

    @NotNull
    public final String getButtonTitleContinue() {
        return this.buttonTitleContinue;
    }

    @NotNull
    public final String getButtonTitlePublish() {
        return this.buttonTitlePublish;
    }

    @NotNull
    public final String getCloseReviewSheetButtonTitleClose() {
        return this.closeReviewSheetButtonTitleClose;
    }

    @NotNull
    public final String getCloseReviewSheetButtonTitleContinue() {
        return this.closeReviewSheetButtonTitleContinue;
    }

    @NotNull
    public final String getCloseReviewSheetSubtitle() {
        return this.closeReviewSheetSubtitle;
    }

    @NotNull
    public final String getCloseReviewSheetTitle() {
        return this.closeReviewSheetTitle;
    }

    @NotNull
    public final String getFiveStarsDescription() {
        return this.fiveStarsDescription;
    }

    @NotNull
    public final String getFourStarsDescription() {
        return this.fourStarsDescription;
    }

    @NotNull
    public final String getFullScreenPhotosTitle() {
        return this.fullScreenPhotosTitle;
    }

    @NotNull
    public final String getOkButton() {
        return this.okButton;
    }

    @NotNull
    public final String getOneStarDescription() {
        return this.oneStarDescription;
    }

    @NotNull
    public final String getPhotoFromGalleryButton() {
        return this.photoFromGalleryButton;
    }

    @Nullable
    public final String getPublishAsAnonTitle() {
        return this.publishAsAnonTitle;
    }

    @NotNull
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final String getSomeImagesNotUploadedSheetButtonTitlePublish() {
        return this.someImagesNotUploadedSheetButtonTitlePublish;
    }

    @NotNull
    public final String getSomeImagesNotUploadedSheetButtonTitleReturn() {
        return this.someImagesNotUploadedSheetButtonTitleReturn;
    }

    @NotNull
    public final String getSomeImagesNotUploadedSheetSubtitle() {
        return this.someImagesNotUploadedSheetSubtitle;
    }

    @NotNull
    public final String getSomeImagesNotUploadedSheetTitle() {
        return this.someImagesNotUploadedSheetTitle;
    }

    @NotNull
    public final String getSuccessToast() {
        return this.successToast;
    }

    @NotNull
    public final String getTakePhotoButton() {
        return this.takePhotoButton;
    }

    @NotNull
    public final String getTextInputPlaceholder() {
        return this.textInputPlaceholder;
    }

    @NotNull
    public final String getTextInputTitle() {
        return this.textInputTitle;
    }

    @NotNull
    public final String getTextLimitExceededError() {
        return this.textLimitExceededError;
    }

    @NotNull
    public final String getThreeStarsDescription() {
        return this.threeStarsDescription;
    }

    @NotNull
    public final String getToastPartiallyFailedImageUpload() {
        return this.toastPartiallyFailedImageUpload;
    }

    @NotNull
    public final String getToastPhotosLimit() {
        return this.toastPhotosLimit;
    }

    @NotNull
    public final String getToastPublishFailed() {
        return this.toastPublishFailed;
    }

    @NotNull
    public final String getTwoStarsDescription() {
        return this.twoStarsDescription;
    }

    public int hashCode() {
        int iHashCode = ((((this.screenTitle.hashCode() * 31) + this.textInputTitle.hashCode()) * 31) + this.textInputPlaceholder.hashCode()) * 31;
        String str = this.publishAsAnonTitle;
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.buttonTitleAddPhoto.hashCode()) * 31) + this.buttonTitlePublish.hashCode()) * 31) + this.okButton.hashCode()) * 31) + this.someImagesNotUploadedSheetTitle.hashCode()) * 31) + this.someImagesNotUploadedSheetSubtitle.hashCode()) * 31) + this.someImagesNotUploadedSheetButtonTitlePublish.hashCode()) * 31) + this.someImagesNotUploadedSheetButtonTitleReturn.hashCode()) * 31) + this.closeReviewSheetTitle.hashCode()) * 31) + this.closeReviewSheetSubtitle.hashCode()) * 31) + this.closeReviewSheetButtonTitleContinue.hashCode()) * 31) + this.closeReviewSheetButtonTitleClose.hashCode()) * 31) + this.badPhotoSheetTitle.hashCode()) * 31) + this.badPhotoSheetSubtitle.hashCode()) * 31) + this.badPhotoSheetReasonManyPhotos.hashCode()) * 31) + this.badPhotoSheetReasonSmallPhotoInPixels.hashCode()) * 31) + this.badPhotoSheetReasonBadPhotoAspectRatio.hashCode()) * 31) + this.successToast.hashCode()) * 31) + this.toastPhotosLimit.hashCode()) * 31) + this.toastPublishFailed.hashCode()) * 31) + this.toastPartiallyFailedImageUpload.hashCode()) * 31) + this.oneStarDescription.hashCode()) * 31) + this.twoStarsDescription.hashCode()) * 31) + this.threeStarsDescription.hashCode()) * 31) + this.fourStarsDescription.hashCode()) * 31) + this.fiveStarsDescription.hashCode()) * 31) + this.textLimitExceededError.hashCode()) * 31) + this.addPhotoSuggestionText.hashCode()) * 31) + this.takePhotoButton.hashCode()) * 31) + this.photoFromGalleryButton.hashCode()) * 31) + this.fullScreenPhotosTitle.hashCode()) * 31) + this.buttonTitleContinue.hashCode();
    }

    @NotNull
    public String toString() {
        return "Translations(screenTitle=" + this.screenTitle + ", textInputTitle=" + this.textInputTitle + ", textInputPlaceholder=" + this.textInputPlaceholder + ", publishAsAnonTitle=" + this.publishAsAnonTitle + ", buttonTitleAddPhoto=" + this.buttonTitleAddPhoto + ", buttonTitlePublish=" + this.buttonTitlePublish + ", okButton=" + this.okButton + ", someImagesNotUploadedSheetTitle=" + this.someImagesNotUploadedSheetTitle + ", someImagesNotUploadedSheetSubtitle=" + this.someImagesNotUploadedSheetSubtitle + ", someImagesNotUploadedSheetButtonTitlePublish=" + this.someImagesNotUploadedSheetButtonTitlePublish + ", someImagesNotUploadedSheetButtonTitleReturn=" + this.someImagesNotUploadedSheetButtonTitleReturn + ", closeReviewSheetTitle=" + this.closeReviewSheetTitle + ", closeReviewSheetSubtitle=" + this.closeReviewSheetSubtitle + ", closeReviewSheetButtonTitleContinue=" + this.closeReviewSheetButtonTitleContinue + ", closeReviewSheetButtonTitleClose=" + this.closeReviewSheetButtonTitleClose + ", badPhotoSheetTitle=" + this.badPhotoSheetTitle + ", badPhotoSheetSubtitle=" + this.badPhotoSheetSubtitle + ", badPhotoSheetReasonManyPhotos=" + this.badPhotoSheetReasonManyPhotos + ", badPhotoSheetReasonSmallPhotoInPixels=" + this.badPhotoSheetReasonSmallPhotoInPixels + ", badPhotoSheetReasonBadPhotoAspectRatio=" + this.badPhotoSheetReasonBadPhotoAspectRatio + ", successToast=" + this.successToast + ", toastPhotosLimit=" + this.toastPhotosLimit + ", toastPublishFailed=" + this.toastPublishFailed + ", toastPartiallyFailedImageUpload=" + this.toastPartiallyFailedImageUpload + ", oneStarDescription=" + this.oneStarDescription + ", twoStarsDescription=" + this.twoStarsDescription + ", threeStarsDescription=" + this.threeStarsDescription + ", fourStarsDescription=" + this.fourStarsDescription + ", fiveStarsDescription=" + this.fiveStarsDescription + ", textLimitExceededError=" + this.textLimitExceededError + ", addPhotoSuggestionText=" + this.addPhotoSuggestionText + ", takePhotoButton=" + this.takePhotoButton + ", photoFromGalleryButton=" + this.photoFromGalleryButton + ", fullScreenPhotosTitle=" + this.fullScreenPhotosTitle + ", buttonTitleContinue=" + this.buttonTitleContinue + ")";
    }
}
