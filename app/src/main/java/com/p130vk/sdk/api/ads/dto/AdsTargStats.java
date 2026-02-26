package com.p130vk.sdk.api.ads.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011Jx\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0016\u0010\u0011R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u0011R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0018\u0010\u0011R\u001a\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0019\u0010\u0011¨\u0006+"}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsTargStats;", "", "audienceCount", "", "recommendedCpc", "", "recommendedCpm", "recommendedCpc50", "recommendedCpm50", "recommendedCpc70", "recommendedCpm70", "recommendedCpc90", "recommendedCpm90", "(ILjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "getAudienceCount", "()I", "getRecommendedCpc", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getRecommendedCpc50", "getRecommendedCpc70", "getRecommendedCpc90", "getRecommendedCpm", "getRecommendedCpm50", "getRecommendedCpm70", "getRecommendedCpm90", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)Lcom/vk/sdk/api/ads/dto/AdsTargStats;", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AdsTargStats {

    @SerializedName("audience_count")
    private final int audienceCount;

    @SerializedName("recommended_cpc")
    @Nullable
    private final Float recommendedCpc;

    @SerializedName("recommended_cpc_50")
    @Nullable
    private final Float recommendedCpc50;

    @SerializedName("recommended_cpc_70")
    @Nullable
    private final Float recommendedCpc70;

    @SerializedName("recommended_cpc_90")
    @Nullable
    private final Float recommendedCpc90;

    @SerializedName("recommended_cpm")
    @Nullable
    private final Float recommendedCpm;

    @SerializedName("recommended_cpm_50")
    @Nullable
    private final Float recommendedCpm50;

    @SerializedName("recommended_cpm_70")
    @Nullable
    private final Float recommendedCpm70;

    @SerializedName("recommended_cpm_90")
    @Nullable
    private final Float recommendedCpm90;

    public AdsTargStats(int i11, @Nullable Float f11, @Nullable Float f12, @Nullable Float f13, @Nullable Float f14, @Nullable Float f15, @Nullable Float f16, @Nullable Float f17, @Nullable Float f18) {
        this.audienceCount = i11;
        this.recommendedCpc = f11;
        this.recommendedCpm = f12;
        this.recommendedCpc50 = f13;
        this.recommendedCpm50 = f14;
        this.recommendedCpc70 = f15;
        this.recommendedCpm70 = f16;
        this.recommendedCpc90 = f17;
        this.recommendedCpm90 = f18;
    }

    public static /* synthetic */ AdsTargStats copy$default(AdsTargStats adsTargStats, int i11, Float f11, Float f12, Float f13, Float f14, Float f15, Float f16, Float f17, Float f18, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = adsTargStats.audienceCount;
        }
        if ((i12 & 2) != 0) {
            f11 = adsTargStats.recommendedCpc;
        }
        if ((i12 & 4) != 0) {
            f12 = adsTargStats.recommendedCpm;
        }
        if ((i12 & 8) != 0) {
            f13 = adsTargStats.recommendedCpc50;
        }
        if ((i12 & 16) != 0) {
            f14 = adsTargStats.recommendedCpm50;
        }
        if ((i12 & 32) != 0) {
            f15 = adsTargStats.recommendedCpc70;
        }
        if ((i12 & 64) != 0) {
            f16 = adsTargStats.recommendedCpm70;
        }
        if ((i12 & 128) != 0) {
            f17 = adsTargStats.recommendedCpc90;
        }
        if ((i12 & 256) != 0) {
            f18 = adsTargStats.recommendedCpm90;
        }
        Float f19 = f17;
        Float f21 = f18;
        Float f22 = f15;
        Float f23 = f16;
        Float f24 = f14;
        Float f25 = f12;
        return adsTargStats.copy(i11, f11, f25, f13, f24, f22, f23, f19, f21);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAudienceCount() {
        return this.audienceCount;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Float getRecommendedCpc() {
        return this.recommendedCpc;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Float getRecommendedCpm() {
        return this.recommendedCpm;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Float getRecommendedCpc50() {
        return this.recommendedCpc50;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Float getRecommendedCpm50() {
        return this.recommendedCpm50;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Float getRecommendedCpc70() {
        return this.recommendedCpc70;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Float getRecommendedCpm70() {
        return this.recommendedCpm70;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Float getRecommendedCpc90() {
        return this.recommendedCpc90;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Float getRecommendedCpm90() {
        return this.recommendedCpm90;
    }

    @NotNull
    public final AdsTargStats copy(int audienceCount, @Nullable Float recommendedCpc, @Nullable Float recommendedCpm, @Nullable Float recommendedCpc50, @Nullable Float recommendedCpm50, @Nullable Float recommendedCpc70, @Nullable Float recommendedCpm70, @Nullable Float recommendedCpc90, @Nullable Float recommendedCpm90) {
        return new AdsTargStats(audienceCount, recommendedCpc, recommendedCpm, recommendedCpc50, recommendedCpm50, recommendedCpc70, recommendedCpm70, recommendedCpc90, recommendedCpm90);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdsTargStats)) {
            return false;
        }
        AdsTargStats adsTargStats = (AdsTargStats) other;
        return this.audienceCount == adsTargStats.audienceCount && Intrinsics.areEqual((Object) this.recommendedCpc, (Object) adsTargStats.recommendedCpc) && Intrinsics.areEqual((Object) this.recommendedCpm, (Object) adsTargStats.recommendedCpm) && Intrinsics.areEqual((Object) this.recommendedCpc50, (Object) adsTargStats.recommendedCpc50) && Intrinsics.areEqual((Object) this.recommendedCpm50, (Object) adsTargStats.recommendedCpm50) && Intrinsics.areEqual((Object) this.recommendedCpc70, (Object) adsTargStats.recommendedCpc70) && Intrinsics.areEqual((Object) this.recommendedCpm70, (Object) adsTargStats.recommendedCpm70) && Intrinsics.areEqual((Object) this.recommendedCpc90, (Object) adsTargStats.recommendedCpc90) && Intrinsics.areEqual((Object) this.recommendedCpm90, (Object) adsTargStats.recommendedCpm90);
    }

    public final int getAudienceCount() {
        return this.audienceCount;
    }

    @Nullable
    public final Float getRecommendedCpc() {
        return this.recommendedCpc;
    }

    @Nullable
    public final Float getRecommendedCpc50() {
        return this.recommendedCpc50;
    }

    @Nullable
    public final Float getRecommendedCpc70() {
        return this.recommendedCpc70;
    }

    @Nullable
    public final Float getRecommendedCpc90() {
        return this.recommendedCpc90;
    }

    @Nullable
    public final Float getRecommendedCpm() {
        return this.recommendedCpm;
    }

    @Nullable
    public final Float getRecommendedCpm50() {
        return this.recommendedCpm50;
    }

    @Nullable
    public final Float getRecommendedCpm70() {
        return this.recommendedCpm70;
    }

    @Nullable
    public final Float getRecommendedCpm90() {
        return this.recommendedCpm90;
    }

    public int hashCode() {
        int i11 = this.audienceCount * 31;
        Float f11 = this.recommendedCpc;
        int iHashCode = (i11 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Float f12 = this.recommendedCpm;
        int iHashCode2 = (iHashCode + (f12 == null ? 0 : f12.hashCode())) * 31;
        Float f13 = this.recommendedCpc50;
        int iHashCode3 = (iHashCode2 + (f13 == null ? 0 : f13.hashCode())) * 31;
        Float f14 = this.recommendedCpm50;
        int iHashCode4 = (iHashCode3 + (f14 == null ? 0 : f14.hashCode())) * 31;
        Float f15 = this.recommendedCpc70;
        int iHashCode5 = (iHashCode4 + (f15 == null ? 0 : f15.hashCode())) * 31;
        Float f16 = this.recommendedCpm70;
        int iHashCode6 = (iHashCode5 + (f16 == null ? 0 : f16.hashCode())) * 31;
        Float f17 = this.recommendedCpc90;
        int iHashCode7 = (iHashCode6 + (f17 == null ? 0 : f17.hashCode())) * 31;
        Float f18 = this.recommendedCpm90;
        return iHashCode7 + (f18 != null ? f18.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdsTargStats(audienceCount=" + this.audienceCount + ", recommendedCpc=" + this.recommendedCpc + ", recommendedCpm=" + this.recommendedCpm + ", recommendedCpc50=" + this.recommendedCpc50 + ", recommendedCpm50=" + this.recommendedCpm50 + ", recommendedCpc70=" + this.recommendedCpc70 + ", recommendedCpm70=" + this.recommendedCpm70 + ", recommendedCpc90=" + this.recommendedCpc90 + ", recommendedCpm90=" + this.recommendedCpm90 + ")";
    }

    public /* synthetic */ AdsTargStats(int i11, Float f11, Float f12, Float f13, Float f14, Float f15, Float f16, Float f17, Float f18, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, (i12 & 2) != 0 ? null : f11, (i12 & 4) != 0 ? null : f12, (i12 & 8) != 0 ? null : f13, (i12 & 16) != 0 ? null : f14, (i12 & 32) != 0 ? null : f15, (i12 & 64) != 0 ? null : f16, (i12 & 128) != 0 ? null : f17, (i12 & 256) != 0 ? null : f18);
    }
}
