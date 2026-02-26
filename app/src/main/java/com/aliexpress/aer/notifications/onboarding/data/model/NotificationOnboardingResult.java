package com.aliexpress.aer.notifications.onboarding.data.model;

import androidx.annotation.Keep;
import androidx.paging.AbstractC2394o;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/onboarding/data/model/NotificationOnboardingResult;", "", "needShowOnboarding", "", "agreementInfo", "Lcom/aliexpress/aer/notifications/onboarding/data/model/AgreementInfo;", "<init>", "(ZLcom/aliexpress/aer/notifications/onboarding/data/model/AgreementInfo;)V", "getNeedShowOnboarding", "()Z", "getAgreementInfo", "()Lcom/aliexpress/aer/notifications/onboarding/data/model/AgreementInfo;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class NotificationOnboardingResult {

    @Nullable
    private final AgreementInfo agreementInfo;
    private final boolean needShowOnboarding;

    public NotificationOnboardingResult() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ NotificationOnboardingResult copy$default(NotificationOnboardingResult notificationOnboardingResult, boolean z11, AgreementInfo agreementInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = notificationOnboardingResult.needShowOnboarding;
        }
        if ((i11 & 2) != 0) {
            agreementInfo = notificationOnboardingResult.agreementInfo;
        }
        return notificationOnboardingResult.copy(z11, agreementInfo);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getNeedShowOnboarding() {
        return this.needShowOnboarding;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final AgreementInfo getAgreementInfo() {
        return this.agreementInfo;
    }

    @NotNull
    public final NotificationOnboardingResult copy(boolean needShowOnboarding, @Nullable AgreementInfo agreementInfo) {
        return new NotificationOnboardingResult(needShowOnboarding, agreementInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationOnboardingResult)) {
            return false;
        }
        NotificationOnboardingResult notificationOnboardingResult = (NotificationOnboardingResult) other;
        return this.needShowOnboarding == notificationOnboardingResult.needShowOnboarding && Intrinsics.areEqual(this.agreementInfo, notificationOnboardingResult.agreementInfo);
    }

    @Nullable
    public final AgreementInfo getAgreementInfo() {
        return this.agreementInfo;
    }

    public final boolean getNeedShowOnboarding() {
        return this.needShowOnboarding;
    }

    public int hashCode() {
        int iM11299a = AbstractC2394o.m11299a(this.needShowOnboarding) * 31;
        AgreementInfo agreementInfo = this.agreementInfo;
        return iM11299a + (agreementInfo == null ? 0 : agreementInfo.hashCode());
    }

    @NotNull
    public String toString() {
        return "NotificationOnboardingResult(needShowOnboarding=" + this.needShowOnboarding + ", agreementInfo=" + this.agreementInfo + ")";
    }

    public NotificationOnboardingResult(boolean z11, @Nullable AgreementInfo agreementInfo) {
        this.needShowOnboarding = z11;
        this.agreementInfo = agreementInfo;
    }

    public /* synthetic */ NotificationOnboardingResult(boolean z11, AgreementInfo agreementInfo, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : agreementInfo);
    }
}
