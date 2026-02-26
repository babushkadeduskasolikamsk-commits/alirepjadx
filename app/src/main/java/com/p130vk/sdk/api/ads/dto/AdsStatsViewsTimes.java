package com.p130vk.sdk.api.ads.dto;

import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0092\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0016\u0010\u0011R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001a\u0010\u0011R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001b\u0010\u0011R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001c\u0010\u0011R\u001a\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001d\u0010\u0011¨\u00060"}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsStatsViewsTimes;", "", "viewsAdsTimes1", "", "viewsAdsTimes2", "viewsAdsTimes3", "viewsAdsTimes4", "viewsAdsTimes5", "", "viewsAdsTimes6", "viewsAdsTimes7", "viewsAdsTimes8", "viewsAdsTimes9", "viewsAdsTimes10", "viewsAdsTimes11Plus", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getViewsAdsTimes1", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getViewsAdsTimes10", "getViewsAdsTimes11Plus", "getViewsAdsTimes2", "getViewsAdsTimes3", "getViewsAdsTimes4", "getViewsAdsTimes5", "()Ljava/lang/String;", "getViewsAdsTimes6", "getViewsAdsTimes7", "getViewsAdsTimes8", "getViewsAdsTimes9", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/vk/sdk/api/ads/dto/AdsStatsViewsTimes;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AdsStatsViewsTimes {

    @SerializedName("views_ads_times_1")
    @Nullable
    private final Integer viewsAdsTimes1;

    @SerializedName("views_ads_times_10")
    @Nullable
    private final Integer viewsAdsTimes10;

    @SerializedName("views_ads_times_11_plus")
    @Nullable
    private final Integer viewsAdsTimes11Plus;

    @SerializedName("views_ads_times_2")
    @Nullable
    private final Integer viewsAdsTimes2;

    @SerializedName("views_ads_times_3")
    @Nullable
    private final Integer viewsAdsTimes3;

    @SerializedName("views_ads_times_4")
    @Nullable
    private final Integer viewsAdsTimes4;

    @SerializedName("views_ads_times_5")
    @Nullable
    private final String viewsAdsTimes5;

    @SerializedName("views_ads_times_6")
    @Nullable
    private final Integer viewsAdsTimes6;

    @SerializedName("views_ads_times_7")
    @Nullable
    private final Integer viewsAdsTimes7;

    @SerializedName("views_ads_times_8")
    @Nullable
    private final Integer viewsAdsTimes8;

    @SerializedName("views_ads_times_9")
    @Nullable
    private final Integer viewsAdsTimes9;

    public AdsStatsViewsTimes() {
        this(null, null, null, null, null, null, null, null, null, null, null, UCCore.SPEEDUP_DEXOPT_POLICY_ALL, null);
    }

    public static /* synthetic */ AdsStatsViewsTimes copy$default(AdsStatsViewsTimes adsStatsViewsTimes, Integer num, Integer num2, Integer num3, Integer num4, String str, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = adsStatsViewsTimes.viewsAdsTimes1;
        }
        if ((i11 & 2) != 0) {
            num2 = adsStatsViewsTimes.viewsAdsTimes2;
        }
        if ((i11 & 4) != 0) {
            num3 = adsStatsViewsTimes.viewsAdsTimes3;
        }
        if ((i11 & 8) != 0) {
            num4 = adsStatsViewsTimes.viewsAdsTimes4;
        }
        if ((i11 & 16) != 0) {
            str = adsStatsViewsTimes.viewsAdsTimes5;
        }
        if ((i11 & 32) != 0) {
            num5 = adsStatsViewsTimes.viewsAdsTimes6;
        }
        if ((i11 & 64) != 0) {
            num6 = adsStatsViewsTimes.viewsAdsTimes7;
        }
        if ((i11 & 128) != 0) {
            num7 = adsStatsViewsTimes.viewsAdsTimes8;
        }
        if ((i11 & 256) != 0) {
            num8 = adsStatsViewsTimes.viewsAdsTimes9;
        }
        if ((i11 & 512) != 0) {
            num9 = adsStatsViewsTimes.viewsAdsTimes10;
        }
        if ((i11 & 1024) != 0) {
            num10 = adsStatsViewsTimes.viewsAdsTimes11Plus;
        }
        Integer num11 = num9;
        Integer num12 = num10;
        Integer num13 = num7;
        Integer num14 = num8;
        Integer num15 = num5;
        Integer num16 = num6;
        String str2 = str;
        Integer num17 = num3;
        return adsStatsViewsTimes.copy(num, num2, num17, num4, str2, num15, num16, num13, num14, num11, num12);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getViewsAdsTimes1() {
        return this.viewsAdsTimes1;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Integer getViewsAdsTimes10() {
        return this.viewsAdsTimes10;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Integer getViewsAdsTimes11Plus() {
        return this.viewsAdsTimes11Plus;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getViewsAdsTimes2() {
        return this.viewsAdsTimes2;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getViewsAdsTimes3() {
        return this.viewsAdsTimes3;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getViewsAdsTimes4() {
        return this.viewsAdsTimes4;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getViewsAdsTimes5() {
        return this.viewsAdsTimes5;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getViewsAdsTimes6() {
        return this.viewsAdsTimes6;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getViewsAdsTimes7() {
        return this.viewsAdsTimes7;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Integer getViewsAdsTimes8() {
        return this.viewsAdsTimes8;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Integer getViewsAdsTimes9() {
        return this.viewsAdsTimes9;
    }

    @NotNull
    public final AdsStatsViewsTimes copy(@Nullable Integer viewsAdsTimes1, @Nullable Integer viewsAdsTimes2, @Nullable Integer viewsAdsTimes3, @Nullable Integer viewsAdsTimes4, @Nullable String viewsAdsTimes5, @Nullable Integer viewsAdsTimes6, @Nullable Integer viewsAdsTimes7, @Nullable Integer viewsAdsTimes8, @Nullable Integer viewsAdsTimes9, @Nullable Integer viewsAdsTimes10, @Nullable Integer viewsAdsTimes11Plus) {
        return new AdsStatsViewsTimes(viewsAdsTimes1, viewsAdsTimes2, viewsAdsTimes3, viewsAdsTimes4, viewsAdsTimes5, viewsAdsTimes6, viewsAdsTimes7, viewsAdsTimes8, viewsAdsTimes9, viewsAdsTimes10, viewsAdsTimes11Plus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdsStatsViewsTimes)) {
            return false;
        }
        AdsStatsViewsTimes adsStatsViewsTimes = (AdsStatsViewsTimes) other;
        return Intrinsics.areEqual(this.viewsAdsTimes1, adsStatsViewsTimes.viewsAdsTimes1) && Intrinsics.areEqual(this.viewsAdsTimes2, adsStatsViewsTimes.viewsAdsTimes2) && Intrinsics.areEqual(this.viewsAdsTimes3, adsStatsViewsTimes.viewsAdsTimes3) && Intrinsics.areEqual(this.viewsAdsTimes4, adsStatsViewsTimes.viewsAdsTimes4) && Intrinsics.areEqual(this.viewsAdsTimes5, adsStatsViewsTimes.viewsAdsTimes5) && Intrinsics.areEqual(this.viewsAdsTimes6, adsStatsViewsTimes.viewsAdsTimes6) && Intrinsics.areEqual(this.viewsAdsTimes7, adsStatsViewsTimes.viewsAdsTimes7) && Intrinsics.areEqual(this.viewsAdsTimes8, adsStatsViewsTimes.viewsAdsTimes8) && Intrinsics.areEqual(this.viewsAdsTimes9, adsStatsViewsTimes.viewsAdsTimes9) && Intrinsics.areEqual(this.viewsAdsTimes10, adsStatsViewsTimes.viewsAdsTimes10) && Intrinsics.areEqual(this.viewsAdsTimes11Plus, adsStatsViewsTimes.viewsAdsTimes11Plus);
    }

    @Nullable
    public final Integer getViewsAdsTimes1() {
        return this.viewsAdsTimes1;
    }

    @Nullable
    public final Integer getViewsAdsTimes10() {
        return this.viewsAdsTimes10;
    }

    @Nullable
    public final Integer getViewsAdsTimes11Plus() {
        return this.viewsAdsTimes11Plus;
    }

    @Nullable
    public final Integer getViewsAdsTimes2() {
        return this.viewsAdsTimes2;
    }

    @Nullable
    public final Integer getViewsAdsTimes3() {
        return this.viewsAdsTimes3;
    }

    @Nullable
    public final Integer getViewsAdsTimes4() {
        return this.viewsAdsTimes4;
    }

    @Nullable
    public final String getViewsAdsTimes5() {
        return this.viewsAdsTimes5;
    }

    @Nullable
    public final Integer getViewsAdsTimes6() {
        return this.viewsAdsTimes6;
    }

    @Nullable
    public final Integer getViewsAdsTimes7() {
        return this.viewsAdsTimes7;
    }

    @Nullable
    public final Integer getViewsAdsTimes8() {
        return this.viewsAdsTimes8;
    }

    @Nullable
    public final Integer getViewsAdsTimes9() {
        return this.viewsAdsTimes9;
    }

    public int hashCode() {
        Integer num = this.viewsAdsTimes1;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.viewsAdsTimes2;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.viewsAdsTimes3;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.viewsAdsTimes4;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.viewsAdsTimes5;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num5 = this.viewsAdsTimes6;
        int iHashCode6 = (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.viewsAdsTimes7;
        int iHashCode7 = (iHashCode6 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.viewsAdsTimes8;
        int iHashCode8 = (iHashCode7 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.viewsAdsTimes9;
        int iHashCode9 = (iHashCode8 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.viewsAdsTimes10;
        int iHashCode10 = (iHashCode9 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.viewsAdsTimes11Plus;
        return iHashCode10 + (num10 != null ? num10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdsStatsViewsTimes(viewsAdsTimes1=" + this.viewsAdsTimes1 + ", viewsAdsTimes2=" + this.viewsAdsTimes2 + ", viewsAdsTimes3=" + this.viewsAdsTimes3 + ", viewsAdsTimes4=" + this.viewsAdsTimes4 + ", viewsAdsTimes5=" + this.viewsAdsTimes5 + ", viewsAdsTimes6=" + this.viewsAdsTimes6 + ", viewsAdsTimes7=" + this.viewsAdsTimes7 + ", viewsAdsTimes8=" + this.viewsAdsTimes8 + ", viewsAdsTimes9=" + this.viewsAdsTimes9 + ", viewsAdsTimes10=" + this.viewsAdsTimes10 + ", viewsAdsTimes11Plus=" + this.viewsAdsTimes11Plus + ")";
    }

    public AdsStatsViewsTimes(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable String str, @Nullable Integer num5, @Nullable Integer num6, @Nullable Integer num7, @Nullable Integer num8, @Nullable Integer num9, @Nullable Integer num10) {
        this.viewsAdsTimes1 = num;
        this.viewsAdsTimes2 = num2;
        this.viewsAdsTimes3 = num3;
        this.viewsAdsTimes4 = num4;
        this.viewsAdsTimes5 = str;
        this.viewsAdsTimes6 = num5;
        this.viewsAdsTimes7 = num6;
        this.viewsAdsTimes8 = num7;
        this.viewsAdsTimes9 = num8;
        this.viewsAdsTimes10 = num9;
        this.viewsAdsTimes11Plus = num10;
    }

    public /* synthetic */ AdsStatsViewsTimes(Integer num, Integer num2, Integer num3, Integer num4, String str, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : num2, (i11 & 4) != 0 ? null : num3, (i11 & 8) != 0 ? null : num4, (i11 & 16) != 0 ? null : str, (i11 & 32) != 0 ? null : num5, (i11 & 64) != 0 ? null : num6, (i11 & 128) != 0 ? null : num7, (i11 & 256) != 0 ? null : num8, (i11 & 512) != 0 ? null : num9, (i11 & 1024) != 0 ? null : num10);
    }
}
