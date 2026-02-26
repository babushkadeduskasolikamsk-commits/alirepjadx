package com.aliexpress.aer.adultSettings.userSettingsUpdateHandler;

import androidx.annotation.Keep;
import com.aliexpress.framework.pojo.MailingAddress;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Keep
@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0016J`\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\n\u0010\u0016¨\u0006&"}, m57991d2 = {"Lcom/aliexpress/aer/adultSettings/userSettingsUpdateHandler/UserSettingsUpdateHandlerResponseData;", "", "accountId", "", CommonUrlParts.LOCALE, "", "currency", "country", MailingAddress.NEED_UPDATE_PROVINCE, MailingAddress.NEED_UPDATE_CITY, "isAdult", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getAccountId", "()J", "getLocale", "()Ljava/lang/String;", "getCurrency", "getCountry", "getProvince", "getCity", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/aliexpress/aer/adultSettings/userSettingsUpdateHandler/UserSettingsUpdateHandlerResponseData;", "equals", "other", "hashCode", "", "toString", "module-adult-settings_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UserSettingsUpdateHandlerResponseData {
    private final long accountId;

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

    public UserSettingsUpdateHandlerResponseData(long j11, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool) {
        this.accountId = j11;
        this.locale = str;
        this.currency = str2;
        this.country = str3;
        this.province = str4;
        this.city = str5;
        this.isAdult = bool;
    }

    public static /* synthetic */ UserSettingsUpdateHandlerResponseData copy$default(UserSettingsUpdateHandlerResponseData userSettingsUpdateHandlerResponseData, long j11, String str, String str2, String str3, String str4, String str5, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = userSettingsUpdateHandlerResponseData.accountId;
        }
        long j12 = j11;
        if ((i11 & 2) != 0) {
            str = userSettingsUpdateHandlerResponseData.locale;
        }
        String str6 = str;
        if ((i11 & 4) != 0) {
            str2 = userSettingsUpdateHandlerResponseData.currency;
        }
        String str7 = str2;
        if ((i11 & 8) != 0) {
            str3 = userSettingsUpdateHandlerResponseData.country;
        }
        String str8 = str3;
        if ((i11 & 16) != 0) {
            str4 = userSettingsUpdateHandlerResponseData.province;
        }
        return userSettingsUpdateHandlerResponseData.copy(j12, str6, str7, str8, str4, (i11 & 32) != 0 ? userSettingsUpdateHandlerResponseData.city : str5, (i11 & 64) != 0 ? userSettingsUpdateHandlerResponseData.isAdult : bool);
    }

    /* renamed from: component1, reason: from getter */
    public final long getAccountId() {
        return this.accountId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getProvince() {
        return this.province;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Boolean getIsAdult() {
        return this.isAdult;
    }

    @NotNull
    public final UserSettingsUpdateHandlerResponseData copy(long accountId, @Nullable String locale, @Nullable String currency, @Nullable String country, @Nullable String province, @Nullable String city, @Nullable Boolean isAdult) {
        return new UserSettingsUpdateHandlerResponseData(accountId, locale, currency, country, province, city, isAdult);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserSettingsUpdateHandlerResponseData)) {
            return false;
        }
        UserSettingsUpdateHandlerResponseData userSettingsUpdateHandlerResponseData = (UserSettingsUpdateHandlerResponseData) other;
        return this.accountId == userSettingsUpdateHandlerResponseData.accountId && Intrinsics.areEqual(this.locale, userSettingsUpdateHandlerResponseData.locale) && Intrinsics.areEqual(this.currency, userSettingsUpdateHandlerResponseData.currency) && Intrinsics.areEqual(this.country, userSettingsUpdateHandlerResponseData.country) && Intrinsics.areEqual(this.province, userSettingsUpdateHandlerResponseData.province) && Intrinsics.areEqual(this.city, userSettingsUpdateHandlerResponseData.city) && Intrinsics.areEqual(this.isAdult, userSettingsUpdateHandlerResponseData.isAdult);
    }

    public final long getAccountId() {
        return this.accountId;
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
        int iM126a = AbstractC0051k.m126a(this.accountId) * 31;
        String str = this.locale;
        int iHashCode = (iM126a + (str == null ? 0 : str.hashCode())) * 31;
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
        return "UserSettingsUpdateHandlerResponseData(accountId=" + this.accountId + ", locale=" + this.locale + ", currency=" + this.currency + ", country=" + this.country + ", province=" + this.province + ", city=" + this.city + ", isAdult=" + this.isAdult + ")";
    }
}
