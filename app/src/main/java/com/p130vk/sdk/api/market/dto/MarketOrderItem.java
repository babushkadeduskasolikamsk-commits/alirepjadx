package com.p130vk.sdk.api.market.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.photos.dto.PhotosPhoto;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010HÆ\u0003Je\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0005HÖ\u0001J\t\u0010.\u001a\u00020\fHÖ\u0001R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006/"}, m57991d2 = {"Lcom/vk/sdk/api/market/dto/MarketOrderItem;", "", "ownerId", "Lcom/vk/dto/common/id/UserId;", "itemId", "", "price", "Lcom/vk/sdk/api/market/dto/MarketPrice;", "quantity", "item", "Lcom/vk/sdk/api/market/dto/MarketMarketItem;", ShareConstants.SHARE_TITLE, "", "photo", "Lcom/vk/sdk/api/photos/dto/PhotosPhoto;", "variants", "", "(Lcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/market/dto/MarketPrice;ILcom/vk/sdk/api/market/dto/MarketMarketItem;Ljava/lang/String;Lcom/vk/sdk/api/photos/dto/PhotosPhoto;Ljava/util/List;)V", "getItem", "()Lcom/vk/sdk/api/market/dto/MarketMarketItem;", "getItemId", "()I", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getPhoto", "()Lcom/vk/sdk/api/photos/dto/PhotosPhoto;", "getPrice", "()Lcom/vk/sdk/api/market/dto/MarketPrice;", "getQuantity", "getTitle", "()Ljava/lang/String;", "getVariants", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MarketOrderItem {

    @SerializedName("item")
    @NotNull
    private final MarketMarketItem item;

    @SerializedName("item_id")
    private final int itemId;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @NotNull
    private final UserId ownerId;

    @SerializedName("photo")
    @Nullable
    private final PhotosPhoto photo;

    @SerializedName("price")
    @NotNull
    private final MarketPrice price;

    @SerializedName("quantity")
    private final int quantity;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @Nullable
    private final String title;

    @SerializedName("variants")
    @Nullable
    private final List<String> variants;

    public MarketOrderItem(@NotNull UserId ownerId, int i11, @NotNull MarketPrice price, int i12, @NotNull MarketMarketItem item, @Nullable String str, @Nullable PhotosPhoto photosPhoto, @Nullable List<String> list) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(item, "item");
        this.ownerId = ownerId;
        this.itemId = i11;
        this.price = price;
        this.quantity = i12;
        this.item = item;
        this.title = str;
        this.photo = photosPhoto;
        this.variants = list;
    }

    public static /* synthetic */ MarketOrderItem copy$default(MarketOrderItem marketOrderItem, UserId userId, int i11, MarketPrice marketPrice, int i12, MarketMarketItem marketMarketItem, String str, PhotosPhoto photosPhoto, List list, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            userId = marketOrderItem.ownerId;
        }
        if ((i13 & 2) != 0) {
            i11 = marketOrderItem.itemId;
        }
        if ((i13 & 4) != 0) {
            marketPrice = marketOrderItem.price;
        }
        if ((i13 & 8) != 0) {
            i12 = marketOrderItem.quantity;
        }
        if ((i13 & 16) != 0) {
            marketMarketItem = marketOrderItem.item;
        }
        if ((i13 & 32) != 0) {
            str = marketOrderItem.title;
        }
        if ((i13 & 64) != 0) {
            photosPhoto = marketOrderItem.photo;
        }
        if ((i13 & 128) != 0) {
            list = marketOrderItem.variants;
        }
        PhotosPhoto photosPhoto2 = photosPhoto;
        List list2 = list;
        MarketMarketItem marketMarketItem2 = marketMarketItem;
        String str2 = str;
        return marketOrderItem.copy(userId, i11, marketPrice, i12, marketMarketItem2, str2, photosPhoto2, list2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getItemId() {
        return this.itemId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final MarketPrice getPrice() {
        return this.price;
    }

    /* renamed from: component4, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final MarketMarketItem getItem() {
        return this.item;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final PhotosPhoto getPhoto() {
        return this.photo;
    }

    @Nullable
    public final List<String> component8() {
        return this.variants;
    }

    @NotNull
    public final MarketOrderItem copy(@NotNull UserId ownerId, int itemId, @NotNull MarketPrice price, int quantity, @NotNull MarketMarketItem item, @Nullable String title, @Nullable PhotosPhoto photo, @Nullable List<String> variants) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(item, "item");
        return new MarketOrderItem(ownerId, itemId, price, quantity, item, title, photo, variants);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketOrderItem)) {
            return false;
        }
        MarketOrderItem marketOrderItem = (MarketOrderItem) other;
        return Intrinsics.areEqual(this.ownerId, marketOrderItem.ownerId) && this.itemId == marketOrderItem.itemId && Intrinsics.areEqual(this.price, marketOrderItem.price) && this.quantity == marketOrderItem.quantity && Intrinsics.areEqual(this.item, marketOrderItem.item) && Intrinsics.areEqual(this.title, marketOrderItem.title) && Intrinsics.areEqual(this.photo, marketOrderItem.photo) && Intrinsics.areEqual(this.variants, marketOrderItem.variants);
    }

    @NotNull
    public final MarketMarketItem getItem() {
        return this.item;
    }

    public final int getItemId() {
        return this.itemId;
    }

    @NotNull
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    public final PhotosPhoto getPhoto() {
        return this.photo;
    }

    @NotNull
    public final MarketPrice getPrice() {
        return this.price;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final List<String> getVariants() {
        return this.variants;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.ownerId.hashCode() * 31) + this.itemId) * 31) + this.price.hashCode()) * 31) + this.quantity) * 31) + this.item.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        PhotosPhoto photosPhoto = this.photo;
        int iHashCode3 = (iHashCode2 + (photosPhoto == null ? 0 : photosPhoto.hashCode())) * 31;
        List<String> list = this.variants;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MarketOrderItem(ownerId=" + this.ownerId + ", itemId=" + this.itemId + ", price=" + this.price + ", quantity=" + this.quantity + ", item=" + this.item + ", title=" + this.title + ", photo=" + this.photo + ", variants=" + this.variants + ")";
    }

    public /* synthetic */ MarketOrderItem(UserId userId, int i11, MarketPrice marketPrice, int i12, MarketMarketItem marketMarketItem, String str, PhotosPhoto photosPhoto, List list, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(userId, i11, marketPrice, i12, marketMarketItem, (i13 & 32) != 0 ? null : str, (i13 & 64) != 0 ? null : photosPhoto, (i13 & 128) != 0 ? null : list);
    }
}
