package com.aliexpress.aer.notifications.onboarding.data.model;

import androidx.annotation.Keep;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/onboarding/data/model/AgreementInfo;", "", ShareConstants.SHARE_TITLE, "", "subtitle", "image", "checkboxTitle", "nextButtonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getImage", "getCheckboxTitle", "getNextButtonTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AgreementInfo {

    @NotNull
    private final String checkboxTitle;

    @NotNull
    private final String image;

    @NotNull
    private final String nextButtonTitle;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String title;

    public AgreementInfo(@NotNull String title, @NotNull String subtitle, @NotNull String image, @NotNull String checkboxTitle, @NotNull String nextButtonTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(checkboxTitle, "checkboxTitle");
        Intrinsics.checkNotNullParameter(nextButtonTitle, "nextButtonTitle");
        this.title = title;
        this.subtitle = subtitle;
        this.image = image;
        this.checkboxTitle = checkboxTitle;
        this.nextButtonTitle = nextButtonTitle;
    }

    public static /* synthetic */ AgreementInfo copy$default(AgreementInfo agreementInfo, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = agreementInfo.title;
        }
        if ((i11 & 2) != 0) {
            str2 = agreementInfo.subtitle;
        }
        if ((i11 & 4) != 0) {
            str3 = agreementInfo.image;
        }
        if ((i11 & 8) != 0) {
            str4 = agreementInfo.checkboxTitle;
        }
        if ((i11 & 16) != 0) {
            str5 = agreementInfo.nextButtonTitle;
        }
        String str6 = str5;
        String str7 = str3;
        return agreementInfo.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getCheckboxTitle() {
        return this.checkboxTitle;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getNextButtonTitle() {
        return this.nextButtonTitle;
    }

    @NotNull
    public final AgreementInfo copy(@NotNull String title, @NotNull String subtitle, @NotNull String image, @NotNull String checkboxTitle, @NotNull String nextButtonTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(checkboxTitle, "checkboxTitle");
        Intrinsics.checkNotNullParameter(nextButtonTitle, "nextButtonTitle");
        return new AgreementInfo(title, subtitle, image, checkboxTitle, nextButtonTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgreementInfo)) {
            return false;
        }
        AgreementInfo agreementInfo = (AgreementInfo) other;
        return Intrinsics.areEqual(this.title, agreementInfo.title) && Intrinsics.areEqual(this.subtitle, agreementInfo.subtitle) && Intrinsics.areEqual(this.image, agreementInfo.image) && Intrinsics.areEqual(this.checkboxTitle, agreementInfo.checkboxTitle) && Intrinsics.areEqual(this.nextButtonTitle, agreementInfo.nextButtonTitle);
    }

    @NotNull
    public final String getCheckboxTitle() {
        return this.checkboxTitle;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getNextButtonTitle() {
        return this.nextButtonTitle;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.image.hashCode()) * 31) + this.checkboxTitle.hashCode()) * 31) + this.nextButtonTitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "AgreementInfo(title=" + this.title + ", subtitle=" + this.subtitle + ", image=" + this.image + ", checkboxTitle=" + this.checkboxTitle + ", nextButtonTitle=" + this.nextButtonTitle + ")";
    }
}
