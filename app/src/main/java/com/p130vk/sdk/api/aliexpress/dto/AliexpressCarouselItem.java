package com.p130vk.sdk.api.aliexpress.dto;

import com.aliexpress.module.share.service.ShareConstants;
import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.base.dto.BaseLinkButton;
import com.p130vk.sdk.api.market.dto.MarketPrice;
import com.p130vk.sdk.api.photos.dto.PhotosPhoto;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b*\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010.\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010/\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0006HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\tHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J \u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020\u00062\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\u0012HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u001eR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001aR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001a¨\u0006?"}, m57991d2 = {"Lcom/vk/sdk/api/aliexpress/dto/AliexpressCarouselItem;", "", "id", "", ShareConstants.SHARE_TITLE, "isFavorite", "", "url", "detailsButton", "Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "price", "Lcom/vk/sdk/api/market/dto/MarketPrice;", "discountText", "deliveryDateText", Constants.ScionAnalytics.PARAM_LABEL, "rating", "", "ordersCount", "", "actionButton", "photo", "Lcom/vk/sdk/api/photos/dto/PhotosPhoto;", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/vk/sdk/api/base/dto/BaseLinkButton;Lcom/vk/sdk/api/market/dto/MarketPrice;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseLinkButton;Lcom/vk/sdk/api/photos/dto/PhotosPhoto;)V", "getActionButton", "()Lcom/vk/sdk/api/base/dto/BaseLinkButton;", "getDeliveryDateText", "()Ljava/lang/String;", "getDetailsButton", "getDiscountText", "getId", "()Z", "getLabel", "getOrdersCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPhoto", "()Lcom/vk/sdk/api/photos/dto/PhotosPhoto;", "getPrice", "()Lcom/vk/sdk/api/market/dto/MarketPrice;", "getRating", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getTitle", "getUrl", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/vk/sdk/api/base/dto/BaseLinkButton;Lcom/vk/sdk/api/market/dto/MarketPrice;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseLinkButton;Lcom/vk/sdk/api/photos/dto/PhotosPhoto;)Lcom/vk/sdk/api/aliexpress/dto/AliexpressCarouselItem;", "equals", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AliexpressCarouselItem {

    @SerializedName("action_button")
    @Nullable
    private final BaseLinkButton actionButton;

    @SerializedName("delivery_date_text")
    @Nullable
    private final String deliveryDateText;

    @SerializedName("details_button")
    @NotNull
    private final BaseLinkButton detailsButton;

    @SerializedName("discount_text")
    @Nullable
    private final String discountText;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("is_favorite")
    private final boolean isFavorite;

    @SerializedName(Constants.ScionAnalytics.PARAM_LABEL)
    @Nullable
    private final String label;

    @SerializedName("orders_count")
    @Nullable
    private final Integer ordersCount;

    @SerializedName("photo")
    @Nullable
    private final PhotosPhoto photo;

    @SerializedName("price")
    @Nullable
    private final MarketPrice price;

    @SerializedName("rating")
    @Nullable
    private final Float rating;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    @SerializedName("url")
    @NotNull
    private final String url;

    public AliexpressCarouselItem(@NotNull String id2, @NotNull String title, boolean z11, @NotNull String url, @NotNull BaseLinkButton detailsButton, @Nullable MarketPrice marketPrice, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Float f11, @Nullable Integer num, @Nullable BaseLinkButton baseLinkButton, @Nullable PhotosPhoto photosPhoto) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(detailsButton, "detailsButton");
        this.id = id2;
        this.title = title;
        this.isFavorite = z11;
        this.url = url;
        this.detailsButton = detailsButton;
        this.price = marketPrice;
        this.discountText = str;
        this.deliveryDateText = str2;
        this.label = str3;
        this.rating = f11;
        this.ordersCount = num;
        this.actionButton = baseLinkButton;
        this.photo = photosPhoto;
    }

    public static /* synthetic */ AliexpressCarouselItem copy$default(AliexpressCarouselItem aliexpressCarouselItem, String str, String str2, boolean z11, String str3, BaseLinkButton baseLinkButton, MarketPrice marketPrice, String str4, String str5, String str6, Float f11, Integer num, BaseLinkButton baseLinkButton2, PhotosPhoto photosPhoto, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = aliexpressCarouselItem.id;
        }
        return aliexpressCarouselItem.copy(str, (i11 & 2) != 0 ? aliexpressCarouselItem.title : str2, (i11 & 4) != 0 ? aliexpressCarouselItem.isFavorite : z11, (i11 & 8) != 0 ? aliexpressCarouselItem.url : str3, (i11 & 16) != 0 ? aliexpressCarouselItem.detailsButton : baseLinkButton, (i11 & 32) != 0 ? aliexpressCarouselItem.price : marketPrice, (i11 & 64) != 0 ? aliexpressCarouselItem.discountText : str4, (i11 & 128) != 0 ? aliexpressCarouselItem.deliveryDateText : str5, (i11 & 256) != 0 ? aliexpressCarouselItem.label : str6, (i11 & 512) != 0 ? aliexpressCarouselItem.rating : f11, (i11 & 1024) != 0 ? aliexpressCarouselItem.ordersCount : num, (i11 & 2048) != 0 ? aliexpressCarouselItem.actionButton : baseLinkButton2, (i11 & 4096) != 0 ? aliexpressCarouselItem.photo : photosPhoto);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Float getRating() {
        return this.rating;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Integer getOrdersCount() {
        return this.ordersCount;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final BaseLinkButton getActionButton() {
        return this.actionButton;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final PhotosPhoto getPhoto() {
        return this.photo;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsFavorite() {
        return this.isFavorite;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final BaseLinkButton getDetailsButton() {
        return this.detailsButton;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final MarketPrice getPrice() {
        return this.price;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getDiscountText() {
        return this.discountText;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getDeliveryDateText() {
        return this.deliveryDateText;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final AliexpressCarouselItem copy(@NotNull String id2, @NotNull String title, boolean isFavorite, @NotNull String url, @NotNull BaseLinkButton detailsButton, @Nullable MarketPrice price, @Nullable String discountText, @Nullable String deliveryDateText, @Nullable String label, @Nullable Float rating, @Nullable Integer ordersCount, @Nullable BaseLinkButton actionButton, @Nullable PhotosPhoto photo) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(detailsButton, "detailsButton");
        return new AliexpressCarouselItem(id2, title, isFavorite, url, detailsButton, price, discountText, deliveryDateText, label, rating, ordersCount, actionButton, photo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AliexpressCarouselItem)) {
            return false;
        }
        AliexpressCarouselItem aliexpressCarouselItem = (AliexpressCarouselItem) other;
        return Intrinsics.areEqual(this.id, aliexpressCarouselItem.id) && Intrinsics.areEqual(this.title, aliexpressCarouselItem.title) && this.isFavorite == aliexpressCarouselItem.isFavorite && Intrinsics.areEqual(this.url, aliexpressCarouselItem.url) && Intrinsics.areEqual(this.detailsButton, aliexpressCarouselItem.detailsButton) && Intrinsics.areEqual(this.price, aliexpressCarouselItem.price) && Intrinsics.areEqual(this.discountText, aliexpressCarouselItem.discountText) && Intrinsics.areEqual(this.deliveryDateText, aliexpressCarouselItem.deliveryDateText) && Intrinsics.areEqual(this.label, aliexpressCarouselItem.label) && Intrinsics.areEqual((Object) this.rating, (Object) aliexpressCarouselItem.rating) && Intrinsics.areEqual(this.ordersCount, aliexpressCarouselItem.ordersCount) && Intrinsics.areEqual(this.actionButton, aliexpressCarouselItem.actionButton) && Intrinsics.areEqual(this.photo, aliexpressCarouselItem.photo);
    }

    @Nullable
    public final BaseLinkButton getActionButton() {
        return this.actionButton;
    }

    @Nullable
    public final String getDeliveryDateText() {
        return this.deliveryDateText;
    }

    @NotNull
    public final BaseLinkButton getDetailsButton() {
        return this.detailsButton;
    }

    @Nullable
    public final String getDiscountText() {
        return this.discountText;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getLabel() {
        return this.label;
    }

    @Nullable
    public final Integer getOrdersCount() {
        return this.ordersCount;
    }

    @Nullable
    public final PhotosPhoto getPhoto() {
        return this.photo;
    }

    @Nullable
    public final MarketPrice getPrice() {
        return this.price;
    }

    @Nullable
    public final Float getRating() {
        return this.rating;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.title.hashCode()) * 31;
        boolean z11 = this.isFavorite;
        int i11 = z11;
        if (z11 != 0) {
            i11 = 1;
        }
        int iHashCode2 = (((((iHashCode + i11) * 31) + this.url.hashCode()) * 31) + this.detailsButton.hashCode()) * 31;
        MarketPrice marketPrice = this.price;
        int iHashCode3 = (iHashCode2 + (marketPrice == null ? 0 : marketPrice.hashCode())) * 31;
        String str = this.discountText;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.deliveryDateText;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.label;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f11 = this.rating;
        int iHashCode7 = (iHashCode6 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Integer num = this.ordersCount;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        BaseLinkButton baseLinkButton = this.actionButton;
        int iHashCode9 = (iHashCode8 + (baseLinkButton == null ? 0 : baseLinkButton.hashCode())) * 31;
        PhotosPhoto photosPhoto = this.photo;
        return iHashCode9 + (photosPhoto != null ? photosPhoto.hashCode() : 0);
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    @NotNull
    public String toString() {
        return "AliexpressCarouselItem(id=" + this.id + ", title=" + this.title + ", isFavorite=" + this.isFavorite + ", url=" + this.url + ", detailsButton=" + this.detailsButton + ", price=" + this.price + ", discountText=" + this.discountText + ", deliveryDateText=" + this.deliveryDateText + ", label=" + this.label + ", rating=" + this.rating + ", ordersCount=" + this.ordersCount + ", actionButton=" + this.actionButton + ", photo=" + this.photo + ")";
    }

    public /* synthetic */ AliexpressCarouselItem(String str, String str2, boolean z11, String str3, BaseLinkButton baseLinkButton, MarketPrice marketPrice, String str4, String str5, String str6, Float f11, Integer num, BaseLinkButton baseLinkButton2, PhotosPhoto photosPhoto, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z11, str3, baseLinkButton, (i11 & 32) != 0 ? null : marketPrice, (i11 & 64) != 0 ? null : str4, (i11 & 128) != 0 ? null : str5, (i11 & 256) != 0 ? null : str6, (i11 & 512) != 0 ? null : f11, (i11 & 1024) != 0 ? null : num, (i11 & 2048) != 0 ? null : baseLinkButton2, (i11 & 4096) != 0 ? null : photosPhoto);
    }
}
