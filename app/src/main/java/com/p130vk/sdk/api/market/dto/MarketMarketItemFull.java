package com.p130vk.sdk.api.market.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import com.p130vk.sdk.api.base.dto.BaseLikes;
import com.p130vk.sdk.api.base.dto.BaseLink;
import com.p130vk.sdk.api.base.dto.BaseRepostsInfo;
import com.p130vk.sdk.api.photos.dto.PhotosPhoto;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\bR\b\u0086\b\u0018\u00002\u00020\u0001BÅ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010+J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u0010\u0010Z\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010/J\u0010\u0010[\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010\\\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010^\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010_\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010`\u001a\u00020\u0005HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010d\u001a\u0004\u0018\u00010%HÆ\u0003¢\u0006\u0002\u0010BJ\u000b\u0010e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010g\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010/J\u0010\u0010h\u001a\u0004\u0018\u00010%HÆ\u0003¢\u0006\u0002\u0010BJ\u000b\u0010i\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010j\u001a\u00020\u0007HÆ\u0003J\t\u0010k\u001a\u00020\tHÆ\u0003J\t\u0010l\u001a\u00020\u000bHÆ\u0003J\t\u0010m\u001a\u00020\rHÆ\u0003J\t\u0010n\u001a\u00020\u0007HÆ\u0003J\u0011\u0010o\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010HÆ\u0003J\u0011\u0010p\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010HÆ\u0003JÜ\u0002\u0010q\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010rJ\u0013\u0010s\u001a\u00020%2\b\u0010t\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010u\u001a\u00020\tHÖ\u0001J\t\u0010v\u001a\u00020\u0007HÖ\u0001R\u0018\u0010 \u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001a\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0018\u0010!\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010-R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00107R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u001a\u0010\"\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00100\u001a\u0004\b=\u0010/R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010-R\u0018\u0010#\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010-R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u001a\u0010$\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010C\u001a\u0004\b$\u0010BR\u001a\u0010)\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010C\u001a\u0004\b)\u0010BR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u00102R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0018\u0010*\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010-R\u0018\u0010&\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010-R\u0016\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010-R\u0018\u0010'\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010-R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010-R\u001a\u0010(\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00100\u001a\u0004\bR\u0010/R\u001a\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00100\u001a\u0004\bS\u0010/R\u001a\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00100\u001a\u0004\bT\u0010/¨\u0006w"}, m57991d2 = {"Lcom/vk/sdk/api/market/dto/MarketMarketItemFull;", "", "availability", "Lcom/vk/sdk/api/market/dto/MarketMarketItemAvailability;", "category", "Lcom/vk/sdk/api/market/dto/MarketMarketCategory;", "description", "", "id", "", "ownerId", "Lcom/vk/dto/common/id/UserId;", "price", "Lcom/vk/sdk/api/market/dto/MarketPrice;", ShareConstants.SHARE_TITLE, "albumsIds", "", "photos", "Lcom/vk/sdk/api/photos/dto/PhotosPhoto;", "canComment", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "canRepost", "likes", "Lcom/vk/sdk/api/base/dto/BaseLikes;", "reposts", "Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;", "viewsCount", "wishlistItemId", "cancelInfo", "Lcom/vk/sdk/api/base/dto/BaseLink;", "userAgreementInfo", "adId", "accessKey", "buttonTitle", "date", "externalId", "isFavorite", "", "thumbPhoto", "url", "variantsGroupingId", "isMainVariant", "sku", "(Lcom/vk/sdk/api/market/dto/MarketMarketItemAvailability;Lcom/vk/sdk/api/market/dto/MarketMarketCategory;Ljava/lang/String;ILcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/market/dto/MarketPrice;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseLikes;Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseLink;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)V", "getAccessKey", "()Ljava/lang/String;", "getAdId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAlbumsIds", "()Ljava/util/List;", "getAvailability", "()Lcom/vk/sdk/api/market/dto/MarketMarketItemAvailability;", "getButtonTitle", "getCanComment", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getCanRepost", "getCancelInfo", "()Lcom/vk/sdk/api/base/dto/BaseLink;", "getCategory", "()Lcom/vk/sdk/api/market/dto/MarketMarketCategory;", "getDate", "getDescription", "getExternalId", "getId", "()I", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLikes", "()Lcom/vk/sdk/api/base/dto/BaseLikes;", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getPhotos", "getPrice", "()Lcom/vk/sdk/api/market/dto/MarketPrice;", "getReposts", "()Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;", "getSku", "getThumbPhoto", "getTitle", "getUrl", "getUserAgreementInfo", "getVariantsGroupingId", "getViewsCount", "getWishlistItemId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/vk/sdk/api/market/dto/MarketMarketItemAvailability;Lcom/vk/sdk/api/market/dto/MarketMarketCategory;Ljava/lang/String;ILcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/market/dto/MarketPrice;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseLikes;Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseLink;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/vk/sdk/api/market/dto/MarketMarketItemFull;", "equals", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MarketMarketItemFull {

    @SerializedName("access_key")
    @Nullable
    private final String accessKey;

    @SerializedName("ad_id")
    @Nullable
    private final Integer adId;

    @SerializedName("albums_ids")
    @Nullable
    private final List<Integer> albumsIds;

    @SerializedName("availability")
    @NotNull
    private final MarketMarketItemAvailability availability;

    @SerializedName("button_title")
    @Nullable
    private final String buttonTitle;

    @SerializedName("can_comment")
    @Nullable
    private final BaseBoolInt canComment;

    @SerializedName("can_repost")
    @Nullable
    private final BaseBoolInt canRepost;

    @SerializedName("cancel_info")
    @Nullable
    private final BaseLink cancelInfo;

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

    @SerializedName("likes")
    @Nullable
    private final BaseLikes likes;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @NotNull
    private final UserId ownerId;

    @SerializedName("photos")
    @Nullable
    private final List<PhotosPhoto> photos;

    @SerializedName("price")
    @NotNull
    private final MarketPrice price;

    @SerializedName("reposts")
    @Nullable
    private final BaseRepostsInfo reposts;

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

    @SerializedName("user_agreement_info")
    @Nullable
    private final String userAgreementInfo;

    @SerializedName("variants_grouping_id")
    @Nullable
    private final Integer variantsGroupingId;

    @SerializedName("views_count")
    @Nullable
    private final Integer viewsCount;

    @SerializedName("wishlist_item_id")
    @Nullable
    private final Integer wishlistItemId;

    public MarketMarketItemFull(@NotNull MarketMarketItemAvailability availability, @NotNull MarketMarketCategory category, @NotNull String description, int i11, @NotNull UserId ownerId, @NotNull MarketPrice price, @NotNull String title, @Nullable List<Integer> list, @Nullable List<PhotosPhoto> list2, @Nullable BaseBoolInt baseBoolInt, @Nullable BaseBoolInt baseBoolInt2, @Nullable BaseLikes baseLikes, @Nullable BaseRepostsInfo baseRepostsInfo, @Nullable Integer num, @Nullable Integer num2, @Nullable BaseLink baseLink, @Nullable String str, @Nullable Integer num3, @Nullable String str2, @Nullable String str3, @Nullable Integer num4, @Nullable String str4, @Nullable Boolean bool, @Nullable String str5, @Nullable String str6, @Nullable Integer num5, @Nullable Boolean bool2, @Nullable String str7) {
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
        this.albumsIds = list;
        this.photos = list2;
        this.canComment = baseBoolInt;
        this.canRepost = baseBoolInt2;
        this.likes = baseLikes;
        this.reposts = baseRepostsInfo;
        this.viewsCount = num;
        this.wishlistItemId = num2;
        this.cancelInfo = baseLink;
        this.userAgreementInfo = str;
        this.adId = num3;
        this.accessKey = str2;
        this.buttonTitle = str3;
        this.date = num4;
        this.externalId = str4;
        this.isFavorite = bool;
        this.thumbPhoto = str5;
        this.url = str6;
        this.variantsGroupingId = num5;
        this.isMainVariant = bool2;
        this.sku = str7;
    }

    public static /* synthetic */ MarketMarketItemFull copy$default(MarketMarketItemFull marketMarketItemFull, MarketMarketItemAvailability marketMarketItemAvailability, MarketMarketCategory marketMarketCategory, String str, int i11, UserId userId, MarketPrice marketPrice, String str2, List list, List list2, BaseBoolInt baseBoolInt, BaseBoolInt baseBoolInt2, BaseLikes baseLikes, BaseRepostsInfo baseRepostsInfo, Integer num, Integer num2, BaseLink baseLink, String str3, Integer num3, String str4, String str5, Integer num4, String str6, Boolean bool, String str7, String str8, Integer num5, Boolean bool2, String str9, int i12, Object obj) {
        String str10;
        Boolean bool3;
        MarketMarketItemAvailability marketMarketItemAvailability2 = (i12 & 1) != 0 ? marketMarketItemFull.availability : marketMarketItemAvailability;
        MarketMarketCategory marketMarketCategory2 = (i12 & 2) != 0 ? marketMarketItemFull.category : marketMarketCategory;
        String str11 = (i12 & 4) != 0 ? marketMarketItemFull.description : str;
        int i13 = (i12 & 8) != 0 ? marketMarketItemFull.id : i11;
        UserId userId2 = (i12 & 16) != 0 ? marketMarketItemFull.ownerId : userId;
        MarketPrice marketPrice2 = (i12 & 32) != 0 ? marketMarketItemFull.price : marketPrice;
        String str12 = (i12 & 64) != 0 ? marketMarketItemFull.title : str2;
        List list3 = (i12 & 128) != 0 ? marketMarketItemFull.albumsIds : list;
        List list4 = (i12 & 256) != 0 ? marketMarketItemFull.photos : list2;
        BaseBoolInt baseBoolInt3 = (i12 & 512) != 0 ? marketMarketItemFull.canComment : baseBoolInt;
        BaseBoolInt baseBoolInt4 = (i12 & 1024) != 0 ? marketMarketItemFull.canRepost : baseBoolInt2;
        BaseLikes baseLikes2 = (i12 & 2048) != 0 ? marketMarketItemFull.likes : baseLikes;
        BaseRepostsInfo baseRepostsInfo2 = (i12 & 4096) != 0 ? marketMarketItemFull.reposts : baseRepostsInfo;
        Integer num6 = (i12 & 8192) != 0 ? marketMarketItemFull.viewsCount : num;
        MarketMarketItemAvailability marketMarketItemAvailability3 = marketMarketItemAvailability2;
        Integer num7 = (i12 & 16384) != 0 ? marketMarketItemFull.wishlistItemId : num2;
        BaseLink baseLink2 = (i12 & 32768) != 0 ? marketMarketItemFull.cancelInfo : baseLink;
        String str13 = (i12 & 65536) != 0 ? marketMarketItemFull.userAgreementInfo : str3;
        Integer num8 = (i12 & 131072) != 0 ? marketMarketItemFull.adId : num3;
        String str14 = (i12 & 262144) != 0 ? marketMarketItemFull.accessKey : str4;
        String str15 = (i12 & 524288) != 0 ? marketMarketItemFull.buttonTitle : str5;
        Integer num9 = (i12 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? marketMarketItemFull.date : num4;
        String str16 = (i12 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? marketMarketItemFull.externalId : str6;
        Boolean bool4 = (i12 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? marketMarketItemFull.isFavorite : bool;
        String str17 = (i12 & 8388608) != 0 ? marketMarketItemFull.thumbPhoto : str7;
        String str18 = (i12 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0 ? marketMarketItemFull.url : str8;
        Integer num10 = (i12 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? marketMarketItemFull.variantsGroupingId : num5;
        Boolean bool5 = (i12 & 67108864) != 0 ? marketMarketItemFull.isMainVariant : bool2;
        if ((i12 & 134217728) != 0) {
            bool3 = bool5;
            str10 = marketMarketItemFull.sku;
        } else {
            str10 = str9;
            bool3 = bool5;
        }
        return marketMarketItemFull.copy(marketMarketItemAvailability3, marketMarketCategory2, str11, i13, userId2, marketPrice2, str12, list3, list4, baseBoolInt3, baseBoolInt4, baseLikes2, baseRepostsInfo2, num6, num7, baseLink2, str13, num8, str14, str15, num9, str16, bool4, str17, str18, num10, bool3, str10);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final MarketMarketItemAvailability getAvailability() {
        return this.availability;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final BaseBoolInt getCanComment() {
        return this.canComment;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final BaseBoolInt getCanRepost() {
        return this.canRepost;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final BaseLikes getLikes() {
        return this.likes;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final BaseRepostsInfo getReposts() {
        return this.reposts;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final Integer getViewsCount() {
        return this.viewsCount;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final Integer getWishlistItemId() {
        return this.wishlistItemId;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final BaseLink getCancelInfo() {
        return this.cancelInfo;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final String getUserAgreementInfo() {
        return this.userAgreementInfo;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final Integer getAdId() {
        return this.adId;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final String getAccessKey() {
        return this.accessKey;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final MarketMarketCategory getCategory() {
        return this.category;
    }

    @Nullable
    /* renamed from: component20, reason: from getter */
    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    @Nullable
    /* renamed from: component21, reason: from getter */
    public final Integer getDate() {
        return this.date;
    }

    @Nullable
    /* renamed from: component22, reason: from getter */
    public final String getExternalId() {
        return this.externalId;
    }

    @Nullable
    /* renamed from: component23, reason: from getter */
    public final Boolean getIsFavorite() {
        return this.isFavorite;
    }

    @Nullable
    /* renamed from: component24, reason: from getter */
    public final String getThumbPhoto() {
        return this.thumbPhoto;
    }

    @Nullable
    /* renamed from: component25, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* renamed from: component26, reason: from getter */
    public final Integer getVariantsGroupingId() {
        return this.variantsGroupingId;
    }

    @Nullable
    /* renamed from: component27, reason: from getter */
    public final Boolean getIsMainVariant() {
        return this.isMainVariant;
    }

    @Nullable
    /* renamed from: component28, reason: from getter */
    public final String getSku() {
        return this.sku;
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
    public final List<Integer> component8() {
        return this.albumsIds;
    }

    @Nullable
    public final List<PhotosPhoto> component9() {
        return this.photos;
    }

    @NotNull
    public final MarketMarketItemFull copy(@NotNull MarketMarketItemAvailability availability, @NotNull MarketMarketCategory category, @NotNull String description, int id2, @NotNull UserId ownerId, @NotNull MarketPrice price, @NotNull String title, @Nullable List<Integer> albumsIds, @Nullable List<PhotosPhoto> photos, @Nullable BaseBoolInt canComment, @Nullable BaseBoolInt canRepost, @Nullable BaseLikes likes, @Nullable BaseRepostsInfo reposts, @Nullable Integer viewsCount, @Nullable Integer wishlistItemId, @Nullable BaseLink cancelInfo, @Nullable String userAgreementInfo, @Nullable Integer adId, @Nullable String accessKey, @Nullable String buttonTitle, @Nullable Integer date, @Nullable String externalId, @Nullable Boolean isFavorite, @Nullable String thumbPhoto, @Nullable String url, @Nullable Integer variantsGroupingId, @Nullable Boolean isMainVariant, @Nullable String sku) {
        Intrinsics.checkNotNullParameter(availability, "availability");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(title, "title");
        return new MarketMarketItemFull(availability, category, description, id2, ownerId, price, title, albumsIds, photos, canComment, canRepost, likes, reposts, viewsCount, wishlistItemId, cancelInfo, userAgreementInfo, adId, accessKey, buttonTitle, date, externalId, isFavorite, thumbPhoto, url, variantsGroupingId, isMainVariant, sku);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketMarketItemFull)) {
            return false;
        }
        MarketMarketItemFull marketMarketItemFull = (MarketMarketItemFull) other;
        return this.availability == marketMarketItemFull.availability && Intrinsics.areEqual(this.category, marketMarketItemFull.category) && Intrinsics.areEqual(this.description, marketMarketItemFull.description) && this.id == marketMarketItemFull.id && Intrinsics.areEqual(this.ownerId, marketMarketItemFull.ownerId) && Intrinsics.areEqual(this.price, marketMarketItemFull.price) && Intrinsics.areEqual(this.title, marketMarketItemFull.title) && Intrinsics.areEqual(this.albumsIds, marketMarketItemFull.albumsIds) && Intrinsics.areEqual(this.photos, marketMarketItemFull.photos) && this.canComment == marketMarketItemFull.canComment && this.canRepost == marketMarketItemFull.canRepost && Intrinsics.areEqual(this.likes, marketMarketItemFull.likes) && Intrinsics.areEqual(this.reposts, marketMarketItemFull.reposts) && Intrinsics.areEqual(this.viewsCount, marketMarketItemFull.viewsCount) && Intrinsics.areEqual(this.wishlistItemId, marketMarketItemFull.wishlistItemId) && Intrinsics.areEqual(this.cancelInfo, marketMarketItemFull.cancelInfo) && Intrinsics.areEqual(this.userAgreementInfo, marketMarketItemFull.userAgreementInfo) && Intrinsics.areEqual(this.adId, marketMarketItemFull.adId) && Intrinsics.areEqual(this.accessKey, marketMarketItemFull.accessKey) && Intrinsics.areEqual(this.buttonTitle, marketMarketItemFull.buttonTitle) && Intrinsics.areEqual(this.date, marketMarketItemFull.date) && Intrinsics.areEqual(this.externalId, marketMarketItemFull.externalId) && Intrinsics.areEqual(this.isFavorite, marketMarketItemFull.isFavorite) && Intrinsics.areEqual(this.thumbPhoto, marketMarketItemFull.thumbPhoto) && Intrinsics.areEqual(this.url, marketMarketItemFull.url) && Intrinsics.areEqual(this.variantsGroupingId, marketMarketItemFull.variantsGroupingId) && Intrinsics.areEqual(this.isMainVariant, marketMarketItemFull.isMainVariant) && Intrinsics.areEqual(this.sku, marketMarketItemFull.sku);
    }

    @Nullable
    public final String getAccessKey() {
        return this.accessKey;
    }

    @Nullable
    public final Integer getAdId() {
        return this.adId;
    }

    @Nullable
    public final List<Integer> getAlbumsIds() {
        return this.albumsIds;
    }

    @NotNull
    public final MarketMarketItemAvailability getAvailability() {
        return this.availability;
    }

    @Nullable
    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    @Nullable
    public final BaseBoolInt getCanComment() {
        return this.canComment;
    }

    @Nullable
    public final BaseBoolInt getCanRepost() {
        return this.canRepost;
    }

    @Nullable
    public final BaseLink getCancelInfo() {
        return this.cancelInfo;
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

    @Nullable
    public final BaseLikes getLikes() {
        return this.likes;
    }

    @NotNull
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    public final List<PhotosPhoto> getPhotos() {
        return this.photos;
    }

    @NotNull
    public final MarketPrice getPrice() {
        return this.price;
    }

    @Nullable
    public final BaseRepostsInfo getReposts() {
        return this.reposts;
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
    public final String getUserAgreementInfo() {
        return this.userAgreementInfo;
    }

    @Nullable
    public final Integer getVariantsGroupingId() {
        return this.variantsGroupingId;
    }

    @Nullable
    public final Integer getViewsCount() {
        return this.viewsCount;
    }

    @Nullable
    public final Integer getWishlistItemId() {
        return this.wishlistItemId;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.availability.hashCode() * 31) + this.category.hashCode()) * 31) + this.description.hashCode()) * 31) + this.id) * 31) + this.ownerId.hashCode()) * 31) + this.price.hashCode()) * 31) + this.title.hashCode()) * 31;
        List<Integer> list = this.albumsIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<PhotosPhoto> list2 = this.photos;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        BaseBoolInt baseBoolInt = this.canComment;
        int iHashCode4 = (iHashCode3 + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
        BaseBoolInt baseBoolInt2 = this.canRepost;
        int iHashCode5 = (iHashCode4 + (baseBoolInt2 == null ? 0 : baseBoolInt2.hashCode())) * 31;
        BaseLikes baseLikes = this.likes;
        int iHashCode6 = (iHashCode5 + (baseLikes == null ? 0 : baseLikes.hashCode())) * 31;
        BaseRepostsInfo baseRepostsInfo = this.reposts;
        int iHashCode7 = (iHashCode6 + (baseRepostsInfo == null ? 0 : baseRepostsInfo.hashCode())) * 31;
        Integer num = this.viewsCount;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.wishlistItemId;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        BaseLink baseLink = this.cancelInfo;
        int iHashCode10 = (iHashCode9 + (baseLink == null ? 0 : baseLink.hashCode())) * 31;
        String str = this.userAgreementInfo;
        int iHashCode11 = (iHashCode10 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.adId;
        int iHashCode12 = (iHashCode11 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.accessKey;
        int iHashCode13 = (iHashCode12 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.buttonTitle;
        int iHashCode14 = (iHashCode13 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num4 = this.date;
        int iHashCode15 = (iHashCode14 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str4 = this.externalId;
        int iHashCode16 = (iHashCode15 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isFavorite;
        int iHashCode17 = (iHashCode16 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.thumbPhoto;
        int iHashCode18 = (iHashCode17 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.url;
        int iHashCode19 = (iHashCode18 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num5 = this.variantsGroupingId;
        int iHashCode20 = (iHashCode19 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Boolean bool2 = this.isMainVariant;
        int iHashCode21 = (iHashCode20 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str7 = this.sku;
        return iHashCode21 + (str7 != null ? str7.hashCode() : 0);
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
        return "MarketMarketItemFull(availability=" + this.availability + ", category=" + this.category + ", description=" + this.description + ", id=" + this.id + ", ownerId=" + this.ownerId + ", price=" + this.price + ", title=" + this.title + ", albumsIds=" + this.albumsIds + ", photos=" + this.photos + ", canComment=" + this.canComment + ", canRepost=" + this.canRepost + ", likes=" + this.likes + ", reposts=" + this.reposts + ", viewsCount=" + this.viewsCount + ", wishlistItemId=" + this.wishlistItemId + ", cancelInfo=" + this.cancelInfo + ", userAgreementInfo=" + this.userAgreementInfo + ", adId=" + this.adId + ", accessKey=" + this.accessKey + ", buttonTitle=" + this.buttonTitle + ", date=" + this.date + ", externalId=" + this.externalId + ", isFavorite=" + this.isFavorite + ", thumbPhoto=" + this.thumbPhoto + ", url=" + this.url + ", variantsGroupingId=" + this.variantsGroupingId + ", isMainVariant=" + this.isMainVariant + ", sku=" + this.sku + ")";
    }

    public /* synthetic */ MarketMarketItemFull(MarketMarketItemAvailability marketMarketItemAvailability, MarketMarketCategory marketMarketCategory, String str, int i11, UserId userId, MarketPrice marketPrice, String str2, List list, List list2, BaseBoolInt baseBoolInt, BaseBoolInt baseBoolInt2, BaseLikes baseLikes, BaseRepostsInfo baseRepostsInfo, Integer num, Integer num2, BaseLink baseLink, String str3, Integer num3, String str4, String str5, Integer num4, String str6, Boolean bool, String str7, String str8, Integer num5, Boolean bool2, String str9, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(marketMarketItemAvailability, marketMarketCategory, str, i11, userId, marketPrice, str2, (i12 & 128) != 0 ? null : list, (i12 & 256) != 0 ? null : list2, (i12 & 512) != 0 ? null : baseBoolInt, (i12 & 1024) != 0 ? null : baseBoolInt2, (i12 & 2048) != 0 ? null : baseLikes, (i12 & 4096) != 0 ? null : baseRepostsInfo, (i12 & 8192) != 0 ? null : num, (i12 & 16384) != 0 ? null : num2, (32768 & i12) != 0 ? null : baseLink, (65536 & i12) != 0 ? null : str3, (131072 & i12) != 0 ? null : num3, (262144 & i12) != 0 ? null : str4, (524288 & i12) != 0 ? null : str5, (1048576 & i12) != 0 ? null : num4, (2097152 & i12) != 0 ? null : str6, (4194304 & i12) != 0 ? null : bool, (8388608 & i12) != 0 ? null : str7, (16777216 & i12) != 0 ? null : str8, (33554432 & i12) != 0 ? null : num5, (67108864 & i12) != 0 ? null : bool2, (i12 & 134217728) != 0 ? null : str9);
    }
}
