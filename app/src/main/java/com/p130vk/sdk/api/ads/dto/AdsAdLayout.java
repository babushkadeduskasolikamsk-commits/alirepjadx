package com.p130vk.sdk.api.ads.dto;

import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0089\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0003HÖ\u0001J\t\u00104\u001a\u00020\bHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0016\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0018\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0016\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0016\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00065"}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsAdLayout;", "", "adFormat", "", "campaignId", "costType", "Lcom/vk/sdk/api/ads/dto/AdsAdCostType;", "description", "", "id", "imageSrc", "linkUrl", ShareConstants.SHARE_TITLE, "imageSrc2x", "linkDomain", "previewLink", "video", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "(IILcom/vk/sdk/api/ads/dto/AdsAdCostType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseBoolInt;)V", "getAdFormat", "()I", "getCampaignId", "getCostType", "()Lcom/vk/sdk/api/ads/dto/AdsAdCostType;", "getDescription", "()Ljava/lang/String;", "getId", "getImageSrc", "getImageSrc2x", "getLinkDomain", "getLinkUrl", "getPreviewLink", "getTitle", "getVideo", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AdsAdLayout {

    @SerializedName("ad_format")
    private final int adFormat;

    @SerializedName("campaign_id")
    private final int campaignId;

    @SerializedName("cost_type")
    @NotNull
    private final AdsAdCostType costType;

    @SerializedName("description")
    @NotNull
    private final String description;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("image_src")
    @NotNull
    private final String imageSrc;

    @SerializedName("image_src_2x")
    @Nullable
    private final String imageSrc2x;

    @SerializedName("link_domain")
    @Nullable
    private final String linkDomain;

    @SerializedName("link_url")
    @NotNull
    private final String linkUrl;

    @SerializedName("preview_link")
    @Nullable
    private final String previewLink;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    @SerializedName("video")
    @Nullable
    private final BaseBoolInt video;

    public AdsAdLayout(int i11, int i12, @NotNull AdsAdCostType costType, @NotNull String description, @NotNull String id2, @NotNull String imageSrc, @NotNull String linkUrl, @NotNull String title, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable BaseBoolInt baseBoolInt) {
        Intrinsics.checkNotNullParameter(costType, "costType");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(imageSrc, "imageSrc");
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        this.adFormat = i11;
        this.campaignId = i12;
        this.costType = costType;
        this.description = description;
        this.id = id2;
        this.imageSrc = imageSrc;
        this.linkUrl = linkUrl;
        this.title = title;
        this.imageSrc2x = str;
        this.linkDomain = str2;
        this.previewLink = str3;
        this.video = baseBoolInt;
    }

    public static /* synthetic */ AdsAdLayout copy$default(AdsAdLayout adsAdLayout, int i11, int i12, AdsAdCostType adsAdCostType, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, BaseBoolInt baseBoolInt, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = adsAdLayout.adFormat;
        }
        if ((i13 & 2) != 0) {
            i12 = adsAdLayout.campaignId;
        }
        if ((i13 & 4) != 0) {
            adsAdCostType = adsAdLayout.costType;
        }
        if ((i13 & 8) != 0) {
            str = adsAdLayout.description;
        }
        if ((i13 & 16) != 0) {
            str2 = adsAdLayout.id;
        }
        if ((i13 & 32) != 0) {
            str3 = adsAdLayout.imageSrc;
        }
        if ((i13 & 64) != 0) {
            str4 = adsAdLayout.linkUrl;
        }
        if ((i13 & 128) != 0) {
            str5 = adsAdLayout.title;
        }
        if ((i13 & 256) != 0) {
            str6 = adsAdLayout.imageSrc2x;
        }
        if ((i13 & 512) != 0) {
            str7 = adsAdLayout.linkDomain;
        }
        if ((i13 & 1024) != 0) {
            str8 = adsAdLayout.previewLink;
        }
        if ((i13 & 2048) != 0) {
            baseBoolInt = adsAdLayout.video;
        }
        String str9 = str8;
        BaseBoolInt baseBoolInt2 = baseBoolInt;
        String str10 = str6;
        String str11 = str7;
        String str12 = str4;
        String str13 = str5;
        String str14 = str2;
        String str15 = str3;
        return adsAdLayout.copy(i11, i12, adsAdCostType, str, str14, str15, str12, str13, str10, str11, str9, baseBoolInt2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAdFormat() {
        return this.adFormat;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getLinkDomain() {
        return this.linkDomain;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getPreviewLink() {
        return this.previewLink;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final BaseBoolInt getVideo() {
        return this.video;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCampaignId() {
        return this.campaignId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final AdsAdCostType getCostType() {
        return this.costType;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getImageSrc() {
        return this.imageSrc;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getLinkUrl() {
        return this.linkUrl;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getImageSrc2x() {
        return this.imageSrc2x;
    }

    @NotNull
    public final AdsAdLayout copy(int adFormat, int campaignId, @NotNull AdsAdCostType costType, @NotNull String description, @NotNull String id2, @NotNull String imageSrc, @NotNull String linkUrl, @NotNull String title, @Nullable String imageSrc2x, @Nullable String linkDomain, @Nullable String previewLink, @Nullable BaseBoolInt video) {
        Intrinsics.checkNotNullParameter(costType, "costType");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(imageSrc, "imageSrc");
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        return new AdsAdLayout(adFormat, campaignId, costType, description, id2, imageSrc, linkUrl, title, imageSrc2x, linkDomain, previewLink, video);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdsAdLayout)) {
            return false;
        }
        AdsAdLayout adsAdLayout = (AdsAdLayout) other;
        return this.adFormat == adsAdLayout.adFormat && this.campaignId == adsAdLayout.campaignId && this.costType == adsAdLayout.costType && Intrinsics.areEqual(this.description, adsAdLayout.description) && Intrinsics.areEqual(this.id, adsAdLayout.id) && Intrinsics.areEqual(this.imageSrc, adsAdLayout.imageSrc) && Intrinsics.areEqual(this.linkUrl, adsAdLayout.linkUrl) && Intrinsics.areEqual(this.title, adsAdLayout.title) && Intrinsics.areEqual(this.imageSrc2x, adsAdLayout.imageSrc2x) && Intrinsics.areEqual(this.linkDomain, adsAdLayout.linkDomain) && Intrinsics.areEqual(this.previewLink, adsAdLayout.previewLink) && this.video == adsAdLayout.video;
    }

    public final int getAdFormat() {
        return this.adFormat;
    }

    public final int getCampaignId() {
        return this.campaignId;
    }

    @NotNull
    public final AdsAdCostType getCostType() {
        return this.costType;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImageSrc() {
        return this.imageSrc;
    }

    @Nullable
    public final String getImageSrc2x() {
        return this.imageSrc2x;
    }

    @Nullable
    public final String getLinkDomain() {
        return this.linkDomain;
    }

    @NotNull
    public final String getLinkUrl() {
        return this.linkUrl;
    }

    @Nullable
    public final String getPreviewLink() {
        return this.previewLink;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final BaseBoolInt getVideo() {
        return this.video;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.adFormat * 31) + this.campaignId) * 31) + this.costType.hashCode()) * 31) + this.description.hashCode()) * 31) + this.id.hashCode()) * 31) + this.imageSrc.hashCode()) * 31) + this.linkUrl.hashCode()) * 31) + this.title.hashCode()) * 31;
        String str = this.imageSrc2x;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.linkDomain;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.previewLink;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        BaseBoolInt baseBoolInt = this.video;
        return iHashCode4 + (baseBoolInt != null ? baseBoolInt.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdsAdLayout(adFormat=" + this.adFormat + ", campaignId=" + this.campaignId + ", costType=" + this.costType + ", description=" + this.description + ", id=" + this.id + ", imageSrc=" + this.imageSrc + ", linkUrl=" + this.linkUrl + ", title=" + this.title + ", imageSrc2x=" + this.imageSrc2x + ", linkDomain=" + this.linkDomain + ", previewLink=" + this.previewLink + ", video=" + this.video + ")";
    }

    public /* synthetic */ AdsAdLayout(int i11, int i12, AdsAdCostType adsAdCostType, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, BaseBoolInt baseBoolInt, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, adsAdCostType, str, str2, str3, str4, str5, (i13 & 256) != 0 ? null : str6, (i13 & 512) != 0 ? null : str7, (i13 & 1024) != 0 ? null : str8, (i13 & 2048) != 0 ? null : baseBoolInt);
    }
}
