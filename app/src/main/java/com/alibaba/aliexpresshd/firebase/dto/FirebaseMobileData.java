package com.alibaba.aliexpresshd.firebase.dto;

import androidx.annotation.Keep;
import androidx.paging.AbstractC2394o;
import com.aliexpress.framework.pojo.MailingAddress;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Keep
@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b/\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u000eHÆ\u0003J\t\u0010<\u001a\u00020\u0013HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jº\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020\u00132\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020CHÖ\u0001J\t\u0010D\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u001e\u0010\u0011\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0018¨\u0006E"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/firebase/dto/FirebaseMobileData;", "", "deviceId", "", "firebaseId", "token", "osName", "osVersion", "country", "region", MailingAddress.NEED_UPDATE_CITY, "timezone", "appLanguage", "userId", "", "loginId", "clientVersion", "time", "sysNotificationTurnedOn", "", DictionaryKeys.V2_UMID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;JZLjava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "getFirebaseId", "getToken", "getOsName", "getOsVersion", "getCountry", "getRegion", "getCity", "getTimezone", "getAppLanguage", "getUserId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLoginId", "getClientVersion", "getTime", "()J", "setTime", "(J)V", "getSysNotificationTurnedOn", "()Z", "getUmidToken", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;JZLjava/lang/String;)Lcom/alibaba/aliexpresshd/firebase/dto/FirebaseMobileData;", "equals", "other", "hashCode", "", "toString", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final /* data */ class FirebaseMobileData {

    @SerializedName("appLanguage")
    @NotNull
    private final String appLanguage;

    @SerializedName(MailingAddress.NEED_UPDATE_CITY)
    @Nullable
    private final String city;

    @SerializedName("clientVersion")
    @NotNull
    private final String clientVersion;

    @SerializedName("country")
    @NotNull
    private final String country;

    @SerializedName("deviceId")
    @NotNull
    private final String deviceId;

    @SerializedName("firebaseId")
    @NotNull
    private final String firebaseId;

    @SerializedName("loginId")
    @Nullable
    private final String loginId;

    @SerializedName("osName")
    @NotNull
    private final String osName;

    @SerializedName("osVersion")
    @NotNull
    private final String osVersion;

    @SerializedName("region")
    @Nullable
    private final String region;

    @SerializedName("sysNotificationTurnedOn")
    private final boolean sysNotificationTurnedOn;

    @SerializedName("time")
    private long time;

    @SerializedName("timezone")
    @NotNull
    private final String timezone;

    @SerializedName("token")
    @Nullable
    private final String token;

    @SerializedName(DictionaryKeys.V2_UMID)
    @Nullable
    private final String umidToken;

    @SerializedName("userId")
    @Nullable
    private final Long userId;

    public FirebaseMobileData(@NotNull String deviceId, @NotNull String firebaseId, @Nullable String str, @NotNull String osName, @NotNull String osVersion, @NotNull String country, @Nullable String str2, @Nullable String str3, @NotNull String timezone, @NotNull String appLanguage, @Nullable Long l11, @Nullable String str4, @NotNull String clientVersion, long j11, boolean z11, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(firebaseId, "firebaseId");
        Intrinsics.checkNotNullParameter(osName, "osName");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(timezone, "timezone");
        Intrinsics.checkNotNullParameter(appLanguage, "appLanguage");
        Intrinsics.checkNotNullParameter(clientVersion, "clientVersion");
        this.deviceId = deviceId;
        this.firebaseId = firebaseId;
        this.token = str;
        this.osName = osName;
        this.osVersion = osVersion;
        this.country = country;
        this.region = str2;
        this.city = str3;
        this.timezone = timezone;
        this.appLanguage = appLanguage;
        this.userId = l11;
        this.loginId = str4;
        this.clientVersion = clientVersion;
        this.time = j11;
        this.sysNotificationTurnedOn = z11;
        this.umidToken = str5;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getAppLanguage() {
        return this.appLanguage;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Long getUserId() {
        return this.userId;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getLoginId() {
        return this.loginId;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getClientVersion() {
        return this.clientVersion;
    }

    /* renamed from: component14, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    /* renamed from: component15, reason: from getter */
    public final boolean getSysNotificationTurnedOn() {
        return this.sysNotificationTurnedOn;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getUmidToken() {
        return this.umidToken;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getFirebaseId() {
        return this.firebaseId;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getOsName() {
        return this.osName;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getTimezone() {
        return this.timezone;
    }

    @NotNull
    public final FirebaseMobileData copy(@NotNull String deviceId, @NotNull String firebaseId, @Nullable String token, @NotNull String osName, @NotNull String osVersion, @NotNull String country, @Nullable String region, @Nullable String city, @NotNull String timezone, @NotNull String appLanguage, @Nullable Long userId, @Nullable String loginId, @NotNull String clientVersion, long time, boolean sysNotificationTurnedOn, @Nullable String umidToken) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(firebaseId, "firebaseId");
        Intrinsics.checkNotNullParameter(osName, "osName");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(timezone, "timezone");
        Intrinsics.checkNotNullParameter(appLanguage, "appLanguage");
        Intrinsics.checkNotNullParameter(clientVersion, "clientVersion");
        return new FirebaseMobileData(deviceId, firebaseId, token, osName, osVersion, country, region, city, timezone, appLanguage, userId, loginId, clientVersion, time, sysNotificationTurnedOn, umidToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirebaseMobileData)) {
            return false;
        }
        FirebaseMobileData firebaseMobileData = (FirebaseMobileData) other;
        return Intrinsics.areEqual(this.deviceId, firebaseMobileData.deviceId) && Intrinsics.areEqual(this.firebaseId, firebaseMobileData.firebaseId) && Intrinsics.areEqual(this.token, firebaseMobileData.token) && Intrinsics.areEqual(this.osName, firebaseMobileData.osName) && Intrinsics.areEqual(this.osVersion, firebaseMobileData.osVersion) && Intrinsics.areEqual(this.country, firebaseMobileData.country) && Intrinsics.areEqual(this.region, firebaseMobileData.region) && Intrinsics.areEqual(this.city, firebaseMobileData.city) && Intrinsics.areEqual(this.timezone, firebaseMobileData.timezone) && Intrinsics.areEqual(this.appLanguage, firebaseMobileData.appLanguage) && Intrinsics.areEqual(this.userId, firebaseMobileData.userId) && Intrinsics.areEqual(this.loginId, firebaseMobileData.loginId) && Intrinsics.areEqual(this.clientVersion, firebaseMobileData.clientVersion) && this.time == firebaseMobileData.time && this.sysNotificationTurnedOn == firebaseMobileData.sysNotificationTurnedOn && Intrinsics.areEqual(this.umidToken, firebaseMobileData.umidToken);
    }

    @NotNull
    public final String getAppLanguage() {
        return this.appLanguage;
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    @NotNull
    public final String getClientVersion() {
        return this.clientVersion;
    }

    @NotNull
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public final String getFirebaseId() {
        return this.firebaseId;
    }

    @Nullable
    public final String getLoginId() {
        return this.loginId;
    }

    @NotNull
    public final String getOsName() {
        return this.osName;
    }

    @NotNull
    public final String getOsVersion() {
        return this.osVersion;
    }

    @Nullable
    public final String getRegion() {
        return this.region;
    }

    public final boolean getSysNotificationTurnedOn() {
        return this.sysNotificationTurnedOn;
    }

    public final long getTime() {
        return this.time;
    }

    @NotNull
    public final String getTimezone() {
        return this.timezone;
    }

    @Nullable
    public final String getToken() {
        return this.token;
    }

    @Nullable
    public final String getUmidToken() {
        return this.umidToken;
    }

    @Nullable
    public final Long getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iHashCode = ((this.deviceId.hashCode() * 31) + this.firebaseId.hashCode()) * 31;
        String str = this.token;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.osName.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.country.hashCode()) * 31;
        String str2 = this.region;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.city;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.timezone.hashCode()) * 31) + this.appLanguage.hashCode()) * 31;
        Long l11 = this.userId;
        int iHashCode5 = (iHashCode4 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str4 = this.loginId;
        int iHashCode6 = (((((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.clientVersion.hashCode()) * 31) + AbstractC0051k.m126a(this.time)) * 31) + AbstractC2394o.m11299a(this.sysNotificationTurnedOn)) * 31;
        String str5 = this.umidToken;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setTime(long j11) {
        this.time = j11;
    }

    @NotNull
    public String toString() {
        return "FirebaseMobileData(deviceId=" + this.deviceId + ", firebaseId=" + this.firebaseId + ", token=" + this.token + ", osName=" + this.osName + ", osVersion=" + this.osVersion + ", country=" + this.country + ", region=" + this.region + ", city=" + this.city + ", timezone=" + this.timezone + ", appLanguage=" + this.appLanguage + ", userId=" + this.userId + ", loginId=" + this.loginId + ", clientVersion=" + this.clientVersion + ", time=" + this.time + ", sysNotificationTurnedOn=" + this.sysNotificationTurnedOn + ", umidToken=" + this.umidToken + ")";
    }
}
