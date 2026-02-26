package com.p130vk.sdk.api.base.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u0016Jt\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\nHÖ\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\r\u0010\u0016R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019¨\u0006)"}, m57991d2 = {"Lcom/vk/sdk/api/base/dto/BaseStickerNew;", "", "stickerId", "", "productId", "images", "", "Lcom/vk/sdk/api/base/dto/BaseImage;", "imagesWithBackground", "animationUrl", "", "animations", "Lcom/vk/sdk/api/base/dto/BaseStickerAnimation;", "isAllowed", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;)V", "getAnimationUrl", "()Ljava/lang/String;", "getAnimations", "()Ljava/util/List;", "getImages", "getImagesWithBackground", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getProductId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStickerId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;)Lcom/vk/sdk/api/base/dto/BaseStickerNew;", "equals", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BaseStickerNew {

    @SerializedName("animation_url")
    @Nullable
    private final String animationUrl;

    @SerializedName("animations")
    @Nullable
    private final List<BaseStickerAnimation> animations;

    @SerializedName("images")
    @Nullable
    private final List<BaseImage> images;

    @SerializedName("images_with_background")
    @Nullable
    private final List<BaseImage> imagesWithBackground;

    @SerializedName("is_allowed")
    @Nullable
    private final Boolean isAllowed;

    @SerializedName("product_id")
    @Nullable
    private final Integer productId;

    @SerializedName("sticker_id")
    @Nullable
    private final Integer stickerId;

    public BaseStickerNew() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ BaseStickerNew copy$default(BaseStickerNew baseStickerNew, Integer num, Integer num2, List list, List list2, String str, List list3, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = baseStickerNew.stickerId;
        }
        if ((i11 & 2) != 0) {
            num2 = baseStickerNew.productId;
        }
        if ((i11 & 4) != 0) {
            list = baseStickerNew.images;
        }
        if ((i11 & 8) != 0) {
            list2 = baseStickerNew.imagesWithBackground;
        }
        if ((i11 & 16) != 0) {
            str = baseStickerNew.animationUrl;
        }
        if ((i11 & 32) != 0) {
            list3 = baseStickerNew.animations;
        }
        if ((i11 & 64) != 0) {
            bool = baseStickerNew.isAllowed;
        }
        List list4 = list3;
        Boolean bool2 = bool;
        String str2 = str;
        List list5 = list;
        return baseStickerNew.copy(num, num2, list5, list2, str2, list4, bool2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getStickerId() {
        return this.stickerId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getProductId() {
        return this.productId;
    }

    @Nullable
    public final List<BaseImage> component3() {
        return this.images;
    }

    @Nullable
    public final List<BaseImage> component4() {
        return this.imagesWithBackground;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getAnimationUrl() {
        return this.animationUrl;
    }

    @Nullable
    public final List<BaseStickerAnimation> component6() {
        return this.animations;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Boolean getIsAllowed() {
        return this.isAllowed;
    }

    @NotNull
    public final BaseStickerNew copy(@Nullable Integer stickerId, @Nullable Integer productId, @Nullable List<BaseImage> images, @Nullable List<BaseImage> imagesWithBackground, @Nullable String animationUrl, @Nullable List<BaseStickerAnimation> animations, @Nullable Boolean isAllowed) {
        return new BaseStickerNew(stickerId, productId, images, imagesWithBackground, animationUrl, animations, isAllowed);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseStickerNew)) {
            return false;
        }
        BaseStickerNew baseStickerNew = (BaseStickerNew) other;
        return Intrinsics.areEqual(this.stickerId, baseStickerNew.stickerId) && Intrinsics.areEqual(this.productId, baseStickerNew.productId) && Intrinsics.areEqual(this.images, baseStickerNew.images) && Intrinsics.areEqual(this.imagesWithBackground, baseStickerNew.imagesWithBackground) && Intrinsics.areEqual(this.animationUrl, baseStickerNew.animationUrl) && Intrinsics.areEqual(this.animations, baseStickerNew.animations) && Intrinsics.areEqual(this.isAllowed, baseStickerNew.isAllowed);
    }

    @Nullable
    public final String getAnimationUrl() {
        return this.animationUrl;
    }

    @Nullable
    public final List<BaseStickerAnimation> getAnimations() {
        return this.animations;
    }

    @Nullable
    public final List<BaseImage> getImages() {
        return this.images;
    }

    @Nullable
    public final List<BaseImage> getImagesWithBackground() {
        return this.imagesWithBackground;
    }

    @Nullable
    public final Integer getProductId() {
        return this.productId;
    }

    @Nullable
    public final Integer getStickerId() {
        return this.stickerId;
    }

    public int hashCode() {
        Integer num = this.stickerId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.productId;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<BaseImage> list = this.images;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<BaseImage> list2 = this.imagesWithBackground;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.animationUrl;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        List<BaseStickerAnimation> list3 = this.animations;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool = this.isAllowed;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    @Nullable
    public final Boolean isAllowed() {
        return this.isAllowed;
    }

    @NotNull
    public String toString() {
        return "BaseStickerNew(stickerId=" + this.stickerId + ", productId=" + this.productId + ", images=" + this.images + ", imagesWithBackground=" + this.imagesWithBackground + ", animationUrl=" + this.animationUrl + ", animations=" + this.animations + ", isAllowed=" + this.isAllowed + ")";
    }

    public BaseStickerNew(@Nullable Integer num, @Nullable Integer num2, @Nullable List<BaseImage> list, @Nullable List<BaseImage> list2, @Nullable String str, @Nullable List<BaseStickerAnimation> list3, @Nullable Boolean bool) {
        this.stickerId = num;
        this.productId = num2;
        this.images = list;
        this.imagesWithBackground = list2;
        this.animationUrl = str;
        this.animations = list3;
        this.isAllowed = bool;
    }

    public /* synthetic */ BaseStickerNew(Integer num, Integer num2, List list, List list2, String str, List list3, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : num2, (i11 & 4) != 0 ? null : list, (i11 & 8) != 0 ? null : list2, (i11 & 16) != 0 ? null : str, (i11 & 32) != 0 ? null : list3, (i11 & 64) != 0 ? null : bool);
    }
}
