package com.p130vk.sdk.api.ads.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsDemoStats;", "", "id", "", "stats", "Lcom/vk/sdk/api/ads/dto/AdsDemostatsFormat;", "type", "Lcom/vk/sdk/api/ads/dto/AdsObjectType;", "(Ljava/lang/Integer;Lcom/vk/sdk/api/ads/dto/AdsDemostatsFormat;Lcom/vk/sdk/api/ads/dto/AdsObjectType;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStats", "()Lcom/vk/sdk/api/ads/dto/AdsDemostatsFormat;", "getType", "()Lcom/vk/sdk/api/ads/dto/AdsObjectType;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Lcom/vk/sdk/api/ads/dto/AdsDemostatsFormat;Lcom/vk/sdk/api/ads/dto/AdsObjectType;)Lcom/vk/sdk/api/ads/dto/AdsDemoStats;", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AdsDemoStats {

    @SerializedName("id")
    @Nullable
    private final Integer id;

    @SerializedName("stats")
    @Nullable
    private final AdsDemostatsFormat stats;

    @SerializedName("type")
    @Nullable
    private final AdsObjectType type;

    public AdsDemoStats() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ AdsDemoStats copy$default(AdsDemoStats adsDemoStats, Integer num, AdsDemostatsFormat adsDemostatsFormat, AdsObjectType adsObjectType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = adsDemoStats.id;
        }
        if ((i11 & 2) != 0) {
            adsDemostatsFormat = adsDemoStats.stats;
        }
        if ((i11 & 4) != 0) {
            adsObjectType = adsDemoStats.type;
        }
        return adsDemoStats.copy(num, adsDemostatsFormat, adsObjectType);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final AdsDemostatsFormat getStats() {
        return this.stats;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final AdsObjectType getType() {
        return this.type;
    }

    @NotNull
    public final AdsDemoStats copy(@Nullable Integer id2, @Nullable AdsDemostatsFormat stats, @Nullable AdsObjectType type) {
        return new AdsDemoStats(id2, stats, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdsDemoStats)) {
            return false;
        }
        AdsDemoStats adsDemoStats = (AdsDemoStats) other;
        return Intrinsics.areEqual(this.id, adsDemoStats.id) && Intrinsics.areEqual(this.stats, adsDemoStats.stats) && this.type == adsDemoStats.type;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    public final AdsDemostatsFormat getStats() {
        return this.stats;
    }

    @Nullable
    public final AdsObjectType getType() {
        return this.type;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        AdsDemostatsFormat adsDemostatsFormat = this.stats;
        int iHashCode2 = (iHashCode + (adsDemostatsFormat == null ? 0 : adsDemostatsFormat.hashCode())) * 31;
        AdsObjectType adsObjectType = this.type;
        return iHashCode2 + (adsObjectType != null ? adsObjectType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdsDemoStats(id=" + this.id + ", stats=" + this.stats + ", type=" + this.type + ")";
    }

    public AdsDemoStats(@Nullable Integer num, @Nullable AdsDemostatsFormat adsDemostatsFormat, @Nullable AdsObjectType adsObjectType) {
        this.id = num;
        this.stats = adsDemostatsFormat;
        this.type = adsObjectType;
    }

    public /* synthetic */ AdsDemoStats(Integer num, AdsDemostatsFormat adsDemostatsFormat, AdsObjectType adsObjectType, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : adsDemostatsFormat, (i11 & 4) != 0 ? null : adsObjectType);
    }
}
