package com.aliexpress.aer.reviews.delivery.data.pojo;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b&\b\u0000\u0018\u00002\u00020\u0001B§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001bR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001bR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001b¨\u00060"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/delivery/data/pojo/CreateDeliveryReviewStaticText;", "", "screenTitle", "", "oneStarDescription", "twoStarsDescription", "threeStarsDescription", "fourStarsDescription", "fiveStarsDescription", "oneStarSection", "Lcom/aliexpress/aer/reviews/delivery/data/pojo/DeliveryPropertySection;", "twoStarSection", "threeStarSection", "fourStarSection", "fiveStarSection", "textInputPlaceholder", "buttonTitlePublish", "closeReviewSheetTitle", "closeReviewSheetSubtitle", "closeReviewSheetButtonTitleContinue", "closeReviewSheetButtonTitleClose", "textLimitExceededError", "toastPublishFailed", "toastPublishSuccess", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/reviews/delivery/data/pojo/DeliveryPropertySection;Lcom/aliexpress/aer/reviews/delivery/data/pojo/DeliveryPropertySection;Lcom/aliexpress/aer/reviews/delivery/data/pojo/DeliveryPropertySection;Lcom/aliexpress/aer/reviews/delivery/data/pojo/DeliveryPropertySection;Lcom/aliexpress/aer/reviews/delivery/data/pojo/DeliveryPropertySection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenTitle", "()Ljava/lang/String;", "getOneStarDescription", "getTwoStarsDescription", "getThreeStarsDescription", "getFourStarsDescription", "getFiveStarsDescription", "getOneStarSection", "()Lcom/aliexpress/aer/reviews/delivery/data/pojo/DeliveryPropertySection;", "getTwoStarSection", "getThreeStarSection", "getFourStarSection", "getFiveStarSection", "getTextInputPlaceholder", "getButtonTitlePublish", "getCloseReviewSheetTitle", "getCloseReviewSheetSubtitle", "getCloseReviewSheetButtonTitleContinue", "getCloseReviewSheetButtonTitleClose", "getTextLimitExceededError", "getToastPublishFailed", "getToastPublishSuccess", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class CreateDeliveryReviewStaticText {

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
    private final DeliveryPropertySection fiveStarSection;

    @NotNull
    private final String fiveStarsDescription;

    @NotNull
    private final DeliveryPropertySection fourStarSection;

    @NotNull
    private final String fourStarsDescription;

    @NotNull
    private final String oneStarDescription;

    @NotNull
    private final DeliveryPropertySection oneStarSection;

    @NotNull
    private final String screenTitle;

    @NotNull
    private final String textInputPlaceholder;

    @NotNull
    private final String textLimitExceededError;

    @NotNull
    private final DeliveryPropertySection threeStarSection;

    @NotNull
    private final String threeStarsDescription;

    @NotNull
    private final String toastPublishFailed;

    @NotNull
    private final String toastPublishSuccess;

    @NotNull
    private final DeliveryPropertySection twoStarSection;

    @NotNull
    private final String twoStarsDescription;

    public CreateDeliveryReviewStaticText(@NotNull String screenTitle, @NotNull String oneStarDescription, @NotNull String twoStarsDescription, @NotNull String threeStarsDescription, @NotNull String fourStarsDescription, @NotNull String fiveStarsDescription, @NotNull DeliveryPropertySection oneStarSection, @NotNull DeliveryPropertySection twoStarSection, @NotNull DeliveryPropertySection threeStarSection, @NotNull DeliveryPropertySection fourStarSection, @NotNull DeliveryPropertySection fiveStarSection, @NotNull String textInputPlaceholder, @NotNull String buttonTitlePublish, @NotNull String closeReviewSheetTitle, @NotNull String closeReviewSheetSubtitle, @NotNull String closeReviewSheetButtonTitleContinue, @NotNull String closeReviewSheetButtonTitleClose, @NotNull String textLimitExceededError, @NotNull String toastPublishFailed, @NotNull String toastPublishSuccess) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(oneStarDescription, "oneStarDescription");
        Intrinsics.checkNotNullParameter(twoStarsDescription, "twoStarsDescription");
        Intrinsics.checkNotNullParameter(threeStarsDescription, "threeStarsDescription");
        Intrinsics.checkNotNullParameter(fourStarsDescription, "fourStarsDescription");
        Intrinsics.checkNotNullParameter(fiveStarsDescription, "fiveStarsDescription");
        Intrinsics.checkNotNullParameter(oneStarSection, "oneStarSection");
        Intrinsics.checkNotNullParameter(twoStarSection, "twoStarSection");
        Intrinsics.checkNotNullParameter(threeStarSection, "threeStarSection");
        Intrinsics.checkNotNullParameter(fourStarSection, "fourStarSection");
        Intrinsics.checkNotNullParameter(fiveStarSection, "fiveStarSection");
        Intrinsics.checkNotNullParameter(textInputPlaceholder, "textInputPlaceholder");
        Intrinsics.checkNotNullParameter(buttonTitlePublish, "buttonTitlePublish");
        Intrinsics.checkNotNullParameter(closeReviewSheetTitle, "closeReviewSheetTitle");
        Intrinsics.checkNotNullParameter(closeReviewSheetSubtitle, "closeReviewSheetSubtitle");
        Intrinsics.checkNotNullParameter(closeReviewSheetButtonTitleContinue, "closeReviewSheetButtonTitleContinue");
        Intrinsics.checkNotNullParameter(closeReviewSheetButtonTitleClose, "closeReviewSheetButtonTitleClose");
        Intrinsics.checkNotNullParameter(textLimitExceededError, "textLimitExceededError");
        Intrinsics.checkNotNullParameter(toastPublishFailed, "toastPublishFailed");
        Intrinsics.checkNotNullParameter(toastPublishSuccess, "toastPublishSuccess");
        this.screenTitle = screenTitle;
        this.oneStarDescription = oneStarDescription;
        this.twoStarsDescription = twoStarsDescription;
        this.threeStarsDescription = threeStarsDescription;
        this.fourStarsDescription = fourStarsDescription;
        this.fiveStarsDescription = fiveStarsDescription;
        this.oneStarSection = oneStarSection;
        this.twoStarSection = twoStarSection;
        this.threeStarSection = threeStarSection;
        this.fourStarSection = fourStarSection;
        this.fiveStarSection = fiveStarSection;
        this.textInputPlaceholder = textInputPlaceholder;
        this.buttonTitlePublish = buttonTitlePublish;
        this.closeReviewSheetTitle = closeReviewSheetTitle;
        this.closeReviewSheetSubtitle = closeReviewSheetSubtitle;
        this.closeReviewSheetButtonTitleContinue = closeReviewSheetButtonTitleContinue;
        this.closeReviewSheetButtonTitleClose = closeReviewSheetButtonTitleClose;
        this.textLimitExceededError = textLimitExceededError;
        this.toastPublishFailed = toastPublishFailed;
        this.toastPublishSuccess = toastPublishSuccess;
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
    public final DeliveryPropertySection getFiveStarSection() {
        return this.fiveStarSection;
    }

    @NotNull
    public final String getFiveStarsDescription() {
        return this.fiveStarsDescription;
    }

    @NotNull
    public final DeliveryPropertySection getFourStarSection() {
        return this.fourStarSection;
    }

    @NotNull
    public final String getFourStarsDescription() {
        return this.fourStarsDescription;
    }

    @NotNull
    public final String getOneStarDescription() {
        return this.oneStarDescription;
    }

    @NotNull
    public final DeliveryPropertySection getOneStarSection() {
        return this.oneStarSection;
    }

    @NotNull
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final String getTextInputPlaceholder() {
        return this.textInputPlaceholder;
    }

    @NotNull
    public final String getTextLimitExceededError() {
        return this.textLimitExceededError;
    }

    @NotNull
    public final DeliveryPropertySection getThreeStarSection() {
        return this.threeStarSection;
    }

    @NotNull
    public final String getThreeStarsDescription() {
        return this.threeStarsDescription;
    }

    @NotNull
    public final String getToastPublishFailed() {
        return this.toastPublishFailed;
    }

    @NotNull
    public final String getToastPublishSuccess() {
        return this.toastPublishSuccess;
    }

    @NotNull
    public final DeliveryPropertySection getTwoStarSection() {
        return this.twoStarSection;
    }

    @NotNull
    public final String getTwoStarsDescription() {
        return this.twoStarsDescription;
    }
}
