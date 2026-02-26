package com.p130vk.sdk.api.market.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b7\b\u0086\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u001aJ\t\u00104\u001a\u00020\u0003HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u00106\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010;\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010<\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0007HÆ\u0003J\t\u0010?\u001a\u00020\tHÆ\u0003J\t\u0010@\u001a\u00020\u000bHÆ\u0003J\t\u0010A\u001a\u00020\rHÆ\u0003J\t\u0010B\u001a\u00020\u0007HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0007HÆ\u0003JÌ\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010FJ\u0013\u0010G\u001a\u00020\u00142\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010I\u001a\u00020\tHÖ\u0001J\t\u0010J\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\b\u0013\u0010)R\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010*\u001a\u0004\b\u0018\u0010)R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001cR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001cR\u0016\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001cR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001cR\u001a\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b3\u0010#¨\u0006K"}, m57991d2 = {"Lcom/vk/sdk/api/market/dto/MarketMarketItem;", "", "availability", "Lcom/vk/sdk/api/market/dto/MarketMarketItemAvailability;", "category", "Lcom/vk/sdk/api/market/dto/MarketMarketCategory;", "description", "", "id", "", "ownerId", "Lcom/vk/dto/common/id/UserId;", "price", "Lcom/vk/sdk/api/market/dto/MarketPrice;", ShareConstants.SHARE_TITLE, "accessKey", "buttonTitle", "date", "externalId", "isFavorite", "", "thumbPhoto", "url", "variantsGroupingId", "isMainVariant", "sku", "(Lcom/vk/sdk/api/market/dto/MarketMarketItemAvailability;Lcom/vk/sdk/api/market/dto/MarketMarketCategory;Ljava/lang/String;ILcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/market/dto/MarketPrice;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)V", "getAccessKey", "()Ljava/lang/String;", "getAvailability", "()Lcom/vk/sdk/api/market/dto/MarketMarketItemAvailability;", "getButtonTitle", "getCategory", "()Lcom/vk/sdk/api/market/dto/MarketMarketCategory;", "getDate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDescription", "getExternalId", "getId", "()I", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getPrice", "()Lcom/vk/sdk/api/market/dto/MarketPrice;", "getSku", "getThumbPhoto", "getTitle", "getUrl", "getVariantsGroupingId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/vk/sdk/api/market/dto/MarketMarketItemAvailability;Lcom/vk/sdk/api/market/dto/MarketMarketCategory;Ljava/lang/String;ILcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/market/dto/MarketPrice;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/vk/sdk/api/market/dto/MarketMarketItem;", "equals", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MarketMarketItem {

    @SerializedName("access_key")
    @Nullable
    private final String accessKey;

    @SerializedName("availability")
    @NotNull
    private final MarketMarketItemAvailability availability;

    @SerializedName("button_title")
    @Nullable
    private final String buttonTitle;

    @SerializedName("category")
    @NotNull
    private final MarketMarketCategory category;

    @SerializedName("date")
    @Nullable
    private final Integer date;

    @SerializedName("description")
    @NotNull
    private final String description;

    @SerializedName("external_id")
    @Nullable
    private final String externalId;

    @SerializedName("id")
    private final int id;

    @SerializedName("is_favorite")
    @Nullable
    private final Boolean isFavorite;

    @SerializedName("is_main_variant")
    @Nullable
    private final Boolean isMainVariant;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @NotNull
    private final UserId ownerId;

    @SerializedName("price")
    @NotNull
    private final MarketPrice price;

    @SerializedName("sku")
    @Nullable
    private final String sku;

    @SerializedName("thumb_photo")
    @Nullable
    private final String thumbPhoto;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    @SerializedName("url")
    @Nullable
    private final String url;

    @SerializedName("variants_grouping_id")
    @Nullable
    private final Integer variantsGroupingId;

    public MarketMarketItem(@NotNull MarketMarketItemAvailability availability, @NotNull MarketMarketCategory category, @NotNull String description, int i11, @NotNull UserId ownerId, @NotNull MarketPrice price, @NotNull String title, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @Nullable Boolean bool, @Nullable String str4, @Nullable String str5, @Nullable Integer num2, @Nullable Boolean bool2, @Nullable String str6) {
        Intrinsics.checkNotNullParameter(availability, "availability");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(title, "title");
        this.availability = availability;
        this.category = category;
        this.description = description;
        this.id = i11;
        this.ownerId = ownerId;
        this.price = price;
        this.title = title;
        this.accessKey = str;
        this.buttonTitle = str2;
        this.date = num;
        this.externalId = str3;
        this.isFavorite = bool;
        this.thumbPhoto = str4;
        this.url = str5;
        this.variantsGroupingId = num2;
        this.isMainVariant = bool2;
        this.sku = str6;
    }

    public static /* synthetic */ MarketMarketItem copy$default(MarketMarketItem marketMarketItem, MarketMarketItemAvailability marketMarketItemAvailability, MarketMarketCategory marketMarketCategory, String str, int i11, UserId userId, MarketPrice marketPrice, String str2, String str3, String str4, Integer num, String str5, Boolean bool, String str6, String str7, Integer num2, Boolean bool2, String str8, int i12, Object obj) {
        String str9;
        Boolean bool3;
        MarketMarketItemAvailability marketMarketItemAvailability2;
        MarketMarketItem marketMarketItem2;
        Integer num3;
        MarketMarketCategory marketMarketCategory2;
        String str10;
        int i13;
        UserId userId2;
        MarketPrice marketPrice2;
        String str11;
        String str12;
        String str13;
        Integer num4;
        String str14;
        Boolean bool4;
        String str15;
        String str16;
        MarketMarketItemAvailability marketMarketItemAvailability3 = (i12 & 1) != 0 ? marketMarketItem.availability : marketMarketItemAvailability;
        MarketMarketCategory marketMarketCategory3 = (i12 & 2) != 0 ? marketMarketItem.category : marketMarketCategory;
        String str17 = (i12 & 4) != 0 ? marketMarketItem.description : str;
        int i14 = (i12 & 8) != 0 ? marketMarketItem.id : i11;
        UserId userId3 = (i12 & 16) != 0 ? marketMarketItem.ownerId : userId;
        MarketPrice marketPrice3 = (i12 & 32) != 0 ? marketMarketItem.price : marketPrice;
        String str18 = (i12 & 64) != 0 ? marketMarketItem.title : str2;
        String str19 = (i12 & 128) != 0 ? marketMarketItem.accessKey : str3;
        String str20 = (i12 & 256) != 0 ? marketMarketItem.buttonTitle : str4;
        Integer num5 = (i12 & 512) != 0 ? marketMarketItem.date : num;
        String str21 = (i12 & 1024) != 0 ? marketMarketItem.externalId : str5;
        Boolean bool5 = (i12 & 2048) != 0 ? marketMarketItem.isFavorite : bool;
        String str22 = (i12 & 4096) != 0 ? marketMarketItem.thumbPhoto : str6;
        String str23 = (i12 & 8192) != 0 ? marketMarketItem.url : str7;
        MarketMarketItemAvailability marketMarketItemAvailability4 = marketMarketItemAvailability3;
        Integer num6 = (i12 & 16384) != 0 ? marketMarketItem.variantsGroupingId : num2;
        Boolean bool6 = (i12 & 32768) != 0 ? marketMarketItem.isMainVariant : bool2;
        if ((i12 & 65536) != 0) {
            bool3 = bool6;
            str9 = marketMarketItem.sku;
            num3 = num6;
            marketMarketCategory2 = marketMarketCategory3;
            str10 = str17;
            i13 = i14;
            userId2 = userId3;
            marketPrice2 = marketPrice3;
            str11 = str18;
            str12 = str19;
            str13 = str20;
            num4 = num5;
            str14 = str21;
            bool4 = bool5;
            str15 = str22;
            str16 = str23;
            marketMarketItemAvailability2 = marketMarketItemAvailability4;
            marketMarketItem2 = marketMarketItem;
        } else {
            str9 = str8;
            bool3 = bool6;
            marketMarketItemAvailability2 = marketMarketItemAvailability4;
            marketMarketItem2 = marketMarketItem;
            num3 = num6;
            marketMarketCategory2 = marketMarketCategory3;
            str10 = str17;
            i13 = i14;
            userId2 = userId3;
            marketPrice2 = marketPrice3;
            str11 = str18;
            str12 = str19;
            str13 = str20;
            num4 = num5;
            str14 = str21;
            bool4 = bool5;
            str15 = str22;
            str16 = str23;
        }
        return marketMarketItem2.copy(marketMarketItemAvailability2, marketMarketCategory2, str10, i13, userId2, marketPrice2, str11, str12, str13, num4, str14, bool4, str15, str16, num3, bool3, str9);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final MarketMarketItemAvailability getAvailability() {
        return this.availability;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Integer getDate() {
        return this.date;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getExternalId() {
        return this.externalId;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final Boolean getIsFavorite() {
        return this.isFavorite;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getThumbPhoto() {
        return this.thumbPhoto;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final Integer getVariantsGroupingId() {
        return this.variantsGroupingId;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final Boolean getIsMainVariant() {
        return this.isMainVariant;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final MarketMarketCategory getCategory() {
        return this.category;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component4, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final MarketPrice getPrice() {
        return this.price;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getAccessKey() {
        return this.accessKey;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    @NotNull
    public final MarketMarketItem copy(@NotNull MarketMarketItemAvailability availability, @NotNull MarketMarketCategory category, @NotNull String description, int id2, @NotNull UserId ownerId, @NotNull MarketPrice price, @NotNull String title, @Nullable String accessKey, @Nullable String buttonTitle, @Nullable Integer date, @Nullable String externalId, @Nullable Boolean isFavorite, @Nullable String thumbPhoto, @Nullable String url, @Nullable Integer variantsGroupingId, @Nullable Boolean isMainVariant, @Nullable String sku) {
        Intrinsics.checkNotNullParameter(availability, "availability");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(title, "title");
        return new MarketMarketItem(availability, category, description, id2, ownerId, price, title, accessKey, buttonTitle, date, externalId, isFavorite, thumbPhoto, url, variantsGroupingId, isMainVariant, sku);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketMarketItem)) {
            return false;
        }
        MarketMarketItem marketMarketItem = (MarketMarketItem) other;
        return this.availability == marketMarketItem.availability && Intrinsics.areEqual(this.category, marketMarketItem.category) && Intrinsics.areEqual(this.description, marketMarketItem.description) && this.id == marketMarketItem.id && Intrinsics.areEqual(this.ownerId, marketMarketItem.ownerId) && Intrinsics.areEqual(this.price, marketMarketItem.price) && Intrinsics.areEqual(this.title, marketMarketItem.title) && Intrinsics.areEqual(this.accessKey, marketMarketItem.accessKey) && Intrinsics.areEqual(this.buttonTitle, marketMarketItem.buttonTitle) && Intrinsics.areEqual(this.date, marketMarketItem.date) && Intrinsics.areEqual(this.externalId, marketMarketItem.externalId) && Intrinsics.areEqual(this.isFavorite, marketMarketItem.isFavorite) && Intrinsics.areEqual(this.thumbPhoto, marketMarketItem.thumbPhoto) && Intrinsics.areEqual(this.url, marketMarketItem.url) && Intrinsics.areEqual(this.variantsGroupingId, marketMarketItem.variantsGroupingId) && Intrinsics.areEqual(this.isMainVariant, marketMarketItem.isMainVariant) && Intrinsics.areEqual(this.sku, marketMarketItem.sku);
    }

    @Nullable
    public final String getAccessKey() {
        return this.accessKey;
    }

    @NotNull
    public final MarketMarketItemAvailability getAvailability() {
        return this.availability;
    }

    @Nullable
    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    @NotNull
    public final MarketMarketCategory getCategory() {
        return this.category;
    }

    @Nullable
    public final Integer getDate() {
        return this.date;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getExternalId() {
        return this.externalId;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @NotNull
    public final MarketPrice getPrice() {
        return this.price;
    }

    @Nullable
    public final String getSku() {
        return this.sku;
    }

    @Nullable
    public final String getThumbPhoto() {
        return this.thumbPhoto;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    public final Integer getVariantsGroupingId() {
        return this.variantsGroupingId;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.availability.hashCode() * 31) + this.category.hashCode()) * 31) + this.description.hashCode()) * 31) + this.id) * 31) + this.ownerId.hashCode()) * 31) + this.price.hashCode()) * 31) + this.title.hashCode()) * 31;
        String str = this.accessKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.buttonTitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.date;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.externalId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isFavorite;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.thumbPhoto;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.url;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.variantsGroupingId;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool2 = this.isMainVariant;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str6 = this.sku;
        return iHashCode10 + (str6 != null ? str6.hashCode() : 0);
    }

    @Nullable
    public final Boolean isFavorite() {
        return this.isFavorite;
    }

    @Nullable
    public final Boolean isMainVariant() {
        return this.isMainVariant;
    }

    @NotNull
    public String toString() {
        return "MarketMarketItem(availability=" + this.availability + ", category=" + this.category + ", description=" + this.description + ", id=" + this.id + ", ownerId=" + this.ownerId + ", price=" + this.price + ", title=" + this.title + ", accessKey=" + this.accessKey + ", buttonTitle=" + this.buttonTitle + ", date=" + this.date + ", externalId=" + this.externalId + ", isFavorite=" + this.isFavorite + ", thumbPhoto=" + this.thumbPhoto + ", url=" + this.url + ", variantsGroupingId=" + this.variantsGroupingId + ", isMainVariant=" + this.isMainVariant + ", sku=" + this.sku + ")";
    }

    public /* synthetic */ MarketMarketItem(MarketMarketItemAvailability marketMarketItemAvailability, MarketMarketCategory marketMarketCategory, String str, int i11, UserId userId, MarketPrice marketPrice, String str2, String str3, String str4, Integer num, String str5, Boolean bool, String str6, String str7, Integer num2, Boolean bool2, String str8, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(marketMarketItemAvailability, marketMarketCategory, str, i11, userId, marketPrice, str2, (i12 & 128) != 0 ? null : str3, (i12 & 256) != 0 ? null : str4, (i12 & 512) != 0 ? null : num, (i12 & 1024) != 0 ? null : str5, (i12 & 2048) != 0 ? null : bool, (i12 & 4096) != 0 ? null : str6, (i12 & 8192) != 0 ? null : str7, (i12 & 16384) != 0 ? null : num2, (32768 & i12) != 0 ? null : bool2, (i12 & 65536) != 0 ? null : str8);
    }
}
