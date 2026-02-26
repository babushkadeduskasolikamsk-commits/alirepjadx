package com.aliexpress.aer.adultSettings.userSettingsUpdateHandler;

import androidx.annotation.Keep;
import com.aliexpress.framework.pojo.MailingAddress;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0012JV\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\b\u0010\u0012¨\u0006!"}, m57991d2 = {"Lcom/aliexpress/aer/adultSettings/userSettingsUpdateHandler/UserSettingsUpdateHandlerRequestData;", "", CommonUrlParts.LOCALE, "", "currency", "country", MailingAddress.NEED_UPDATE_PROVINCE, MailingAddress.NEED_UPDATE_CITY, "isAdult", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getLocale", "()Ljava/lang/String;", "getCurrency", "getCountry", "getProvince", "getCity", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/aliexpress/aer/adultSettings/userSettingsUpdateHandler/UserSettingsUpdateHandlerRequestData;", "equals", "other", "hashCode", "", "toString", "module-adult-settings_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UserSettingsUpdateHandlerRequestData {

    @Nullable
    private final String city;

    @Nullable
    private final String country;

    @Nullable
    private final String currency;

    @Nullable
    private final Boolean isAdult;

    @Nullable
    private final String locale;

    @Nullable
    private final String province;

    public UserSettingsUpdateHandlerRequestData() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ UserSettingsUpdateHandlerRequestData copy$default(UserSettingsUpdateHandlerRequestData userSettingsUpdateHandlerRequestData, String str, String str2, String str3, String str4, String str5, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = userSettingsUpdateHandlerRequestData.locale;
        }
        if ((i11 & 2) != 0) {
            str2 = userSettingsUpdateHandlerRequestData.currency;
        }
        if ((i11 & 4) != 0) {
            str3 = userSettingsUpdateHandlerRequestData.country;
        }
        if ((i11 & 8) != 0) {
            str4 = userSettingsUpdateHandlerRequestData.province;
        }
        if ((i11 & 16) != 0) {
            str5 = userSettingsUpdateHandlerRequestData.city;
        }
        if ((i11 & 32) != 0) {
            bool = userSettingsUpdateHandlerRequestData.isAdult;
        }
        String str6 = str5;
        Boolean bool2 = bool;
        return userSettingsUpdateHandlerRequestData.copy(str, str2, str3, str4, str6, bool2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getProvince() {
        return this.province;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Boolean getIsAdult() {
        return this.isAdult;
    }

    @NotNull
    public final UserSettingsUpdateHandlerRequestData copy(@Nullable String locale, @Nullable String currency, @Nullable String country, @Nullable String province, @Nullable String city, @Nullable Boolean isAdult) {
        return new UserSettingsUpdateHandlerRequestData(locale, currency, country, province, city, isAdult);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserSettingsUpdateHandlerRequestData)) {
            return false;
        }
        UserSettingsUpdateHandlerRequestData userSettingsUpdateHandlerRequestData = (UserSettingsUpdateHandlerRequestData) other;
        return Intrinsics.areEqual(this.locale, userSettingsUpdateHandlerRequestData.locale) && Intrinsics.areEqual(this.currency, userSettingsUpdateHandlerRequestData.currency) && Intrinsics.areEqual(this.country, userSettingsUpdateHandlerRequestData.country) && Intrinsics.areEqual(this.province, userSettingsUpdateHandlerRequestData.province) && Intrinsics.areEqual(this.city, userSettingsUpdateHandlerRequestData.city) && Intrinsics.areEqual(this.isAdult, userSettingsUpdateHandlerRequestData.isAdult);
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String getCurrency() {
        return this.currency;
    }

    @Nullable
    public final String getLocale() {
        return this.locale;
    }

    @Nullable
    public final String getProvince() {
        return this.province;
    }

    public int hashCode() {
        String str = this.locale;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.currency;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.country;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.province;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.city;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.isAdult;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    @Nullable
    public final Boolean isAdult() {
        return this.isAdult;
    }

    @NotNull
    public String toString() {
        return "UserSettingsUpdateHandlerRequestData(locale=" + this.locale + ", currency=" + this.currency + ", country=" + this.country + ", province=" + this.province + ", city=" + this.city + ", isAdult=" + this.isAdult + ")";
    }

    public UserSettingsUpdateHandlerRequestData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool) {
        this.locale = str;
        this.currency = str2;
        this.country = str3;
        this.province = str4;
        this.city = str5;
        this.isAdult = bool;
    }

    public /* synthetic */ UserSettingsUpdateHandlerRequestData(String str, String str2, String str3, String str4, String str5, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : bool);
    }
}
