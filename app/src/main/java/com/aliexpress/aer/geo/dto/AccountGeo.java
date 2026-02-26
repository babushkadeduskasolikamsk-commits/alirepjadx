package com.aliexpress.aer.geo.dto;

import androidx.paging.AbstractC2394o;
import com.google.gson.annotations.SerializedName;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003JC\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/aer/geo/dto/AccountGeo;", "", "userGeoInfo", "Lcom/aliexpress/aer/geo/dto/GeoInfo;", "autoGeoInfo", "isShowGeoPanel", "", CommonUrlParts.LOCALE, "", "currencyCode", "<init>", "(Lcom/aliexpress/aer/geo/dto/GeoInfo;Lcom/aliexpress/aer/geo/dto/GeoInfo;ZLjava/lang/String;Ljava/lang/String;)V", "getUserGeoInfo", "()Lcom/aliexpress/aer/geo/dto/GeoInfo;", "getAutoGeoInfo", "()Z", "getLocale", "()Ljava/lang/String;", "getCurrencyCode", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "module-geo_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final /* data */ class AccountGeo {

    @SerializedName("autoGeoInfo")
    @Nullable
    private final GeoInfo autoGeoInfo;

    @SerializedName("currencyCode")
    @Nullable
    private final String currencyCode;

    @SerializedName("isShowGeoPanel")
    private final boolean isShowGeoPanel;

    @SerializedName(CommonUrlParts.LOCALE)
    @Nullable
    private final String locale;

    @SerializedName("userGeoInfo")
    @Nullable
    private final GeoInfo userGeoInfo;

    public AccountGeo(@Nullable GeoInfo geoInfo, @Nullable GeoInfo geoInfo2, boolean z11, @Nullable String str, @Nullable String str2) {
        this.userGeoInfo = geoInfo;
        this.autoGeoInfo = geoInfo2;
        this.isShowGeoPanel = z11;
        this.locale = str;
        this.currencyCode = str2;
    }

    public static /* synthetic */ AccountGeo copy$default(AccountGeo accountGeo, GeoInfo geoInfo, GeoInfo geoInfo2, boolean z11, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            geoInfo = accountGeo.userGeoInfo;
        }
        if ((i11 & 2) != 0) {
            geoInfo2 = accountGeo.autoGeoInfo;
        }
        if ((i11 & 4) != 0) {
            z11 = accountGeo.isShowGeoPanel;
        }
        if ((i11 & 8) != 0) {
            str = accountGeo.locale;
        }
        if ((i11 & 16) != 0) {
            str2 = accountGeo.currencyCode;
        }
        String str3 = str2;
        boolean z12 = z11;
        return accountGeo.copy(geoInfo, geoInfo2, z12, str, str3);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final GeoInfo getUserGeoInfo() {
        return this.userGeoInfo;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final GeoInfo getAutoGeoInfo() {
        return this.autoGeoInfo;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsShowGeoPanel() {
        return this.isShowGeoPanel;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    @NotNull
    public final AccountGeo copy(@Nullable GeoInfo userGeoInfo, @Nullable GeoInfo autoGeoInfo, boolean isShowGeoPanel, @Nullable String locale, @Nullable String currencyCode) {
        return new AccountGeo(userGeoInfo, autoGeoInfo, isShowGeoPanel, locale, currencyCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountGeo)) {
            return false;
        }
        AccountGeo accountGeo = (AccountGeo) other;
        return Intrinsics.areEqual(this.userGeoInfo, accountGeo.userGeoInfo) && Intrinsics.areEqual(this.autoGeoInfo, accountGeo.autoGeoInfo) && this.isShowGeoPanel == accountGeo.isShowGeoPanel && Intrinsics.areEqual(this.locale, accountGeo.locale) && Intrinsics.areEqual(this.currencyCode, accountGeo.currencyCode);
    }

    @Nullable
    public final GeoInfo getAutoGeoInfo() {
        return this.autoGeoInfo;
    }

    @Nullable
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    @Nullable
    public final String getLocale() {
        return this.locale;
    }

    @Nullable
    public final GeoInfo getUserGeoInfo() {
        return this.userGeoInfo;
    }

    public int hashCode() {
        GeoInfo geoInfo = this.userGeoInfo;
        int iHashCode = (geoInfo == null ? 0 : geoInfo.hashCode()) * 31;
        GeoInfo geoInfo2 = this.autoGeoInfo;
        int iHashCode2 = (((iHashCode + (geoInfo2 == null ? 0 : geoInfo2.hashCode())) * 31) + AbstractC2394o.m11299a(this.isShowGeoPanel)) * 31;
        String str = this.locale;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.currencyCode;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isShowGeoPanel() {
        return this.isShowGeoPanel;
    }

    @NotNull
    public String toString() {
        return "AccountGeo(userGeoInfo=" + this.userGeoInfo + ", autoGeoInfo=" + this.autoGeoInfo + ", isShowGeoPanel=" + this.isShowGeoPanel + ", locale=" + this.locale + ", currencyCode=" + this.currencyCode + ")";
    }
}
