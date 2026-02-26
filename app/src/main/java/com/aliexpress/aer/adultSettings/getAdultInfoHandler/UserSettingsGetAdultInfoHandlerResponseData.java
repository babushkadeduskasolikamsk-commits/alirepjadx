package com.aliexpress.aer.adultSettings.getAdultInfoHandler;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/aer/adultSettings/getAdultInfoHandler/UserSettingsGetAdultInfoHandlerResponseData;", "", "adultStatus", "Lcom/aliexpress/aer/adultSettings/getAdultInfoHandler/UserSettingsGetAdultInfoHandlerResponseData$AdultStatus;", "<init>", "(Lcom/aliexpress/aer/adultSettings/getAdultInfoHandler/UserSettingsGetAdultInfoHandlerResponseData$AdultStatus;)V", "getAdultStatus", "()Lcom/aliexpress/aer/adultSettings/getAdultInfoHandler/UserSettingsGetAdultInfoHandlerResponseData$AdultStatus;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AdultStatus", "module-adult-settings_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UserSettingsGetAdultInfoHandlerResponseData {

    @NotNull
    private final AdultStatus adultStatus;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/adultSettings/getAdultInfoHandler/UserSettingsGetAdultInfoHandlerResponseData$AdultStatus;", "", "<init>", "(Ljava/lang/String;I)V", "ADULT_STATUS_UNSPECIFIED", "ADULT_STATUS_ADULT", "ADULT_STATUS_UNDERAGE", "module-adult-settings_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class AdultStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AdultStatus[] $VALUES;
        public static final AdultStatus ADULT_STATUS_UNSPECIFIED = new AdultStatus("ADULT_STATUS_UNSPECIFIED", 0);
        public static final AdultStatus ADULT_STATUS_ADULT = new AdultStatus("ADULT_STATUS_ADULT", 1);
        public static final AdultStatus ADULT_STATUS_UNDERAGE = new AdultStatus("ADULT_STATUS_UNDERAGE", 2);

        private static final /* synthetic */ AdultStatus[] $values() {
            return new AdultStatus[]{ADULT_STATUS_UNSPECIFIED, ADULT_STATUS_ADULT, ADULT_STATUS_UNDERAGE};
        }

        static {
            AdultStatus[] adultStatusArr$values = $values();
            $VALUES = adultStatusArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(adultStatusArr$values);
        }

        private AdultStatus(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<AdultStatus> getEntries() {
            return $ENTRIES;
        }

        public static AdultStatus valueOf(String str) {
            return (AdultStatus) Enum.valueOf(AdultStatus.class, str);
        }

        public static AdultStatus[] values() {
            return (AdultStatus[]) $VALUES.clone();
        }
    }

    public UserSettingsGetAdultInfoHandlerResponseData(@NotNull AdultStatus adultStatus) {
        Intrinsics.checkNotNullParameter(adultStatus, "adultStatus");
        this.adultStatus = adultStatus;
    }

    public static /* synthetic */ UserSettingsGetAdultInfoHandlerResponseData copy$default(UserSettingsGetAdultInfoHandlerResponseData userSettingsGetAdultInfoHandlerResponseData, AdultStatus adultStatus, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            adultStatus = userSettingsGetAdultInfoHandlerResponseData.adultStatus;
        }
        return userSettingsGetAdultInfoHandlerResponseData.copy(adultStatus);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final AdultStatus getAdultStatus() {
        return this.adultStatus;
    }

    @NotNull
    public final UserSettingsGetAdultInfoHandlerResponseData copy(@NotNull AdultStatus adultStatus) {
        Intrinsics.checkNotNullParameter(adultStatus, "adultStatus");
        return new UserSettingsGetAdultInfoHandlerResponseData(adultStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UserSettingsGetAdultInfoHandlerResponseData) && this.adultStatus == ((UserSettingsGetAdultInfoHandlerResponseData) other).adultStatus;
    }

    @NotNull
    public final AdultStatus getAdultStatus() {
        return this.adultStatus;
    }

    public int hashCode() {
        return this.adultStatus.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserSettingsGetAdultInfoHandlerResponseData(adultStatus=" + this.adultStatus + ")";
    }
}
