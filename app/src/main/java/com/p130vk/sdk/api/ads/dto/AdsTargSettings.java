package com.p130vk.sdk.api.ads.dto;

import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import com.p130vk.sdk.api.base.dto.BasePropertyExists;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bO\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0085\u0003\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010'J\u0010\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010P\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010\\\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010!HÆ\u0003J\u0010\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010i\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010l\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\bHÆ\u0003J\u008e\u0003\u0010n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010oJ\u0013\u0010p\u001a\u00020q2\b\u0010r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010s\u001a\u00020\u0003HÖ\u0001J\t\u0010t\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\b+\u0010)R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\b/\u0010)R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\b0\u0010)R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010-R\u0018\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010-R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\b3\u0010)R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010-R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010-R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\b6\u0010)R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010-R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010-R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010-R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010-R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010-R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010-R\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\b?\u0010)R\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\b@\u0010)R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010-R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010-R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010-R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010-R\u0018\u0010 \u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u001a\u0010\"\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\bI\u0010)R\u001a\u0010#\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\bJ\u0010)R\u0018\u0010$\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010-R\u0018\u0010%\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010-R\u0018\u0010&\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010-¨\u0006u"}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsTargSettings;", "", "id", "", "campaignId", "ageFrom", "ageTo", "apps", "", "appsNot", "birthday", "cities", "citiesNot", "country", "districts", "groups", "interestCategories", "interests", "paying", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "positions", "religions", "retargetingGroups", "retargetingGroupsNot", "schoolFrom", "schoolTo", "schools", "sex", "Lcom/vk/sdk/api/ads/dto/AdsCriteriaSex;", "stations", "statuses", "streets", "travellers", "Lcom/vk/sdk/api/base/dto/BasePropertyExists;", "uniFrom", "uniTo", "userBrowsers", "userDevices", "userOs", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/vk/sdk/api/ads/dto/AdsCriteriaSex;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BasePropertyExists;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAgeFrom", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAgeTo", "getApps", "()Ljava/lang/String;", "getAppsNot", "getBirthday", "getCampaignId", "getCities", "getCitiesNot", "getCountry", "getDistricts", "getGroups", "getId", "getInterestCategories", "getInterests", "getPaying", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getPositions", "getReligions", "getRetargetingGroups", "getRetargetingGroupsNot", "getSchoolFrom", "getSchoolTo", "getSchools", "getSex", "()Lcom/vk/sdk/api/ads/dto/AdsCriteriaSex;", "getStations", "getStatuses", "getStreets", "getTravellers", "()Lcom/vk/sdk/api/base/dto/BasePropertyExists;", "getUniFrom", "getUniTo", "getUserBrowsers", "getUserDevices", "getUserOs", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/vk/sdk/api/ads/dto/AdsCriteriaSex;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BasePropertyExists;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/vk/sdk/api/ads/dto/AdsTargSettings;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AdsTargSettings {

    @SerializedName("age_from")
    @Nullable
    private final Integer ageFrom;

    @SerializedName("age_to")
    @Nullable
    private final Integer ageTo;

    @SerializedName("apps")
    @Nullable
    private final String apps;

    @SerializedName("apps_not")
    @Nullable
    private final String appsNot;

    @SerializedName("birthday")
    @Nullable
    private final Integer birthday;

    @SerializedName("campaign_id")
    @Nullable
    private final Integer campaignId;

    @SerializedName("cities")
    @Nullable
    private final String cities;

    @SerializedName("cities_not")
    @Nullable
    private final String citiesNot;

    @SerializedName("country")
    @Nullable
    private final Integer country;

    @SerializedName("districts")
    @Nullable
    private final String districts;

    @SerializedName("groups")
    @Nullable
    private final String groups;

    @SerializedName("id")
    @Nullable
    private final Integer id;

    @SerializedName("interest_categories")
    @Nullable
    private final String interestCategories;

    @SerializedName("interests")
    @Nullable
    private final String interests;

    @SerializedName("paying")
    @Nullable
    private final BaseBoolInt paying;

    @SerializedName("positions")
    @Nullable
    private final String positions;

    @SerializedName("religions")
    @Nullable
    private final String religions;

    @SerializedName("retargeting_groups")
    @Nullable
    private final String retargetingGroups;

    @SerializedName("retargeting_groups_not")
    @Nullable
    private final String retargetingGroupsNot;

    @SerializedName("school_from")
    @Nullable
    private final Integer schoolFrom;

    @SerializedName("school_to")
    @Nullable
    private final Integer schoolTo;

    @SerializedName("schools")
    @Nullable
    private final String schools;

    @SerializedName("sex")
    @Nullable
    private final AdsCriteriaSex sex;

    @SerializedName("stations")
    @Nullable
    private final String stations;

    @SerializedName("statuses")
    @Nullable
    private final String statuses;

    @SerializedName("streets")
    @Nullable
    private final String streets;

    @SerializedName("travellers")
    @Nullable
    private final BasePropertyExists travellers;

    @SerializedName("uni_from")
    @Nullable
    private final Integer uniFrom;

    @SerializedName("uni_to")
    @Nullable
    private final Integer uniTo;

    @SerializedName("user_browsers")
    @Nullable
    private final String userBrowsers;

    @SerializedName("user_devices")
    @Nullable
    private final String userDevices;

    @SerializedName("user_os")
    @Nullable
    private final String userOs;

    public AdsTargSettings() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null);
    }

    public static /* synthetic */ AdsTargSettings copy$default(AdsTargSettings adsTargSettings, Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, Integer num5, String str3, String str4, Integer num6, String str5, String str6, String str7, String str8, BaseBoolInt baseBoolInt, String str9, String str10, String str11, String str12, Integer num7, Integer num8, String str13, AdsCriteriaSex adsCriteriaSex, String str14, String str15, String str16, BasePropertyExists basePropertyExists, Integer num9, Integer num10, String str17, String str18, String str19, int i11, Object obj) {
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        Integer num11;
        Integer num12;
        String str26;
        AdsCriteriaSex adsCriteriaSex2;
        String str27;
        String str28;
        String str29;
        BasePropertyExists basePropertyExists2;
        Integer num13;
        Integer num14;
        String str30;
        BaseBoolInt baseBoolInt2;
        Integer num15;
        Integer num16;
        Integer num17;
        String str31;
        String str32;
        Integer num18;
        String str33;
        String str34;
        Integer num19;
        String str35;
        String str36;
        String str37;
        String str38;
        Integer num20 = (i11 & 1) != 0 ? adsTargSettings.id : num;
        Integer num21 = (i11 & 2) != 0 ? adsTargSettings.campaignId : num2;
        Integer num22 = (i11 & 4) != 0 ? adsTargSettings.ageFrom : num3;
        Integer num23 = (i11 & 8) != 0 ? adsTargSettings.ageTo : num4;
        String str39 = (i11 & 16) != 0 ? adsTargSettings.apps : str;
        String str40 = (i11 & 32) != 0 ? adsTargSettings.appsNot : str2;
        Integer num24 = (i11 & 64) != 0 ? adsTargSettings.birthday : num5;
        String str41 = (i11 & 128) != 0 ? adsTargSettings.cities : str3;
        String str42 = (i11 & 256) != 0 ? adsTargSettings.citiesNot : str4;
        Integer num25 = (i11 & 512) != 0 ? adsTargSettings.country : num6;
        String str43 = (i11 & 1024) != 0 ? adsTargSettings.districts : str5;
        String str44 = (i11 & 2048) != 0 ? adsTargSettings.groups : str6;
        String str45 = (i11 & 4096) != 0 ? adsTargSettings.interestCategories : str7;
        String str46 = (i11 & 8192) != 0 ? adsTargSettings.interests : str8;
        Integer num26 = num20;
        BaseBoolInt baseBoolInt3 = (i11 & 16384) != 0 ? adsTargSettings.paying : baseBoolInt;
        String str47 = (i11 & 32768) != 0 ? adsTargSettings.positions : str9;
        String str48 = (i11 & 65536) != 0 ? adsTargSettings.religions : str10;
        String str49 = (i11 & 131072) != 0 ? adsTargSettings.retargetingGroups : str11;
        String str50 = (i11 & 262144) != 0 ? adsTargSettings.retargetingGroupsNot : str12;
        Integer num27 = (i11 & 524288) != 0 ? adsTargSettings.schoolFrom : num7;
        Integer num28 = (i11 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? adsTargSettings.schoolTo : num8;
        String str51 = (i11 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? adsTargSettings.schools : str13;
        AdsCriteriaSex adsCriteriaSex3 = (i11 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? adsTargSettings.sex : adsCriteriaSex;
        String str52 = (i11 & 8388608) != 0 ? adsTargSettings.stations : str14;
        String str53 = (i11 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0 ? adsTargSettings.statuses : str15;
        String str54 = (i11 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? adsTargSettings.streets : str16;
        BasePropertyExists basePropertyExists3 = (i11 & 67108864) != 0 ? adsTargSettings.travellers : basePropertyExists;
        Integer num29 = (i11 & 134217728) != 0 ? adsTargSettings.uniFrom : num9;
        Integer num30 = (i11 & 268435456) != 0 ? adsTargSettings.uniTo : num10;
        String str55 = (i11 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 ? adsTargSettings.userBrowsers : str17;
        String str56 = (i11 & UCCore.VERIFY_POLICY_QUICK) != 0 ? adsTargSettings.userDevices : str18;
        if ((i11 & Integer.MIN_VALUE) != 0) {
            str21 = str56;
            str20 = adsTargSettings.userOs;
            str23 = str48;
            str24 = str49;
            str25 = str50;
            num11 = num27;
            num12 = num28;
            str26 = str51;
            adsCriteriaSex2 = adsCriteriaSex3;
            str27 = str52;
            str28 = str53;
            str29 = str54;
            basePropertyExists2 = basePropertyExists3;
            num13 = num29;
            num14 = num30;
            str30 = str55;
            baseBoolInt2 = baseBoolInt3;
            num15 = num21;
            num16 = num22;
            num17 = num23;
            str31 = str39;
            str32 = str40;
            num18 = num24;
            str33 = str41;
            str34 = str42;
            num19 = num25;
            str35 = str43;
            str36 = str44;
            str37 = str45;
            str38 = str46;
            str22 = str47;
        } else {
            str20 = str19;
            str21 = str56;
            str22 = str47;
            str23 = str48;
            str24 = str49;
            str25 = str50;
            num11 = num27;
            num12 = num28;
            str26 = str51;
            adsCriteriaSex2 = adsCriteriaSex3;
            str27 = str52;
            str28 = str53;
            str29 = str54;
            basePropertyExists2 = basePropertyExists3;
            num13 = num29;
            num14 = num30;
            str30 = str55;
            baseBoolInt2 = baseBoolInt3;
            num15 = num21;
            num16 = num22;
            num17 = num23;
            str31 = str39;
            str32 = str40;
            num18 = num24;
            str33 = str41;
            str34 = str42;
            num19 = num25;
            str35 = str43;
            str36 = str44;
            str37 = str45;
            str38 = str46;
        }
        return adsTargSettings.copy(num26, num15, num16, num17, str31, str32, num18, str33, str34, num19, str35, str36, str37, str38, baseBoolInt2, str22, str23, str24, str25, num11, num12, str26, adsCriteriaSex2, str27, str28, str29, basePropertyExists2, num13, num14, str30, str21, str20);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Integer getCountry() {
        return this.country;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getDistricts() {
        return this.districts;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getGroups() {
        return this.groups;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getInterestCategories() {
        return this.interestCategories;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getInterests() {
        return this.interests;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final BaseBoolInt getPaying() {
        return this.paying;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getPositions() {
        return this.positions;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final String getReligions() {
        return this.religions;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final String getRetargetingGroups() {
        return this.retargetingGroups;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final String getRetargetingGroupsNot() {
        return this.retargetingGroupsNot;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getCampaignId() {
        return this.campaignId;
    }

    @Nullable
    /* renamed from: component20, reason: from getter */
    public final Integer getSchoolFrom() {
        return this.schoolFrom;
    }

    @Nullable
    /* renamed from: component21, reason: from getter */
    public final Integer getSchoolTo() {
        return this.schoolTo;
    }

    @Nullable
    /* renamed from: component22, reason: from getter */
    public final String getSchools() {
        return this.schools;
    }

    @Nullable
    /* renamed from: component23, reason: from getter */
    public final AdsCriteriaSex getSex() {
        return this.sex;
    }

    @Nullable
    /* renamed from: component24, reason: from getter */
    public final String getStations() {
        return this.stations;
    }

    @Nullable
    /* renamed from: component25, reason: from getter */
    public final String getStatuses() {
        return this.statuses;
    }

    @Nullable
    /* renamed from: component26, reason: from getter */
    public final String getStreets() {
        return this.streets;
    }

    @Nullable
    /* renamed from: component27, reason: from getter */
    public final BasePropertyExists getTravellers() {
        return this.travellers;
    }

    @Nullable
    /* renamed from: component28, reason: from getter */
    public final Integer getUniFrom() {
        return this.uniFrom;
    }

    @Nullable
    /* renamed from: component29, reason: from getter */
    public final Integer getUniTo() {
        return this.uniTo;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getAgeFrom() {
        return this.ageFrom;
    }

    @Nullable
    /* renamed from: component30, reason: from getter */
    public final String getUserBrowsers() {
        return this.userBrowsers;
    }

    @Nullable
    /* renamed from: component31, reason: from getter */
    public final String getUserDevices() {
        return this.userDevices;
    }

    @Nullable
    /* renamed from: component32, reason: from getter */
    public final String getUserOs() {
        return this.userOs;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getAgeTo() {
        return this.ageTo;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getApps() {
        return this.apps;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getAppsNot() {
        return this.appsNot;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getBirthday() {
        return this.birthday;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getCities() {
        return this.cities;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getCitiesNot() {
        return this.citiesNot;
    }

    @NotNull
    public final AdsTargSettings copy(@Nullable Integer id2, @Nullable Integer campaignId, @Nullable Integer ageFrom, @Nullable Integer ageTo, @Nullable String apps, @Nullable String appsNot, @Nullable Integer birthday, @Nullable String cities, @Nullable String citiesNot, @Nullable Integer country, @Nullable String districts, @Nullable String groups, @Nullable String interestCategories, @Nullable String interests, @Nullable BaseBoolInt paying, @Nullable String positions, @Nullable String religions, @Nullable String retargetingGroups, @Nullable String retargetingGroupsNot, @Nullable Integer schoolFrom, @Nullable Integer schoolTo, @Nullable String schools, @Nullable AdsCriteriaSex sex, @Nullable String stations, @Nullable String statuses, @Nullable String streets, @Nullable BasePropertyExists travellers, @Nullable Integer uniFrom, @Nullable Integer uniTo, @Nullable String userBrowsers, @Nullable String userDevices, @Nullable String userOs) {
        return new AdsTargSettings(id2, campaignId, ageFrom, ageTo, apps, appsNot, birthday, cities, citiesNot, country, districts, groups, interestCategories, interests, paying, positions, religions, retargetingGroups, retargetingGroupsNot, schoolFrom, schoolTo, schools, sex, stations, statuses, streets, travellers, uniFrom, uniTo, userBrowsers, userDevices, userOs);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdsTargSettings)) {
            return false;
        }
        AdsTargSettings adsTargSettings = (AdsTargSettings) other;
        return Intrinsics.areEqual(this.id, adsTargSettings.id) && Intrinsics.areEqual(this.campaignId, adsTargSettings.campaignId) && Intrinsics.areEqual(this.ageFrom, adsTargSettings.ageFrom) && Intrinsics.areEqual(this.ageTo, adsTargSettings.ageTo) && Intrinsics.areEqual(this.apps, adsTargSettings.apps) && Intrinsics.areEqual(this.appsNot, adsTargSettings.appsNot) && Intrinsics.areEqual(this.birthday, adsTargSettings.birthday) && Intrinsics.areEqual(this.cities, adsTargSettings.cities) && Intrinsics.areEqual(this.citiesNot, adsTargSettings.citiesNot) && Intrinsics.areEqual(this.country, adsTargSettings.country) && Intrinsics.areEqual(this.districts, adsTargSettings.districts) && Intrinsics.areEqual(this.groups, adsTargSettings.groups) && Intrinsics.areEqual(this.interestCategories, adsTargSettings.interestCategories) && Intrinsics.areEqual(this.interests, adsTargSettings.interests) && this.paying == adsTargSettings.paying && Intrinsics.areEqual(this.positions, adsTargSettings.positions) && Intrinsics.areEqual(this.religions, adsTargSettings.religions) && Intrinsics.areEqual(this.retargetingGroups, adsTargSettings.retargetingGroups) && Intrinsics.areEqual(this.retargetingGroupsNot, adsTargSettings.retargetingGroupsNot) && Intrinsics.areEqual(this.schoolFrom, adsTargSettings.schoolFrom) && Intrinsics.areEqual(this.schoolTo, adsTargSettings.schoolTo) && Intrinsics.areEqual(this.schools, adsTargSettings.schools) && this.sex == adsTargSettings.sex && Intrinsics.areEqual(this.stations, adsTargSettings.stations) && Intrinsics.areEqual(this.statuses, adsTargSettings.statuses) && Intrinsics.areEqual(this.streets, adsTargSettings.streets) && this.travellers == adsTargSettings.travellers && Intrinsics.areEqual(this.uniFrom, adsTargSettings.uniFrom) && Intrinsics.areEqual(this.uniTo, adsTargSettings.uniTo) && Intrinsics.areEqual(this.userBrowsers, adsTargSettings.userBrowsers) && Intrinsics.areEqual(this.userDevices, adsTargSettings.userDevices) && Intrinsics.areEqual(this.userOs, adsTargSettings.userOs);
    }

    @Nullable
    public final Integer getAgeFrom() {
        return this.ageFrom;
    }

    @Nullable
    public final Integer getAgeTo() {
        return this.ageTo;
    }

    @Nullable
    public final String getApps() {
        return this.apps;
    }

    @Nullable
    public final String getAppsNot() {
        return this.appsNot;
    }

    @Nullable
    public final Integer getBirthday() {
        return this.birthday;
    }

    @Nullable
    public final Integer getCampaignId() {
        return this.campaignId;
    }

    @Nullable
    public final String getCities() {
        return this.cities;
    }

    @Nullable
    public final String getCitiesNot() {
        return this.citiesNot;
    }

    @Nullable
    public final Integer getCountry() {
        return this.country;
    }

    @Nullable
    public final String getDistricts() {
        return this.districts;
    }

    @Nullable
    public final String getGroups() {
        return this.groups;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    public final String getInterestCategories() {
        return this.interestCategories;
    }

    @Nullable
    public final String getInterests() {
        return this.interests;
    }

    @Nullable
    public final BaseBoolInt getPaying() {
        return this.paying;
    }

    @Nullable
    public final String getPositions() {
        return this.positions;
    }

    @Nullable
    public final String getReligions() {
        return this.religions;
    }

    @Nullable
    public final String getRetargetingGroups() {
        return this.retargetingGroups;
    }

    @Nullable
    public final String getRetargetingGroupsNot() {
        return this.retargetingGroupsNot;
    }

    @Nullable
    public final Integer getSchoolFrom() {
        return this.schoolFrom;
    }

    @Nullable
    public final Integer getSchoolTo() {
        return this.schoolTo;
    }

    @Nullable
    public final String getSchools() {
        return this.schools;
    }

    @Nullable
    public final AdsCriteriaSex getSex() {
        return this.sex;
    }

    @Nullable
    public final String getStations() {
        return this.stations;
    }

    @Nullable
    public final String getStatuses() {
        return this.statuses;
    }

    @Nullable
    public final String getStreets() {
        return this.streets;
    }

    @Nullable
    public final BasePropertyExists getTravellers() {
        return this.travellers;
    }

    @Nullable
    public final Integer getUniFrom() {
        return this.uniFrom;
    }

    @Nullable
    public final Integer getUniTo() {
        return this.uniTo;
    }

    @Nullable
    public final String getUserBrowsers() {
        return this.userBrowsers;
    }

    @Nullable
    public final String getUserDevices() {
        return this.userDevices;
    }

    @Nullable
    public final String getUserOs() {
        return this.userOs;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.campaignId;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.ageFrom;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.ageTo;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.apps;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.appsNot;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num5 = this.birthday;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str3 = this.cities;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.citiesNot;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num6 = this.country;
        int iHashCode10 = (iHashCode9 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str5 = this.districts;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.groups;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.interestCategories;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.interests;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        BaseBoolInt baseBoolInt = this.paying;
        int iHashCode15 = (iHashCode14 + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
        String str9 = this.positions;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.religions;
        int iHashCode17 = (iHashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.retargetingGroups;
        int iHashCode18 = (iHashCode17 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.retargetingGroupsNot;
        int iHashCode19 = (iHashCode18 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Integer num7 = this.schoolFrom;
        int iHashCode20 = (iHashCode19 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.schoolTo;
        int iHashCode21 = (iHashCode20 + (num8 == null ? 0 : num8.hashCode())) * 31;
        String str13 = this.schools;
        int iHashCode22 = (iHashCode21 + (str13 == null ? 0 : str13.hashCode())) * 31;
        AdsCriteriaSex adsCriteriaSex = this.sex;
        int iHashCode23 = (iHashCode22 + (adsCriteriaSex == null ? 0 : adsCriteriaSex.hashCode())) * 31;
        String str14 = this.stations;
        int iHashCode24 = (iHashCode23 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.statuses;
        int iHashCode25 = (iHashCode24 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.streets;
        int iHashCode26 = (iHashCode25 + (str16 == null ? 0 : str16.hashCode())) * 31;
        BasePropertyExists basePropertyExists = this.travellers;
        int iHashCode27 = (iHashCode26 + (basePropertyExists == null ? 0 : basePropertyExists.hashCode())) * 31;
        Integer num9 = this.uniFrom;
        int iHashCode28 = (iHashCode27 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.uniTo;
        int iHashCode29 = (iHashCode28 + (num10 == null ? 0 : num10.hashCode())) * 31;
        String str17 = this.userBrowsers;
        int iHashCode30 = (iHashCode29 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.userDevices;
        int iHashCode31 = (iHashCode30 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.userOs;
        return iHashCode31 + (str19 != null ? str19.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdsTargSettings(id=" + this.id + ", campaignId=" + this.campaignId + ", ageFrom=" + this.ageFrom + ", ageTo=" + this.ageTo + ", apps=" + this.apps + ", appsNot=" + this.appsNot + ", birthday=" + this.birthday + ", cities=" + this.cities + ", citiesNot=" + this.citiesNot + ", country=" + this.country + ", districts=" + this.districts + ", groups=" + this.groups + ", interestCategories=" + this.interestCategories + ", interests=" + this.interests + ", paying=" + this.paying + ", positions=" + this.positions + ", religions=" + this.religions + ", retargetingGroups=" + this.retargetingGroups + ", retargetingGroupsNot=" + this.retargetingGroupsNot + ", schoolFrom=" + this.schoolFrom + ", schoolTo=" + this.schoolTo + ", schools=" + this.schools + ", sex=" + this.sex + ", stations=" + this.stations + ", statuses=" + this.statuses + ", streets=" + this.streets + ", travellers=" + this.travellers + ", uniFrom=" + this.uniFrom + ", uniTo=" + this.uniTo + ", userBrowsers=" + this.userBrowsers + ", userDevices=" + this.userDevices + ", userOs=" + this.userOs + ")";
    }

    public AdsTargSettings(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable String str, @Nullable String str2, @Nullable Integer num5, @Nullable String str3, @Nullable String str4, @Nullable Integer num6, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable BaseBoolInt baseBoolInt, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable Integer num7, @Nullable Integer num8, @Nullable String str13, @Nullable AdsCriteriaSex adsCriteriaSex, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable BasePropertyExists basePropertyExists, @Nullable Integer num9, @Nullable Integer num10, @Nullable String str17, @Nullable String str18, @Nullable String str19) {
        this.id = num;
        this.campaignId = num2;
        this.ageFrom = num3;
        this.ageTo = num4;
        this.apps = str;
        this.appsNot = str2;
        this.birthday = num5;
        this.cities = str3;
        this.citiesNot = str4;
        this.country = num6;
        this.districts = str5;
        this.groups = str6;
        this.interestCategories = str7;
        this.interests = str8;
        this.paying = baseBoolInt;
        this.positions = str9;
        this.religions = str10;
        this.retargetingGroups = str11;
        this.retargetingGroupsNot = str12;
        this.schoolFrom = num7;
        this.schoolTo = num8;
        this.schools = str13;
        this.sex = adsCriteriaSex;
        this.stations = str14;
        this.statuses = str15;
        this.streets = str16;
        this.travellers = basePropertyExists;
        this.uniFrom = num9;
        this.uniTo = num10;
        this.userBrowsers = str17;
        this.userDevices = str18;
        this.userOs = str19;
    }

    public /* synthetic */ AdsTargSettings(Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, Integer num5, String str3, String str4, Integer num6, String str5, String str6, String str7, String str8, BaseBoolInt baseBoolInt, String str9, String str10, String str11, String str12, Integer num7, Integer num8, String str13, AdsCriteriaSex adsCriteriaSex, String str14, String str15, String str16, BasePropertyExists basePropertyExists, Integer num9, Integer num10, String str17, String str18, String str19, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : num2, (i11 & 4) != 0 ? null : num3, (i11 & 8) != 0 ? null : num4, (i11 & 16) != 0 ? null : str, (i11 & 32) != 0 ? null : str2, (i11 & 64) != 0 ? null : num5, (i11 & 128) != 0 ? null : str3, (i11 & 256) != 0 ? null : str4, (i11 & 512) != 0 ? null : num6, (i11 & 1024) != 0 ? null : str5, (i11 & 2048) != 0 ? null : str6, (i11 & 4096) != 0 ? null : str7, (i11 & 8192) != 0 ? null : str8, (i11 & 16384) != 0 ? null : baseBoolInt, (i11 & 32768) != 0 ? null : str9, (i11 & 65536) != 0 ? null : str10, (i11 & 131072) != 0 ? null : str11, (i11 & 262144) != 0 ? null : str12, (i11 & 524288) != 0 ? null : num7, (i11 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? null : num8, (i11 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? null : str13, (i11 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? null : adsCriteriaSex, (i11 & 8388608) != 0 ? null : str14, (i11 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0 ? null : str15, (i11 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? null : str16, (i11 & 67108864) != 0 ? null : basePropertyExists, (i11 & 134217728) != 0 ? null : num9, (i11 & 268435456) != 0 ? null : num10, (i11 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 ? null : str17, (i11 & UCCore.VERIFY_POLICY_QUICK) != 0 ? null : str18, (i11 & Integer.MIN_VALUE) != 0 ? null : str19);
    }
}
