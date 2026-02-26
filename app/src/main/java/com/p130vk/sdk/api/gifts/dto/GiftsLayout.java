package com.p130vk.sdk.api.gifts.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jz\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\n\u0010\u0014R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0017\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010¨\u0006+"}, m57991d2 = {"Lcom/vk/sdk/api/gifts/dto/GiftsLayout;", "", "id", "", "thumb512", "", "thumb256", "thumb48", "thumb96", "stickersProductId", "isStickersStyle", "", "buildId", "keywords", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getBuildId", "()Ljava/lang/String;", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getKeywords", "getStickersProductId", "getThumb256", "getThumb48", "getThumb512", "getThumb96", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/vk/sdk/api/gifts/dto/GiftsLayout;", "equals", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GiftsLayout {

    @SerializedName("build_id")
    @Nullable
    private final String buildId;

    @SerializedName("id")
    @Nullable
    private final Integer id;

    @SerializedName("is_stickers_style")
    @Nullable
    private final Boolean isStickersStyle;

    @SerializedName("keywords")
    @Nullable
    private final String keywords;

    @SerializedName("stickers_product_id")
    @Nullable
    private final Integer stickersProductId;

    @SerializedName("thumb_256")
    @Nullable
    private final String thumb256;

    @SerializedName("thumb_48")
    @Nullable
    private final String thumb48;

    @SerializedName("thumb_512")
    @Nullable
    private final String thumb512;

    @SerializedName("thumb_96")
    @Nullable
    private final String thumb96;

    public GiftsLayout() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ GiftsLayout copy$default(GiftsLayout giftsLayout, Integer num, String str, String str2, String str3, String str4, Integer num2, Boolean bool, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = giftsLayout.id;
        }
        if ((i11 & 2) != 0) {
            str = giftsLayout.thumb512;
        }
        if ((i11 & 4) != 0) {
            str2 = giftsLayout.thumb256;
        }
        if ((i11 & 8) != 0) {
            str3 = giftsLayout.thumb48;
        }
        if ((i11 & 16) != 0) {
            str4 = giftsLayout.thumb96;
        }
        if ((i11 & 32) != 0) {
            num2 = giftsLayout.stickersProductId;
        }
        if ((i11 & 64) != 0) {
            bool = giftsLayout.isStickersStyle;
        }
        if ((i11 & 128) != 0) {
            str5 = giftsLayout.buildId;
        }
        if ((i11 & 256) != 0) {
            str6 = giftsLayout.keywords;
        }
        String str7 = str5;
        String str8 = str6;
        Integer num3 = num2;
        Boolean bool2 = bool;
        String str9 = str4;
        String str10 = str2;
        return giftsLayout.copy(num, str, str10, str3, str9, num3, bool2, str7, str8);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getThumb512() {
        return this.thumb512;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getThumb256() {
        return this.thumb256;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getThumb48() {
        return this.thumb48;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getThumb96() {
        return this.thumb96;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getStickersProductId() {
        return this.stickersProductId;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Boolean getIsStickersStyle() {
        return this.isStickersStyle;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getBuildId() {
        return this.buildId;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getKeywords() {
        return this.keywords;
    }

    @NotNull
    public final GiftsLayout copy(@Nullable Integer id2, @Nullable String thumb512, @Nullable String thumb256, @Nullable String thumb48, @Nullable String thumb96, @Nullable Integer stickersProductId, @Nullable Boolean isStickersStyle, @Nullable String buildId, @Nullable String keywords) {
        return new GiftsLayout(id2, thumb512, thumb256, thumb48, thumb96, stickersProductId, isStickersStyle, buildId, keywords);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftsLayout)) {
            return false;
        }
        GiftsLayout giftsLayout = (GiftsLayout) other;
        return Intrinsics.areEqual(this.id, giftsLayout.id) && Intrinsics.areEqual(this.thumb512, giftsLayout.thumb512) && Intrinsics.areEqual(this.thumb256, giftsLayout.thumb256) && Intrinsics.areEqual(this.thumb48, giftsLayout.thumb48) && Intrinsics.areEqual(this.thumb96, giftsLayout.thumb96) && Intrinsics.areEqual(this.stickersProductId, giftsLayout.stickersProductId) && Intrinsics.areEqual(this.isStickersStyle, giftsLayout.isStickersStyle) && Intrinsics.areEqual(this.buildId, giftsLayout.buildId) && Intrinsics.areEqual(this.keywords, giftsLayout.keywords);
    }

    @Nullable
    public final String getBuildId() {
        return this.buildId;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    public final String getKeywords() {
        return this.keywords;
    }

    @Nullable
    public final Integer getStickersProductId() {
        return this.stickersProductId;
    }

    @Nullable
    public final String getThumb256() {
        return this.thumb256;
    }

    @Nullable
    public final String getThumb48() {
        return this.thumb48;
    }

    @Nullable
    public final String getThumb512() {
        return this.thumb512;
    }

    @Nullable
    public final String getThumb96() {
        return this.thumb96;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.thumb512;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.thumb256;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.thumb48;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.thumb96;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.stickersProductId;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.isStickersStyle;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.buildId;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.keywords;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    @Nullable
    public final Boolean isStickersStyle() {
        return this.isStickersStyle;
    }

    @NotNull
    public String toString() {
        return "GiftsLayout(id=" + this.id + ", thumb512=" + this.thumb512 + ", thumb256=" + this.thumb256 + ", thumb48=" + this.thumb48 + ", thumb96=" + this.thumb96 + ", stickersProductId=" + this.stickersProductId + ", isStickersStyle=" + this.isStickersStyle + ", buildId=" + this.buildId + ", keywords=" + this.keywords + ")";
    }

    public GiftsLayout(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Integer num2, @Nullable Boolean bool, @Nullable String str5, @Nullable String str6) {
        this.id = num;
        this.thumb512 = str;
        this.thumb256 = str2;
        this.thumb48 = str3;
        this.thumb96 = str4;
        this.stickersProductId = num2;
        this.isStickersStyle = bool;
        this.buildId = str5;
        this.keywords = str6;
    }

    public /* synthetic */ GiftsLayout(Integer num, String str, String str2, String str3, String str4, Integer num2, Boolean bool, String str5, String str6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : num2, (i11 & 64) != 0 ? null : bool, (i11 & 128) != 0 ? null : str5, (i11 & 256) != 0 ? null : str6);
    }
}
