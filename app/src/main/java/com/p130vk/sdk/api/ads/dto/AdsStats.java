package com.p130vk.sdk.api.ads.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J>\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsStats;", "", "id", "", "stats", "Lcom/vk/sdk/api/ads/dto/AdsStatsFormat;", "type", "Lcom/vk/sdk/api/ads/dto/AdsObjectType;", "viewsTimes", "Lcom/vk/sdk/api/ads/dto/AdsStatsViewsTimes;", "(Ljava/lang/Integer;Lcom/vk/sdk/api/ads/dto/AdsStatsFormat;Lcom/vk/sdk/api/ads/dto/AdsObjectType;Lcom/vk/sdk/api/ads/dto/AdsStatsViewsTimes;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStats", "()Lcom/vk/sdk/api/ads/dto/AdsStatsFormat;", "getType", "()Lcom/vk/sdk/api/ads/dto/AdsObjectType;", "getViewsTimes", "()Lcom/vk/sdk/api/ads/dto/AdsStatsViewsTimes;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Lcom/vk/sdk/api/ads/dto/AdsStatsFormat;Lcom/vk/sdk/api/ads/dto/AdsObjectType;Lcom/vk/sdk/api/ads/dto/AdsStatsViewsTimes;)Lcom/vk/sdk/api/ads/dto/AdsStats;", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AdsStats {

    @SerializedName("id")
    @Nullable
    private final Integer id;

    @SerializedName("stats")
    @Nullable
    private final AdsStatsFormat stats;

    @SerializedName("type")
    @Nullable
    private final AdsObjectType type;

    @SerializedName("views_times")
    @Nullable
    private final AdsStatsViewsTimes viewsTimes;

    public AdsStats() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ AdsStats copy$default(AdsStats adsStats, Integer num, AdsStatsFormat adsStatsFormat, AdsObjectType adsObjectType, AdsStatsViewsTimes adsStatsViewsTimes, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = adsStats.id;
        }
        if ((i11 & 2) != 0) {
            adsStatsFormat = adsStats.stats;
        }
        if ((i11 & 4) != 0) {
            adsObjectType = adsStats.type;
        }
        if ((i11 & 8) != 0) {
            adsStatsViewsTimes = adsStats.viewsTimes;
        }
        return adsStats.copy(num, adsStatsFormat, adsObjectType, adsStatsViewsTimes);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final AdsStatsFormat getStats() {
        return this.stats;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final AdsObjectType getType() {
        return this.type;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final AdsStatsViewsTimes getViewsTimes() {
        return this.viewsTimes;
    }

    @NotNull
    public final AdsStats copy(@Nullable Integer id2, @Nullable AdsStatsFormat stats, @Nullable AdsObjectType type, @Nullable AdsStatsViewsTimes viewsTimes) {
        return new AdsStats(id2, stats, type, viewsTimes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdsStats)) {
            return false;
        }
        AdsStats adsStats = (AdsStats) other;
        return Intrinsics.areEqual(this.id, adsStats.id) && Intrinsics.areEqual(this.stats, adsStats.stats) && this.type == adsStats.type && Intrinsics.areEqual(this.viewsTimes, adsStats.viewsTimes);
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    public final AdsStatsFormat getStats() {
        return this.stats;
    }

    @Nullable
    public final AdsObjectType getType() {
        return this.type;
    }

    @Nullable
    public final AdsStatsViewsTimes getViewsTimes() {
        return this.viewsTimes;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        AdsStatsFormat adsStatsFormat = this.stats;
        int iHashCode2 = (iHashCode + (adsStatsFormat == null ? 0 : adsStatsFormat.hashCode())) * 31;
        AdsObjectType adsObjectType = this.type;
        int iHashCode3 = (iHashCode2 + (adsObjectType == null ? 0 : adsObjectType.hashCode())) * 31;
        AdsStatsViewsTimes adsStatsViewsTimes = this.viewsTimes;
        return iHashCode3 + (adsStatsViewsTimes != null ? adsStatsViewsTimes.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdsStats(id=" + this.id + ", stats=" + this.stats + ", type=" + this.type + ", viewsTimes=" + this.viewsTimes + ")";
    }

    public AdsStats(@Nullable Integer num, @Nullable AdsStatsFormat adsStatsFormat, @Nullable AdsObjectType adsObjectType, @Nullable AdsStatsViewsTimes adsStatsViewsTimes) {
        this.id = num;
        this.stats = adsStatsFormat;
        this.type = adsObjectType;
        this.viewsTimes = adsStatsViewsTimes;
    }

    public /* synthetic */ AdsStats(Integer num, AdsStatsFormat adsStatsFormat, AdsObjectType adsObjectType, AdsStatsViewsTimes adsStatsViewsTimes, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : adsStatsFormat, (i11 & 4) != 0 ? null : adsObjectType, (i11 & 8) != 0 ? null : adsStatsViewsTimes);
    }
}
