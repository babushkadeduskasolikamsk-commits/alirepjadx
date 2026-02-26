package com.aliexpress.module.suggestion.aer.dto;

import androidx.paging.AbstractC2394o;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.extension.UCCore;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.Config;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/module/suggestion/aer/dto/AddFeedbackRequestBody;", "", "parameters", "Lcom/aliexpress/module/suggestion/aer/dto/AddFeedbackRequestBody$Parameters;", "attachmentIds", "", "", "<init>", "(Lcom/aliexpress/module/suggestion/aer/dto/AddFeedbackRequestBody$Parameters;Ljava/util/List;)V", "getParameters", "()Lcom/aliexpress/module/suggestion/aer/dto/AddFeedbackRequestBody$Parameters;", "getAttachmentIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Parameters", "module-suggestion_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AddFeedbackRequestBody {

    @SerializedName("attachment_ids")
    @Nullable
    private final List<Integer> attachmentIds;

    @SerializedName("value")
    @NotNull
    private final Parameters parameters;

    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B·\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u001b\u001a\u00020\u0003HÂ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÂ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÂ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÂ\u0003J\t\u0010 \u001a\u00020\u0003HÂ\u0003J\t\u0010!\u001a\u00020\u0003HÂ\u0003J\t\u0010\"\u001a\u00020\u0003HÂ\u0003J\t\u0010#\u001a\u00020\u0003HÂ\u0003J\t\u0010$\u001a\u00020\u0006HÂ\u0003J\t\u0010%\u001a\u00020\u0006HÂ\u0003J\t\u0010&\u001a\u00020\u0003HÂ\u0003J\t\u0010'\u001a\u00020\u0003HÂ\u0003J\t\u0010(\u001a\u00020\u0003HÂ\u0003J\t\u0010)\u001a\u00020\u0006HÂ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\t\u0010,\u001a\u00020\u0003HÂ\u0003J\t\u0010-\u001a\u00020\u0003HÂ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\t\u0010/\u001a\u00020\u0003HÂ\u0003Jã\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0003HÆ\u0001J\u0013\u00101\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\u0002\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u00066"}, m57991d2 = {"Lcom/aliexpress/module/suggestion/aer/dto/AddFeedbackRequestBody$Parameters;", "", "networkType", "", "networkCarrier", "isVpnEnabled", "", "deviceModel", "deviceOsVersion", "deviceId", "deviceMemoryTotal", "deviceMemoryFree", "deviceScreenResolution", "deviceSystemDarkTheme", "isNotificationEnabled", "appVersion", "appLanguage", "appCurrency", "isRooted", "userId", "userEmail", "userCountry", "shipTo", "suggestionText", "suggestionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "equals", "other", "hashCode", "", "toString", "module-suggestion_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Parameters {

        @SerializedName("app_currency")
        @NotNull
        private final String appCurrency;

        @SerializedName("app_lang")
        @NotNull
        private final String appLanguage;

        @SerializedName(Config.PROPERTY_APP_VERSION)
        @NotNull
        private final String appVersion;

        @SerializedName("device_id")
        @NotNull
        private final String deviceId;

        @SerializedName("device_memory_persistent_free")
        @NotNull
        private final String deviceMemoryFree;

        @SerializedName("device_memory_persistent_total")
        @NotNull
        private final String deviceMemoryTotal;

        @SerializedName("device_model")
        @NotNull
        private final String deviceModel;

        @SerializedName("device_os_version")
        @NotNull
        private final String deviceOsVersion;

        @SerializedName("device_screen_resolution")
        @NotNull
        private final String deviceScreenResolution;

        @SerializedName("device_system_dark_theme")
        private final boolean deviceSystemDarkTheme;

        @SerializedName("notification_system_enabled")
        private final boolean isNotificationEnabled;

        @SerializedName("app_is_root")
        private final boolean isRooted;

        @SerializedName("network_vpn")
        private final boolean isVpnEnabled;

        @SerializedName("network_carrier")
        @Nullable
        private final String networkCarrier;

        @SerializedName("network_type")
        @NotNull
        private final String networkType;

        @SerializedName("user_ship_to")
        @NotNull
        private final String shipTo;

        @SerializedName("user_suggestion")
        @Nullable
        private final String suggestionText;

        @SerializedName("suggestion_type")
        @NotNull
        private final String suggestionType;

        @SerializedName("user_country")
        @NotNull
        private final String userCountry;

        @SerializedName("user_email")
        @Nullable
        private final String userEmail;

        @SerializedName(InsAccessToken.USER_ID)
        @Nullable
        private final String userId;

        public Parameters(@NotNull String networkType, @Nullable String str, boolean z11, @NotNull String deviceModel, @NotNull String deviceOsVersion, @NotNull String deviceId, @NotNull String deviceMemoryTotal, @NotNull String deviceMemoryFree, @NotNull String deviceScreenResolution, boolean z12, boolean z13, @NotNull String appVersion, @NotNull String appLanguage, @NotNull String appCurrency, boolean z14, @Nullable String str2, @Nullable String str3, @NotNull String userCountry, @NotNull String shipTo, @Nullable String str4, @NotNull String suggestionType) {
            Intrinsics.checkNotNullParameter(networkType, "networkType");
            Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
            Intrinsics.checkNotNullParameter(deviceOsVersion, "deviceOsVersion");
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            Intrinsics.checkNotNullParameter(deviceMemoryTotal, "deviceMemoryTotal");
            Intrinsics.checkNotNullParameter(deviceMemoryFree, "deviceMemoryFree");
            Intrinsics.checkNotNullParameter(deviceScreenResolution, "deviceScreenResolution");
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            Intrinsics.checkNotNullParameter(appLanguage, "appLanguage");
            Intrinsics.checkNotNullParameter(appCurrency, "appCurrency");
            Intrinsics.checkNotNullParameter(userCountry, "userCountry");
            Intrinsics.checkNotNullParameter(shipTo, "shipTo");
            Intrinsics.checkNotNullParameter(suggestionType, "suggestionType");
            this.networkType = networkType;
            this.networkCarrier = str;
            this.isVpnEnabled = z11;
            this.deviceModel = deviceModel;
            this.deviceOsVersion = deviceOsVersion;
            this.deviceId = deviceId;
            this.deviceMemoryTotal = deviceMemoryTotal;
            this.deviceMemoryFree = deviceMemoryFree;
            this.deviceScreenResolution = deviceScreenResolution;
            this.deviceSystemDarkTheme = z12;
            this.isNotificationEnabled = z13;
            this.appVersion = appVersion;
            this.appLanguage = appLanguage;
            this.appCurrency = appCurrency;
            this.isRooted = z14;
            this.userId = str2;
            this.userEmail = str3;
            this.userCountry = userCountry;
            this.shipTo = shipTo;
            this.suggestionText = str4;
            this.suggestionType = suggestionType;
        }

        /* renamed from: component1, reason: from getter */
        private final String getNetworkType() {
            return this.networkType;
        }

        /* renamed from: component10, reason: from getter */
        private final boolean getDeviceSystemDarkTheme() {
            return this.deviceSystemDarkTheme;
        }

        /* renamed from: component11, reason: from getter */
        private final boolean getIsNotificationEnabled() {
            return this.isNotificationEnabled;
        }

        /* renamed from: component12, reason: from getter */
        private final String getAppVersion() {
            return this.appVersion;
        }

        /* renamed from: component13, reason: from getter */
        private final String getAppLanguage() {
            return this.appLanguage;
        }

        /* renamed from: component14, reason: from getter */
        private final String getAppCurrency() {
            return this.appCurrency;
        }

        /* renamed from: component15, reason: from getter */
        private final boolean getIsRooted() {
            return this.isRooted;
        }

        /* renamed from: component16, reason: from getter */
        private final String getUserId() {
            return this.userId;
        }

        /* renamed from: component17, reason: from getter */
        private final String getUserEmail() {
            return this.userEmail;
        }

        /* renamed from: component18, reason: from getter */
        private final String getUserCountry() {
            return this.userCountry;
        }

        /* renamed from: component19, reason: from getter */
        private final String getShipTo() {
            return this.shipTo;
        }

        /* renamed from: component2, reason: from getter */
        private final String getNetworkCarrier() {
            return this.networkCarrier;
        }

        /* renamed from: component20, reason: from getter */
        private final String getSuggestionText() {
            return this.suggestionText;
        }

        /* renamed from: component21, reason: from getter */
        private final String getSuggestionType() {
            return this.suggestionType;
        }

        /* renamed from: component3, reason: from getter */
        private final boolean getIsVpnEnabled() {
            return this.isVpnEnabled;
        }

        /* renamed from: component4, reason: from getter */
        private final String getDeviceModel() {
            return this.deviceModel;
        }

        /* renamed from: component5, reason: from getter */
        private final String getDeviceOsVersion() {
            return this.deviceOsVersion;
        }

        /* renamed from: component6, reason: from getter */
        private final String getDeviceId() {
            return this.deviceId;
        }

        /* renamed from: component7, reason: from getter */
        private final String getDeviceMemoryTotal() {
            return this.deviceMemoryTotal;
        }

        /* renamed from: component8, reason: from getter */
        private final String getDeviceMemoryFree() {
            return this.deviceMemoryFree;
        }

        /* renamed from: component9, reason: from getter */
        private final String getDeviceScreenResolution() {
            return this.deviceScreenResolution;
        }

        public static /* synthetic */ Parameters copy$default(Parameters parameters, String str, String str2, boolean z11, String str3, String str4, String str5, String str6, String str7, String str8, boolean z12, boolean z13, String str9, String str10, String str11, boolean z14, String str12, String str13, String str14, String str15, String str16, String str17, int i11, Object obj) {
            String str18;
            String str19;
            String str20 = (i11 & 1) != 0 ? parameters.networkType : str;
            String str21 = (i11 & 2) != 0 ? parameters.networkCarrier : str2;
            boolean z15 = (i11 & 4) != 0 ? parameters.isVpnEnabled : z11;
            String str22 = (i11 & 8) != 0 ? parameters.deviceModel : str3;
            String str23 = (i11 & 16) != 0 ? parameters.deviceOsVersion : str4;
            String str24 = (i11 & 32) != 0 ? parameters.deviceId : str5;
            String str25 = (i11 & 64) != 0 ? parameters.deviceMemoryTotal : str6;
            String str26 = (i11 & 128) != 0 ? parameters.deviceMemoryFree : str7;
            String str27 = (i11 & 256) != 0 ? parameters.deviceScreenResolution : str8;
            boolean z16 = (i11 & 512) != 0 ? parameters.deviceSystemDarkTheme : z12;
            boolean z17 = (i11 & 1024) != 0 ? parameters.isNotificationEnabled : z13;
            String str28 = (i11 & 2048) != 0 ? parameters.appVersion : str9;
            String str29 = (i11 & 4096) != 0 ? parameters.appLanguage : str10;
            String str30 = (i11 & 8192) != 0 ? parameters.appCurrency : str11;
            String str31 = str20;
            boolean z18 = (i11 & 16384) != 0 ? parameters.isRooted : z14;
            String str32 = (i11 & 32768) != 0 ? parameters.userId : str12;
            String str33 = (i11 & 65536) != 0 ? parameters.userEmail : str13;
            String str34 = (i11 & 131072) != 0 ? parameters.userCountry : str14;
            String str35 = (i11 & 262144) != 0 ? parameters.shipTo : str15;
            String str36 = (i11 & 524288) != 0 ? parameters.suggestionText : str16;
            if ((i11 & UCCore.VERIFY_POLICY_WITH_MD5) != 0) {
                str19 = str36;
                str18 = parameters.suggestionType;
            } else {
                str18 = str17;
                str19 = str36;
            }
            return parameters.copy(str31, str21, z15, str22, str23, str24, str25, str26, str27, z16, z17, str28, str29, str30, z18, str32, str33, str34, str35, str19, str18);
        }

        @NotNull
        public final Parameters copy(@NotNull String networkType, @Nullable String networkCarrier, boolean isVpnEnabled, @NotNull String deviceModel, @NotNull String deviceOsVersion, @NotNull String deviceId, @NotNull String deviceMemoryTotal, @NotNull String deviceMemoryFree, @NotNull String deviceScreenResolution, boolean deviceSystemDarkTheme, boolean isNotificationEnabled, @NotNull String appVersion, @NotNull String appLanguage, @NotNull String appCurrency, boolean isRooted, @Nullable String userId, @Nullable String userEmail, @NotNull String userCountry, @NotNull String shipTo, @Nullable String suggestionText, @NotNull String suggestionType) {
            Intrinsics.checkNotNullParameter(networkType, "networkType");
            Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
            Intrinsics.checkNotNullParameter(deviceOsVersion, "deviceOsVersion");
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            Intrinsics.checkNotNullParameter(deviceMemoryTotal, "deviceMemoryTotal");
            Intrinsics.checkNotNullParameter(deviceMemoryFree, "deviceMemoryFree");
            Intrinsics.checkNotNullParameter(deviceScreenResolution, "deviceScreenResolution");
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            Intrinsics.checkNotNullParameter(appLanguage, "appLanguage");
            Intrinsics.checkNotNullParameter(appCurrency, "appCurrency");
            Intrinsics.checkNotNullParameter(userCountry, "userCountry");
            Intrinsics.checkNotNullParameter(shipTo, "shipTo");
            Intrinsics.checkNotNullParameter(suggestionType, "suggestionType");
            return new Parameters(networkType, networkCarrier, isVpnEnabled, deviceModel, deviceOsVersion, deviceId, deviceMemoryTotal, deviceMemoryFree, deviceScreenResolution, deviceSystemDarkTheme, isNotificationEnabled, appVersion, appLanguage, appCurrency, isRooted, userId, userEmail, userCountry, shipTo, suggestionText, suggestionType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Parameters)) {
                return false;
            }
            Parameters parameters = (Parameters) other;
            return Intrinsics.areEqual(this.networkType, parameters.networkType) && Intrinsics.areEqual(this.networkCarrier, parameters.networkCarrier) && this.isVpnEnabled == parameters.isVpnEnabled && Intrinsics.areEqual(this.deviceModel, parameters.deviceModel) && Intrinsics.areEqual(this.deviceOsVersion, parameters.deviceOsVersion) && Intrinsics.areEqual(this.deviceId, parameters.deviceId) && Intrinsics.areEqual(this.deviceMemoryTotal, parameters.deviceMemoryTotal) && Intrinsics.areEqual(this.deviceMemoryFree, parameters.deviceMemoryFree) && Intrinsics.areEqual(this.deviceScreenResolution, parameters.deviceScreenResolution) && this.deviceSystemDarkTheme == parameters.deviceSystemDarkTheme && this.isNotificationEnabled == parameters.isNotificationEnabled && Intrinsics.areEqual(this.appVersion, parameters.appVersion) && Intrinsics.areEqual(this.appLanguage, parameters.appLanguage) && Intrinsics.areEqual(this.appCurrency, parameters.appCurrency) && this.isRooted == parameters.isRooted && Intrinsics.areEqual(this.userId, parameters.userId) && Intrinsics.areEqual(this.userEmail, parameters.userEmail) && Intrinsics.areEqual(this.userCountry, parameters.userCountry) && Intrinsics.areEqual(this.shipTo, parameters.shipTo) && Intrinsics.areEqual(this.suggestionText, parameters.suggestionText) && Intrinsics.areEqual(this.suggestionType, parameters.suggestionType);
        }

        public int hashCode() {
            int iHashCode = this.networkType.hashCode() * 31;
            String str = this.networkCarrier;
            int iHashCode2 = (((((((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + AbstractC2394o.m11299a(this.isVpnEnabled)) * 31) + this.deviceModel.hashCode()) * 31) + this.deviceOsVersion.hashCode()) * 31) + this.deviceId.hashCode()) * 31) + this.deviceMemoryTotal.hashCode()) * 31) + this.deviceMemoryFree.hashCode()) * 31) + this.deviceScreenResolution.hashCode()) * 31) + AbstractC2394o.m11299a(this.deviceSystemDarkTheme)) * 31) + AbstractC2394o.m11299a(this.isNotificationEnabled)) * 31) + this.appVersion.hashCode()) * 31) + this.appLanguage.hashCode()) * 31) + this.appCurrency.hashCode()) * 31) + AbstractC2394o.m11299a(this.isRooted)) * 31;
            String str2 = this.userId;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.userEmail;
            int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.userCountry.hashCode()) * 31) + this.shipTo.hashCode()) * 31;
            String str4 = this.suggestionText;
            return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.suggestionType.hashCode();
        }

        @NotNull
        public String toString() {
            return "Parameters(networkType=" + this.networkType + ", networkCarrier=" + this.networkCarrier + ", isVpnEnabled=" + this.isVpnEnabled + ", deviceModel=" + this.deviceModel + ", deviceOsVersion=" + this.deviceOsVersion + ", deviceId=" + this.deviceId + ", deviceMemoryTotal=" + this.deviceMemoryTotal + ", deviceMemoryFree=" + this.deviceMemoryFree + ", deviceScreenResolution=" + this.deviceScreenResolution + ", deviceSystemDarkTheme=" + this.deviceSystemDarkTheme + ", isNotificationEnabled=" + this.isNotificationEnabled + ", appVersion=" + this.appVersion + ", appLanguage=" + this.appLanguage + ", appCurrency=" + this.appCurrency + ", isRooted=" + this.isRooted + ", userId=" + this.userId + ", userEmail=" + this.userEmail + ", userCountry=" + this.userCountry + ", shipTo=" + this.shipTo + ", suggestionText=" + this.suggestionText + ", suggestionType=" + this.suggestionType + ")";
        }
    }

    public AddFeedbackRequestBody(@NotNull Parameters parameters, @Nullable List<Integer> list) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.parameters = parameters;
        this.attachmentIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddFeedbackRequestBody copy$default(AddFeedbackRequestBody addFeedbackRequestBody, Parameters parameters, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            parameters = addFeedbackRequestBody.parameters;
        }
        if ((i11 & 2) != 0) {
            list = addFeedbackRequestBody.attachmentIds;
        }
        return addFeedbackRequestBody.copy(parameters, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Parameters getParameters() {
        return this.parameters;
    }

    @Nullable
    public final List<Integer> component2() {
        return this.attachmentIds;
    }

    @NotNull
    public final AddFeedbackRequestBody copy(@NotNull Parameters parameters, @Nullable List<Integer> attachmentIds) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return new AddFeedbackRequestBody(parameters, attachmentIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddFeedbackRequestBody)) {
            return false;
        }
        AddFeedbackRequestBody addFeedbackRequestBody = (AddFeedbackRequestBody) other;
        return Intrinsics.areEqual(this.parameters, addFeedbackRequestBody.parameters) && Intrinsics.areEqual(this.attachmentIds, addFeedbackRequestBody.attachmentIds);
    }

    @Nullable
    public final List<Integer> getAttachmentIds() {
        return this.attachmentIds;
    }

    @NotNull
    public final Parameters getParameters() {
        return this.parameters;
    }

    public int hashCode() {
        int iHashCode = this.parameters.hashCode() * 31;
        List<Integer> list = this.attachmentIds;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "AddFeedbackRequestBody(parameters=" + this.parameters + ", attachmentIds=" + this.attachmentIds + ")";
    }
}
